package com.paytmbank.networkmodule.utils;

import android.content.Context;
import android.content.IntentFilter;
import androidx.lifecycle.O0DWnU;
import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.networkmodule.BcXKTU;
import com.paytmbank.networkmodule.CuakH3s9;
import com.paytmbank.networkmodule.GMtmhHQ;
import com.paytmbank.networkmodule.IvVqPzQ;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkModuleErrorInterface;
import com.paytmbank.networkmodule.PBNetworkModuleProvider;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.PGzD6265;
import com.paytmbank.networkmodule.VX4rr;
import com.paytmbank.networkmodule.VaiTyLF;
import com.paytmbank.networkmodule.ZKBAd;
import com.paytmbank.networkmodule.a0;
import com.paytmbank.networkmodule.model.PBNetworkHeader;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkModule {
    public static final String ACTION_ON_APP_FOREGROUND = "ACTION_ON_APP_FOREGROUND";
    static String CHILD_SITE_ID = null;
    static String HMAC_CLIENT_SECRET = null;
    static String SITE_ID = null;
    private static final String TAG = "PBNetworkModule";
    private static aedbszp.MY3jR broadcastManager = null;
    static long connectionThreshold = 4000;
    static PBNetworkModuleErrorInterface errorListner = null;
    private static String gaid = null;
    static boolean isHttp2Enabled = true;
    private static Context mContext = null;
    private static boolean mIsDebug = false;
    static double mNetworkSpeed = 0.0d;
    static boolean networkLoggingEnabled = false;
    static String networkLoggingHostFilter = null;
    private static String networkStackUsed = "okhttp";
    static long networkStateExpiry = 5000;
    private static int networkThreadCount = 8;
    static String paymentUrlDomain = null;
    private static PBNetworkModuleProvider provider = null;
    private static int reservedNetworkThreadCount = 2;
    private static VX4rr sessionTimeoutHandler = null;
    private static String sslPinningConfig = "";
    private static boolean tls13 = false;
    private static String userAgent;
    private static Boolean isResponseIntercepted = Boolean.FALSE;
    private static String automationId = "";
    private static String automationUrl = "";
    private static List<String> serverLatencyApis = Collections.EMPTY_LIST;
    private static boolean homeSettled = true;
    private static boolean eagerInitEnabled = false;
    private static boolean backgroundLaunch = false;
    private static boolean noNetworkCacheEnabled = false;
    private static boolean customResolver = false;
    public static final GMtmhHQ PB_NETWORK_MOCKED_RESPONSE_INTERCEPTOR = new ZKBAd();
    private static boolean http3Enabled = false;
    private static boolean cronetEnabled = false;
    private static int cronetThreadPriority = 0;

    private static Boolean checkForSSLPinningEnable() {
        return Boolean.valueOf(BankAppManager.getInstance().getBoolean(PBNetworkConstants.KEY_SSL_ENABLE_STATUS, true));
    }

    public static void clearCache(Context context) {
        PBNetworkVolley.clearVolleyCache(context);
    }

    public static void clearCacheKey(Context context, String str) {
        PBNetworkVolley.getRequestQueue(context).getCache().remove(str);
    }

    public static String getAutomationId() {
        return automationId;
    }

    public static String getAutomationUrl() {
        return automationUrl;
    }

    public static long getConnectionThreshold() {
        return connectionThreshold;
    }

    public static Context getContext() {
        return mContext;
    }

    public static int getCronetThreadPriority() {
        return cronetThreadPriority;
    }

    public static PBNetworkModuleErrorInterface getErrorListner() {
        return errorListner;
    }

    public static String getGaid() {
        return gaid;
    }

    public static boolean getNetworkLoggingEnable() {
        return networkLoggingEnabled;
    }

    public static String getNetworkLoggingHostFilter() {
        return networkLoggingHostFilter;
    }

    public static double getNetworkSpeed() {
        return mNetworkSpeed;
    }

    public static String getNetworkStackUsed() {
        return networkStackUsed;
    }

    public static long getNetworkStateExpiry() {
        return networkStateExpiry;
    }

    public static int getNetworkThreadCount() {
        return networkThreadCount;
    }

    public static String getPaymentUrlDomain() {
        return paymentUrlDomain;
    }

    public static PBNetworkModuleProvider getProvider() {
        return provider;
    }

    public static int getReservedNetworkThreadCount() {
        return reservedNetworkThreadCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public static PBNetworkResponse getResponse(NetworkResponse networkResponse) {
        ?? arrayList;
        List list;
        int i10 = networkResponse.statusCode;
        byte[] bArr = networkResponse.data;
        boolean z10 = networkResponse.notModified;
        long j10 = networkResponse.networkTimeMs;
        Map<String, String> map = networkResponse.headers;
        List<Header> list2 = networkResponse.allHeaders;
        if (list2 != null) {
            if (list2.isEmpty()) {
                list = Collections.EMPTY_LIST;
            } else {
                arrayList = new ArrayList(list2.size());
                for (Header header : list2) {
                    arrayList.add(new PBNetworkHeader(header.getName(), header.getValue()));
                }
            }
            return new PBNetworkResponse(i10, bArr, z10, j10, map, (List<PBNetworkHeader>) arrayList);
        }
        list = null;
        arrayList = list;
        return new PBNetworkResponse(i10, bArr, z10, j10, map, (List<PBNetworkHeader>) arrayList);
    }

    public static String getSSLPinningConfig() {
        return sslPinningConfig;
    }

    public static List<String> getServerLatencyApis() {
        return serverLatencyApis;
    }

    public static String getUserAgent() {
        return userAgent;
    }

    public static void init(Context context, String str, String str2, String str3, PBNetworkModuleProvider pBNetworkModuleProvider, boolean z10, boolean z11) {
        mContext = context;
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context);
        broadcastManager = mY3jRAXYSYCVY;
        mY3jRAXYSYCVY.eLbhX59K(new a(), new IntentFilter("ACTION_ON_APP_FOREGROUND"));
        mIsDebug = z10;
        homeSettled = z11;
        provider = pBNetworkModuleProvider;
        mContext.registerReceiver(new a0(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        sslPinningConfig = PBNetworkConstants.SSL_CONFIG_VALUE;
    }

    public static boolean isBackgroundLaunch() {
        return backgroundLaunch;
    }

    public static boolean isCronetEnabled() {
        return cronetEnabled;
    }

    public static boolean isCustomResolver() {
        return customResolver;
    }

    public static boolean isDebug() {
        return mIsDebug;
    }

    public static boolean isEagerInitEnabled() {
        return eagerInitEnabled;
    }

    public static boolean isHomeSettled() {
        return homeSettled;
    }

    public static boolean isHttp2Enabled(Context context) {
        return isHttp2Enabled;
    }

    public static boolean isHttp3Enabled() {
        return http3Enabled;
    }

    public static boolean isNetworkEnableOldThreadPool() {
        return false;
    }

    public static boolean isNoNetworkCacheEnabled() {
        return noNetworkCacheEnabled;
    }

    public static Boolean isResponseIntercepted() {
        return isResponseIntercepted;
    }

    public static boolean isTls13() {
        return tls13;
    }

    public static void logCronetAvailability() {
        if (provider != null) {
            boolean zZDWsfFRp = IvVqPzQ.eszJ2B0a.zDWsfFRp(getContext());
            String strEszJ2B0a = IvVqPzQ.eszJ2B0a(mContext);
            boolean zIvfTYNl = IvVqPzQ.ivfTYNl();
            provider.logSignalEvent(getContext(), "network_log", String.valueOf(zZDWsfFRp), String.valueOf(zIvfTYNl), strEszJ2B0a, IvVqPzQ.osx7Pl0E, "", "", "CronetLog", PBCommonNetworkCall.VerticalId.PB_NETWORK_INTERNAL.value);
        }
    }

    public static void setApiPriority(String str) {
        HashMap map = VaiTyLF.eszJ2B0a;
        if (str == null) {
            return;
        }
        try {
            Object objFromJson = new Gson().fromJson(str, (Class<Object>) CuakH3s9.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            if (objFromJson != null) {
                throw new ClassCastException();
            }
            throw null;
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void setAutomationUrl(String str) {
        automationUrl = str;
    }

    public static void setBackgroundLaunch(boolean z10) {
        backgroundLaunch = z10;
    }

    public static void setBrotliEnabledApis(String apiString) {
        List arrayList;
        BcXKTU.eszJ2B0a.clear();
        if (apiString == null || StringsKt.isBlank(apiString)) {
            return;
        }
        Intrinsics.checkNotNullParameter(apiString, "apiString");
        try {
            if (StringsKt.isBlank(apiString)) {
                arrayList = new ArrayList();
            } else {
                Object objFromJson = new Gson().fromJson(apiString, (Class<Object>) String[].class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                arrayList = ArraysKt.toMutableList((Object[]) objFromJson);
            }
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        BcXKTU.eLbhX59K(arrayList);
    }

    public static void setCronetEnabled(boolean z10) {
        cronetEnabled = z10;
    }

    public static void setCronetThreadPriority(int i10) {
        cronetThreadPriority = i10;
    }

    public static void setCustomResolver(boolean z10) {
        customResolver = z10;
    }

    public static void setEagerInitEnabled(boolean z10) {
        eagerInitEnabled = z10;
    }

    public static void setErrorListner(PBNetworkModuleErrorInterface pBNetworkModuleErrorInterface) {
        errorListner = pBNetworkModuleErrorInterface;
    }

    public static void setGaid(String str) {
        gaid = str;
    }

    public static void setHomeSettled(boolean z10) {
        homeSettled = z10;
        updateSSLPinning();
    }

    public static void setHttp3Enabled(boolean z10) {
        http3Enabled = z10;
    }

    public static void setIsHttp2Enabled(boolean z10, Context context) {
        isHttp2Enabled = z10;
    }

    public static void setIsResponseIntercepted(Boolean bool, String str) {
        isResponseIntercepted = bool;
        automationId = str;
    }

    public static void setNetworkLoggingEnable(boolean z10) {
        networkLoggingEnabled = z10;
    }

    public static void setNetworkLoggingHostFilter(String str) {
        networkLoggingHostFilter = str;
    }

    public static void setNetworkSpeed(double d10) {
        mNetworkSpeed = d10;
    }

    public static void setNetworkStackUsed(String str) {
        networkStackUsed = str;
    }

    public static void setNetworkThreadCount(int i10) {
        networkThreadCount = i10;
    }

    public static void setNoNetworkCacheEnabled(boolean z10) {
        noNetworkCacheEnabled = z10;
    }

    public static void setPaymentUrlDomain(String str) {
        paymentUrlDomain = str;
    }

    public static void setProvider(PBNetworkModuleProvider pBNetworkModuleProvider) {
        provider = pBNetworkModuleProvider;
    }

    public static void setReservedNetworkThreadCount(int i10) {
        reservedNetworkThreadCount = i10;
    }

    public static void setServerLatencyApis(List<String> list) {
        serverLatencyApis = list;
    }

    public static void setTLS13(boolean z10) {
        tls13 = z10;
    }

    public static void setUserAgent(String str) {
        userAgent = str;
    }

    public static void updateSSLPinning() {
        if (checkForSSLPinningEnable().booleanValue()) {
            sslPinningConfig = BankAppManager.getInstance().getString(PBNetworkConstants.KEY_SSL_CONFIG, PBNetworkConstants.SSL_CONFIG_VALUE);
        } else {
            sslPinningConfig = "";
        }
    }

    public VX4rr getSessionTimeoutHandler() {
        return null;
    }

    public static void init(String str, String str2, String str3, boolean z10) {
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
        O0DWnU.q1ORKN().getLifecycle().eszJ2B0a(new PGzD6265());
        sslPinningConfig = PBNetworkConstants.SSL_CONFIG_VALUE;
    }

    public static void init(String str, String str2, String str3) {
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
    }

    public static void setSessionTimeoutHandler(VX4rr vX4rr) {
    }
}
