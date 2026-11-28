package com.paytm.network;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.android.volley.Cache;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.DiskBasedCache;
import com.android.volley.toolbox.HurlStack;
import com.google.gson.Gson;
import com.paytm.network.cronet.PaytmCronet;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.DeviceUtils;
import com.paytm.network.utils.GzipUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.SSLPinningUtils;
import com.paytm.network.utils.TLSSocketFactory;
import java.io.File;
import java.io.Reader;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRVolley {
    static final String CACHE_DIRECTORY_NAME = "paytm-volley-cache";
    public static Executor SERIAL_EXECUTOR = Executors.newSingleThreadExecutor();
    public static long START_TIME = SystemClock.elapsedRealtime();
    private static String TAG = "CJRVolley";
    private static DiskBasedCache mDiskCache;
    private static Gson mGson;
    private static CJRBasicNetwork mNetwork;
    private static volatile RequestQueue mPriorityRequestQueue;
    private static volatile RequestQueue mRequestQueue;

    public static /* synthetic */ void aXYSYCVY(Context context) {
        getRequestQueue(context).getCache().clear();
        getPriorityRequestQueue(context).getCache().clear();
    }

    public static <T> void addToPriorityRequestQueue(final Context context, final Request<T> request, Object obj, boolean z10) {
        if (obj != null) {
            request.setTag(obj);
        }
        request.setShouldCache(z10);
        if (mPriorityRequestQueue == null && NetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytm.network.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    CJRVolley.getPriorityRequestQueue(context).add(request);
                }
            });
        } else {
            getPriorityRequestQueue(context).add(request);
        }
    }

    private static <T> void addToRequestQueue(final Context context, final Request<T> request) {
        request.setTag(TAG);
        request.setShouldCache(true);
        if (mRequestQueue == null && NetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytm.network.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    CJRVolley.getRequestQueue(context).add(request);
                }
            });
        } else {
            getRequestQueue(context).add(request);
        }
    }

    public static void clearVolleyCache(final Context context) {
        new Thread(new Runnable() { // from class: com.paytm.network.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                CJRVolley.aXYSYCVY(context);
            }
        }).start();
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [com.paytm.network.model.IJRPaytmDataModel, java.lang.String] */
    public static IJRPaytmDataModel getCachedData(String str, Context context, IJRPaytmDataModel iJRPaytmDataModel) {
        try {
            Cache.Entry entry = getRequestQueue(context).getCache().get(getkey(str));
            if (entry == null) {
                return null;
            }
            if (mGson == null) {
                mGson = new Gson();
            }
            String str2 = entry.responseHeaders.get("Content-Encoding");
            byte[] bArr = entry.data;
            if (bArr == null) {
                return null;
            }
            if (str2 == 0) {
                return (IJRPaytmDataModel) mGson.fromJson(new String(bArr, "UTF-8"), (Class) iJRPaytmDataModel.getClass());
            }
            try {
                if (str2.equals("gzip")) {
                    Reader readerConvertReader = GzipUtils.convertReader(entry.data);
                    IJRPaytmDataModel iJRPaytmDataModel2 = (IJRPaytmDataModel) mGson.fromJson(readerConvertReader, (Class) iJRPaytmDataModel.getClass());
                    readerConvertReader.close();
                    return iJRPaytmDataModel2;
                }
                if (!str2.equals("br")) {
                    return (IJRPaytmDataModel) mGson.fromJson(new String(entry.data, "UTF-8"), (Class) iJRPaytmDataModel.getClass());
                }
                Reader readerConvertReader2 = BrotliUtils.convertReader(entry.data);
                Gson gson = mGson;
                Objects.requireNonNull(readerConvertReader2);
                IJRPaytmDataModel iJRPaytmDataModel3 = (IJRPaytmDataModel) gson.fromJson(readerConvertReader2, (Class) iJRPaytmDataModel.getClass());
                readerConvertReader2.close();
                return iJRPaytmDataModel3;
            } catch (Exception unused) {
                return str2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public static OkHttpStack getCurrentNetworkStack(Context context) {
        getRequestQueue(context);
        return (OkHttpStack) mNetwork.mHttpStack;
    }

    public static HurlStack getHurlStack() {
        HurlStack hurlStack = null;
        try {
            hurlStack = new HurlStack(null, new TLSSocketFactory());
        } catch (Exception unused) {
        }
        return hurlStack == null ? new HurlStack() : hurlStack;
    }

    public static HurlStack getOkHttpStack(Context context) {
        OkHttpStack okHttpStack = null;
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    okHttpStack = new OkHttpStack((X509TrustManager) trustManager, SSLPinningUtils.buildCertificatePinner(context));
                    return okHttpStack == null ? new HurlStack() : okHttpStack;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Exception unused) {
        }
    }

    public static RequestQueue getPriorityRequestQueue(Context context) {
        if (mPriorityRequestQueue == null) {
            if (NetworkModule.isNetworkEnableOldThreadPool() || NetworkModule.getReservedNetworkThreadCount() <= 0) {
                return getRequestQueue(context);
            }
            synchronized (CJRVolley.class) {
                try {
                    if (mPriorityRequestQueue == null) {
                        getTimeDiffFromStart();
                        System.currentTimeMillis();
                        NetworkModule.getReservedNetworkThreadCount();
                        mPriorityRequestQueue = new NetworkRequestQueue(getVolleyDiskCache(context), getVolleyNetwork(context), NetworkModule.getReservedNetworkThreadCount());
                        mPriorityRequestQueue.start();
                        ((NetworkRequestQueue) mPriorityRequestQueue).setStarted(true);
                        System.currentTimeMillis();
                        getTimeDiffFromStart();
                        Thread.currentThread().getName();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mPriorityRequestQueue;
    }

    public static RequestQueue getRequestQueue(Context context) {
        int networkThreadCount;
        if (mRequestQueue == null) {
            synchronized (CJRVolley.class) {
                try {
                    if (mRequestQueue == null) {
                        System.currentTimeMillis();
                        getTimeDiffFromStart();
                        if (NetworkModule.isNetworkEnableOldThreadPool()) {
                            networkThreadCount = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                            NetworkModule.setNetworkThreadCount(networkThreadCount);
                        } else if (NetworkModule.getNetworkThreadCount() < 4) {
                            NetworkModule.setNetworkThreadCount(4);
                            networkThreadCount = 4;
                        } else {
                            networkThreadCount = NetworkModule.getNetworkThreadCount();
                        }
                        NetworkModule.isNetworkEnableOldThreadPool();
                        mRequestQueue = new NetworkRequestQueue(getVolleyDiskCache(context), getVolleyNetwork(context), networkThreadCount);
                        mRequestQueue.start();
                        ((NetworkRequestQueue) mRequestQueue).setStarted(true);
                        System.currentTimeMillis();
                        getTimeDiffFromStart();
                        Thread.currentThread().getName();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mRequestQueue;
    }

    public static long getTimeDiffFromStart() {
        return SystemClock.elapsedRealtime() - START_TIME;
    }

    private static Cache getVolleyDiskCache(Context context) {
        if (mDiskCache == null) {
            synchronized (CJRVolley.class) {
                try {
                    if (mDiskCache == null) {
                        File file = new File(context.getCacheDir().getPath() + File.separator + CACHE_DIRECTORY_NAME);
                        mDiskCache = new DiskBasedCache(file, (int) DeviceUtils.diskCacheSizeBytes(file, 10485760L));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mDiskCache;
    }

    public static CJRBasicNetwork getVolleyNetwork(Context context) {
        if (mNetwork == null) {
            synchronized (CJRVolley.class) {
                try {
                    if (mNetwork == null) {
                        mNetwork = new CJRBasicNetwork(NetworkModule.isHttp2Enabled(context) ? getOkHttpStack(context) : getHurlStack());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mNetwork;
    }

    private static String getkey(String str) {
        try {
            return Uri.parse(str).buildUpon().clearQuery().build().toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static void init(final Context context) {
        if (NetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytm.network.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    CJRVolley.ivfTYNl(context);
                }
            });
        }
    }

    public static /* synthetic */ void ivfTYNl(Context context) {
        if (PaytmCronet.INSTANCE.shouldUseCronet()) {
            getTimeDiffFromStart();
        } else {
            getRequestQueue(context);
            getPriorityRequestQueue(context);
            NetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_OKHTTP_STACK);
        }
        if (NetworkModule.getProvider() != null) {
            NetworkModule.getProvider().networkQueueInitialised();
        }
    }

    public static <T> void addToRequestQueue(final Context context, final Request<T> request, Object obj, boolean z10) {
        if (obj != null) {
            request.setTag(obj);
        }
        request.setShouldCache(z10);
        if (mRequestQueue == null && NetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytm.network.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    CJRVolley.getRequestQueue(context).add(request);
                }
            });
        } else {
            getRequestQueue(context).add(request);
        }
    }

    public static String getCachedData(String str, Context context) {
        try {
            Cache.Entry entry = getRequestQueue(context).getCache().get(getkey(str));
            if (entry != null) {
                String str2 = entry.responseHeaders.get("Content-Encoding");
                byte[] bArr = entry.data;
                if (bArr != null) {
                    if (str2 != null) {
                        if (str2.equals("gzip")) {
                            Reader readerConvertReader = GzipUtils.convertReader(entry.data);
                            String strConvertString = GzipUtils.convertString(readerConvertReader);
                            readerConvertReader.close();
                            return strConvertString;
                        }
                        if (str2.equals("br")) {
                            Reader readerConvertReader2 = BrotliUtils.convertReader(entry.data);
                            Objects.requireNonNull(readerConvertReader2);
                            String strConvertString2 = BrotliUtils.convertString(readerConvertReader2);
                            readerConvertReader2.close();
                            return strConvertString2;
                        }
                        return new String(entry.data, "UTF-8");
                    }
                    return new String(bArr, "UTF-8");
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
