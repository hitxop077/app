package net.one97.paytm.nativesdk.orflow.promo.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/OfferDetailModel;", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "terms", "", "promocode", "termsTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTerms", "()Ljava/lang/String;", "setTerms", "(Ljava/lang/String;)V", "getPromocode", "setPromocode", "getTermsTitle", "setTermsTitle", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OfferDetailModel extends BaseDataModel {
    public static final int $stable = 8;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("terms")
    private String terms;

    @SerializedName("termsTitle")
    private String termsTitle;

    public OfferDetailModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ OfferDetailModel copy$default(OfferDetailModel offerDetailModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = offerDetailModel.terms;
        }
        if ((i10 & 2) != 0) {
            str2 = offerDetailModel.promocode;
        }
        if ((i10 & 4) != 0) {
            str3 = offerDetailModel.termsTitle;
        }
        return offerDetailModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPromocode() {
        return this.promocode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public final OfferDetailModel copy(String terms, String promocode, String termsTitle) {
        return new OfferDetailModel(terms, promocode, termsTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDetailModel)) {
            return false;
        }
        OfferDetailModel offerDetailModel = (OfferDetailModel) other;
        return Intrinsics.areEqual(this.terms, offerDetailModel.terms) && Intrinsics.areEqual(this.promocode, offerDetailModel.promocode) && Intrinsics.areEqual(this.termsTitle, offerDetailModel.termsTitle);
    }

    public final String getPromocode() {
        return this.promocode;
    }

    public final String getTerms() {
        return this.terms;
    }

    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public int hashCode() {
        String str = this.terms;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promocode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.termsTitle;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setPromocode(String str) {
        this.promocode = str;
    }

    public final void setTerms(String str) {
        this.terms = str;
    }

    public final void setTermsTitle(String str) {
        this.termsTitle = str;
    }

    public String toString() {
        return "OfferDetailModel(terms=" + this.terms + ", promocode=" + this.promocode + ", termsTitle=" + this.termsTitle + ")";
    }

    public /* synthetic */ OfferDetailModel(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public OfferDetailModel(String str, String str2, String str3) {
        this.terms = str;
        this.promocode = str2;
        this.termsTitle = str3;
    }
}
