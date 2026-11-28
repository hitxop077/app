package net.one97.paytm.nativesdk.aio.emi_subvention.models;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BankDetail implements Serializable {

    @SerializedName("issuingBank")
    @Expose
    private String bankCode;

    @SerializedName(alternate = {"bankLogo"}, value = "bankLogoUrl")
    @Expose
    private String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    @Expose
    private String bankName;

    @SerializedName("cardDetails")
    @Expose
    private CardType cardType;

    @SerializedName("subventionTypes")
    private List<String> subventionTypes;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public String getBankName() {
        return TextUtils.isEmpty(this.bankName) ? this.bankCode : this.bankName;
    }

    public CardType getCardType() {
        return this.cardType;
    }

    public List<String> getSubventionTypes() {
        return this.subventionTypes;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBankLogoUrl(String str) {
        this.bankLogoUrl = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setCardType(CardType cardType) {
        this.cardType = cardType;
    }

    public void setSubventionTypes(List<String> list) {
        this.subventionTypes = list;
    }
}
