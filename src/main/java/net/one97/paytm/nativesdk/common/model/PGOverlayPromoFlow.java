package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0002\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0004\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "isCarouselListViewDisable", "", "isPromoListingAutoPopup", "strikeThroughDisplayAmount", "", "offerAmount", "offerDisplayText", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStrikeThroughDisplayAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOfferAmount", "getOfferDisplayText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lnet/one97/paytm/nativesdk/common/model/PGOverlayPromoFlow;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PGOverlayPromoFlow extends BaseDataModel {
    public static final int $stable = 0;

    @SerializedName("isCarouselListViewDisable")
    private final Boolean isCarouselListViewDisable;

    @SerializedName("isPromoListingAutoPopup")
    private final Boolean isPromoListingAutoPopup;

    @SerializedName("offerAmount")
    private final Double offerAmount;

    @SerializedName("offerDisplayText")
    private final String offerDisplayText;

    @SerializedName("strikeThroughDisplayAmount")
    private final Double strikeThroughDisplayAmount;

    public PGOverlayPromoFlow(Boolean bool, Boolean bool2, Double d10, Double d11, String str) {
        this.isCarouselListViewDisable = bool;
        this.isPromoListingAutoPopup = bool2;
        this.strikeThroughDisplayAmount = d10;
        this.offerAmount = d11;
        this.offerDisplayText = str;
    }

    public static /* synthetic */ PGOverlayPromoFlow copy$default(PGOverlayPromoFlow pGOverlayPromoFlow, Boolean bool, Boolean bool2, Double d10, Double d11, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = pGOverlayPromoFlow.isCarouselListViewDisable;
        }
        if ((i10 & 2) != 0) {
            bool2 = pGOverlayPromoFlow.isPromoListingAutoPopup;
        }
        if ((i10 & 4) != 0) {
            d10 = pGOverlayPromoFlow.strikeThroughDisplayAmount;
        }
        if ((i10 & 8) != 0) {
            d11 = pGOverlayPromoFlow.offerAmount;
        }
        if ((i10 & 16) != 0) {
            str = pGOverlayPromoFlow.offerDisplayText;
        }
        String str2 = str;
        Double d12 = d10;
        return pGOverlayPromoFlow.copy(bool, bool2, d12, d11, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsCarouselListViewDisable() {
        return this.isCarouselListViewDisable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsPromoListingAutoPopup() {
        return this.isPromoListingAutoPopup;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getStrikeThroughDisplayAmount() {
        return this.strikeThroughDisplayAmount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getOfferAmount() {
        return this.offerAmount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferDisplayText() {
        return this.offerDisplayText;
    }

    public final PGOverlayPromoFlow copy(Boolean isCarouselListViewDisable, Boolean isPromoListingAutoPopup, Double strikeThroughDisplayAmount, Double offerAmount, String offerDisplayText) {
        return new PGOverlayPromoFlow(isCarouselListViewDisable, isPromoListingAutoPopup, strikeThroughDisplayAmount, offerAmount, offerDisplayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PGOverlayPromoFlow)) {
            return false;
        }
        PGOverlayPromoFlow pGOverlayPromoFlow = (PGOverlayPromoFlow) other;
        return Intrinsics.areEqual(this.isCarouselListViewDisable, pGOverlayPromoFlow.isCarouselListViewDisable) && Intrinsics.areEqual(this.isPromoListingAutoPopup, pGOverlayPromoFlow.isPromoListingAutoPopup) && Intrinsics.areEqual((Object) this.strikeThroughDisplayAmount, (Object) pGOverlayPromoFlow.strikeThroughDisplayAmount) && Intrinsics.areEqual((Object) this.offerAmount, (Object) pGOverlayPromoFlow.offerAmount) && Intrinsics.areEqual(this.offerDisplayText, pGOverlayPromoFlow.offerDisplayText);
    }

    public final Double getOfferAmount() {
        return this.offerAmount;
    }

    public final String getOfferDisplayText() {
        return this.offerDisplayText;
    }

    public final Double getStrikeThroughDisplayAmount() {
        return this.strikeThroughDisplayAmount;
    }

    public int hashCode() {
        Boolean bool = this.isCarouselListViewDisable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isPromoListingAutoPopup;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Double d10 = this.strikeThroughDisplayAmount;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.offerAmount;
        int iHashCode4 = (iHashCode3 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str = this.offerDisplayText;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final Boolean isCarouselListViewDisable() {
        return this.isCarouselListViewDisable;
    }

    public final Boolean isPromoListingAutoPopup() {
        return this.isPromoListingAutoPopup;
    }

    public String toString() {
        return "PGOverlayPromoFlow(isCarouselListViewDisable=" + this.isCarouselListViewDisable + ", isPromoListingAutoPopup=" + this.isPromoListingAutoPopup + ", strikeThroughDisplayAmount=" + this.strikeThroughDisplayAmount + ", offerAmount=" + this.offerAmount + ", offerDisplayText=" + this.offerDisplayText + ")";
    }
}
