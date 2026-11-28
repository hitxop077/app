package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetailsOuter;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", SDKConstants.KEY_EMI_OFFER_DETAILS, "Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetails;", SDKConstants.KEY_BANK_OFFER_DETAILS, "<init>", "(Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetails;Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetails;)V", "getEmiOfferDetails", "()Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetails;", "setEmiOfferDetails", "(Lnet/one97/paytm/nativesdk/aio/emi_subvention/models/OfferDetails;)V", "getBankOfferDetails", "setBankOfferDetails", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDetailsOuter extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_BANK_OFFER_DETAILS)
    private OfferDetails bankOfferDetails;

    @SerializedName(SDKConstants.KEY_EMI_OFFER_DETAILS)
    private OfferDetails emiOfferDetails;

    public OfferDetailsOuter() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OfferDetailsOuter copy$default(OfferDetailsOuter offerDetailsOuter, OfferDetails offerDetails, OfferDetails offerDetails2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            offerDetails = offerDetailsOuter.emiOfferDetails;
        }
        if ((i10 & 2) != 0) {
            offerDetails2 = offerDetailsOuter.bankOfferDetails;
        }
        return offerDetailsOuter.copy(offerDetails, offerDetails2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OfferDetails getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferDetails getBankOfferDetails() {
        return this.bankOfferDetails;
    }

    public final OfferDetailsOuter copy(OfferDetails emiOfferDetails, OfferDetails bankOfferDetails) {
        return new OfferDetailsOuter(emiOfferDetails, bankOfferDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetailsOuter)) {
            return false;
        }
        OfferDetailsOuter offerDetailsOuter = (OfferDetailsOuter) other;
        return Intrinsics.areEqual(this.emiOfferDetails, offerDetailsOuter.emiOfferDetails) && Intrinsics.areEqual(this.bankOfferDetails, offerDetailsOuter.bankOfferDetails);
    }

    public final OfferDetails getBankOfferDetails() {
        return this.bankOfferDetails;
    }

    public final OfferDetails getEmiOfferDetails() {
        return this.emiOfferDetails;
    }

    public int hashCode() {
        OfferDetails offerDetails = this.emiOfferDetails;
        int iHashCode = (offerDetails == null ? 0 : offerDetails.hashCode()) * 31;
        OfferDetails offerDetails2 = this.bankOfferDetails;
        return iHashCode + (offerDetails2 != null ? offerDetails2.hashCode() : 0);
    }

    public final void setBankOfferDetails(OfferDetails offerDetails) {
        this.bankOfferDetails = offerDetails;
    }

    public final void setEmiOfferDetails(OfferDetails offerDetails) {
        this.emiOfferDetails = offerDetails;
    }

    public String toString() {
        return "OfferDetailsOuter(emiOfferDetails=" + this.emiOfferDetails + ", bankOfferDetails=" + this.bankOfferDetails + ")";
    }

    public /* synthetic */ OfferDetailsOuter(OfferDetails offerDetails, OfferDetails offerDetails2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : offerDetails, (i10 & 2) != 0 ? null : offerDetails2);
    }

    public OfferDetailsOuter(OfferDetails offerDetails, OfferDetails offerDetails2) {
        this.emiOfferDetails = offerDetails;
        this.bankOfferDetails = offerDetails2;
    }
}
