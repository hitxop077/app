package p474pf;

import Je.GU39Hcg;
import Je.JQAVH;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.XR9Xco;
import p291jf.LNd998w;
import p291jf.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR convertToINR) {
        Intrinsics.checkNotNullParameter(convertToINR, "convertToINR");
        this.eszJ2B0a = convertToINR;
    }

    public final p291jf.AAnYcst eszJ2B0a(double d10, double d11, double d12, String str, JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Triple tripleEszJ2B0a = this.eszJ2B0a.eszJ2B0a(d10, d11, d12);
        String strEszJ2B0a = str != null ? resourceProvider.eszJ2B0a(XR9Xco.eas_conversion_rate_to_inr, str, Double.valueOf(d10)) : null;
        String strEszJ2B0a2 = resourceProvider.eszJ2B0a(XR9Xco.eas_in_target_curency_label, new Object[0]);
        String strUYRSwDm = GU39Hcg.uYRSwDm(String.valueOf(((Number) tripleEszJ2B0a.getFirst()).doubleValue()));
        String str2 = lOwuPvixBgDWa.usX;
        Intrinsics.checkNotNullExpressionValue(strUYRSwDm, str2);
        XbU7b xbU7b = new XbU7b(strEszJ2B0a2, strUYRSwDm);
        String strEszJ2B0a3 = resourceProvider.eszJ2B0a(XR9Xco.mt_conversion_fee, Double.valueOf(d11));
        String strEszJ2B0a4 = resourceProvider.eszJ2B0a(XR9Xco.mt_international_conversion_fee_description, new Object[0]);
        String strUYRSwDm2 = GU39Hcg.uYRSwDm(String.valueOf(((Number) tripleEszJ2B0a.getSecond()).doubleValue()));
        Intrinsics.checkNotNullExpressionValue(strUYRSwDm2, str2);
        LNd998w lNd998w = new LNd998w(strEszJ2B0a3, strEszJ2B0a4, strUYRSwDm2);
        if (strEszJ2B0a == null || strEszJ2B0a.length() == 0) {
            return null;
        }
        String strEszJ2B0a5 = resourceProvider.eszJ2B0a(XR9Xco.eas_total_label, new Object[0]);
        String strUYRSwDm3 = GU39Hcg.uYRSwDm(String.valueOf(((Number) tripleEszJ2B0a.getThird()).doubleValue()));
        Intrinsics.checkNotNullExpressionValue(strUYRSwDm3, str2);
        return new p291jf.AAnYcst(strEszJ2B0a, xbU7b, lNd998w, strEszJ2B0a5, strUYRSwDm3, resourceProvider.eszJ2B0a(XR9Xco.eas_ok_got_it, new Object[0]));
    }
}
