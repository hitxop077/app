package p387mi;

import Mg.H8UuVVi;
import Mg.VVpVRy;
import Mg.XR9Xco;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.beans.uth.MonthlyHeaderSpendTotals;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final double aXYSYCVY(Double d10) {
        return p262ih.MY3jR.eszJ2B0a.aXYSYCVY(d10 != null ? d10.doubleValue() : 0.0d);
    }

    public final MonthlySpendBar eLbhX59K(MonthlySpendBar monthlySpendBar, H8UuVVi state, boolean z10) {
        XR9Xco xR9XcoELbhX59K;
        VVpVRy vVpVRyEszJ2B0a;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!z10) {
            return monthlySpendBar;
        }
        H8UuVVi.RFQ3AA8 rfq3aa8 = state instanceof H8UuVVi.RFQ3AA8 ? (H8UuVVi.RFQ3AA8) state : null;
        if (rfq3aa8 == null || (xR9XcoELbhX59K = rfq3aa8.eLbhX59K()) == null || (vVpVRyEszJ2B0a = xR9XcoELbhX59K.eszJ2B0a()) == null || vVpVRyEszJ2B0a.ivfTYNl() != Gyx10a.pb_money_spent_month_header || vVpVRyEszJ2B0a.eszJ2B0a() <= 0.0d) {
            return null;
        }
        return monthlySpendBar;
    }

    public final VVpVRy eszJ2B0a(MonthlyHeaderSpendTotals totals) {
        Intrinsics.checkNotNullParameter(totals, "totals");
        double dAXYSYCVY = aXYSYCVY(totals.getTotalSpent());
        double dAXYSYCVY2 = aXYSYCVY(totals.getTotalInvested());
        double dAXYSYCVY3 = aXYSYCVY(totals.getTotalReceived());
        if (dAXYSYCVY > 0.0d) {
            return new VVpVRy(null, Gyx10a.pb_money_spent_month_header, Bv3FS.textNeutralStrong, dAXYSYCVY, 0, "money spent", 17, null);
        }
        if (dAXYSYCVY2 > 0.0d) {
            return new VVpVRy(null, Gyx10a.pb_money_invested_month_header, Bv3FS.textNeutralStrong, dAXYSYCVY2, 0, "money invested", 17, null);
        }
        return dAXYSYCVY3 > 0.0d ? new VVpVRy(null, Gyx10a.pb_money_received_month_header, Bv3FS.textPositiveStrong, dAXYSYCVY3, 0, "money received", 17, null) : new VVpVRy(null, Gyx10a.pb_money_spent_month_header, Bv3FS.textNeutralStrong, 0.0d, 0, "money spent", 17, null);
    }
}
