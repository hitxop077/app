package Ej;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.pluginupi.common.model.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class N1vNRFSd extends SFMiYa {
    private String aotp;

    @SerializedName("atmPin")
    private String atmPin;

    @SerializedName("bioAuthCred")
    private String bioAuthCred;

    @SerializedName("cardDigits")
    private String cardDigits;

    @SerializedName(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private String expiryDate;

    @SerializedName("mpin")
    private String mpin;

    @SerializedName("newMpin")
    private String newMpin;

    @SerializedName("oldMpin")
    private String oldMpin;

    @SerializedName("otp")
    private String otp;

    public String getAotp() {
        return this.aotp;
    }

    public String getAtmPin() {
        return this.atmPin;
    }

    public String getBioAuthCred() {
        return this.bioAuthCred;
    }

    public String getCardDigits() {
        return this.cardDigits;
    }

    public String getExpiryDate() {
        return this.expiryDate;
    }

    public String getMpin() {
        return this.mpin;
    }

    public String getNewMpin() {
        return this.newMpin;
    }

    public String getOldMpin() {
        return this.oldMpin;
    }

    public String getOtp() {
        return this.otp;
    }

    public void setAotp(String str) {
        this.aotp = str;
    }

    public void setAtmPin(String str) {
        this.atmPin = str;
    }

    public void setBioAuthCred(String str) {
        this.bioAuthCred = str;
    }

    public void setCardDigits(String str) {
        this.cardDigits = str;
    }

    public void setExpiryDate(String str) {
        this.expiryDate = str;
    }

    public void setMpin(String str) {
        this.mpin = str;
    }

    public void setNewMpin(String str) {
        this.newMpin = str;
    }

    public void setOldMpin(String str) {
        this.oldMpin = str;
    }

    public void setOtp(String str) {
        this.otp = str;
    }

    public void setExpiryDate(String str, String str2) {
        this.expiryDate = str + str2;
    }
}
