package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CardDetails extends BaseDataModel {

    @SerializedName("bin")
    private String bin;

    @SerializedName("cardHash")
    private String cardHash;

    @SerializedName("cardId")
    private String cardId;

    @SerializedName("cardType")
    private String cardType;

    @SerializedName("cvvLength")
    private String cvvLength;

    @SerializedName("cvvRequired")
    private boolean cvvRequired;

    @SerializedName("emiType")
    private String emiType;

    @SerializedName(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private String expiryDate;

    @SerializedName("firstEightDigit")
    private String firstEightDigit;

    @SerializedName("firstSixDigit")
    private String firstSixDigit;

    @SerializedName("lastFourDigit")
    private String lastFourDigit;

    @SerializedName("status")
    private String status;

    public String getBin() {
        return this.bin;
    }

    public String getCardHash() {
        return this.cardHash;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getCvvLength() {
        return this.cvvLength;
    }

    public String getEmiType() {
        return this.emiType;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public String getFirstEightDigit() {
        return this.firstEightDigit;
    }

    public String getFirstSixDigit() {
        return this.firstSixDigit;
    }

    public String getLastFourDigit() {
        return this.lastFourDigit;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isCvvRequired() {
        return this.cvvRequired;
    }

    public void setBin(String str) {
        this.bin = str;
    }

    public void setCardHash(String str) {
        this.cardHash = str;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setCvvLength(String str) {
        this.cvvLength = str;
    }

    public void setCvvRequired(boolean z10) {
        this.cvvRequired = z10;
    }

    public void setEmiType(String str) {
        this.emiType = str;
    }

    public void setExpiryDate(String str) {
        this.expiryDate = str;
    }

    public void setFirstEightDigit(String str) {
        this.firstEightDigit = str;
    }

    public void setFirstSixDigit(String str) {
        this.firstSixDigit = str;
    }

    public void setLastFourDigit(String str) {
        this.lastFourDigit = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "ClassPojo [cardId = " + this.cardId + ", status = " + this.status + ", expiryDate = " + this.expiryDate + ", lastFourDigit = " + this.lastFourDigit + ", cardType = " + this.cardType + ", firstSixDigit = " + this.firstSixDigit + "]";
    }
}
