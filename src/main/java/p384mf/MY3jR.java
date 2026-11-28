package p384mf;

import Je.GU39Hcg;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import p199gf.LNd998w;
import p199gf.W7Cnq5;
import p199gf.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final boolean aXYSYCVY(String str, Pair pair, boolean z10, boolean z11) {
        if (z11) {
            return false;
        }
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = pair != null ? (String) pair.getFirst() : null;
        if (str2 != null && str2.length() != 0) {
            String str3 = pair != null ? (String) pair.getSecond() : null;
            if (str3 != null && str3.length() != 0) {
                return true;
            }
        }
        return z10;
    }

    public final W7Cnq5 eszJ2B0a(XbU7b params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (GU39Hcg.n84TFkA9(params.rjljd6i())) {
            return new W7Cnq5.MY3jR(LNd998w.AUTH_FAILURE);
        }
        if (Intrinsics.areEqual("BT_INV_REQUEST", params.eszJ2B0a())) {
            return new W7Cnq5.RFQ3AA8(LNd998w.INVALID_REQUEST);
        }
        if (Intrinsics.areEqual("BT_INV_435", params.dUI84()) || params.qLLw0g() || Intrinsics.areEqual(params.ivfTYNl(), "2") || Intrinsics.areEqual("BT_INV_435", params.eszJ2B0a())) {
            return new W7Cnq5.MY3jR(LNd998w.INVITE);
        }
        if (Intrinsics.areEqual("BT_INV_404", params.dUI84()) || Intrinsics.areEqual("BT_INV_404", params.eszJ2B0a())) {
            return new W7Cnq5.RFQ3AA8(LNd998w.INVALID_VPA);
        }
        if (Intrinsics.areEqual("BT_INV_700", params.dUI84()) || Intrinsics.areEqual("BT_INV_700", params.eszJ2B0a())) {
            return new W7Cnq5.RFQ3AA8(LNd998w.INACTIVE_MERCHANT);
        }
        if (Intrinsics.areEqual("BT_INV_701", params.dUI84()) || Intrinsics.areEqual("BT_INV_701", params.eszJ2B0a())) {
            return new W7Cnq5.RFQ3AA8(LNd998w.INACTIVE_DQR);
        }
        if (params.aXYSYCVY() != null) {
            return new W7Cnq5.RFQ3AA8(LNd998w.PRE_SELECTION);
        }
        if (Intrinsics.areEqual(params.oZ7qYn(), "0")) {
            return new W7Cnq5.AAnYcst(LNd998w.SENDER_STATE_ZERO);
        }
        if (params.zPJpxWz()) {
            return new W7Cnq5.RFQ3AA8(LNd998w.GLOBAL_SCAN);
        }
        if (aXYSYCVY(params.osx7Pl0E(), params.eLbhX59K(), params.uTIfLNK0(), params.q1ORKN())) {
            return new W7Cnq5.AAnYcst(LNd998w.FALLBACK);
        }
        String strZDWsfFRp = params.zDWsfFRp();
        if (strZDWsfFRp != null && strZDWsfFRp.length() != 0) {
            return new W7Cnq5.AAnYcst(LNd998w.RECEIVER_MERCHANT);
        }
        if (!params.uYRSwDm()) {
            String strKEFka3 = UpiGTMLoader.pv6OM().kEFka3();
            Intrinsics.checkNotNullExpressionValue(strKEFka3, "networkErrorCode(...)");
            if (!StringsKt.contains$default((CharSequence) strKEFka3, (CharSequence) String.valueOf(params.rjljd6i()), false, 2, (Object) null)) {
                return new W7Cnq5.RFQ3AA8(LNd998w.HTTP_ERROR);
            }
        }
        return new W7Cnq5.RFQ3AA8(LNd998w.NETWORK_ERROR);
    }
}
