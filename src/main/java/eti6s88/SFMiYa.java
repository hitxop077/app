package eti6s88;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static final eti6s88.MY3jR.AAnYcst eszJ2B0a = new eti6s88.MY3jR.AAnYcst("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final eti6s88.MY3jR.AAnYcst aXYSYCVY = new eti6s88.MY3jR.AAnYcst("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final eti6s88.MY3jR.XbU7b eLbhX59K = new eti6s88.MY3jR.XbU7b("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final eti6s88.MY3jR.RFQ3AA8 zDWsfFRp = new eti6s88.MY3jR.RFQ3AA8("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final eti6s88.MY3jR.W7Cnq5 ivfTYNl = new eti6s88.MY3jR.W7Cnq5("START_SAFE_BROWSING", "START_SAFE_BROWSING");
    public static final eti6s88.MY3jR.W7Cnq5 osx7Pl0E = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");
    public static final eti6s88.MY3jR.W7Cnq5 dUI84 = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final eti6s88.MY3jR.W7Cnq5 oZ7qYn = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final eti6s88.MY3jR.W7Cnq5 rjljd6i = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final eti6s88.MY3jR.W7Cnq5 zPJpxWz = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final eti6s88.MY3jR.RFQ3AA8 qLLw0g = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final eti6s88.MY3jR.RFQ3AA8 q1ORKN = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final eti6s88.MY3jR.RFQ3AA8 uTIfLNK0 = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final eti6s88.MY3jR.RFQ3AA8 uYRSwDm = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
    public static final eti6s88.MY3jR.RFQ3AA8 yxejkub = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final eti6s88.MY3jR.RFQ3AA8 mTWLV = new eti6s88.MY3jR.RFQ3AA8("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final eti6s88.MY3jR.AAnYcst rJCQt16 = new eti6s88.MY3jR.AAnYcst("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final eti6s88.MY3jR.AAnYcst jAM6dcNA = new eti6s88.MY3jR.AAnYcst("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final eti6s88.MY3jR.RFQ3AA8 rtsRj = new eti6s88.MY3jR.RFQ3AA8("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final eti6s88.MY3jR.W7Cnq5 oyaOvpOs = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final eti6s88.MY3jR.RFQ3AA8 n84TFkA9 = new eti6s88.MY3jR.RFQ3AA8("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final eti6s88.MY3jR.AAnYcst bsO5Vo = new eti6s88.MY3jR.AAnYcst("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final eti6s88.MY3jR.AAnYcst sMxPLer = new eti6s88.MY3jR.AAnYcst("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final eti6s88.MY3jR.W7Cnq5 c1pvtY = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final eti6s88.MY3jR.W7Cnq5 eImdmIyv = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final eti6s88.MY3jR.W7Cnq5 mK94T = new eti6s88.MY3jR.W7Cnq5("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final eti6s88.MY3jR.AAnYcst eTQUrp = new eti6s88.MY3jR.AAnYcst("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final eti6s88.MY3jR.AAnYcst nyeBEo = new eti6s88.MY3jR.AAnYcst("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final eti6s88.MY3jR.LNd998w wtGiK9b = new eti6s88.MY3jR.LNd998w("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final eti6s88.MY3jR.AAnYcst jdF33N = new eti6s88.MY3jR.AAnYcst("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final eti6s88.MY3jR.AAnYcst gA0EO = new eti6s88.MY3jR.AAnYcst("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final eti6s88.MY3jR.AAnYcst fk0tr = new eti6s88.MY3jR.AAnYcst("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final eti6s88.MY3jR.AAnYcst z3luKc = new eti6s88.MY3jR.AAnYcst("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final eti6s88.MY3jR.XbU7b egsKh = new eti6s88.MY3jR.XbU7b("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final eti6s88.MY3jR.XbU7b ceTXybVl = new eti6s88.MY3jR.XbU7b("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final eti6s88.MY3jR.HicDZW d3penA = new eti6s88.MY3jR.HicDZW("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final eti6s88.MY3jR.HicDZW f4bPf = new eti6s88.MY3jR.HicDZW("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final eti6s88.MY3jR.GU39Hcg myMyVU = new eti6s88.MY3jR.GU39Hcg("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final JQAVH.AAnYcst sgXstV = new JQAVH.AAnYcst("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final JQAVH.MY3jR ydGaB1bU = new JQAVH.MY3jR("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final JQAVH.MY3jR aNB31q = new JQAVH.MY3jR("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
    public static final eti6s88.MY3jR.HicDZW fIz14cTt = new eti6s88.MY3jR.HicDZW("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final eti6s88.MY3jR.JQAVH sVizei = new MY3jR("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final eti6s88.MY3jR.LNd998w m7KrVcu = new eti6s88.MY3jR.LNd998w("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final eti6s88.MY3jR.LNd998w rrOpSI = new eti6s88.MY3jR.LNd998w("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final eti6s88.MY3jR.HicDZW hOK23P5 = new eti6s88.MY3jR.HicDZW("FORCE_DARK", "FORCE_DARK");
    public static final eti6s88.MY3jR.LNd998w yiLiUsMh = new eti6s88.MY3jR.LNd998w("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final eti6s88.MY3jR.LNd998w gOqrBax = new eti6s88.MY3jR.LNd998w("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final eti6s88.MY3jR.LNd998w bzHsCEa = new eti6s88.MY3jR.LNd998w("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final eti6s88.MY3jR.LNd998w jNLC3lHE = new eti6s88.MY3jR.LNd998w("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final eti6s88.MY3jR.LNd998w kOOHmYh = new eti6s88.MY3jR.LNd998w("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final eti6s88.MY3jR.LNd998w wZvYQ = new eti6s88.MY3jR.LNd998w("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
    public static final eti6s88.MY3jR.LNd998w akPTh9t = new eti6s88.MY3jR.LNd998w("GET_COOKIE_INFO", "GET_COOKIE_INFO");
    public static final eti6s88.MY3jR.LNd998w oqgjooY = new eti6s88.MY3jR.LNd998w("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
    public static final eti6s88.MY3jR.LNd998w htsFy = new eti6s88.MY3jR.LNd998w("USER_AGENT_METADATA", "USER_AGENT_METADATA");
    public static final eti6s88.MY3jR.LNd998w dhljW = new AAnYcst("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");
    public static final eti6s88.MY3jR.LNd998w pXVfQS = new RFQ3AA8("MULTI_PROFILE", "MULTI_PROFILE");
    public static final eti6s88.MY3jR.LNd998w baBvqf = new eti6s88.MY3jR.LNd998w("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
    public static final eti6s88.MY3jR.LNd998w zlPyDfl = new eti6s88.MY3jR.LNd998w("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
    public static final eti6s88.MY3jR.LNd998w oFBLnx7 = new eti6s88.MY3jR.LNd998w("MUTE_AUDIO", "MUTE_AUDIO");
    public static final eti6s88.MY3jR.LNd998w gbFHS2 = new eti6s88.MY3jR.LNd998w("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
    public static final eti6s88.MY3jR.LNd998w supclA = new eti6s88.MY3jR.LNd998w("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
    public static final eti6s88.MY3jR.LNd998w cn2fu = new eti6s88.MY3jR.LNd998w("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
    public static final eti6s88.MY3jR.LNd998w qCP0O = new eti6s88.MY3jR.LNd998w("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");
    public static final eti6s88.MY3jR.LNd998w e13FQ6 = new eti6s88.MY3jR.LNd998w("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3");
    public static final eti6s88.MY3jR.LNd998w ajI4U = new eti6s88.MY3jR.LNd998w("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4");
    public static final eti6s88.MY3jR.LNd998w yRhi0ouT = new eti6s88.MY3jR.LNd998w("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
    public static final eti6s88.MY3jR.LNd998w iQPti = new LNd998w("PREFETCH_URL_V5", "PREFETCH_URL_V5");
    public static final eti6s88.MY3jR.N1vNRFSd rCZ0V = new eti6s88.MY3jR.N1vNRFSd("ASYNC_WEBVIEW_STARTUP_V2");
    public static final eti6s88.MY3jR.N1vNRFSd pGHyP = new eti6s88.MY3jR.N1vNRFSd("ASYNC_WEBVIEW_STARTUP");
    public static final eti6s88.MY3jR.N1vNRFSd zgyCN88q = new eti6s88.MY3jR.N1vNRFSd("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
    public static final eti6s88.MY3jR.LNd998w ax4dV = new eti6s88.MY3jR.LNd998w("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
    public static final eti6s88.MY3jR.LNd998w asrpyB = new eti6s88.MY3jR.LNd998w("PRERENDER_URL_V2", "PRERENDER_URL_V3");
    public static final eti6s88.MY3jR.LNd998w k1RnCK1W = new eti6s88.MY3jR.LNd998w("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
    public static final eti6s88.MY3jR.LNd998w pIeOLUO0 = new eti6s88.MY3jR.LNd998w("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1");
    public static final eti6s88.MY3jR.N1vNRFSd cNOKsX = new eti6s88.MY3jR.N1vNRFSd("PREFETCH_WITH_CALLBACK_RESULT_V1");
    public static final eti6s88.MY3jR.LNd998w u4hrVG5i = new eti6s88.MY3jR.LNd998w("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1");
    public static final eti6s88.MY3jR.LNd998w aB0u11 = new eti6s88.MY3jR.LNd998w("SAVE_STATE", "SAVE_STATE");
    public static final eti6s88.MY3jR.LNd998w sgCXktTD = new eti6s88.MY3jR.LNd998w("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR");
    public static final eti6s88.MY3jR.LNd998w pv6OM = new eti6s88.MY3jR.LNd998w("NAVIGATION_LISTENER", "PAGE_GET_URL");
    public static final eti6s88.MY3jR.LNd998w nZaGFW = new eti6s88.MY3jR.LNd998w("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
    public static final eti6s88.MY3jR.LNd998w rE2D9ww = new eti6s88.MY3jR.LNd998w("PAYMENT_REQUEST", "PAYMENT_REQUEST");
    public static final eti6s88.MY3jR.LNd998w oG3PNj = new eti6s88.MY3jR.LNd998w("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
    public static final eti6s88.MY3jR.LNd998w gGesuy64 = new eti6s88.MY3jR.LNd998w("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2");
    public static final eti6s88.MY3jR.LNd998w jwHWK = new eti6s88.MY3jR.LNd998w("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
    public static final eti6s88.MY3jR.LNd998w r5PETn = new eti6s88.MY3jR.LNd998w("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
    public static final eti6s88.MY3jR.LNd998w pfHToxF = new eti6s88.MY3jR.LNd998w("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
    public static final JQAVH.MY3jR o2Yc6s8 = new JQAVH.MY3jR("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");
    public static final JQAVH.MY3jR cSo0B = new JQAVH.MY3jR("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
    public static final JQAVH.MY3jR bJd1xA = new JQAVH.MY3jR("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
    public static final eti6s88.MY3jR.LNd998w oZuW0 = new eti6s88.MY3jR.LNd998w("PRECONNECT", "PRECONNECT");
    public static final eti6s88.MY3jR.LNd998w rD35B = new eti6s88.MY3jR.LNd998w("ENQUEUE_PRECONNECT", "ENQUEUE_PRECONNECT");
    public static final eti6s88.MY3jR.LNd998w pwNLHN6 = new eti6s88.MY3jR.LNd998w("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
    public static final eti6s88.MY3jR.LNd998w h50zL1N = new eti6s88.MY3jR.LNd998w("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");
    public static final eti6s88.MY3jR.LNd998w xAepMXB = new eti6s88.MY3jR.LNd998w("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD");
    public static final eti6s88.MY3jR.LNd998w tV9jQB5 = new eti6s88.MY3jR.LNd998w("WEBVIEW_NAVIGATE_EXPERIMENTAL_V1", "WEBVIEW_NAVIGATE_V1");
    public static final eti6s88.MY3jR.LNd998w sxIF4R1 = new eti6s88.MY3jR.LNd998w("DOWNLOAD_FAVICONS_ENABLED", "DOWNLOAD_FAVICONS_ENABLED");
    public static final eti6s88.MY3jR.LNd998w hFmLjv = new eti6s88.MY3jR.LNd998w("HTTP_CACHE_MANAGER", "HTTP_CACHE_MANAGER");

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends eti6s88.MY3jR.LNd998w {
        public AAnYcst(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public boolean zDWsfFRp() {
            PackageInfo packageInfoELbhX59K;
            return super.zDWsfFRp() && (packageInfoELbhX59K = ysf3a8.LNd998w.eLbhX59K()) != null && jjawpar2.MY3jR.eszJ2B0a(packageInfoELbhX59K) >= 636700000;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w extends eti6s88.MY3jR.LNd998w {
        public LNd998w(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public boolean zDWsfFRp() {
            if (ysf3a8.N1vNRFSd.eszJ2B0a("MULTI_PROFILE")) {
                return super.zDWsfFRp();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends eti6s88.MY3jR.JQAVH {
        public final Pattern zDWsfFRp;

        public MY3jR(String str, String str2) {
            super(str, str2);
            this.zDWsfFRp = Pattern.compile("\\A\\d+");
        }

        @Override // eti6s88.MY3jR
        public boolean zDWsfFRp() {
            boolean zZDWsfFRp = super.zDWsfFRp();
            if (!zZDWsfFRp || Build.VERSION.SDK_INT >= 29) {
                return zZDWsfFRp;
            }
            PackageInfo packageInfoELbhX59K = ysf3a8.LNd998w.eLbhX59K();
            if (packageInfoELbhX59K == null) {
                return false;
            }
            Matcher matcher = this.zDWsfFRp.matcher(packageInfoELbhX59K.versionName);
            return matcher.find() && Integer.parseInt(packageInfoELbhX59K.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 extends eti6s88.MY3jR.LNd998w {
        public RFQ3AA8(String str, String str2) {
            super(str, str2);
        }

        @Override // eti6s88.MY3jR
        public boolean zDWsfFRp() {
            if (super.zDWsfFRp() && ysf3a8.N1vNRFSd.eszJ2B0a("MULTI_PROCESS")) {
                return ysf3a8.LNd998w.dUI84();
            }
            return false;
        }
    }

    public static boolean aXYSYCVY(String str) {
        return eLbhX59K(str, eti6s88.MY3jR.ivfTYNl());
    }

    public static boolean eLbhX59K(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b = (XbU7b) it2.next();
            if (xbU7b.eszJ2B0a().equals(str)) {
                hashSet.add(xbU7b);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            if (((XbU7b) it3.next()).aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public static UnsupportedOperationException eszJ2B0a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }
}
