package p217h2;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: h2.Kuh1mAB7, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lh2/Kuh1mAB7;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "splitDetail", "", "paymentCard", "<init>", "(IZ)V", "component1", "()I", "component2", "()Z", "copy", "(IZ)Lh2/Kuh1mAB7;", "", "toString", "()Ljava/lang/String;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "I", "getSplitDetail", "Z", "getPaymentCard", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareSplitFilter implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName("paymentCard")
    private final boolean paymentCard;

    @SerializedName("splitDetail")
    private final int splitDetail;

    public ShareSplitFilter(int i10, boolean z10) {
        this.splitDetail = i10;
        this.paymentCard = z10;
    }

    public static /* synthetic */ ShareSplitFilter copy$default(ShareSplitFilter shareSplitFilter, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = shareSplitFilter.splitDetail;
        }
        if ((i11 & 2) != 0) {
            z10 = shareSplitFilter.paymentCard;
        }
        return shareSplitFilter.copy(i10, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSplitDetail() {
        return this.splitDetail;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPaymentCard() {
        return this.paymentCard;
    }

    public final ShareSplitFilter copy(int splitDetail, boolean paymentCard) {
        return new ShareSplitFilter(splitDetail, paymentCard);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareSplitFilter)) {
            return false;
        }
        ShareSplitFilter shareSplitFilter = (ShareSplitFilter) other;
        return this.splitDetail == shareSplitFilter.splitDetail && this.paymentCard == shareSplitFilter.paymentCard;
    }

    public final boolean getPaymentCard() {
        return this.paymentCard;
    }

    public final int getSplitDetail() {
        return this.splitDetail;
    }

    public int hashCode() {
        return (Integer.hashCode(this.splitDetail) * 31) + Boolean.hashCode(this.paymentCard);
    }

    public String toString() {
        return "ShareSplitFilter(splitDetail=" + this.splitDetail + ", paymentCard=" + this.paymentCard + ")";
    }
}
