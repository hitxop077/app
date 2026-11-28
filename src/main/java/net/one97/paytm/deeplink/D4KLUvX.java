package net.one97.paytm.deeplink;

import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class D4KLUvX {
    public static final HashMap aXYSYCVY;
    public static HashMap eLbhX59K;
    public static final D4KLUvX eszJ2B0a;
    public static final int zDWsfFRp;

    static {
        D4KLUvX d4KLUvX = new D4KLUvX();
        eszJ2B0a = d4KLUvX;
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("refreshLocalisationCache", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("clearNetworkCache", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("clearPreferenceCache", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("clearWebViewCache", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("logFbInstallationId", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("logConfig", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("refreshAppManager", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("logAutomationData", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("setPreference", p497q7.SFMiYa.URL_TYPE_INTERNAL), TuplesKt.to("viewPreference", p497q7.SFMiYa.URL_TYPE_INTERNAL));
        aXYSYCVY = mapHashMapOf;
        eLbhX59K = mapHashMapOf;
        eLbhX59K = d4KLUvX.aXYSYCVY();
        zDWsfFRp = 8;
    }

    public final HashMap aXYSYCVY() {
        try {
            Object objFromJson = PaytmDebugDeeplinkHandler.eszJ2B0a.bsO5Vo().fromJson(GTMLoader.pGHyP().mO2eijT("deeplink_clear_cache_config"), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            return map == null ? eLbhX59K : map;
        } catch (Exception e10) {
            e10.getMessage();
            return eLbhX59K;
        }
    }

    public final HashMap eszJ2B0a() {
        return eLbhX59K;
    }
}
