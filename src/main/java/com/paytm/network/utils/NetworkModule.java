package com.paytm.network.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.lifecycle.O0DWnU;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRVolley;
import com.paytm.network.CustomDnsResolver;
import com.paytm.network.NetworkModuleErrorInterface;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.cronet.PaytmCronet;
import com.paytm.network.listener.CJRLifecycleListener;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.networkstate.NetworkReceiver;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.one97.storefront.utils.SFConstants;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkModule {
    public static final String ACTION_ON_APP_FOREGROUND = "ACTION_ON_APP_FOREGROUND";
    static String CHILD_SITE_ID = null;
    private static int ConnectionKeepAliveDuration = 5;
    static String HMAC_CLIENT_SECRET = null;
    private static final int MAX_FALLBACK_RESOLVERS = 3;
    static String SITE_ID = null;
    private static final String TAG = "NetworkModule";
    static long animationDuration = 0;
    private static boolean backgroundLaunch = false;
    private static aedbszp.MY3jR broadcastManager = null;
    private static int cellularNetworkAcquireTimeoutMs = 10000;
    static long connectionThreshold = 4000;
    private static boolean cronetEnabled = false;
    private static int cronetThreadPriority = 0;
    private static List<String> cronetUriList = null;
    private static boolean customResolver = false;
    private static long customResolverBackoffDelayMs = 0;
    private static long customResolverInitialDelayMs = 0;
    private static long customResolverTimeoutMs = 0;
    private static Map<String, List<String>> dynamicUriMap = null;
    private static boolean eagerInitEnabled = false;
    private static boolean enableNetworkBanner = true;
    static NetworkModuleErrorInterface errorListner = null;
    private static List<String> fallbackResolvers = null;
    private static int fileDownloadConnectionPoolSize = 2;
    private static int fileDownloadKeepAliveDuration = 5;
    private static String gaid = null;
    private static boolean homeSettled = false;
    private static boolean http3Enabled = false;
    private static List<String> httpWhitelistedDomains = null;
    private static List<String> integrityExcludingDomains = null;
    static boolean isHttp2Enabled = true;
    private static boolean isHybridStackEnabled = false;
    private static boolean isLaunchJenkiBuild = false;
    private static boolean isRequestPersistence = false;
    private static Context mContext = null;
    private static boolean mIsDebug = false;
    static double mNetworkSpeed = 0.0d;
    public static final MockedResponseInterceptor mockedResponseInterceptor;
    private static String networkConnectivityPerm = null;
    static boolean networkLoggingEnabled = false;
    static String networkLoggingHostFilter = null;
    private static String networkStackUsed = "okhttp";
    static long networkStateExpiry = 5000;
    private static int networkThreadCount = 8;
    private static boolean noNetworkCacheEnabled = false;
    private static long nwSTBNRTime = 3000;
    private static List<String> okhttpUriList = null;
    private static int oldNwBnr = 0;
    static String paymentUrlDomain = null;
    static NetworkModuleProvider provider = null;
    private static volatile boolean redirectTelemetryEnabled = false;
    private static int reservedNetworkThreadCount = 2;
    private static List<String> serverLatencyApis = null;
    private static boolean speedForAll = false;
    private static int sseMaxRequests = 0;
    private static int sseMaxRequestsPerHost = 0;
    private static String sslPinningConfig = null;
    private static boolean tls13 = false;
    private static String userAgent;
    private static Boolean isResponseIntercepted = Boolean.FALSE;
    private static String automationId = "";
    private static String automationUrl = "";

    static {
        List<String> list = Collections.EMPTY_LIST;
        serverLatencyApis = list;
        homeSettled = true;
        eagerInitEnabled = false;
        backgroundLaunch = false;
        noNetworkCacheEnabled = false;
        customResolver = false;
        fallbackResolvers = Collections.unmodifiableList(Collections.singletonList("1.1.1.1"));
        customResolverTimeoutMs = SFConstants.SF_INFO_BAR_SWITCHING_DELAY;
        customResolverInitialDelayMs = 500L;
        customResolverBackoffDelayMs = 1000L;
        isRequestPersistence = false;
        networkConnectivityPerm = "nw_conn_perm";
        integrityExcludingDomains = list;
        httpWhitelistedDomains = list;
        dynamicUriMap = new HashMap();
        okhttpUriList = Collections.synchronizedList(new ArrayList());
        cronetUriList = Collections.synchronizedList(new ArrayList());
        isHybridStackEnabled = false;
        isLaunchJenkiBuild = false;
        mockedResponseInterceptor = new MockedResponseInterceptorImpl();
        http3Enabled = false;
        redirectTelemetryEnabled = true;
        cronetEnabled = false;
        cronetThreadPriority = 0;
        sseMaxRequests = 16;
        sseMaxRequestsPerHost = 5;
        animationDuration = 300L;
    }

    public static void clearCache(Context context) {
        CJRVolley.clearVolleyCache(context);
    }

    public static void clearCacheKey(Context context, String str) {
        CJRVolley.getRequestQueue(context).getCache().remove(str);
    }

    public static long getAnimationDuration() {
        return animationDuration;
    }

    public static String getAutomationId() {
        return automationId;
    }

    public static String getAutomationUrl() {
        return automationUrl;
    }

    public static int getCellularNetworkAcquireTimeoutMs() {
        return cellularNetworkAcquireTimeoutMs;
    }

    public static long getCommonConnectionKeepAliveDuration() {
        return ConnectionKeepAliveDuration;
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

    public static List<String> getCronetUriList() {
        return cronetUriList;
    }

    public static long getCustomResolverBackoffDelayMs() {
        return customResolverBackoffDelayMs;
    }

    public static long getCustomResolverInitialDelayMs() {
        return customResolverInitialDelayMs;
    }

    public static long getCustomResolverTimeoutMs() {
        return customResolverTimeoutMs;
    }

    public static Map<String, List<String>> getDynamicUriMap() {
        return dynamicUriMap;
    }

    public static NetworkModuleErrorInterface getErrorListner() {
        return errorListner;
    }

    public static List<String> getFallbackResolvers() {
        return fallbackResolvers;
    }

    public static int getFileDownloadConnectionPoolSize() {
        return fileDownloadConnectionPoolSize;
    }

    public static String getGaid() {
        return gaid;
    }

    public static List<String> getHttpWhitelistedDomains() {
        return httpWhitelistedDomains;
    }

    public static List<String> getIntegrityExcludingDomains() {
        return integrityExcludingDomains;
    }

    public static boolean getIsHybridStackEnabled() {
        return isHybridStackEnabled;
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

    public static long getNwSTBNRTime() {
        return nwSTBNRTime;
    }

    public static List<String> getOkhttpUriList() {
        return okhttpUriList;
    }

    public static String getPaymentUrlDomain() {
        return paymentUrlDomain;
    }

    public static NetworkModuleProvider getProvider() {
        return provider;
    }

    public static int getReservedNetworkThreadCount() {
        return reservedNetworkThreadCount;
    }

    public static NetworkResponse getResponse(com.android.volley.NetworkResponse networkResponse) {
        return new NetworkResponse(networkResponse.statusCode, networkResponse.data, networkResponse.notModified, networkResponse.networkTimeMs, networkResponse.headers, CJRCommonNetworkUtils.getNetworkHeaderList(networkResponse.allHeaders));
    }

    public static String getSSLPinningConfig() {
        return sslPinningConfig;
    }

    public static List<String> getServerLatencyApis() {
        return serverLatencyApis;
    }

    public static boolean getSpeedForAll() {
        return speedForAll;
    }

    public static int getSseMaxRequests() {
        return sseMaxRequests;
    }

    public static int getSseMaxRequestsPerHost() {
        return sseMaxRequestsPerHost;
    }

    public static String getUserAgent() {
        return userAgent;
    }

    public static void init(Context context, String str, String str2, String str3, NetworkModuleErrorInterface networkModuleErrorInterface, NetworkModuleProvider networkModuleProvider, boolean z10) {
        mContext = context;
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
        errorListner = networkModuleErrorInterface;
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(context);
        broadcastManager = mY3jRAXYSYCVY;
        mY3jRAXYSYCVY.eLbhX59K(new BroadcastReceiver() { // from class: com.paytm.network.utils.NetworkModule.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                CorrelationIdUtils.incrementSessionValue();
            }
        }, new IntentFilter("ACTION_ON_APP_FOREGROUND"));
        FtRxP0tp.eszJ2B0a(z10);
        mIsDebug = z10;
        if (p497q7.LNd998w.d3penA(context) != null) {
            homeSettled = false;
        }
        provider = networkModuleProvider;
        mContext.registerReceiver(new NetworkReceiver(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), networkConnectivityPerm, null);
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

    public static boolean isEnableNetworkBanner() {
        return enableNetworkBanner;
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

    public static boolean isIsRequestPersistence() {
        return isRequestPersistence;
    }

    public static boolean isLaunchJenkiBuild() {
        return isLaunchJenkiBuild;
    }

    public static boolean isNetworkEnableOldThreadPool() {
        return false;
    }

    public static boolean isNoNetworkCacheEnabled() {
        return noNetworkCacheEnabled;
    }

    public static int isOldNwBnr() {
        return oldNwBnr;
    }

    public static boolean isRedirectTelemetryEnabled() {
        return redirectTelemetryEnabled;
    }

    public static Boolean isResponseIntercepted() {
        return isResponseIntercepted;
    }

    public static boolean isTls13() {
        return tls13;
    }

    private static boolean isValidIpLiteral(String str) {
        if (TextUtils.isEmpty(str) || str.indexOf(37) >= 0) {
            return false;
        }
        try {
            InetAddress byName = InetAddress.getByName(str);
            return (byName instanceof Inet4Address) || (byName instanceof Inet6Address);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void logCronetAvailability() {
        if (provider != null) {
            PaytmCronet paytmCronet = PaytmCronet.INSTANCE;
            boolean zShouldUseCronet = paytmCronet.shouldUseCronet();
            String cronetProviders = paytmCronet.getCronetProviders(mContext);
            boolean zIsCronetProviderInstalled = paytmCronet.isCronetProviderInstalled();
            String cronetInitialisationFailureMsg = paytmCronet.getCronetInitialisationFailureMsg();
            if (isCronetEnabled()) {
                if (zShouldUseCronet && zIsCronetProviderInstalled) {
                    return;
                }
                provider.logSignalEvent(getContext(), "network_log", String.valueOf(zShouldUseCronet), String.valueOf(zIsCronetProviderInstalled), cronetProviders, cronetInitialisationFailureMsg, "", "", "CronetLog", CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL.value);
            }
        }
    }

    public static void sendBackOnlineEvent(String str, int i10, String str2) {
        NetworkModuleProvider networkModuleProvider = provider;
        if (networkModuleProvider != null) {
            networkModuleProvider.logSignalEvent(getContext(), "network_property", "", "network_restored", i10 + "", "", "", "", str, str2);
        }
    }

    public static void sendNoNetworkEvent(String str, int i10, String str2) {
        NetworkModuleProvider networkModuleProvider = provider;
        if (networkModuleProvider != null) {
            networkModuleProvider.logSignalEvent(getContext(), "network_property", "", "network_down", i10 + "", "", "", "", str, str2);
        }
    }

    public static void sendOKClickedEvent(String str, int i10, String str2) {
        NetworkModuleProvider networkModuleProvider = provider;
        if (networkModuleProvider != null) {
            networkModuleProvider.logSignalEvent(getContext(), "network_property", "", GAConstants.MONEY_ALREADY_DEDUCTED_OK_CLICKED, i10 + "", "", "", "", str, str2);
        }
    }

    public static void setAnimationDuration(long j10) {
        animationDuration = j10;
    }

    public static void setApiPriority(String str) {
        ApiPriorityUtils.createApiPriorityMap(str);
    }

    public static void setAutomationUrl(String str) {
        automationUrl = str;
    }

    public static void setBackgroundLaunch(boolean z10) {
        backgroundLaunch = z10;
    }

    public static void setBrotliEnabledApis(String str) {
        BrotliUtils.createBrotliEnabledApiList(str);
    }

    public static void setCellularNetworkAcquireTimeoutMs(int i10) {
        if (i10 > 0) {
            cellularNetworkAcquireTimeoutMs = i10;
        }
    }

    public static void setCronetEnabled(boolean z10) {
        cronetEnabled = z10;
    }

    public static void setCronetThreadPriority(int i10) {
        cronetThreadPriority = i10;
    }

    public static void setCustomResolver(boolean z10) {
        customResolver = z10;
        if (z10) {
            return;
        }
        CustomDnsResolver.clearStickyHosts();
        CustomDnsResolver.clearNettyDnsCache();
    }

    public static void setCustomResolverBackoffDelayMs(long j10) {
        if (j10 < 0) {
            return;
        }
        customResolverBackoffDelayMs = j10;
    }

    public static void setCustomResolverInitialDelayMs(long j10) {
        if (j10 < 0) {
            return;
        }
        customResolverInitialDelayMs = j10;
    }

    public static void setCustomResolverTimeoutMs(long j10) {
        if (j10 <= 0) {
            return;
        }
        customResolverTimeoutMs = j10;
    }

    public static void setDynamicUriMap(Map<String, List<String>> map) {
        dynamicUriMap = map;
        if (map == null || map.isEmpty()) {
            return;
        }
        okhttpUriList = map.getOrDefault(CJRNetworkConstants.KEY_OKHTTP_STACK, okhttpUriList);
        cronetUriList = map.getOrDefault(CJRNetworkConstants.KEY_CRONET_STACK, cronetUriList);
        Objects.toString(okhttpUriList);
        Objects.toString(cronetUriList);
    }

    public static void setEagerInitEnabled(boolean z10) {
        eagerInitEnabled = z10;
    }

    public static void setEnableNetworkBanner(boolean z10) {
        enableNetworkBanner = z10;
    }

    public static void setErrorListner(NetworkModuleErrorInterface networkModuleErrorInterface) {
        errorListner = networkModuleErrorInterface;
    }

    public static void setFallbackResolvers(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (isValidIpLiteral(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() > 3) {
            arrayList.size();
            Objects.toString(arrayList.subList(3, arrayList.size()));
            arrayList = new ArrayList(arrayList.subList(0, 3));
        }
        fallbackResolvers = Collections.unmodifiableList(arrayList);
        CustomDnsResolver.clearStickyHosts();
        CustomDnsResolver.clearNettyDnsCache();
    }

    public static void setGaid(String str) {
        gaid = str;
    }

    public static void setHomeSettled(boolean z10) {
        homeSettled = z10;
    }

    public static void setHttp3Enabled(boolean z10) {
        http3Enabled = z10;
    }

    public static void setHttpWhitelistedDomains(List<String> list) {
        httpWhitelistedDomains = list;
    }

    public static void setIntegrityExcludingDomains(List<String> list) {
        integrityExcludingDomains = list;
    }

    public static void setIsHttp2Enabled(boolean z10, Context context) {
        isHttp2Enabled = z10;
    }

    public static void setIsHybridStackEnabled(boolean z10) {
        isHybridStackEnabled = z10;
    }

    public static void setIsRequestPersistence(boolean z10) {
        isRequestPersistence = z10;
    }

    public static void setIsResponseIntercepted(Boolean bool, String str) {
        isResponseIntercepted = bool;
        automationId = str;
    }

    public static void setLaunchJenkiBuild(boolean z10) {
        isLaunchJenkiBuild = z10;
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

    public static void setNwSTBNRTime(long j10) {
        nwSTBNRTime = j10;
    }

    public static void setOldNwBnr(int i10) {
        oldNwBnr = i10;
    }

    public static void setPaymentUrlDomain(String str) {
        paymentUrlDomain = str;
    }

    public static void setProvider(NetworkModuleProvider networkModuleProvider) {
        provider = networkModuleProvider;
    }

    public static void setRedirectTelemetryEnabled(boolean z10) {
        redirectTelemetryEnabled = z10;
    }

    public static void setReservedNetworkThreadCount(int i10) {
        reservedNetworkThreadCount = i10;
    }

    public static void setSSLPinningConfig(Context context, String str) {
        sslPinningConfig = str;
    }

    public static void setServerLatencyApis(List<String> list) {
        serverLatencyApis = list;
    }

    public static void setSpeedForAll(boolean z10) {
        speedForAll = z10;
    }

    public static void setSseMaxRequests(int i10) {
        if (i10 > 0) {
            sseMaxRequests = i10;
        }
    }

    public static void setSseMaxRequestsPerHost(int i10) {
        if (i10 > 0) {
            sseMaxRequestsPerHost = i10;
        }
    }

    public static void setTLS13(boolean z10) {
        tls13 = z10;
    }

    public static void setUserAgent(String str) {
        userAgent = str;
    }

    public static synchronized void updateSSLPinsRuntime(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty() && !str.equals(getSSLPinningConfig())) {
                    setSSLPinningConfig(mContext, str);
                    PaytmCronet paytmCronet = PaytmCronet.INSTANCE;
                    if (paytmCronet.shouldUseCronet()) {
                        paytmCronet.getCronetRequestHandler().recreateEngine();
                    } else {
                        CJRVolley.getCurrentNetworkStack(mContext).setCertificatePinner(SSLPinningUtils.buildCertificatePinner(mContext));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void init(String str, String str2, String str3, NetworkModuleErrorInterface networkModuleErrorInterface, boolean z10) {
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
        errorListner = networkModuleErrorInterface;
        O0DWnU.q1ORKN().getLifecycle().eszJ2B0a(new CJRLifecycleListener());
        FtRxP0tp.eszJ2B0a(z10);
    }

    public static void init(String str, String str2, String str3) {
        HMAC_CLIENT_SECRET = str;
        CHILD_SITE_ID = str2;
        SITE_ID = str3;
    }
}
