package net.one97.paytm.nativesdk.common.model;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentOfferDetailsV2 extends BaseDataModel {
    private Double effectivePromoDeduction;
    private Double effectivePromoSaving;
    private String payText;
    private String prePromoText;
    private String promoCode;
    private Object promoContext;
    private boolean promoVisibility;
    private String promotext;
    private int responseCode;
    private Object savings;
    private int status;
    private String tncUrl;
    private String verificationCode;

    public Double getEffectivePromoDeduction() {
        return this.effectivePromoDeduction;
    }

    public Double getEffectivePromoSaving() {
        return this.effectivePromoSaving;
    }

    public String getPayText() {
        return this.payText;
    }

    public String getPrePromoText() {
        return this.prePromoText;
    }

    public Object getPromoContext() {
        return this.promoContext;
    }

    public String getPromocode() {
        return this.promoCode;
    }

    public String getPromotext() {
        return this.promotext;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public Object getSavings() {
        return this.savings;
    }

    public int getStatus() {
        return this.status;
    }

    public String getTncUrl() {
        return this.tncUrl;
    }

    public String getVerificationCode() {
        return this.verificationCode;
    }

    public boolean isPromoVisibility() {
        return this.promoVisibility;
    }

    public void setEffectivePromoDeduction(Double d10) {
        this.effectivePromoDeduction = d10;
    }

    public void setEffectivePromoSaving(Double d10) {
        this.effectivePromoSaving = d10;
    }

    public void setPayText(String str) {
        this.payText = str;
    }

    public void setPrePromoText(String str) {
        this.prePromoText = str;
    }

    public void setPromoContext(Object obj) {
        this.promoContext = obj;
    }

    public void setPromoVisibility(boolean z10) {
        this.promoVisibility = z10;
    }

    public void setPromocode(String str) {
        this.promoCode = str;
    }

    public void setPromotext(String str) {
        this.promotext = str;
    }

    public void setResponseCode(int i10) {
        this.responseCode = i10;
    }

    public void setSavings(Object obj) {
        this.savings = obj;
    }

    public void setStatus(int i10) {
        this.status = i10;
    }

    public void setTncUrl(String str) {
        this.tncUrl = str;
    }

    public void setVerificationCode(String str) {
        this.verificationCode = str;
    }
}
