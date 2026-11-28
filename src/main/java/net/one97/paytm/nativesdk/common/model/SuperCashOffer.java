package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer;", "", "fetchSuperCashOffers", "", "superCashPayModes", "", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$PayModeOffer;", "<init>", "(ZLjava/util/List;)V", "getFetchSuperCashOffers", "()Z", "getSuperCashPayModes", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "PayModeOffer", SFMiYa.ADWORKS_WEBVIEW_NAME, "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SuperCashOffer {
    public static final int $stable = 8;

    @SerializedName("fetchSupercashOffers")
    private final boolean fetchSuperCashOffers;

    @SerializedName("supercashPayModes")
    private final List<PayModeOffer> superCashPayModes;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "id", "", "campaign", "", "tnc", "offerTitle", "displayText", "shortDescription", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getCampaign", "()Ljava/lang/String;", "getTnc", "getOfferTitle", "getDisplayText", "getShortDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Offer extends BaseDataModel {
        public static final int $stable = 0;

        @SerializedName("campaign")
        private final String campaign;

        @SerializedName("display_text")
        private final String displayText;

        @SerializedName("id")
        private final int id;

        @SerializedName("offer_title")
        private final String offerTitle;

        @SerializedName("short_description")
        private final String shortDescription;

        @SerializedName("tnc")
        private final String tnc;

        public Offer(int i10, String campaign, String tnc, String offerTitle, String displayText, String shortDescription) {
            Intrinsics.checkNotNullParameter(campaign, "campaign");
            Intrinsics.checkNotNullParameter(tnc, "tnc");
            Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
            this.id = i10;
            this.campaign = campaign;
            this.tnc = tnc;
            this.offerTitle = offerTitle;
            this.displayText = displayText;
            this.shortDescription = shortDescription;
        }

        public static /* synthetic */ Offer copy$default(Offer offer, int i10, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = offer.id;
            }
            if ((i11 & 2) != 0) {
                str = offer.campaign;
            }
            if ((i11 & 4) != 0) {
                str2 = offer.tnc;
            }
            if ((i11 & 8) != 0) {
                str3 = offer.offerTitle;
            }
            if ((i11 & 16) != 0) {
                str4 = offer.displayText;
            }
            if ((i11 & 32) != 0) {
                str5 = offer.shortDescription;
            }
            String str6 = str4;
            String str7 = str5;
            return offer.copy(i10, str, str2, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCampaign() {
            return this.campaign;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTnc() {
            return this.tnc;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOfferTitle() {
            return this.offerTitle;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getShortDescription() {
            return this.shortDescription;
        }

        public final Offer copy(int id2, String campaign, String tnc, String offerTitle, String displayText, String shortDescription) {
            Intrinsics.checkNotNullParameter(campaign, "campaign");
            Intrinsics.checkNotNullParameter(tnc, "tnc");
            Intrinsics.checkNotNullParameter(offerTitle, "offerTitle");
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            Intrinsics.checkNotNullParameter(shortDescription, "shortDescription");
            return new Offer(id2, campaign, tnc, offerTitle, displayText, shortDescription);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return this.id == offer.id && Intrinsics.areEqual(this.campaign, offer.campaign) && Intrinsics.areEqual(this.tnc, offer.tnc) && Intrinsics.areEqual(this.offerTitle, offer.offerTitle) && Intrinsics.areEqual(this.displayText, offer.displayText) && Intrinsics.areEqual(this.shortDescription, offer.shortDescription);
        }

        public final String getCampaign() {
            return this.campaign;
        }

        public final String getDisplayText() {
            return this.displayText;
        }

        public final int getId() {
            return this.id;
        }

        public final String getOfferTitle() {
            return this.offerTitle;
        }

        public final String getShortDescription() {
            return this.shortDescription;
        }

        public final String getTnc() {
            return this.tnc;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.id) * 31) + this.campaign.hashCode()) * 31) + this.tnc.hashCode()) * 31) + this.offerTitle.hashCode()) * 31) + this.displayText.hashCode()) * 31) + this.shortDescription.hashCode();
        }

        public String toString() {
            return "Offer(id=" + this.id + ", campaign=" + this.campaign + ", tnc=" + this.tnc + ", offerTitle=" + this.offerTitle + ", displayText=" + this.displayText + ", shortDescription=" + this.shortDescription + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$PayModeOffer;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "payMode", "", SFMiYa.INTENT_OFFER_LIST, "", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPayMode", "()Ljava/lang/String;", "getOffers", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PayModeOffer extends BaseDataModel {
        public static final int $stable = 8;

        @SerializedName(SFMiYa.INTENT_OFFER_LIST)
        private final List<Offer> offers;

        @SerializedName(SDKConstants.KEY_PAYMODE)
        private final String payMode;

        public PayModeOffer(String payMode, List<Offer> list) {
            Intrinsics.checkNotNullParameter(payMode, "payMode");
            this.payMode = payMode;
            this.offers = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PayModeOffer copy$default(PayModeOffer payModeOffer, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = payModeOffer.payMode;
            }
            if ((i10 & 2) != 0) {
                list = payModeOffer.offers;
            }
            return payModeOffer.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPayMode() {
            return this.payMode;
        }

        public final List<Offer> component2() {
            return this.offers;
        }

        public final PayModeOffer copy(String payMode, List<Offer> offers) {
            Intrinsics.checkNotNullParameter(payMode, "payMode");
            return new PayModeOffer(payMode, offers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PayModeOffer)) {
                return false;
            }
            PayModeOffer payModeOffer = (PayModeOffer) other;
            return Intrinsics.areEqual(this.payMode, payModeOffer.payMode) && Intrinsics.areEqual(this.offers, payModeOffer.offers);
        }

        public final List<Offer> getOffers() {
            return this.offers;
        }

        public final String getPayMode() {
            return this.payMode;
        }

        public int hashCode() {
            int iHashCode = this.payMode.hashCode() * 31;
            List<Offer> list = this.offers;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "PayModeOffer(payMode=" + this.payMode + ", offers=" + this.offers + ")";
        }
    }

    public SuperCashOffer(boolean z10, List<PayModeOffer> list) {
        this.fetchSuperCashOffers = z10;
        this.superCashPayModes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SuperCashOffer copy$default(SuperCashOffer superCashOffer, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = superCashOffer.fetchSuperCashOffers;
        }
        if ((i10 & 2) != 0) {
            list = superCashOffer.superCashPayModes;
        }
        return superCashOffer.copy(z10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getFetchSuperCashOffers() {
        return this.fetchSuperCashOffers;
    }

    public final List<PayModeOffer> component2() {
        return this.superCashPayModes;
    }

    public final SuperCashOffer copy(boolean fetchSuperCashOffers, List<PayModeOffer> superCashPayModes) {
        return new SuperCashOffer(fetchSuperCashOffers, superCashPayModes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuperCashOffer)) {
            return false;
        }
        SuperCashOffer superCashOffer = (SuperCashOffer) other;
        return this.fetchSuperCashOffers == superCashOffer.fetchSuperCashOffers && Intrinsics.areEqual(this.superCashPayModes, superCashOffer.superCashPayModes);
    }

    public final boolean getFetchSuperCashOffers() {
        return this.fetchSuperCashOffers;
    }

    public final List<PayModeOffer> getSuperCashPayModes() {
        return this.superCashPayModes;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.fetchSuperCashOffers) * 31;
        List<PayModeOffer> list = this.superCashPayModes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "SuperCashOffer(fetchSuperCashOffers=" + this.fetchSuperCashOffers + ", superCashPayModes=" + this.superCashPayModes + ")";
    }
}
