package net.one97.paytm.passbook.uthlisting.spendbar.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/spendbar/model/MonthlySpendBar;", "", "totalSpentAmt", "", "segments", "", "Lnet/one97/paytm/passbook/uthlisting/spendbar/model/SpendBarSegment;", "<init>", "(DLjava/util/List;)V", "getTotalSpentAmt", "()D", "getSegments", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MonthlySpendBar {
    public static final int $stable = 8;
    private final List<SpendBarSegment> segments;
    private final double totalSpentAmt;

    public MonthlySpendBar(double d10, List<SpendBarSegment> segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.totalSpentAmt = d10;
        this.segments = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MonthlySpendBar copy$default(MonthlySpendBar monthlySpendBar, double d10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = monthlySpendBar.totalSpentAmt;
        }
        if ((i10 & 2) != 0) {
            list = monthlySpendBar.segments;
        }
        return monthlySpendBar.copy(d10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTotalSpentAmt() {
        return this.totalSpentAmt;
    }

    public final List<SpendBarSegment> component2() {
        return this.segments;
    }

    public final MonthlySpendBar copy(double totalSpentAmt, List<SpendBarSegment> segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        return new MonthlySpendBar(totalSpentAmt, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthlySpendBar)) {
            return false;
        }
        MonthlySpendBar monthlySpendBar = (MonthlySpendBar) other;
        return Double.compare(this.totalSpentAmt, monthlySpendBar.totalSpentAmt) == 0 && Intrinsics.areEqual(this.segments, monthlySpendBar.segments);
    }

    public final List<SpendBarSegment> getSegments() {
        return this.segments;
    }

    public final double getTotalSpentAmt() {
        return this.totalSpentAmt;
    }

    public int hashCode() {
        return (Double.hashCode(this.totalSpentAmt) * 31) + this.segments.hashCode();
    }

    public String toString() {
        return "MonthlySpendBar(totalSpentAmt=" + this.totalSpentAmt + ", segments=" + this.segments + ")";
    }
}
