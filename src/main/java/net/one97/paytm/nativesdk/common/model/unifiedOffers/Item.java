package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019Jh\u0010%\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0006HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.KEY_BANK_OFFER_DETAILS, "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/BankOfferDetail;", "id", "", EMIConstants.EMI_ITEM_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/ItemOfferDetails;", "effectiveAmount", "", SDKConstants.KEY_ORIGINAL_AMOUNT, SDKConstants.KEY_PAYABLE_AMOUNT, "totalPayableAmount", "<init>", "(Ljava/util/List;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/ItemOfferDetails;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getBankOfferDetails", "()Ljava/util/List;", "setBankOfferDetails", "(Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getItemOfferDetails", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/ItemOfferDetails;", "getEffectiveAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOriginalAmount", "getPayableAmount", "getTotalPayableAmount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/ItemOfferDetails;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Item extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
    private List<BankOfferDetail> bankOfferDetails;

    @SerializedName("effectiveAmount")
    private final Double effectiveAmount;

    @SerializedName("id")
    private final String id;

    @SerializedName(SDKConstants.KEY_OFFER_DETAILS)
    private final ItemOfferDetails itemOfferDetails;

    @SerializedName(SDKConstants.KEY_ORIGINAL_AMOUNT)
    private final Double originalAmount;

    @SerializedName(SDKConstants.KEY_PAYABLE_AMOUNT)
    private final Double payableAmount;

    @SerializedName(alternate = {"totalPayableAmount"}, value = "TotalPayableAmount")
    private final Double totalPayableAmount;

    public Item(List<BankOfferDetail> list, String str, ItemOfferDetails itemOfferDetails, Double d10, Double d11, Double d12, Double d13) {
        this.bankOfferDetails = list;
        this.id = str;
        this.itemOfferDetails = itemOfferDetails;
        this.effectiveAmount = d10;
        this.originalAmount = d11;
        this.payableAmount = d12;
        this.totalPayableAmount = d13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Item copy$default(Item item, List list, String str, ItemOfferDetails itemOfferDetails, Double d10, Double d11, Double d12, Double d13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = item.bankOfferDetails;
        }
        if ((i10 & 2) != 0) {
            str = item.id;
        }
        if ((i10 & 4) != 0) {
            itemOfferDetails = item.itemOfferDetails;
        }
        if ((i10 & 8) != 0) {
            d10 = item.effectiveAmount;
        }
        if ((i10 & 16) != 0) {
            d11 = item.originalAmount;
        }
        if ((i10 & 32) != 0) {
            d12 = item.payableAmount;
        }
        if ((i10 & 64) != 0) {
            d13 = item.totalPayableAmount;
        }
        Double d14 = d12;
        Double d15 = d13;
        Double d16 = d11;
        ItemOfferDetails itemOfferDetails2 = itemOfferDetails;
        return item.copy(list, str, itemOfferDetails2, d10, d16, d14, d15);
    }

    public final List<BankOfferDetail> component1() {
        return this.bankOfferDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ItemOfferDetails getItemOfferDetails() {
        return this.itemOfferDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    public final Item copy(List<BankOfferDetail> bankOfferDetails, String id2, ItemOfferDetails itemOfferDetails, Double effectiveAmount, Double originalAmount, Double payableAmount, Double totalPayableAmount) {
        return new Item(bankOfferDetails, id2, itemOfferDetails, effectiveAmount, originalAmount, payableAmount, totalPayableAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Item)) {
            return false;
        }
        Item item = (Item) other;
        return Intrinsics.areEqual(this.bankOfferDetails, item.bankOfferDetails) && Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.itemOfferDetails, item.itemOfferDetails) && Intrinsics.areEqual((Object) this.effectiveAmount, (Object) item.effectiveAmount) && Intrinsics.areEqual((Object) this.originalAmount, (Object) item.originalAmount) && Intrinsics.areEqual((Object) this.payableAmount, (Object) item.payableAmount) && Intrinsics.areEqual((Object) this.totalPayableAmount, (Object) item.totalPayableAmount);
    }

    public final List<BankOfferDetail> getBankOfferDetails() {
        return this.bankOfferDetails;
    }

    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final String getId() {
        return this.id;
    }

    public final ItemOfferDetails getItemOfferDetails() {
        return this.itemOfferDetails;
    }

    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    public final Double getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    public int hashCode() {
        List<BankOfferDetail> list = this.bankOfferDetails;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ItemOfferDetails itemOfferDetails = this.itemOfferDetails;
        int iHashCode3 = (iHashCode2 + (itemOfferDetails == null ? 0 : itemOfferDetails.hashCode())) * 31;
        Double d10 = this.effectiveAmount;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.originalAmount;
        int iHashCode5 = (iHashCode4 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.payableAmount;
        int iHashCode6 = (iHashCode5 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.totalPayableAmount;
        return iHashCode6 + (d13 != null ? d13.hashCode() : 0);
    }

    public final void setBankOfferDetails(List<BankOfferDetail> list) {
        this.bankOfferDetails = list;
    }

    public String toString() {
        return "Item(bankOfferDetails=" + this.bankOfferDetails + ", id=" + this.id + ", itemOfferDetails=" + this.itemOfferDetails + ", effectiveAmount=" + this.effectiveAmount + ", originalAmount=" + this.originalAmount + ", payableAmount=" + this.payableAmount + ", totalPayableAmount=" + this.totalPayableAmount + ")";
    }
}
