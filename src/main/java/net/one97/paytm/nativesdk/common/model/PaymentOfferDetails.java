package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaymentOfferDetails extends BaseDataModel {

    @SerializedName("cashbackAmount")
    private String cashbackAmount;

    @SerializedName("instantDiscount")
    private String instantDiscount;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName("promoVisibility")
    private String promoVisibility;

    @SerializedName("promocodeApplied")
    private String promocodeApplied;

    @SerializedName(SFMiYa.PROMOTEXT)
    private String promotext;

    private boolean isPromoVisible() {
        return !TextUtils.isEmpty(this.promoVisibility) && "true".equalsIgnoreCase(this.promoVisibility.toLowerCase());
    }

    public String getCashbackAmount() {
        return this.cashbackAmount;
    }

    public String getInstantDiscount() {
        return this.instantDiscount;
    }

    public String getPayMethod() {
        return this.payMethod;
    }

    public String getPromoText() {
        return this.promotext;
    }

    public String getPromoVisibility() {
        return this.promoVisibility;
    }

    public String getPromocodeApplied() {
        return this.promocodeApplied;
    }

    public void setCashbackAmount(String str) {
        this.cashbackAmount = str;
    }

    public void setInstantDiscount(String str) {
        this.instantDiscount = str;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public void setPromoText(String str) {
        this.promotext = str;
    }

    public void setPromoVisibility(String str) {
        this.promoVisibility = str;
    }

    public void setPromocodeApplied(String str) {
        this.promocodeApplied = str;
    }
}
