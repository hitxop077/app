package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRPromoCodeTerms;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "terms", "", "termsTitle", "promoCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTerms", "()Ljava/lang/String;", "setTerms", "(Ljava/lang/String;)V", "getTermsTitle", "setTermsTitle", "getPromoCode", "setPromoCode", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRPromoCodeTerms extends IJRPaytmDataModel {

    @SerializedName("promocode")
    private String promoCode;

    @SerializedName("terms")
    private String terms;

    @SerializedName("termsTitle")
    private String termsTitle;

    public CJRPromoCodeTerms() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CJRPromoCodeTerms copy$default(CJRPromoCodeTerms cJRPromoCodeTerms, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRPromoCodeTerms.terms;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRPromoCodeTerms.termsTitle;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRPromoCodeTerms.promoCode;
        }
        return cJRPromoCodeTerms.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTerms() {
        return this.terms;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTermsTitle() {
        return this.termsTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPromoCode() {
        return this.promoCode;
    }

    public final CJRPromoCodeTerms copy(String terms, String termsTitle, String promoCode) {
        return new CJRPromoCodeTerms(terms, termsTitle, promoCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRPromoCodeTerms)) {
            return false;
        }
        CJRPromoCodeTerms cJRPromoCodeTerms = (CJRPromoCodeTerms) other;
        return Intrinsics.areEqual(this.terms, cJRPromoCodeTerms.terms) && Intrinsics.areEqual(this.termsTitle, cJRPromoCodeTerms.termsTitle) && Intrinsics.areEqual(this.promoCode, cJRPromoCodeTerms.promoCode);
    }

    public final String getPromoCode() {
        return this.promoCode;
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
        String str2 = this.termsTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promoCode;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setPromoCode(String str) {
        this.promoCode = str;
    }

    public final void setTerms(String str) {
        this.terms = str;
    }

    public final void setTermsTitle(String str) {
        this.termsTitle = str;
    }

    public String toString() {
        return "CJRPromoCodeTerms(terms=" + this.terms + ", termsTitle=" + this.termsTitle + ", promoCode=" + this.promoCode + ")";
    }

    public /* synthetic */ CJRPromoCodeTerms(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public CJRPromoCodeTerms(String str, String str2, String str3) {
        this.terms = str;
        this.termsTitle = str2;
        this.promoCode = str3;
    }
}
