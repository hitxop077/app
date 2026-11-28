package Mg;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 extends JmXmcSi {
    public static final int $stable = 8;
    private final MonthlySpendBar monthlySpendBar;
    private final H8UuVVi spendSummaryState;
    private final String txnDate;
    private final long txnTimemillis;

    public /* synthetic */ W7Cnq5(String str, long j10, H8UuVVi h8UuVVi, MonthlySpendBar monthlySpendBar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, (i10 & 4) != 0 ? null : h8UuVVi, (i10 & 8) != 0 ? null : monthlySpendBar);
    }

    public static /* synthetic */ W7Cnq5 copy$default(W7Cnq5 w7Cnq5, String str, long j10, H8UuVVi h8UuVVi, MonthlySpendBar monthlySpendBar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = w7Cnq5.txnDate;
        }
        if ((i10 & 2) != 0) {
            j10 = w7Cnq5.txnTimemillis;
        }
        if ((i10 & 4) != 0) {
            h8UuVVi = w7Cnq5.spendSummaryState;
        }
        if ((i10 & 8) != 0) {
            monthlySpendBar = w7Cnq5.monthlySpendBar;
        }
        return w7Cnq5.copy(str, j10, h8UuVVi, monthlySpendBar);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.txnDate;
    }

    public final long component2() {
        return this.txnTimemillis;
    }

    public final H8UuVVi component3() {
        return this.spendSummaryState;
    }

    public final MonthlySpendBar component4() {
        return this.monthlySpendBar;
    }

    public final W7Cnq5 copy(String txnDate, long j10, H8UuVVi h8UuVVi, MonthlySpendBar monthlySpendBar) {
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        return new W7Cnq5(txnDate, j10, h8UuVVi, monthlySpendBar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.txnDate, w7Cnq5.txnDate) && this.txnTimemillis == w7Cnq5.txnTimemillis && Intrinsics.areEqual(this.spendSummaryState, w7Cnq5.spendSummaryState) && Intrinsics.areEqual(this.monthlySpendBar, w7Cnq5.monthlySpendBar);
    }

    public final MonthlySpendBar getMonthlySpendBar() {
        return this.monthlySpendBar;
    }

    public final H8UuVVi getSpendSummaryState() {
        return this.spendSummaryState;
    }

    public final String getTxnDate() {
        return this.txnDate;
    }

    public final long getTxnTimemillis() {
        return this.txnTimemillis;
    }

    public int hashCode() {
        int iHashCode = ((this.txnDate.hashCode() * 31) + Long.hashCode(this.txnTimemillis)) * 31;
        H8UuVVi h8UuVVi = this.spendSummaryState;
        int iHashCode2 = (iHashCode + (h8UuVVi == null ? 0 : h8UuVVi.hashCode())) * 31;
        MonthlySpendBar monthlySpendBar = this.monthlySpendBar;
        return iHashCode2 + (monthlySpendBar != null ? monthlySpendBar.hashCode() : 0);
    }

    public W7Cnq5(String txnDate, long j10, H8UuVVi h8UuVVi, MonthlySpendBar monthlySpendBar) {
        Intrinsics.checkNotNullParameter(txnDate, "txnDate");
        this.txnDate = txnDate;
        this.txnTimemillis = j10;
        this.spendSummaryState = h8UuVVi;
        this.monthlySpendBar = monthlySpendBar;
    }

    public String toString() {
        return "PaymentHistoryTransactionHeader(txnDate=" + this.txnDate + unxpZGuGQEiNMG.IEWiNbPsYINFV + this.txnTimemillis + ", spendSummaryState=" + this.spendSummaryState + ", monthlySpendBar=" + this.monthlySpendBar + ")";
    }
}
