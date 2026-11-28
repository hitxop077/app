package net.one97.paytm.nativesdk.common.view.bankOffersNew.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JW\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", "", "benefitText", "", "bankLogo", "offerDescription", "offerTncUrl", "offerTncTitle", "additionalBankOffers", "", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getBenefitText", "()Ljava/lang/String;", "setBenefitText", "(Ljava/lang/String;)V", "getBankLogo", "setBankLogo", "getOfferDescription", "setOfferDescription", "getOfferTncUrl", "setOfferTncUrl", "getOfferTncTitle", "setOfferTncTitle", "getAdditionalBankOffers", "()Ljava/util/List;", "setAdditionalBankOffers", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDetails {
    public static final int $stable = 8;
    private List<? extends PaymentOffer> additionalBankOffers;
    private String bankLogo;
    private String benefitText;
    private String offerDescription;
    private String offerTncTitle;
    private String offerTncUrl;

    public OfferDetails(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, null, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferDetails copy$default(OfferDetails offerDetails, String str, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = offerDetails.benefitText;
        }
        if ((i10 & 2) != 0) {
            str2 = offerDetails.bankLogo;
        }
        if ((i10 & 4) != 0) {
            str3 = offerDetails.offerDescription;
        }
        if ((i10 & 8) != 0) {
            str4 = offerDetails.offerTncUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = offerDetails.offerTncTitle;
        }
        if ((i10 & 32) != 0) {
            list = offerDetails.additionalBankOffers;
        }
        String str6 = str5;
        List list2 = list;
        return offerDetails.copy(str, str2, str3, str4, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBenefitText() {
        return this.benefitText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBankLogo() {
        return this.bankLogo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfferDescription() {
        return this.offerDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOfferTncUrl() {
        return this.offerTncUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOfferTncTitle() {
        return this.offerTncTitle;
    }

    public final List<PaymentOffer> component6() {
        return this.additionalBankOffers;
    }

    public final OfferDetails copy(String benefitText, String bankLogo, String offerDescription, String offerTncUrl, String offerTncTitle, List<? extends PaymentOffer> additionalBankOffers) {
        return new OfferDetails(benefitText, bankLogo, offerDescription, offerTncUrl, offerTncTitle, additionalBankOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetails)) {
            return false;
        }
        OfferDetails offerDetails = (OfferDetails) other;
        return Intrinsics.areEqual(this.benefitText, offerDetails.benefitText) && Intrinsics.areEqual(this.bankLogo, offerDetails.bankLogo) && Intrinsics.areEqual(this.offerDescription, offerDetails.offerDescription) && Intrinsics.areEqual(this.offerTncUrl, offerDetails.offerTncUrl) && Intrinsics.areEqual(this.offerTncTitle, offerDetails.offerTncTitle) && Intrinsics.areEqual(this.additionalBankOffers, offerDetails.additionalBankOffers);
    }

    public final List<PaymentOffer> getAdditionalBankOffers() {
        return this.additionalBankOffers;
    }

    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final String getBenefitText() {
        return this.benefitText;
    }

    public final String getOfferDescription() {
        return this.offerDescription;
    }

    public final String getOfferTncTitle() {
        return this.offerTncTitle;
    }

    public final String getOfferTncUrl() {
        return this.offerTncUrl;
    }

    public int hashCode() {
        String str = this.benefitText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bankLogo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.offerTncUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.offerTncTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<? extends PaymentOffer> list = this.additionalBankOffers;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final void setAdditionalBankOffers(List<? extends PaymentOffer> list) {
        this.additionalBankOffers = list;
    }

    public final void setBankLogo(String str) {
        this.bankLogo = str;
    }

    public final void setBenefitText(String str) {
        this.benefitText = str;
    }

    public final void setOfferDescription(String str) {
        this.offerDescription = str;
    }

    public final void setOfferTncTitle(String str) {
        this.offerTncTitle = str;
    }

    public final void setOfferTncUrl(String str) {
        this.offerTncUrl = str;
    }

    public String toString() {
        return "OfferDetails(benefitText=" + this.benefitText + ", bankLogo=" + this.bankLogo + ", offerDescription=" + this.offerDescription + ", offerTncUrl=" + this.offerTncUrl + ", offerTncTitle=" + this.offerTncTitle + ", additionalBankOffers=" + this.additionalBankOffers + ")";
    }

    public OfferDetails(String str, String str2, String str3, String str4, String str5, List<? extends PaymentOffer> list) {
        this.benefitText = str;
        this.bankLogo = str2;
        this.offerDescription = str3;
        this.offerTncUrl = str4;
        this.offerTncTitle = str5;
        this.additionalBankOffers = list;
    }

    public /* synthetic */ OfferDetails(String str, String str2, String str3, String str4, String str5, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i10 & 32) != 0 ? null : list);
    }
}
