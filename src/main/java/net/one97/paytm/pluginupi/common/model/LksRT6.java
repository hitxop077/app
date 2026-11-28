package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LksRT6 extends SFMiYa {

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private String balance;

    @SerializedName("defaultCredit")
    private JQAVH creditBank;

    @SerializedName("defaultDebit")
    private JQAVH debitBank;

    @SerializedName("defaultCreditAccRefId")
    private String defaultCreditAccRefId;

    @SerializedName("defaultDebitAccRefId")
    private String defaultDebitAccRefId;

    @SerializedName("isDefaultInstrunment")
    private boolean isDefaultInstrunment;

    @SerializedName("isPrimary")
    private boolean isPrimary;

    @SerializedName("isRequestInProgress")
    private boolean isRequestInProgress;

    @SerializedName("isUpiDisable")
    private NUIvmoc isUpiDisable;

    @SerializedName("isUpiOptionDisable")
    private NUIvmoc isUpiOptionDisable;
    private String lrn;
    private String paymentIdentifier;

    @SerializedName("paymentMode")
    private MY3jR paymentMode = MY3jR.UPI;

    @SerializedName("qrData")
    private String qrData;

    @SerializedName("name")
    private String virtualAddress;

    @SerializedName("vpaType")
    private String vpaType;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UPI,
        UPI_MPIN,
        UPI_LITE,
        UPI_CC,
        UPICIRCLE
    }

    public String getBalance() {
        return this.balance;
    }

    public JQAVH getCreditBank() {
        return this.creditBank;
    }

    public JQAVH getDebitBank() {
        return this.debitBank;
    }

    public String getDefaultCreditAccRefId() {
        return this.defaultCreditAccRefId;
    }

    public String getDefaultDebitAccRefId() {
        return this.defaultDebitAccRefId;
    }

    public NUIvmoc getIsUpiDisable() {
        return this.isUpiDisable;
    }

    public NUIvmoc getIsUpiOptionDisable() {
        return this.isUpiOptionDisable;
    }

    public String getLRN() {
        return this.lrn;
    }

    public String getPaymentIdentifier() {
        return this.paymentIdentifier;
    }

    public MY3jR getPaymentMode() {
        return this.paymentMode;
    }

    public String getQrData() {
        return this.qrData;
    }

    public String getVirtualAddress() {
        return this.virtualAddress;
    }

    public String getVpaType() {
        return this.vpaType;
    }

    public boolean isDefaultInstrunment() {
        return this.isDefaultInstrunment;
    }

    public boolean isPrimary() {
        return this.isPrimary;
    }

    public boolean isRequestInProgress() {
        return this.isRequestInProgress;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public void setCreditBank(JQAVH jqavh) {
        this.creditBank = jqavh;
    }

    public void setDebitBank(JQAVH jqavh) {
        this.debitBank = jqavh;
    }

    public void setDefaultInstrunment(boolean z10) {
        this.isDefaultInstrunment = z10;
    }

    public void setIsUpiDisable(NUIvmoc nUIvmoc) {
        this.isUpiDisable = nUIvmoc;
    }

    public void setIsUpiOptionDisable(NUIvmoc nUIvmoc) {
        this.isUpiOptionDisable = nUIvmoc;
    }

    public void setLRN(String str) {
        this.lrn = str;
    }

    public void setPaymentIdentifier(String str) {
        this.paymentIdentifier = str;
    }

    public void setPaymentMode(MY3jR mY3jR) {
        this.paymentMode = mY3jR;
    }

    public void setPrimary(boolean z10) {
        this.isPrimary = z10;
    }

    public void setQrData(String str) {
        this.qrData = str;
    }

    public void setRequestInProgress(boolean z10) {
        this.isRequestInProgress = z10;
    }

    public void setVirtualAddress(String str) {
        this.virtualAddress = str;
    }

    public void setVpaType(String str) {
        this.vpaType = str;
    }
}
