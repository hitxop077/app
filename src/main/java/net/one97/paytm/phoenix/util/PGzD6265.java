package net.one97.paytm.phoenix.util;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PGzD6265 {
    public static final PGzD6265 eszJ2B0a = new PGzD6265();
    public static final Map aXYSYCVY = MapsKt.mutableMapOf(TuplesKt.to(TPlO3.PULSE_STATUS, new Q5YIo(true, false)), TuplesKt.to(TPlO3.HAWKEYE_STATUS, new Q5YIo(true, false)), TuplesKt.to(TPlO3.CLEAR_CACHE_STATUS, new Q5YIo(true, true)), TuplesKt.to(TPlO3.VERSIONING_WARNING_STATUS, new Q5YIo(false, false)), TuplesKt.to(TPlO3.BACKEND_CONFIG_STATUS, new Q5YIo(true, true)), TuplesKt.to(TPlO3.CONSOLE_LOGS_STATUS, new Q5YIo(false, false)), TuplesKt.to(TPlO3.UNBLOCK_BRIDGES_STATUS, new Q5YIo(false, false)), TuplesKt.to(TPlO3.HIDE_LIGHTHOUSE_ERROR_STATUS, new Q5YIo(false, false)), TuplesKt.to(TPlO3.PHOENIX_DARK_MODE_ENABLED, new Q5YIo(false, false)), TuplesKt.to(TPlO3.FRAGMENT_DEFERRED_FLOW_ENABLED, new Q5YIo(false, false)), TuplesKt.to(TPlO3.WEB_VIEW_ALLOWED_ORIGINS, new Q5YIo(false, false)), TuplesKt.to(TPlO3.PHOENIX_DNS_PREFETCH_ENABLED, new Q5YIo(false, true)));
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(TPlO3 settingKey, boolean z10) {
        Intrinsics.checkNotNullParameter(settingKey, "settingKey");
        ZQB7k.eszJ2B0a.rjljd6i(settingKey.getSharedPrefKey(), z10);
    }

    public final boolean eszJ2B0a(TPlO3 settingKey) {
        Intrinsics.checkNotNullParameter(settingKey, "settingKey");
        if (Intrinsics.areEqual(PhoenixManager.INSTANCE.getBuildType$phoenix_release(), "release")) {
            Q5YIo q5YIo = (Q5YIo) aXYSYCVY.get(settingKey);
            if (q5YIo != null) {
                return q5YIo.aXYSYCVY();
            }
            return false;
        }
        ZQB7k.MY3jR mY3jR = ZQB7k.eszJ2B0a;
        String sharedPrefKey = settingKey.getSharedPrefKey();
        Q5YIo q5YIo2 = (Q5YIo) aXYSYCVY.get(settingKey);
        return mY3jR.aXYSYCVY(sharedPrefKey, q5YIo2 != null ? q5YIo2.eszJ2B0a() : false);
    }
}
