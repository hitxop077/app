package net.one97.paytm.passbook.v2.util;

import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public static boolean ivfTYNl;
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"UPI_CREDIT_LINE_POSTPAID", "UPI_CREDIT_LINE_POSTPAID_RELINK", "UPI_CREDIT_LINE_POSTPAID_VERIFY_CHALLENGE", "UPI_CREDIT_LINE_POSTPAID_SET_PIN", "UPI_CIRCLE"});
    public static final String[] eLbhX59K = {"UPI_CREDIT_LINE_POSTPAID", "UPI_CIRCLE", "UPI_BANK", "UPI_RELINK", "UPI_SET_PIN", "UPI_CREDIT", "UPI_CREDIT_RELINK", "UPI_CREDIT_SET_PIN", "UPI_CREDIT_LINE", "UPI_CREDIT_LINE_RELINK", "UPI_CREDIT_LINE_SET_PIN", "UPI_LITE_ONBOARDING", "UPI_LITE_DORMANT", "UPI_LITE", "UPI_LITE_RELINK", "UPI_LITE_REACTIVATION", "UPI_CREDIT_LINE_POSTPAID_ONBOARDING", "UPI_CIRCLE_ONBOARDING", "ADD_UPI_ACCOUNT", "ADD_UPI_CREDIT_ACCOUNT", "ZERO_UPI_STATE_ADD_ACCOUNT"};
    public static final Map zDWsfFRp = MapsKt.mapOf(TuplesKt.to(N1vNRFSd.UPI_LITE, 1), TuplesKt.to(N1vNRFSd.UPI_LITE_RELINK, 2), TuplesKt.to(N1vNRFSd.UPI_BANK, 1), TuplesKt.to(N1vNRFSd.UPI_CIRCLE, 1), TuplesKt.to(N1vNRFSd.UPI_RELINK, 2), TuplesKt.to(N1vNRFSd.UPI_SET_PIN, 2));
    public static final int osx7Pl0E = 8;

    public final String[] aXYSYCVY() {
        return eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return ivfTYNl;
    }

    public final Map eszJ2B0a() {
        return zDWsfFRp;
    }

    public final int ivfTYNl(String str, String str2) {
        if (CollectionsKt.contains(aXYSYCVY, str)) {
            return (str2 == null || str2.length() == 0) ? 2 : 1;
        }
        return 1;
    }

    public final void osx7Pl0E(boolean z10) {
        ivfTYNl = z10;
    }

    public final boolean zDWsfFRp(String str) {
        return Intrinsics.areEqual(str, "8");
    }
}
