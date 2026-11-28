package net.one97.paytm.nativesdk.Utils;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CardData extends BaseDataModel {

    @SerializedName("amount")
    private Double amount;

    @SerializedName(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private String expiryDate;

    @SerializedName("firstSixDigit")
    private String firstSixDigit;

    @SerializedName("lastFourDigit")
    private String lastFourDigit;

    public CardData() {
    }

    public Double getAmount() {
        return this.amount;
    }

    public String getExpiryDate() {
        return "";
    }

    public String getFirstSixDigit() {
        return this.firstSixDigit;
    }

    public String getLastFourDigit() {
        return this.lastFourDigit;
    }

    public void setAmount(Double d10) {
        this.amount = d10;
    }

    public void setExpiryDate(String str) {
        this.expiryDate = str;
    }

    public void setFirstSixDigit(String str) {
        this.firstSixDigit = str;
    }

    public void setLastFourDigit(String str) {
        this.lastFourDigit = str;
    }

    public CardData(String str, String str2, String str3) {
        this.expiryDate = str3;
        this.firstSixDigit = str;
        this.lastFourDigit = str2;
    }
}
