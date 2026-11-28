package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class EmiFilters extends BaseDataModel {

    @SerializedName(SDKConstants.KEY_BANK_CODE)
    private String bankCode;

    @SerializedName("cardType")
    private String cardType;

    public EmiFilters(String str, String str2) {
        this.bankCode = str;
        this.cardType = str2;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getCardType() {
        return this.cardType;
    }
}
