package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.stepone;

import Je.JQAVH;
import java.util.Map;
import java.util.NavigableMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import p199gf.VI3TfJlk;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final JQAVH eszJ2B0a;

    public N1vNRFSd(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public final VI3TfJlk.AAnYcst aXYSYCVY(int i10, String str, double d10, double d11, double d12, boolean z10, boolean z11, boolean z12, double d13, String str2, NavigableMap suffixes, boolean z13) {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(suffixes, "suffixes");
        Fe.AAnYcst aAnYcst = Fe.AAnYcst.eszJ2B0a;
        aAnYcst.aXYSYCVY("ValidateAmount", "validate_amount_invoked", TuplesKt.to("step", Integer.valueOf(i10)), TuplesKt.to("amount", Double.valueOf(d10)), TuplesKt.to("minLimit", Double.valueOf(d11)), TuplesKt.to(SFMiYa.WX_MAX_LIMIT, Double.valueOf(d12)), TuplesKt.to("shouldCheckMaxLimit", Boolean.valueOf(z13)));
        if (str == null || StringsKt.isBlank(str) || d10 == 0.0d) {
            aAnYcst.dUI84("ValidateAmount", "validate_amount_empty", new Pair[0]);
            return new VI3TfJlk.AAnYcst.MY3jR.C1380MY3jR(this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_enter_amount_empty_error, new Object[0]));
        }
        if (z13) {
            if (d13 != 0.0d && d10 > d13) {
                if (str2 == null) {
                    strEszJ2B0a = (!z11 || z12) ? this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_global_receiver_max_limit_error, eszJ2B0a((long) d13, suffixes)) : this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_eas_gallary_scanmax_limit_error, eszJ2B0a((long) d13, suffixes));
                } else {
                    strEszJ2B0a = str2;
                }
                return new VI3TfJlk.AAnYcst.MY3jR.LNd998w(strEszJ2B0a);
            }
            if (i10 == 2 && (d10 < d11 || d10 > d12)) {
                if (!z10) {
                    return new VI3TfJlk.AAnYcst.MY3jR.RFQ3AA8(this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_enter_amount_less_than_min_error, Lx1jI.wtGiK9b(d11), Lx1jI.wtGiK9b(d12)));
                }
                String strWtGiK9b = Lx1jI.wtGiK9b(d11);
                String strWtGiK9b2 = Lx1jI.wtGiK9b(d12);
                JQAVH jqavh = this.eszJ2B0a;
                return new VI3TfJlk.AAnYcst.MY3jR.C1379AAnYcst(jqavh.eszJ2B0a(XR9Xco.paytm_p2b_amount_error_part_1, strWtGiK9b + " " + jqavh.eszJ2B0a(XR9Xco.paytm_p2b_amount_error_part_2, new Object[0]) + " " + strWtGiK9b2));
            }
        }
        aAnYcst.aXYSYCVY("ValidateAmount", "validate_amount_valid", new Pair[0]);
        return VI3TfJlk.AAnYcst.C1378AAnYcst.eszJ2B0a;
    }

    public final String eszJ2B0a(long j10, NavigableMap suffixes) {
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(suffixes, "suffixes");
        try {
            if (j10 < 1000) {
                return String.valueOf(j10);
            }
            Map.Entry entryFloorEntry = suffixes.floorEntry(Long.valueOf(j10));
            Long l10 = (Long) entryFloorEntry.getKey();
            String str = (String) entryFloorEntry.getValue();
            long j11 = 10;
            long jLongValue = j10 / (l10.longValue() / j11);
            if (jLongValue >= 100 || jLongValue / 10.0d == jLongValue / j11) {
                long j12 = jLongValue / j11;
                sb2 = new StringBuilder();
                sb2.append(j12);
                sb2.append(str);
            } else {
                sb2 = new StringBuilder();
                sb2.append(jLongValue / 10.0d);
                sb2.append(str);
            }
            return sb2.toString();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return String.valueOf(j10);
        }
    }
}
