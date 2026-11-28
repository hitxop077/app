package net.one97.paytm.pluginupi.common.utils;

import Lj.UserOBSilentGTMConfig;
import android.content.Context;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class ZnYtB8l {
    public static boolean eLbhX59K;
    public static String zDWsfFRp;
    public static final ZnYtB8l eszJ2B0a = new ZnYtB8l();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.common.utils.VX4rr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ZnYtB8l.uYRSwDm();
        }
    });
    public static final int ivfTYNl = 8;

    public static final UserOBSilentGTMConfig uYRSwDm() {
        try {
            String strRFPiQv6 = UpiGTMLoader.pv6OM().rFPiQv6();
            if (strRFPiQv6 != null && strRFPiQv6.length() != 0) {
                return (UserOBSilentGTMConfig) new Gson().fromJson(strRFPiQv6, UserOBSilentGTMConfig.class);
            }
            return new UserOBSilentGTMConfig(false, 0, 0, false, 15, null);
        } catch (Exception unused) {
            return new UserOBSilentGTMConfig(false, 0, 0, false, 15, null);
        }
    }

    public final boolean aXYSYCVY() {
        return dUI84().getDefaultCBValue();
    }

    public final UserOBSilentGTMConfig dUI84() {
        Object value = aXYSYCVY.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UserOBSilentGTMConfig) value;
    }

    public final String eLbhX59K() {
        return zDWsfFRp;
    }

    public final boolean ivfTYNl(Context context) {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(context).qLLw0g("last_seen_upi_creation_consent_cb_value", true, false);
    }

    public final boolean oZ7qYn() {
        return eLbhX59K;
    }

    public final long osx7Pl0E(Context context) {
        return QLaNltKD.eszJ2B0a.aXYSYCVY(context).rtsRj("last_seen_upi_creation_consent_cb", -1L, false);
    }

    public final boolean q1ORKN() {
        return dUI84().getShouldIgnoreConsent();
    }

    public final void qLLw0g(Context context) {
        if (context != null) {
            C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.eszJ2B0a.aXYSYCVY(context);
            aAnYcstAXYSYCVY.oZ7qYn("last_seen_upi_creation_consent_cb", false);
            aAnYcstAXYSYCVY.oZ7qYn("last_seen_upi_creation_consent_cb_value", false);
        }
    }

    public final void rjljd6i(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eLbhX59K) {
            C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.eszJ2B0a.aXYSYCVY(context);
            aAnYcstAXYSYCVY.nyeBEo("last_seen_upi_creation_consent_cb", System.currentTimeMillis(), false);
            aAnYcstAXYSYCVY.eImdmIyv("last_seen_upi_creation_consent_cb_value", z10, false);
        }
    }

    public final boolean uTIfLNK0(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = false;
        if (str != null && str.length() != 0) {
            Integer intOrNull = StringsKt.toIntOrNull(str);
            int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
            if (iIntValue > 1 && iIntValue <= 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jOsx7Pl0E = osx7Pl0E(context);
                zDWsfFRp = "lastSeenTimeStamp - " + jOsx7Pl0E;
                z10 = jOsx7Pl0E == -1 || zDWsfFRp(jCurrentTimeMillis, jOsx7Pl0E) > zPJpxWz(context);
                eLbhX59K = z10;
            }
        }
        return z10;
    }

    public final int zDWsfFRp(long j10, long j11) {
        int i10 = (int) ((j10 - j11) / ((long) 3600000));
        String str = zDWsfFRp;
        zDWsfFRp = str + str + " hourDiff " + i10;
        return i10;
    }

    public final int zPJpxWz(Context context) {
        boolean zIvfTYNl = ivfTYNl(context);
        int shouldShowConsentAfterXDaysIfUnchecked = (!zIvfTYNl ? dUI84().getShouldShowConsentAfterXDaysIfUnchecked() : dUI84().getShouldShowConsentAfterXDays()) * 24;
        String str = zDWsfFRp;
        zDWsfFRp = str + str + " wasChecked " + zIvfTYNl + " required " + shouldShowConsentAfterXDaysIfUnchecked;
        return shouldShowConsentAfterXDaysIfUnchecked;
    }
}
