package net.one97.paytm.nativesdk.common.model.applyOffer;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/applyOffer/OfferDetails;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/common/model/applyOffer/Offer;", SDKConstants.KEY_BANK_OFFER_DETAILS, "", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/applyOffer/Offer;Ljava/util/List;)V", "getEmiOfferDetails", "()Lnet/one97/paytm/nativesdk/common/model/applyOffer/Offer;", "setEmiOfferDetails", "(Lnet/one97/paytm/nativesdk/common/model/applyOffer/Offer;)V", "getBankOfferDetails", "()Ljava/util/List;", "setBankOfferDetails", "(Ljava/util/List;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDetails extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
    private List<Offer> bankOfferDetails;

    @SerializedName(SDKConstants.KEY_EMI_OFFER_DETAILS)
    private Offer emiOfferDetails;

    public OfferDetails() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferDetails copy$default(OfferDetails offerDetails, Offer offer, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            offer = offerDetails.emiOfferDetails;
        }
        if ((i10 & 2) != 0) {
            list = offerDetails.bankOfferDetails;
        }
        return offerDetails.copy(offer, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Offer getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    public final List<Offer> component2() {
        return this.bankOfferDetails;
    }

    public final OfferDetails copy(Offer emiOfferDetails, List<Offer> bankOfferDetails) {
        return new OfferDetails(emiOfferDetails, bankOfferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetails)) {
            return false;
        }
        OfferDetails offerDetails = (OfferDetails) other;
        return Intrinsics.areEqual(this.emiOfferDetails, offerDetails.emiOfferDetails) && Intrinsics.areEqual(this.bankOfferDetails, offerDetails.bankOfferDetails);
    }

    public final List<Offer> getBankOfferDetails() {
        return this.bankOfferDetails;
    }

    public final Offer getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    public int hashCode() {
        Offer offer = this.emiOfferDetails;
        int iHashCode = (offer == null ? 0 : offer.hashCode()) * 31;
        List<Offer> list = this.bankOfferDetails;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setBankOfferDetails(List<Offer> list) {
        this.bankOfferDetails = list;
    }

    public final void setEmiOfferDetails(Offer offer) {
        this.emiOfferDetails = offer;
    }

    public String toString() {
        return "OfferDetails(emiOfferDetails=" + this.emiOfferDetails + ", bankOfferDetails=" + this.bankOfferDetails + ")";
    }

    public /* synthetic */ OfferDetails(Offer offer, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : offer, (i10 & 2) != 0 ? null : list);
    }

    public OfferDetails(Offer offer, List<Offer> list) {
        this.emiOfferDetails = offer;
        this.bankOfferDetails = list;
    }
}
