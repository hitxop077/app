package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/ItemOfferDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "bankOfferDetail", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/BankOfferDetail;", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/EmiOfferDetails;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBankOfferDetail", "()Ljava/util/List;", "setBankOfferDetail", "(Ljava/util/List;)V", "getEmiOfferDetails", "setEmiOfferDetails", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ItemOfferDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
    private List<BankOfferDetail> bankOfferDetail;

    @SerializedName(SDKConstants.KEY_EMI_OFFER_DETAILS)
    private List<EmiOfferDetails> emiOfferDetails;

    public ItemOfferDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemOfferDetails copy$default(ItemOfferDetails itemOfferDetails, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = itemOfferDetails.bankOfferDetail;
        }
        if ((i10 & 2) != 0) {
            list2 = itemOfferDetails.emiOfferDetails;
        }
        return itemOfferDetails.copy(list, list2);
    }

    public final List<BankOfferDetail> component1() {
        return this.bankOfferDetail;
    }

    public final List<EmiOfferDetails> component2() {
        return this.emiOfferDetails;
    }

    public final ItemOfferDetails copy(List<BankOfferDetail> bankOfferDetail, List<EmiOfferDetails> emiOfferDetails) {
        return new ItemOfferDetails(bankOfferDetail, emiOfferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemOfferDetails)) {
            return false;
        }
        ItemOfferDetails itemOfferDetails = (ItemOfferDetails) other;
        return Intrinsics.areEqual(this.bankOfferDetail, itemOfferDetails.bankOfferDetail) && Intrinsics.areEqual(this.emiOfferDetails, itemOfferDetails.emiOfferDetails);
    }

    public final List<BankOfferDetail> getBankOfferDetail() {
        return this.bankOfferDetail;
    }

    public final List<EmiOfferDetails> getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    public int hashCode() {
        List<BankOfferDetail> list = this.bankOfferDetail;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<EmiOfferDetails> list2 = this.emiOfferDetails;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setBankOfferDetail(List<BankOfferDetail> list) {
        this.bankOfferDetail = list;
    }

    public final void setEmiOfferDetails(List<EmiOfferDetails> list) {
        this.emiOfferDetails = list;
    }

    public String toString() {
        return "ItemOfferDetails(bankOfferDetail=" + this.bankOfferDetail + ", emiOfferDetails=" + this.emiOfferDetails + ")";
    }

    public /* synthetic */ ItemOfferDetails(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public ItemOfferDetails(List<BankOfferDetail> list, List<EmiOfferDetails> list2) {
        this.bankOfferDetail = list;
        this.emiOfferDetails = list2;
    }
}
