package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SimplifiedPaymentsOffer {

    @SerializedName("applyAvailablePromo")
    private String applyAvailablePromo;

    @SerializedName("cartDetails")
    private Object cartDetails;

    @SerializedName("promoAmount")
    private String promoAmount;

    @SerializedName("promoCode")
    private String promoCode;

    @SerializedName("validatePromo")
    private String validatePromo;

    public String getApplyAvailablePromo() {
        return this.applyAvailablePromo;
    }

    public Object getCartDetails() {
        return this.cartDetails;
    }

    public String getPromoAmount() {
        return this.promoAmount;
    }

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getValidatePromo() {
        return this.validatePromo;
    }

    public void setApplyAvailablePromo(String str) {
        this.applyAvailablePromo = str;
    }

    public void setCartDetails(Object obj) {
        this.cartDetails = obj;
    }

    public void setPromoAmount(String str) {
        this.promoAmount = str;
    }

    public void setPromoCode(String str) {
        this.promoCode = str;
    }

    public void setValidatePromo(String str) {
        this.validatePromo = str;
    }
}
