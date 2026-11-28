package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CardPaymentIntentData extends BaseDataModel {

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("bin6")
    private String bin6;

    @SerializedName("bin8")
    private String bin8;
    private transient String bin9;

    @SerializedName("cardHash")
    private String cardHash;

    @SerializedName(SDKConstants.FEE_RATE_CORPORATE_CARD_CHECK)
    private boolean corporateCard;
    private Boolean isUpiCreditLine;

    @SerializedName(SDKConstants.FEE_RATE_PREPAID_CARD_CHECK)
    private boolean prepaidCard;
    private transient String savedInstrumentId;

    public String getAccountType() {
        return this.accountType;
    }

    public String getBin6() {
        return this.bin6;
    }

    public String getBin8() {
        return this.bin8;
    }

    public String getBin9() {
        return this.bin9;
    }

    public String getCardHash() {
        return this.cardHash;
    }

    public String getSavedInstrumentId() {
        return this.savedInstrumentId;
    }

    public Boolean getUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public boolean isCorporateCard() {
        return this.corporateCard;
    }

    public boolean isPrepaidCard() {
        return this.prepaidCard;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setBin6(String str) {
        this.bin6 = str;
    }

    public void setBin8(String str) {
        this.bin8 = str;
    }

    public void setBin9(String str) {
        this.bin9 = str;
    }

    public void setCardHash(String str) {
        this.cardHash = str;
    }

    public void setCorporateCard(boolean z10) {
        this.corporateCard = z10;
    }

    public void setPrepaidCard(boolean z10) {
        this.prepaidCard = z10;
    }

    public void setSavedInstrumentId(String str) {
        this.savedInstrumentId = str;
    }

    public void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }
}
