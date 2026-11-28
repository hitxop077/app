package net.one97.paytm.common.entity.impsdatamodel;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.HashMap;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRefundAccountDetail implements IJRDataModel {

    @SerializedName("assetId")
    private String assetId;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String bankName;

    @SerializedName("holderName")
    private HashMap<String, String> holderName = new HashMap<>();

    @SerializedName("accountId")
    private String mAccountId;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    public String getAccountId() {
        return this.mAccountId;
    }

    public String getAssetId() {
        return this.assetId;
    }

    public String getBankName() {
        return this.bankName;
    }

    public HashMap<String, String> getHolderName() {
        return this.holderName;
    }

    public String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public void setAccountId(String str) {
        this.mAccountId = str;
    }

    public void setAssetId(String str) {
        this.assetId = str;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }
}
