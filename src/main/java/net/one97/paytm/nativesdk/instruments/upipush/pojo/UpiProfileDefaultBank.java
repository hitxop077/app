package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiProfileDefaultBank implements Serializable {

    @SerializedName("defaultCredit")
    private BankAccountDetails.BankAccount creditBank;

    @SerializedName("defaultDebit")
    private BankAccountDetails.BankAccount debitBank;
    private boolean isDefaultInstrunment;

    @SerializedName("isPrimary")
    private boolean isPrimary;
    private IsDisabled isUpiDisable;
    private IsDisabled isUpiOptionDisable;

    @SerializedName("pspName")
    private String pspName;

    @SerializedName("name")
    private String virtualAddress;

    public BankAccountDetails.BankAccount getCreditBank() {
        return this.creditBank;
    }

    public BankAccountDetails.BankAccount getDebitBank() {
        return this.debitBank;
    }

    public IsDisabled getIsUpiDisable() {
        return this.isUpiDisable;
    }

    public IsDisabled getIsUpiOptionDisable() {
        return this.isUpiOptionDisable;
    }

    public String getPspName() {
        return this.pspName;
    }

    public String getVirtualAddress() {
        return this.virtualAddress;
    }

    public boolean isDefaultInstrunment() {
        return this.isDefaultInstrunment;
    }

    public boolean isPrimary() {
        return this.isPrimary;
    }

    public void setCreditBank(BankAccountDetails.BankAccount bankAccount) {
        this.creditBank = bankAccount;
    }

    public void setDebitBank(BankAccountDetails.BankAccount bankAccount) {
        this.debitBank = bankAccount;
    }

    public void setDefaultInstrunment(boolean z10) {
        this.isDefaultInstrunment = z10;
    }

    public void setIsUpiDisable(IsDisabled isDisabled) {
        this.isUpiDisable = isDisabled;
    }

    public void setIsUpiOptionDisable(IsDisabled isDisabled) {
        this.isUpiOptionDisable = isDisabled;
    }

    public void setPrimary(boolean z10) {
        this.isPrimary = z10;
    }

    public void setPspName(String str) {
        this.pspName = str;
    }

    public void setVirtualAddress(String str) {
        this.virtualAddress = str;
    }
}
