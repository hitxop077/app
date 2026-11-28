package com.paytmbank.networkmodule;

import android.content.Context;
import android.net.Uri;
import android.os.StatFs;
import android.os.SystemClock;
import com.android.volley.Cache;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.BaseHttpStack;
import com.android.volley.toolbox.DiskBasedCache;
import com.android.volley.toolbox.HurlStack;
import com.google.gson.Gson;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.File;
import java.io.InputStreamReader;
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
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkVolley {
    static final String CACHE_DIRECTORY_NAME = "paytmbank-volley-cache";
    public static Executor SERIAL_EXECUTOR = Executors.newSingleThreadExecutor();
    public static long START_TIME = SystemClock.elapsedRealtime();
    private static String TAG = "CJRVolley";
    private static DiskBasedCache mDiskCache;
    private static Gson mGson;
    private static O0DWnU mNetwork;
    private static volatile RequestQueue mPriorityRequestQueue;
    private static volatile RequestQueue mRequestQueue;

    public static <T> void addToPriorityRequestQueue(final Context context, final Request<T> request, Object obj, boolean z10) {
        if (obj != null) {
            request.setTag(obj);
        }
        request.setShouldCache(z10);
        if (mPriorityRequestQueue == null && PBNetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytmbank.networkmodule.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    PBNetworkVolley.getPriorityRequestQueue(context).add(request);
                }
            });
        } else {
            getPriorityRequestQueue(context).add(request);
        }
    }

    private static <T> void addToRequestQueue(final Context context, final Request<T> request) {
        request.setTag(TAG);
        request.setShouldCache(true);
        if (mRequestQueue == null && PBNetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytmbank.networkmodule.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    PBNetworkVolley.getRequestQueue(context).add(request);
                }
            });
        } else {
            getRequestQueue(context).add(request);
        }
    }

    public static void clearVolleyCache(final Context context) {
        new Thread(new Runnable() { // from class: com.paytmbank.networkmodule.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                PBNetworkVolley.ivfTYNl(context);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.paytmbank.networkmodule.model.PBNetworkDataModel] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public static PBNetworkDataModel getCachedData(String str, Context context, PBNetworkDataModel pBNetworkDataModel) {
        ?? r10 = 0;
        try {
            Cache.Entry entry = getRequestQueue(context).getCache().get(getkey(str));
            if (entry != null) {
                if (mGson == null) {
                    mGson = new Gson();
                }
                String str2 = entry.responseHeaders.get("Content-Encoding");
                byte[] bArr = entry.data;
                if (bArr != null) {
                    if (str2 == null) {
                        return (PBNetworkDataModel) mGson.fromJson(new String(bArr, "UTF-8"), (Class) pBNetworkDataModel.getClass());
                    }
                    try {
                        if (str2.equals("gzip")) {
                            Reader readerConvertReader = PBNetworkGzipUtils.convertReader(entry.data);
                            PBNetworkDataModel pBNetworkDataModel2 = (PBNetworkDataModel) mGson.fromJson(readerConvertReader, (Class) pBNetworkDataModel.getClass());
                            readerConvertReader.close();
                            return pBNetworkDataModel2;
                        }
                        if (!str2.equals("br")) {
                            return (PBNetworkDataModel) mGson.fromJson(new String(entry.data, "UTF-8"), (Class) pBNetworkDataModel.getClass());
                        }
                        InputStreamReader inputStreamReaderEszJ2B0a = BcXKTU.eszJ2B0a(entry.data);
                        Gson gson = mGson;
                        Objects.requireNonNull(inputStreamReaderEszJ2B0a);
                        PBNetworkDataModel pBNetworkDataModel3 = (PBNetworkDataModel) gson.fromJson((Reader) inputStreamReaderEszJ2B0a, (Class) pBNetworkDataModel.getClass());
                        inputStreamReaderEszJ2B0a.close();
                        return pBNetworkDataModel3;
                    } catch (Exception e10) {
                        e = e10;
                        r10 = str2;
                        e.getMessage();
                        return r10;
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static AfGFIA getCurrentNetworkStack() {
        BaseHttpStack baseHttpStack;
        O0DWnU o0DWnU = mNetwork;
        if (o0DWnU == null || (baseHttpStack = o0DWnU.eszJ2B0a) == null) {
            return null;
        }
        return (AfGFIA) baseHttpStack;
    }

    public static HurlStack getHurlStack() {
        HurlStack hurlStack = null;
        try {
            hurlStack = new HurlStack(null, new CPitRVD());
        } catch (Exception e10) {
            e10.getMessage();
        }
        return hurlStack == null ? new HurlStack() : hurlStack;
    }

    public static HurlStack getOkHttpStack(Context context) {
        AfGFIA afGFIA = null;
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    afGFIA = new AfGFIA((X509TrustManager) trustManager, ZQB7k.eszJ2B0a(context));
                    return afGFIA == null ? new HurlStack() : afGFIA;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static RequestQueue getPriorityRequestQueue(Context context) {
        if (mPriorityRequestQueue == null) {
            if (PBNetworkModule.isNetworkEnableOldThreadPool() || PBNetworkModule.getReservedNetworkThreadCount() <= 0) {
                return getRequestQueue(context);
            }
            synchronized (PBNetworkVolley.class) {
                try {
                    if (mPriorityRequestQueue == null) {
                        getTimeDiffFromStart();
                        System.currentTimeMillis();
                        PBNetworkModule.getReservedNetworkThreadCount();
                        mPriorityRequestQueue = new UvR31Td(getVolleyDiskCache(context), getVolleyNetwork(context), PBNetworkModule.getReservedNetworkThreadCount());
                        mPriorityRequestQueue.start();
                        ((UvR31Td) mPriorityRequestQueue).eszJ2B0a = true;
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
            synchronized (PBNetworkVolley.class) {
                try {
                    if (mRequestQueue == null) {
                        System.currentTimeMillis();
                        getTimeDiffFromStart();
                        if (PBNetworkModule.isNetworkEnableOldThreadPool()) {
                            networkThreadCount = (Runtime.getRuntime().availableProcessors() * 2) + 1;
                            PBNetworkModule.setNetworkThreadCount(networkThreadCount);
                        } else if (PBNetworkModule.getNetworkThreadCount() < 4) {
                            PBNetworkModule.setNetworkThreadCount(4);
                            networkThreadCount = 4;
                        } else {
                            networkThreadCount = PBNetworkModule.getNetworkThreadCount();
                        }
                        PBNetworkModule.isNetworkEnableOldThreadPool();
                        mRequestQueue = new UvR31Td(getVolleyDiskCache(context), getVolleyNetwork(context), networkThreadCount);
                        mRequestQueue.start();
                        ((UvR31Td) mRequestQueue).eszJ2B0a = true;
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
        long blockCount;
        if (mDiskCache == null) {
            synchronized (PBNetworkVolley.class) {
                if (mDiskCache == null) {
                    File file = new File(context.getCacheDir().getPath() + File.separator + CACHE_DIRECTORY_NAME);
                    try {
                        StatFs statFs = new StatFs(file.getAbsolutePath());
                        blockCount = (((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize())) / 50;
                    } catch (IllegalArgumentException unused) {
                        blockCount = 10485760;
                    }
                    mDiskCache = new DiskBasedCache(file, (int) Math.max(Math.min(blockCount, 104857600L), 31457280L));
                }
            }
        }
        return mDiskCache;
    }

    private static O0DWnU getVolleyNetwork(Context context) {
        if (mNetwork == null) {
            synchronized (PBNetworkVolley.class) {
                try {
                    if (mNetwork == null) {
                        mNetwork = new O0DWnU(PBNetworkModule.isHttp2Enabled(context) ? getOkHttpStack(context) : getHurlStack());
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
        if (PBNetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytmbank.networkmodule.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    PBNetworkVolley.zDWsfFRp(context);
                }
            });
        }
    }

    public static /* synthetic */ void ivfTYNl(Context context) {
        getRequestQueue(context).getCache().clear();
        getPriorityRequestQueue(context).getCache().clear();
    }

    public static /* synthetic */ void zDWsfFRp(Context context) {
        if (IvVqPzQ.eszJ2B0a.zDWsfFRp(context)) {
            getTimeDiffFromStart();
        } else {
            getRequestQueue(context);
            getPriorityRequestQueue(context);
            PBNetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_OKHTTP_STACK);
        }
        if (PBNetworkModule.getProvider() != null) {
            PBNetworkModule.setUserAgent(PBNetworkModule.getProvider().getUserAgent());
        }
    }

    public static <T> void addToRequestQueue(final Context context, final Request<T> request, Object obj, boolean z10) {
        if (obj != null) {
            request.setTag(obj);
        }
        request.setShouldCache(z10);
        if (mRequestQueue == null && PBNetworkModule.isEagerInitEnabled()) {
            SERIAL_EXECUTOR.execute(new Runnable() { // from class: com.paytmbank.networkmodule.XR9Xco
                @Override // java.lang.Runnable
                public final void run() {
                    PBNetworkVolley.getRequestQueue(context).add(request);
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
                            Reader readerConvertReader = PBNetworkGzipUtils.convertReader(entry.data);
                            String strConvertString = PBNetworkGzipUtils.convertString(readerConvertReader);
                            readerConvertReader.close();
                            return strConvertString;
                        }
                        if (str2.equals("br")) {
                            InputStreamReader inputStreamReaderEszJ2B0a = BcXKTU.eszJ2B0a(entry.data);
                            Objects.requireNonNull(inputStreamReaderEszJ2B0a);
                            String strAXYSYCVY = BcXKTU.aXYSYCVY(inputStreamReaderEszJ2B0a);
                            inputStreamReaderEszJ2B0a.close();
                            return strAXYSYCVY;
                        }
                        return new String(entry.data, "UTF-8");
                    }
                    return new String(bArr, "UTF-8");
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
