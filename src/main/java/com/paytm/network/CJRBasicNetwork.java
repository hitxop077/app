package com.paytm.network;

import android.net.Uri;
import android.os.SystemClock;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.ClientError;
import com.android.volley.Header;
import com.android.volley.Network;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.RetryPolicy;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.BaseHttpStack;
import com.android.volley.toolbox.ByteArrayPool;
import com.android.volley.toolbox.HttpResponse;
import com.android.volley.toolbox.HttpStack;
import com.android.volley.toolbox.PoolingByteArrayOutputStream;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkCustomVolleyError;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.network.utils.CJRCommonNetworkUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRBasicNetwork implements Network {
    protected static final boolean DEBUG = VolleyLog.DEBUG;
    private static final int DEFAULT_POOL_SIZE = 4096;
    private static final int SLOW_REQUEST_THRESHOLD_MS = 3000;
    public final BaseHttpStack mBaseHttpStack;

    @Deprecated
    protected final HttpStack mHttpStack;
    protected final ByteArrayPool mPool;

    public CJRBasicNetwork(BaseHttpStack baseHttpStack) {
        this(baseHttpStack, new ByteArrayPool(4096));
    }

    private static void attemptRetryOnException(String str, Request<?> request, VolleyError volleyError) throws VolleyError {
        RetryPolicy retryPolicy = request.getRetryPolicy();
        int timeoutMs = request.getTimeoutMs();
        boolean zRetryForTimeout = retryForTimeout(request, volleyError);
        try {
            if (shouldStopRetry(request) && !zRetryForTimeout) {
                throw volleyError;
            }
            retryPolicy.retry(volleyError);
            if ((volleyError instanceof TimeoutError) && (request instanceof CJRCommonNetworkRequest) && ((CJRCommonNetworkRequest) request).isEnableRetryCount()) {
                ((CJRCommonNetworkRequest) request).mHeaders.put("x-retry-count", retryPolicy.getCurrentRetryCount() + "");
            }
            request.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
        } catch (VolleyError e10) {
            request.addMarker(str + "-timeout-giveup [timeout=" + timeoutMs + "]");
            throw e10;
        }
    }

    private static List<Header> combineHeaders(List<Header> list, Cache.Entry entry) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<Header> it2 = list.iterator();
            while (it2.hasNext()) {
                treeSet.add(it2.next().getName());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<Header> list2 = entry.allResponseHeaders;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (Header header : entry.allResponseHeaders) {
                    if (!treeSet.contains(header.getName())) {
                        arrayList.add(header);
                    }
                }
            }
        } else if (!entry.responseHeaders.isEmpty()) {
            for (Map.Entry<String, String> entry2 : entry.responseHeaders.entrySet()) {
                if (!treeSet.contains(entry2.getKey())) {
                    arrayList.add(new Header(entry2.getKey(), entry2.getValue()));
                }
            }
        }
        return arrayList;
    }

    @Deprecated
    public static Map<String, String> convertHeaders(Header[] headerArr) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (int i10 = 0; i10 < headerArr.length; i10++) {
            treeMap.put(headerArr[i10].getName(), headerArr[i10].getValue());
        }
        return treeMap;
    }

    private void emitCustomDnsExhausted(String str, CJRCommonNetworkRequest cJRCommonNetworkRequest) {
        try {
            long jElapsedRealtime = cJRCommonNetworkRequest.customDnsFallbackStartMs > 0 ? SystemClock.elapsedRealtime() - cJRCommonNetworkRequest.customDnsFallbackStartMs : 0L;
            Objects.toString(cJRCommonNetworkRequest.customDnsResolvers);
            NetworkModuleProvider provider = NetworkModule.getProvider();
            if (provider != null) {
                provider.logHawkEyeEvent(str, null, null, "none", "customDns:stack=okhttp;sticky=false;attemptIdx=-1;latencyMs=" + jElapsedRealtime + ";defaultErr=UnknownHostException", null, null, null, null, "exhausted", null, null);
            }
        } catch (Throwable unused) {
        }
    }

    private Map<String, String> getCacheHeaders(Cache.Entry entry) {
        if (entry == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String str = entry.etag;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j10 = entry.lastModified;
        if (j10 > 0) {
            map.put("If-Modified-Since", CJRHttpHeaderParser.formatEpochAsRfc1123(j10));
        }
        return map;
    }

    private static String hostForCustomDns(String str) {
        try {
            return Uri.parse(str).getHost();
        } catch (Exception unused) {
            return null;
        }
    }

    private byte[] inputStreamToBytes(InputStream inputStream, int i10) throws ServerError, IOException {
        PoolingByteArrayOutputStream poolingByteArrayOutputStream = new PoolingByteArrayOutputStream(this.mPool, i10);
        try {
            if (inputStream == null) {
                throw new ServerError();
            }
            byte[] buf = this.mPool.getBuf(RedirectTrail.MAX_SERIALIZED_LEN);
            while (true) {
                int i11 = inputStream.read(buf);
                if (i11 == -1) {
                    break;
                }
                poolingByteArrayOutputStream.write(buf, 0, i11);
            }
            byte[] byteArray = poolingByteArrayOutputStream.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            this.mPool.returnBuf(buf);
            poolingByteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            this.mPool.returnBuf(null);
            poolingByteArrayOutputStream.close();
            throw th2;
        }
    }

    private void logSlowRequests(long j10, Request<?> request, byte[] bArr, int i10) {
        if (DEBUG || j10 > p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY) {
            request.getRetryPolicy().getCurrentRetryCount();
        }
    }

    public static boolean retryForTimeout(Request<?> request, VolleyError volleyError) {
        return (request instanceof CJRCommonNetworkRequest) && ((CJRCommonNetworkRequest) request).isRetryOnTimeoutForIdempotentRequest() && CJRCommonNetworkUtils.isNonIdempotentRequest(request.getMethod()) && (volleyError instanceof TimeoutError);
    }

    public static boolean shouldStopRetry(Request<?> request) {
        if (!(request instanceof CJRCommonNetworkRequest)) {
            return false;
        }
        CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
        if (cJRCommonNetworkRequest.getmMatricesEventListener().isRequestSent()) {
            return !cJRCommonNetworkRequest.isRetryAfterRequestSent() || CJRCommonNetworkUtils.isNonIdempotentRequest(request.getMethod());
        }
        return false;
    }

    private boolean throwNoNetworkError(Request<?> request) {
        if ((request instanceof CJRCommonNetworkRequest) && NetworkModule.isNoNetworkCacheEnabled() && request != null) {
            CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
            if (cJRCommonNetworkRequest.isNoNetworkCache() && !cJRCommonNetworkRequest.isNetworkAvailable()) {
                return true;
            }
        }
        return false;
    }

    private boolean tryAdvanceCustomDnsFallback(Request<?> request, IOException iOException) {
        if (!(iOException instanceof UnknownHostException) || !NetworkModule.isCustomResolver() || !(request instanceof CJRCommonNetworkRequest)) {
            return false;
        }
        CJRCommonNetworkRequest cJRCommonNetworkRequest = (CJRCommonNetworkRequest) request;
        if (cJRCommonNetworkRequest.enableIpv6) {
            return false;
        }
        String strHostForCustomDns = hostForCustomDns(request.getUrl());
        if (cJRCommonNetworkRequest.customDnsResolvers == null) {
            List<String> fallbackResolvers = NetworkModule.getFallbackResolvers();
            if (!cJRCommonNetworkRequest.customDnsStickyTried || strHostForCustomDns == null) {
                cJRCommonNetworkRequest.customDnsResolvers = new ArrayList(fallbackResolvers);
            } else {
                String stickyResolver = CustomDnsResolver.getStickyResolver(strHostForCustomDns);
                if (stickyResolver != null) {
                    CustomDnsResolver.removeStickyResolver(strHostForCustomDns);
                }
                ArrayList arrayList = new ArrayList();
                for (String str : fallbackResolvers) {
                    if (stickyResolver == null || !stickyResolver.equals(str)) {
                        arrayList.add(str);
                    }
                }
                cJRCommonNetworkRequest.customDnsResolvers = arrayList;
            }
            cJRCommonNetworkRequest.customDnsFallbackStartMs = SystemClock.elapsedRealtime();
            request.getUrl();
            NetworkModule.isCustomResolver();
            Objects.toString(cJRCommonNetworkRequest.customDnsResolvers);
            NetworkModule.getCustomResolverTimeoutMs();
            NetworkModule.getCustomResolverInitialDelayMs();
            NetworkModule.getCustomResolverBackoffDelayMs();
        }
        List<String> list = cJRCommonNetworkRequest.customDnsResolvers;
        if (list.isEmpty()) {
            return false;
        }
        int i10 = cJRCommonNetworkRequest.customDnsAttemptIndex + 1;
        cJRCommonNetworkRequest.customDnsAttemptIndex = i10;
        if (i10 >= list.size()) {
            emitCustomDnsExhausted(strHostForCustomDns, cJRCommonNetworkRequest);
            return false;
        }
        long customResolverInitialDelayMs = cJRCommonNetworkRequest.customDnsAttemptIndex == 0 ? NetworkModule.getCustomResolverInitialDelayMs() : NetworkModule.getCustomResolverBackoffDelayMs();
        list.get(cJRCommonNetworkRequest.customDnsAttemptIndex);
        request.getUrl();
        if (customResolverInitialDelayMs > 0) {
            try {
                Thread.sleep(customResolverInitialDelayMs);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return true;
    }

    public void logError(String str, String str2, long j10) {
        SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Code duplicated, block: B:129:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x000e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4 A[DONT_INVERT] */
    @Override // com.android.volley.Network
    public NetworkResponse performRequest(Request<?> request) throws VolleyError {
        List<Header> list;
        byte[] bArr;
        int statusCode;
        NetworkResponse networkResponse;
        List<Header> list2;
        byte[] bArrInputStreamToBytes;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (throwNoNetworkError(request)) {
            NetworkCustomVolleyError networkCustomVolleyError = new NetworkCustomVolleyError(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
            networkCustomVolleyError.setErrorType(NetworkCustomError.ErrorType.NoConnectionError);
            throw networkCustomVolleyError;
        }
        while (true) {
            List<Header> list3 = Collections.EMPTY_LIST;
            HttpResponse httpResponseExecuteRequest = null;
            try {
                try {
                    httpResponseExecuteRequest = this.mBaseHttpStack.executeRequest(request, getCacheHeaders(request.getCacheEntry()));
                    try {
                        int statusCode2 = httpResponseExecuteRequest.getStatusCode();
                        List<Header> headers = httpResponseExecuteRequest.getHeaders();
                        if (statusCode2 == 304) {
                            try {
                                Cache.Entry cacheEntry = request.getCacheEntry();
                                if (cacheEntry != null) {
                                    return new NetworkResponse(304, cacheEntry.data, true, SystemClock.elapsedRealtime() - jElapsedRealtime, combineHeaders(headers, cacheEntry));
                                }
                                try {
                                    return new NetworkResponse(304, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, headers);
                                } catch (IOException e10) {
                                    e = e10;
                                    list2 = headers;
                                }
                            } catch (IOException e11) {
                                e = e11;
                                list2 = headers;
                            }
                        } else {
                            list2 = headers;
                            try {
                                InputStream content = httpResponseExecuteRequest.getContent();
                                if (content != null) {
                                    try {
                                        bArrInputStreamToBytes = !(request instanceof CJRCommonImageRequest) ? inputStreamToBytes(content, httpResponseExecuteRequest.getContentLength()) : new byte[0];
                                    } catch (IOException e12) {
                                        e = e12;
                                    }
                                }
                                byte[] bArr2 = bArrInputStreamToBytes;
                                try {
                                    try {
                                        logSlowRequests(SystemClock.elapsedRealtime() - jElapsedRealtime, request, bArr2, statusCode2);
                                        bArr2 = bArr2;
                                        try {
                                            if (statusCode2 < 200 || statusCode2 > 299) {
                                                throw new IOException();
                                            }
                                            return request instanceof CJRCommonImageRequest ? new CJRImageNetworkResponse(statusCode2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list2, content, httpResponseExecuteRequest.getContentLength()) : new NetworkResponse(statusCode2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list2);
                                        } catch (IOException e13) {
                                            e = e13;
                                        }
                                    } catch (IOException e14) {
                                        e = e14;
                                        bArr2 = bArr2;
                                        headers = list2;
                                    }
                                } catch (IOException e15) {
                                    e = e15;
                                }
                                headers = list2;
                                bArr = bArr2;
                            } catch (IOException e16) {
                                e = e16;
                                headers = list2;
                                bArr = null;
                            }
                            list = headers;
                            if (!CellularNetworkHelper.CELLULAR_UNAVAILABLE_IO_MESSAGE.equals(e.getMessage())) {
                                throw CellularNetworkHelper.createCellularUnavailableVolleyError();
                            }
                            if (httpResponseExecuteRequest != null) {
                                statusCode = httpResponseExecuteRequest.getStatusCode();
                                request.getUrl();
                                if (bArr != null) {
                                    networkResponse = new NetworkResponse(statusCode, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                                    if (statusCode != 401 || statusCode == 403) {
                                        attemptRetryOnException("auth", request, new AuthFailureError(networkResponse));
                                    } else {
                                        if (statusCode >= 400 && statusCode <= 499) {
                                            throw new ClientError(networkResponse);
                                        }
                                        if (statusCode < 500 || statusCode > 599) {
                                            throw new ServerError(networkResponse);
                                        }
                                        if (!request.shouldRetryServerErrors()) {
                                            throw new ServerError(networkResponse);
                                        }
                                        attemptRetryOnException("server", request, new ServerError(networkResponse));
                                    }
                                } else {
                                    attemptRetryOnException("network", request, new NetworkError());
                                }
                            } else if (tryAdvanceCustomDnsFallback(request, e)) {
                                throw new NoConnectionError(e);
                            }
                        }
                        bArr = null;
                        httpResponseExecuteRequest = httpResponseExecuteRequest;
                        list = list2;
                    } catch (IOException e17) {
                        e = e17;
                        list = list3;
                        bArr = null;
                        httpResponseExecuteRequest = httpResponseExecuteRequest;
                    }
                } catch (MalformedURLException e18) {
                    throw new RuntimeException("Bad URL " + request.getUrl(), e18);
                } catch (SocketTimeoutException unused) {
                    attemptRetryOnException("socket", request, new TimeoutError());
                }
            } catch (IOException e19) {
                e = e19;
                list = list3;
                bArr = null;
            }
            if (!CellularNetworkHelper.CELLULAR_UNAVAILABLE_IO_MESSAGE.equals(e.getMessage())) {
                throw CellularNetworkHelper.createCellularUnavailableVolleyError();
            }
            if (httpResponseExecuteRequest != null) {
                statusCode = httpResponseExecuteRequest.getStatusCode();
                request.getUrl();
                if (bArr != null) {
                    networkResponse = new NetworkResponse(statusCode, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                    if (statusCode != 401) {
                    }
                    attemptRetryOnException("auth", request, new AuthFailureError(networkResponse));
                } else {
                    attemptRetryOnException("network", request, new NetworkError());
                }
            } else if (tryAdvanceCustomDnsFallback(request, e)) {
                throw new NoConnectionError(e);
            }
        }
    }

    public CJRBasicNetwork(BaseHttpStack baseHttpStack, ByteArrayPool byteArrayPool) {
        this.mBaseHttpStack = baseHttpStack;
        this.mHttpStack = baseHttpStack;
        this.mPool = byteArrayPool;
    }
}
