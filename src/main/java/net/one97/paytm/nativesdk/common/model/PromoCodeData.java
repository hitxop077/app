package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PromoCodeData extends BaseDataModel {

    @SerializedName("promoCode")
    private String promoCode;

    @SerializedName("promoCodeMsg")
    private String promoCodeMsg;

    @SerializedName("promoCodeTypeName")
    private String promoCodeTypeName;

    @SerializedName("promoCodeValid")
    private String promoCodeValid;

    @SerializedName("promoMsg")
    private String promoMsg;

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getPromoCodeMsg() {
        return this.promoCodeMsg;
    }

    public String getPromoCodeTypeName() {
        return this.promoCodeTypeName;
    }

    public String getPromoCodeValid() {
        return this.promoCodeValid;
    }

    public String getPromoMsg() {
        return this.promoMsg;
    }

    public void setPromoCode(String str) {
        this.promoCode = str;
    }

    public void setPromoCodeMsg(String str) {
        this.promoCodeMsg = str;
    }

    public void setPromoCodeTypeName(String str) {
        this.promoCodeTypeName = str;
    }

    public void setPromoCodeValid(String str) {
        this.promoCodeValid = str;
    }

    public void setPromoMsg(String str) {
        this.promoMsg = str;
    }
}
