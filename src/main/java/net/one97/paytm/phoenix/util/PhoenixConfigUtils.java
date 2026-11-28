package net.one97.paytm.phoenix.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CellularNetworkHelper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.provider.PhoenixGtmDataProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PhoenixConfigUtils {
    public static Integer dUI84;
    public static Map eLbhX59K;
    public static Set ivfTYNl;
    public static Boolean mTWLV;
    public static Boolean oZ7qYn;
    public static Long osx7Pl0E;
    public static Boolean q1ORKN;
    public static Boolean qLLw0g;
    public static Boolean rJCQt16;
    public static Boolean rjljd6i;
    public static Boolean uTIfLNK0;
    public static HashSet uYRSwDm;
    public static HashSet yxejkub;
    public static HashMap zPJpxWz;
    public static final PhoenixConfigUtils eszJ2B0a = new PhoenixConfigUtils();
    public static final String aXYSYCVY = "PhoenixConfigUtils";
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixConfigUtils.aXYSYCVY();
        }
    });
    public static final int jAM6dcNA = 8;

    public static final HashMap aXYSYCVY() {
        HashMap map = new HashMap();
        Boolean bool = Boolean.TRUE;
        map.put("layout_pre_inflation", bool);
        map.put("revoke_consent", bool);
        Boolean bool2 = Boolean.FALSE;
        map.put("user_agent_instrumentation", bool2);
        map.put("phoenix_clear_cache_disable", bool2);
        map.put("merchant_analytics_enable", bool);
        map.put("compose_error_screen", bool2);
        return map;
    }

    public final HashMap dUI84() {
        return (HashMap) zDWsfFRp.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0057, please report this as an issue */
    public final int eLbhX59K() {
        PhoenixGtmDataProvider phoenixGtmDataProvider;
        String gtmData;
        if (dUI84 == null && (phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName())) != null && (gtmData = phoenixGtmDataProvider.getGtmData("cellularNetworkAcquireTimeoutMs", "")) != null && gtmData.length() > 0) {
            Integer intOrNull = StringsKt.toIntOrNull(gtmData);
            if (intOrNull == null) {
                YcaGN.eszJ2B0a.dUI84("NwCellSw", "[config] GTM cellularNetworkAcquireTimeoutMs invalid raw=" + gtmData);
            } else {
                if (intOrNull.intValue() <= 0) {
                    intOrNull = null;
                }
                if (intOrNull != null) {
                    int iIntValue = intOrNull.intValue();
                    dUI84 = Integer.valueOf(iIntValue);
                    YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[config] GTM cellularNetworkAcquireTimeoutMs=" + iIntValue);
                } else {
                    YcaGN.eszJ2B0a.dUI84("NwCellSw", "[config] GTM cellularNetworkAcquireTimeoutMs invalid raw=" + gtmData);
                }
            }
        }
        Integer num = dUI84;
        int iIntValue2 = num != null ? num.intValue() : CellularNetworkHelper.DEFAULT_TIMEOUT_MS;
        if (dUI84 == null) {
            YcaGN.eszJ2B0a.eszJ2B0a("NwCellSw", "[config] using default cellular acquire timeoutMs=" + iIntValue2);
        }
        return iIntValue2;
    }

    public final boolean ivfTYNl() {
        String gtmData;
        if (oZ7qYn == null) {
            YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Fetching default dark mode from GTM");
            PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
            oZ7qYn = (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("isH5DefaultDarkMode", "")) == null) ? Boolean.FALSE : Boolean.valueOf(Boolean.parseBoolean(gtmData));
        }
        YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Default dark mode from gtm: " + oZ7qYn);
        Boolean bool = oZ7qYn;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean jAM6dcNA() {
        String gtmData;
        if (mTWLV == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                mTWLV = (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("compose_error_screen", SDKConstants.FALSE)) == null) ? Boolean.FALSE : Boolean.valueOf(Boolean.parseBoolean(gtmData));
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in parsing useComposeErrorScreen: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        Boolean bool = mTWLV;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final void mTWLV(Map map) {
        eLbhX59K = map;
    }

    public final HashMap oZ7qYn() {
        String gtmData;
        if (zPJpxWz == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                String str = "{ \"paytmAppVersion\": 1, \"paytmCheckBalance\": 1, \"setClipboard\": 1 }";
                if (phoenixGtmDataProvider != null && (gtmData = phoenixGtmDataProvider.getGtmData("handlerBridgesList", "{ \"paytmAppVersion\": 1, \"paytmCheckBalance\": 1, \"setClipboard\": 1 }")) != null) {
                    str = gtmData;
                }
                zPJpxWz = (HashMap) new Gson().fromJson(str, new TypeToken<HashMap<String, Integer>>() { // from class: net.one97.paytm.phoenix.util.PhoenixConfigUtils$getHandlerBridgesList$1
                }.getType());
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in parsing handler bridges list: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        HashMap map = zPJpxWz;
        return map == null ? new HashMap() : map;
    }

    public final HashSet osx7Pl0E() {
        if (yxejkub == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                yxejkub = (HashSet) new Gson().fromJson(phoenixGtmDataProvider != null ? phoenixGtmDataProvider.getGtmData("externalWhiteListedWebViewDomain", p497q7.SFMiYa.SMS_CONSENT_LIST_V2) : null, new TypeToken<HashSet<String>>() { // from class: net.one97.paytm.phoenix.util.PhoenixConfigUtils$getExternalWhiteListedWebViewDomainSet$1
                }.getType());
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in webview legacy crash: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        HashSet hashSet = yxejkub;
        return hashSet == null ? new HashSet() : hashSet;
    }

    public final boolean q1ORKN() {
        String gtmData;
        if (rjljd6i == null) {
            PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
            if (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("isWebMessageListenerEnabled", SDKConstants.FALSE)) == null) {
                return false;
            }
            rjljd6i = Boolean.valueOf(Boolean.parseBoolean(gtmData));
        }
        Boolean bool = rjljd6i;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean qLLw0g() {
        String gtmData;
        if (q1ORKN == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                q1ORKN = (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("wvpCrash", SDKConstants.FALSE)) == null) ? Boolean.FALSE : Boolean.valueOf(Boolean.parseBoolean(gtmData));
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in parsing wvp crash: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        Boolean bool = q1ORKN;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean rJCQt16() {
        String gtmData;
        if (rJCQt16 == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                rJCQt16 = (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("skipErrorTest", SDKConstants.FALSE)) == null) ? Boolean.FALSE : Boolean.valueOf(Boolean.parseBoolean(gtmData));
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in parsing skipErrorTest: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        Boolean bool = rJCQt16;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final HashSet rjljd6i() {
        if (uYRSwDm == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                uYRSwDm = (HashSet) new Gson().fromJson(phoenixGtmDataProvider != null ? phoenixGtmDataProvider.getGtmData("internalWhiteListedWebViewDomain", p497q7.SFMiYa.SMS_CONSENT_LIST_V2) : null, new TypeToken<HashSet<String>>() { // from class: net.one97.paytm.phoenix.util.PhoenixConfigUtils$getInternalWhiteListedWebViewDomainSet$1
                }.getType());
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in webview legacy crash: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        HashSet hashSet = uYRSwDm;
        return hashSet == null ? new HashSet() : hashSet;
    }

    public final boolean uTIfLNK0() {
        String gtmData;
        if (uTIfLNK0 == null) {
            try {
                PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
                boolean z10 = false;
                if (phoenixGtmDataProvider != null && (gtmData = phoenixGtmDataProvider.getGtmData("wbErHandle", "true")) != null && Boolean.parseBoolean(gtmData)) {
                    z10 = true;
                }
                uTIfLNK0 = Boolean.valueOf(z10);
            } catch (Throwable th2) {
                YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Error in webview legacy crash: " + th2.getMessage());
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                }
            }
        }
        return Intrinsics.areEqual(uTIfLNK0, Boolean.TRUE);
    }

    public final boolean uYRSwDm(String appUniqueId) {
        String gtmData;
        Set set;
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        if (ivfTYNl == null) {
            PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
            if (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("whitelisted_aids_loader_flow", "")) == null) {
                return false;
            }
            try {
                set = (Set) new Gson().fromJson(gtmData, new TypeToken<Set<? extends String>>() { // from class: net.one97.paytm.phoenix.util.PhoenixConfigUtils$isAidWhitelistedForLoader$1
                }.getType());
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.aXYSYCVY(aXYSYCVY, String.valueOf(e10.getMessage()));
                set = null;
            }
            ivfTYNl = set;
        }
        YcaGN.eszJ2B0a.eszJ2B0a(aXYSYCVY, "Whitelisted AIDS for loader: " + ivfTYNl);
        Set set2 = ivfTYNl;
        if (set2 != null) {
            return set2.contains(appUniqueId);
        }
        return false;
    }

    public final boolean yxejkub(String key) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = eLbhX59K;
        if (map != null && (bool = (Boolean) map.get(key)) != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) dUI84().get(key);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    public final boolean zDWsfFRp() {
        String gtmData;
        if (qLLw0g == null) {
            PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
            if (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("dnsh5", SDKConstants.FALSE)) == null) {
                return false;
            }
            qLLw0g = Boolean.valueOf(Boolean.parseBoolean(gtmData));
        }
        Boolean bool = qLLw0g;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final long zPJpxWz() {
        String gtmData;
        if (osx7Pl0E == null) {
            PhoenixGtmDataProvider phoenixGtmDataProvider = (PhoenixGtmDataProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixGtmDataProvider.class.getName());
            if (phoenixGtmDataProvider == null || (gtmData = phoenixGtmDataProvider.getGtmData("android_phoenix_loader_timeout", "")) == null) {
                return 20000L;
            }
            if (gtmData.length() != 0) {
                osx7Pl0E = Long.valueOf(Long.parseLong(gtmData));
            }
        }
        Long l10 = osx7Pl0E;
        if (l10 != null) {
            return l10.longValue();
        }
        return 20000L;
    }
}
