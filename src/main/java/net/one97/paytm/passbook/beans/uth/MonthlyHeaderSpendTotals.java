package net.one97.paytm.passbook.beans.uth;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/passbook/beans/uth/MonthlyHeaderSpendTotals;", "", "totalSpent", "", "totalInvested", "totalReceived", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getTotalSpent", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTotalInvested", "getTotalReceived", "component1", "component2", "component3", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lnet/one97/paytm/passbook/beans/uth/MonthlyHeaderSpendTotals;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MonthlyHeaderSpendTotals {
    public static final int $stable = 0;
    private final Double totalInvested;
    private final Double totalReceived;
    private final Double totalSpent;

    public MonthlyHeaderSpendTotals(Double d10, Double d11, Double d12) {
        this.totalSpent = d10;
        this.totalInvested = d11;
        this.totalReceived = d12;
    }

    public static /* synthetic */ MonthlyHeaderSpendTotals copy$default(MonthlyHeaderSpendTotals monthlyHeaderSpendTotals, Double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = monthlyHeaderSpendTotals.totalSpent;
        }
        if ((i10 & 2) != 0) {
            d11 = monthlyHeaderSpendTotals.totalInvested;
        }
        if ((i10 & 4) != 0) {
            d12 = monthlyHeaderSpendTotals.totalReceived;
        }
        return monthlyHeaderSpendTotals.copy(d10, d11, d12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getTotalSpent() {
        return this.totalSpent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalInvested() {
        return this.totalInvested;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getTotalReceived() {
        return this.totalReceived;
    }

    public final MonthlyHeaderSpendTotals copy(Double totalSpent, Double totalInvested, Double totalReceived) {
        return new MonthlyHeaderSpendTotals(totalSpent, totalInvested, totalReceived);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthlyHeaderSpendTotals)) {
            return false;
        }
        MonthlyHeaderSpendTotals monthlyHeaderSpendTotals = (MonthlyHeaderSpendTotals) other;
        return Intrinsics.areEqual((Object) this.totalSpent, (Object) monthlyHeaderSpendTotals.totalSpent) && Intrinsics.areEqual((Object) this.totalInvested, (Object) monthlyHeaderSpendTotals.totalInvested) && Intrinsics.areEqual((Object) this.totalReceived, (Object) monthlyHeaderSpendTotals.totalReceived);
    }

    public final Double getTotalInvested() {
        return this.totalInvested;
    }

    public final Double getTotalReceived() {
        return this.totalReceived;
    }

    public final Double getTotalSpent() {
        return this.totalSpent;
    }

    public int hashCode() {
        Double d10 = this.totalSpent;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.totalInvested;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.totalReceived;
        return iHashCode2 + (d12 != null ? d12.hashCode() : 0);
    }

    public String toString() {
        return "MonthlyHeaderSpendTotals(totalSpent=" + this.totalSpent + ", totalInvested=" + this.totalInvested + ", totalReceived=" + this.totalReceived + ")";
    }
}
