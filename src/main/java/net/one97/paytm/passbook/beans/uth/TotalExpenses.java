package net.one97.paytm.passbook.beans.uth;

import Jq.nWf.npHpAFFKC;
import Mg.VVpVRy;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.v2.util.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u0015J@\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%¨\u0006&"}, d2 = {"Lnet/one97/paytm/passbook/beans/uth/TotalExpenses;", "", "", "totalReceived", "totalSent", "", "receivedCount", "sentCount", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "isSpentGreater", "()Z", "component1", "()Ljava/lang/Double;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "LMg/VVpVRy;", "getHeaderSummary", "()LMg/VVpVRy;", "Lnet/one97/paytm/passbook/v2/util/AAnYcst;", "getSummaryItems", "()Lnet/one97/paytm/passbook/v2/util/AAnYcst;", "getNetSummary", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;)Lnet/one97/paytm/passbook/beans/uth/TotalExpenses;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "Ljava/lang/Integer;", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TotalExpenses {
    public static final int $stable = 0;

    @SerializedName("receivedCount")
    private final Integer receivedCount;

    @SerializedName("sentCount")
    private final Integer sentCount;

    @SerializedName("totalReceived")
    private final Double totalReceived;

    @SerializedName("totalSent")
    private final Double totalSent;

    public TotalExpenses() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final Double getTotalReceived() {
        return this.totalReceived;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Double getTotalSent() {
        return this.totalSent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final Integer getReceivedCount() {
        return this.receivedCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Integer getSentCount() {
        return this.sentCount;
    }

    public static /* synthetic */ TotalExpenses copy$default(TotalExpenses totalExpenses, Double d10, Double d11, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = totalExpenses.totalReceived;
        }
        if ((i10 & 2) != 0) {
            d11 = totalExpenses.totalSent;
        }
        if ((i10 & 4) != 0) {
            num = totalExpenses.receivedCount;
        }
        if ((i10 & 8) != 0) {
            num2 = totalExpenses.sentCount;
        }
        return totalExpenses.copy(d10, d11, num, num2);
    }

    private final boolean isSpentGreater() {
        Double d10 = this.totalSent;
        if ((d10 != null ? d10.doubleValue() : 0.0d) > 0.0d) {
            return true;
        }
        Double d11 = this.totalReceived;
        return (d11 != null ? d11.doubleValue() : 0.0d) == 0.0d;
    }

    public final TotalExpenses copy(Double totalReceived, Double totalSent, Integer receivedCount, Integer sentCount) {
        return new TotalExpenses(totalReceived, totalSent, receivedCount, sentCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalExpenses)) {
            return false;
        }
        TotalExpenses totalExpenses = (TotalExpenses) other;
        return Intrinsics.areEqual((Object) this.totalReceived, (Object) totalExpenses.totalReceived) && Intrinsics.areEqual((Object) this.totalSent, (Object) totalExpenses.totalSent) && Intrinsics.areEqual(this.receivedCount, totalExpenses.receivedCount) && Intrinsics.areEqual(this.sentCount, totalExpenses.sentCount);
    }

    public final VVpVRy getHeaderSummary() {
        int i10 = isSpentGreater() ? Gyx10a.pb_money_spent_month_header : Gyx10a.pb_money_received_month_header;
        int i11 = isSpentGreater() ? Bv3FS.textNeutralStrong : Bv3FS.textPositiveStrong;
        double dDoubleValue = 0.0d;
        if (isSpentGreater()) {
            Double d10 = this.totalSent;
            if (d10 != null) {
                dDoubleValue = d10.doubleValue();
            }
        } else {
            Double d11 = this.totalReceived;
            if (d11 != null) {
                dDoubleValue = d11.doubleValue();
            }
        }
        return new VVpVRy(null, i10, i11, dDoubleValue, 0, isSpentGreater() ? "money spent" : "money received", 17, null);
    }

    public final VVpVRy getNetSummary() {
        Double d10 = this.totalReceived;
        double dDoubleValue = d10 != null ? d10.doubleValue() : 0.0d;
        Double d11 = this.totalSent;
        double dAbs = Math.abs(dDoubleValue - (d11 != null ? d11.doubleValue() : 0.0d));
        int i10 = Gyx10a.pb_net;
        Double d12 = this.totalReceived;
        double dDoubleValue2 = d12 != null ? d12.doubleValue() : 0.0d;
        Double d13 = this.totalSent;
        return new VVpVRy(null, i10, dDoubleValue2 > (d13 != null ? d13.doubleValue() : 0.0d) ? Bv3FS.textPositiveStrong : Bv3FS.textNeutralStrong, dAbs, 0, null, 49, null);
    }

    public final AAnYcst getSummaryItems() {
        ArrayList arrayList = new ArrayList();
        int i10 = Gyx10a.pb_money_spent_summary;
        int i11 = Bv3FS.textNeutralStrong;
        Double d10 = this.totalSent;
        double dDoubleValue = d10 != null ? d10.doubleValue() : 0.0d;
        Integer num = this.sentCount;
        arrayList.add(new VVpVRy(null, i10, i11, dDoubleValue, num != null ? num.intValue() : 0, null, 33, null));
        int i12 = Gyx10a.pb_money_received_summary;
        Double d11 = this.totalReceived;
        if ((d11 != null ? d11.doubleValue() : 0.0d) > 0.0d) {
            i11 = Bv3FS.textPositiveStrong;
        }
        int i13 = i11;
        Double d12 = this.totalReceived;
        double dDoubleValue2 = d12 != null ? d12.doubleValue() : 0.0d;
        Integer num2 = this.receivedCount;
        arrayList.add(new VVpVRy(null, i12, i13, dDoubleValue2, num2 != null ? num2.intValue() : 0, null, 33, null));
        return AAnYcst.vo5p9AUA.eszJ2B0a(arrayList);
    }

    public int hashCode() {
        Double d10 = this.totalReceived;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.totalSent;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.receivedCount;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sentCount;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public TotalExpenses(Double d10, Double d11, Integer num, Integer num2) {
        this.totalReceived = d10;
        this.totalSent = d11;
        this.receivedCount = num;
        this.sentCount = num2;
    }

    public String toString() {
        return "TotalExpenses(totalReceived=" + this.totalReceived + ", totalSent=" + this.totalSent + ", receivedCount=" + this.receivedCount + ", sentCount=" + this.sentCount + npHpAFFKC.wtuCGHJOoup;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TotalExpenses(Double d10, Double d11, Integer num, Integer num2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        int i11 = i10 & 1;
        Double dValueOf = Double.valueOf(0.0d);
        this(i11 != 0 ? dValueOf : d10, (i10 & 2) != 0 ? dValueOf : d11, (i10 & 4) != 0 ? 0 : num, (i10 & 8) != 0 ? 0 : num2);
    }
}
