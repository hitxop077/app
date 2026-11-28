package com.paytmbank.networkmodule;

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
import com.android.volley.toolbox.HurlStack;
import com.android.volley.toolbox.PoolingByteArrayOutputStream;
import com.paytm.network.networkstate.NetworkStateConstants;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkCustomVolleyError;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O0DWnU implements Network {
    public static final boolean zDWsfFRp = VolleyLog.DEBUG;
    public final HurlStack aXYSYCVY;
    public final ByteArrayPool eLbhX59K;
    public final BaseHttpStack eszJ2B0a;

    public O0DWnU(HurlStack hurlStack) {
        ByteArrayPool byteArrayPool = new ByteArrayPool(4096);
        this.aXYSYCVY = hurlStack;
        this.eszJ2B0a = hurlStack;
        this.eLbhX59K = byteArrayPool;
    }

    public static Map aXYSYCVY(Cache.Entry entry) {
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
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            map.put("If-Modified-Since", simpleDateFormat.format(new Date(j10)));
        }
        return map;
    }

    public static void eLbhX59K(String str, Request request, VolleyError volleyError) throws VolleyError {
        int method;
        RetryPolicy retryPolicy = request.getRetryPolicy();
        int timeoutMs = request.getTimeoutMs();
        try {
            if (request instanceof PBCommonNetworkRequest) {
                PBCommonNetworkRequest pBCommonNetworkRequest = (PBCommonNetworkRequest) request;
                if (pBCommonNetworkRequest.getmMatricesEventListener().eImdmIyv && (!pBCommonNetworkRequest.isRetryAfterRequestSent() || (method = request.getMethod()) == PBCommonNetworkCall.MethodType.POST.value || method == PBCommonNetworkCall.MethodType.DELETE.value || method == PBCommonNetworkCall.MethodType.PUT.value || method == PBCommonNetworkCall.MethodType.PATCH.value)) {
                    if (!(request instanceof PBCommonNetworkRequest) || !((PBCommonNetworkRequest) request).isRetryOnTimeoutForIdempotentRequest()) {
                        throw volleyError;
                    }
                    int method2 = request.getMethod();
                    if ((method2 != PBCommonNetworkCall.MethodType.POST.value && method2 != PBCommonNetworkCall.MethodType.DELETE.value && method2 != PBCommonNetworkCall.MethodType.PUT.value && method2 != PBCommonNetworkCall.MethodType.PATCH.value) || !(volleyError instanceof TimeoutError)) {
                        throw volleyError;
                    }
                }
            }
            retryPolicy.retry(volleyError);
            request.addMarker(str + "-retry [timeout=" + timeoutMs + "]");
        } catch (VolleyError e10) {
            request.addMarker(str + "-timeout-giveup [timeout=" + timeoutMs + "]");
            throw e10;
        }
    }

    public static ArrayList eszJ2B0a(List list, Cache.Entry entry) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                treeSet.add(((Header) it2.next()).getName());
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

    /* JADX WARN: Code duplicated, block: B:142:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0101 A[SYNTHETIC] */
    @Override // com.android.volley.Network
    public final NetworkResponse performRequest(Request request) throws VolleyError {
        IOException e10;
        int statusCode;
        NetworkResponse networkResponse;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z10 = request instanceof PBCommonNetworkRequest;
        if (z10 && PBNetworkModule.isNoNetworkCacheEnabled() && request != null) {
            PBCommonNetworkRequest pBCommonNetworkRequest = (PBCommonNetworkRequest) request;
            if (pBCommonNetworkRequest.isNoNetworkCache() && !pBCommonNetworkRequest.isNetworkAvailable()) {
                PBNetworkCustomVolleyError pBNetworkCustomVolleyError = new PBNetworkCustomVolleyError(NetworkStateConstants.ERROR_MSG_NO_NETWORK);
                pBNetworkCustomVolleyError.setErrorType(PBNetworkCustomError.ErrorType.NoConnectionError);
                throw pBNetworkCustomVolleyError;
            }
        }
        while (true) {
            List<Header> list = Collections.EMPTY_LIST;
            HttpResponse httpResponseExecuteRequest = null;
            byte[] bArr = null;
            try {
                try {
                    httpResponseExecuteRequest = this.aXYSYCVY.executeRequest(request, aXYSYCVY(request.getCacheEntry()));
                    try {
                        int statusCode2 = httpResponseExecuteRequest.getStatusCode();
                        List<Header> headers = httpResponseExecuteRequest.getHeaders();
                        if (statusCode2 == 304) {
                            try {
                                Cache.Entry cacheEntry = request.getCacheEntry();
                                if (cacheEntry != null) {
                                    return new NetworkResponse(304, cacheEntry.data, true, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<Header>) eszJ2B0a(headers, cacheEntry));
                                }
                                try {
                                    return new NetworkResponse(304, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, headers);
                                } catch (IOException e11) {
                                    e = e11;
                                    headers = headers;
                                }
                            } catch (IOException e12) {
                                e = e12;
                            }
                            e10 = e;
                            bArr = null;
                        } else {
                            InputStream content = httpResponseExecuteRequest.getContent();
                            byte[] bArrZDWsfFRp = (content == null || (request instanceof YcaGN)) ? new byte[0] : zDWsfFRp(content, httpResponseExecuteRequest.getContentLength());
                            try {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                if (zDWsfFRp || jElapsedRealtime2 > p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY) {
                                    request.getRetryPolicy().getCurrentRetryCount();
                                }
                                if (statusCode2 < 200 || statusCode2 > 299) {
                                    throw new IOException();
                                }
                                if (request instanceof YcaGN) {
                                    return new B7egvu(statusCode2, bArrZDWsfFRp, SystemClock.elapsedRealtime() - jElapsedRealtime, headers, content, httpResponseExecuteRequest.getContentLength());
                                }
                                try {
                                    return new NetworkResponse(statusCode2, bArrZDWsfFRp, false, SystemClock.elapsedRealtime() - jElapsedRealtime, headers);
                                } catch (IOException e13) {
                                    e = e13;
                                    headers = headers;
                                    e10 = e;
                                    bArr = bArrZDWsfFRp;
                                    list = headers;
                                    if (httpResponseExecuteRequest != null) {
                                        Lazy lazy = GU39Hcg.eszJ2B0a;
                                        Intrinsics.checkNotNullParameter(request, "request");
                                        Intrinsics.checkNotNullParameter(e10, "e");
                                        if (PBNetworkModule.isCustomResolver()) {
                                        }
                                        if (PBNetworkModule.isCustomResolver()) {
                                            boolean z11 = ((PBCommonNetworkRequest) request).isCustomDNSEnabled;
                                        }
                                        throw new NoConnectionError(e10);
                                    }
                                    statusCode = httpResponseExecuteRequest.getStatusCode();
                                    request.getUrl();
                                    if (bArr != null) {
                                        networkResponse = new NetworkResponse(statusCode, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                                        if (statusCode != 401) {
                                        }
                                        eLbhX59K("auth", request, new AuthFailureError(networkResponse));
                                    } else {
                                        eLbhX59K("network", request, new NetworkError());
                                    }
                                }
                            } catch (IOException e14) {
                                e = e14;
                            }
                        }
                        list = headers;
                    } catch (IOException e15) {
                        e = e15;
                        httpResponseExecuteRequest = httpResponseExecuteRequest;
                        e10 = e;
                    }
                } catch (MalformedURLException e16) {
                    throw new RuntimeException("Bad URL " + request.getUrl(), e16);
                } catch (SocketTimeoutException unused) {
                    eLbhX59K("socket", request, new TimeoutError());
                }
            } catch (IOException e17) {
                e = e17;
            }
            if (httpResponseExecuteRequest != null) {
                Lazy lazy2 = GU39Hcg.eszJ2B0a;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(e10, "e");
                if (PBNetworkModule.isCustomResolver() || !(e10 instanceof UnknownHostException) || !z10) {
                    break;
                }
                PBCommonNetworkRequest pBCommonNetworkRequest2 = (PBCommonNetworkRequest) request;
                if (pBCommonNetworkRequest2.isCustomDNSEnabled) {
                    break;
                }
                pBCommonNetworkRequest2.isCustomDNSEnabled = true;
                try {
                    GU39Hcg.eszJ2B0a.getValue();
                } catch (Throwable th2) {
                    e10.getMessage();
                    throw new NoConnectionError(th2);
                }
            } else {
                statusCode = httpResponseExecuteRequest.getStatusCode();
                request.getUrl();
                if (bArr != null) {
                    networkResponse = new NetworkResponse(statusCode, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, list);
                    if (statusCode != 401 || statusCode == 403) {
                        eLbhX59K("auth", request, new AuthFailureError(networkResponse));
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
                        eLbhX59K("server", request, new ServerError(networkResponse));
                    }
                } else {
                    eLbhX59K("network", request, new NetworkError());
                }
            }
        }
        if (PBNetworkModule.isCustomResolver() && (e10 instanceof UnknownHostException) && z10) {
            boolean z12 = ((PBCommonNetworkRequest) request).isCustomDNSEnabled;
        }
        throw new NoConnectionError(e10);
    }

    public final byte[] zDWsfFRp(InputStream inputStream, int i10) throws IOException {
        PoolingByteArrayOutputStream poolingByteArrayOutputStream = new PoolingByteArrayOutputStream(this.eLbhX59K, i10);
        byte[] buf = null;
        try {
            buf = this.eLbhX59K.getBuf(RedirectTrail.MAX_SERIALIZED_LEN);
            while (true) {
                int i11 = inputStream.read(buf);
                if (i11 == -1) {
                    break;
                }
                poolingByteArrayOutputStream.write(buf, 0, i11);
            }
            return poolingByteArrayOutputStream.toByteArray();
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
            this.eLbhX59K.returnBuf(buf);
            poolingByteArrayOutputStream.close();
        }
    }
}
