package net.one97.paytm.nativesdk.common.model.unifiedOffers;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails.UnifiedGratifications;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jh\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\fHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/OfferDetail;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "effectiveAmount", "", "items", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", SDKConstants.KEY_ORIGINAL_AMOUNT, SDKConstants.KEY_PAYABLE_AMOUNT, "unifiedGratifications", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;", "prePromoText", "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;", "<init>", "(Ljava/lang/Double;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;)V", "getEffectiveAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getItems", "()Ljava/util/List;", "getOriginalAmount", "getPayableAmount", "getUnifiedGratifications", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;", "getPrePromoText", "()Ljava/lang/String;", "getError", "()Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Double;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/unifiedGratificationDetails/UnifiedGratifications;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Error;)Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/OfferDetail;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDetail extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("effectiveAmount")
    private final Double effectiveAmount;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private final Error error;

    @SerializedName("items")
    private final List<Item> items;

    @SerializedName(SDKConstants.KEY_ORIGINAL_AMOUNT)
    private final Double originalAmount;

    @SerializedName(SDKConstants.KEY_PAYABLE_AMOUNT)
    private final Double payableAmount;

    @SerializedName("prePromoText")
    private final String prePromoText;

    @SerializedName("unifiedGratifications")
    private final UnifiedGratifications unifiedGratifications;

    public OfferDetail(Double d10, List<Item> list, Double d11, Double d12, UnifiedGratifications unifiedGratifications, String str, Error error) {
        this.effectiveAmount = d10;
        this.items = list;
        this.originalAmount = d11;
        this.payableAmount = d12;
        this.unifiedGratifications = unifiedGratifications;
        this.prePromoText = str;
        this.error = error;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferDetail copy$default(OfferDetail offerDetail, Double d10, List list, Double d11, Double d12, UnifiedGratifications unifiedGratifications, String str, Error error, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = offerDetail.effectiveAmount;
        }
        if ((i10 & 2) != 0) {
            list = offerDetail.items;
        }
        if ((i10 & 4) != 0) {
            d11 = offerDetail.originalAmount;
        }
        if ((i10 & 8) != 0) {
            d12 = offerDetail.payableAmount;
        }
        if ((i10 & 16) != 0) {
            unifiedGratifications = offerDetail.unifiedGratifications;
        }
        if ((i10 & 32) != 0) {
            str = offerDetail.prePromoText;
        }
        if ((i10 & 64) != 0) {
            error = offerDetail.error;
        }
        String str2 = str;
        Error error2 = error;
        UnifiedGratifications unifiedGratifications2 = unifiedGratifications;
        Double d13 = d11;
        return offerDetail.copy(d10, list, d13, d12, unifiedGratifications2, str2, error2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final List<Item> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UnifiedGratifications getUnifiedGratifications() {
        return this.unifiedGratifications;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrePromoText() {
        return this.prePromoText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    public final OfferDetail copy(Double effectiveAmount, List<Item> items, Double originalAmount, Double payableAmount, UnifiedGratifications unifiedGratifications, String prePromoText, Error error) {
        return new OfferDetail(effectiveAmount, items, originalAmount, payableAmount, unifiedGratifications, prePromoText, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetail)) {
            return false;
        }
        OfferDetail offerDetail = (OfferDetail) other;
        return Intrinsics.areEqual((Object) this.effectiveAmount, (Object) offerDetail.effectiveAmount) && Intrinsics.areEqual(this.items, offerDetail.items) && Intrinsics.areEqual((Object) this.originalAmount, (Object) offerDetail.originalAmount) && Intrinsics.areEqual((Object) this.payableAmount, (Object) offerDetail.payableAmount) && Intrinsics.areEqual(this.unifiedGratifications, offerDetail.unifiedGratifications) && Intrinsics.areEqual(this.prePromoText, offerDetail.prePromoText) && Intrinsics.areEqual(this.error, offerDetail.error);
    }

    public final Double getEffectiveAmount() {
        return this.effectiveAmount;
    }

    public final Error getError() {
        return this.error;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final Double getOriginalAmount() {
        return this.originalAmount;
    }

    public final Double getPayableAmount() {
        return this.payableAmount;
    }

    public final String getPrePromoText() {
        return this.prePromoText;
    }

    public final UnifiedGratifications getUnifiedGratifications() {
        return this.unifiedGratifications;
    }

    public int hashCode() {
        Double d10 = this.effectiveAmount;
        int iHashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        List<Item> list = this.items;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Double d11 = this.originalAmount;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.payableAmount;
        int iHashCode4 = (iHashCode3 + (d12 == null ? 0 : d12.hashCode())) * 31;
        UnifiedGratifications unifiedGratifications = this.unifiedGratifications;
        int iHashCode5 = (iHashCode4 + (unifiedGratifications == null ? 0 : unifiedGratifications.hashCode())) * 31;
        String str = this.prePromoText;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Error error = this.error;
        return iHashCode6 + (error != null ? error.hashCode() : 0);
    }

    public String toString() {
        return "OfferDetail(effectiveAmount=" + this.effectiveAmount + ", items=" + this.items + ", originalAmount=" + this.originalAmount + ", payableAmount=" + this.payableAmount + ", unifiedGratifications=" + this.unifiedGratifications + ", prePromoText=" + this.prePromoText + ", error=" + this.error + ")";
    }
}
