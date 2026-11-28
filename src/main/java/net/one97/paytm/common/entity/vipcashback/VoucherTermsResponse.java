package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\n¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/VoucherTermsResponse;", "Lnc/AAnYcst;", "<init>", "()V", "", "terms", "Ljava/lang/String;", "getTerms", "()Ljava/lang/String;", "setTerms", "(Ljava/lang/String;)V", "promocode", "getPromocode", "setPromocode", "siteId", "getSiteId", "setSiteId", "termsTitle", "getTermsTitle", "setTermsTitle", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoucherTermsResponse extends AAnYcst {
    public static final int $stable = 8;

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("siteId")
    private String siteId;

    @SerializedName("terms")
    private String terms;

    @SerializedName("termsTitle")
    private String termsTitle;

    public final String getPromocode() {
        return this.promocode;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final String getTerms() {
        return this.terms;
    }

    public final String getTermsTitle() {
        return this.termsTitle;
    }

    public final void setPromocode(String str) {
        this.promocode = str;
    }

    public final void setSiteId(String str) {
        this.siteId = str;
    }

    public final void setTerms(String str) {
        this.terms = str;
    }

    public final void setTermsTitle(String str) {
        this.termsTitle = str;
    }
}
