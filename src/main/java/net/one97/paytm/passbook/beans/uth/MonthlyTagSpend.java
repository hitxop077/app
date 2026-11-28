package net.one97.paytm.passbook.beans.uth;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/passbook/beans/uth/MonthlyTagSpend;", "", Item.KEY_TAG, "", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "", "txnCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/Double;I)V", "getTag", "()Ljava/lang/String;", "getTotalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTxnCount", "()I", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;I)Lnet/one97/paytm/passbook/beans/uth/MonthlyTagSpend;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MonthlyTagSpend {
    public static final int $stable = 0;
    private final String tag;
    private final Double totalAmount;
    private final int txnCount;

    public MonthlyTagSpend(String str, Double d10, int i10) {
        this.tag = str;
        this.totalAmount = d10;
        this.txnCount = i10;
    }

    public static /* synthetic */ MonthlyTagSpend copy$default(MonthlyTagSpend monthlyTagSpend, String str, Double d10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = monthlyTagSpend.tag;
        }
        if ((i11 & 2) != 0) {
            d10 = monthlyTagSpend.totalAmount;
        }
        if ((i11 & 4) != 0) {
            i10 = monthlyTagSpend.txnCount;
        }
        return monthlyTagSpend.copy(str, d10, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTxnCount() {
        return this.txnCount;
    }

    public final MonthlyTagSpend copy(String tag, Double totalAmount, int txnCount) {
        return new MonthlyTagSpend(tag, totalAmount, txnCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthlyTagSpend)) {
            return false;
        }
        MonthlyTagSpend monthlyTagSpend = (MonthlyTagSpend) other;
        return Intrinsics.areEqual(this.tag, monthlyTagSpend.tag) && Intrinsics.areEqual((Object) this.totalAmount, (Object) monthlyTagSpend.totalAmount) && this.txnCount == monthlyTagSpend.txnCount;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    public final int getTxnCount() {
        return this.txnCount;
    }

    public int hashCode() {
        String str = this.tag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d10 = this.totalAmount;
        return ((iHashCode + (d10 != null ? d10.hashCode() : 0)) * 31) + Integer.hashCode(this.txnCount);
    }

    public String toString() {
        return "MonthlyTagSpend(tag=" + this.tag + ", totalAmount=" + this.totalAmount + ", txnCount=" + this.txnCount + ")";
    }

    public /* synthetic */ MonthlyTagSpend(String str, Double d10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d10, (i11 & 4) != 0 ? 0 : i10);
    }
}
