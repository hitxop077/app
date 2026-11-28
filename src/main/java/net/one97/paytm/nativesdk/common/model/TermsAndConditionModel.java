package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TermsAndConditionModel extends BaseDataModel {

    @SerializedName("promocode")
    private String promocode;

    @SerializedName("siteId")
    private int siteId;

    @SerializedName("terms")
    private String terms;

    @SerializedName("termsTitle")
    private String termsTitle;

    public String getPromocode() {
        return this.promocode;
    }

    public int getSiteId() {
        return this.siteId;
    }

    public String getTerms() {
        return this.terms;
    }

    public String getTermsTitle() {
        return this.termsTitle;
    }

    public void setPromocode(String str) {
        this.promocode = str;
    }

    public void setSiteId(int i10) {
        this.siteId = i10;
    }

    public void setTerms(String str) {
        this.terms = str;
    }

    public void setTermsTitle(String str) {
        this.termsTitle = str;
    }
}
