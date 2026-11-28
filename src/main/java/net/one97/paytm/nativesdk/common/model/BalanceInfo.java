package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BalanceInfo extends BaseDataModel {

    @SerializedName("accountBalance")
    private AccountBalance accountBalance;

    @SerializedName("investmentTnCUrl")
    private String investmentTnCUrl;

    @SerializedName("isRedemptionAllowed")
    private Boolean isRedemptionAllowed = Boolean.FALSE;

    @SerializedName("maxTransactionAmount")
    private AccountBalance maxTransactionAmount;

    @SerializedName("minTransactionAmount")
    private AccountBalance minTransactionAmount;

    @SerializedName("partnerBankBalances")
    private ArrayList<net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body.PartnerBankBalances> partnerBankBalances;

    @SerializedName("payerAccountExists")
    private String payerAccountExists;

    @SerializedName("redeemableInvestmentBalance")
    private double redeemableInvestmentBalance;

    @SerializedName("subWalletDetails")
    private ArrayList<SubWalletDetail> subWalletDetails;

    public AccountBalance getAccountBalance() {
        return this.accountBalance;
    }

    public String getInvestmentTnCUrl() {
        return this.investmentTnCUrl;
    }

    public AccountBalance getMaxTransactionAmount() {
        return this.maxTransactionAmount;
    }

    public AccountBalance getMinTransactionAmount() {
        return this.minTransactionAmount;
    }

    public ArrayList<net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body.PartnerBankBalances> getPartnerBankBalances() {
        return this.partnerBankBalances;
    }

    public String getPayerAccountExists() {
        return this.payerAccountExists;
    }

    public double getRedeemableInvestmentBalance() {
        return this.redeemableInvestmentBalance;
    }

    public Boolean getRedemptionAllowed() {
        return this.isRedemptionAllowed;
    }

    public ArrayList<SubWalletDetail> getSubWalletDetails() {
        return this.subWalletDetails;
    }

    public void setAccountBalance(AccountBalance accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void setInvestmentTnCUrl(String str) {
        this.investmentTnCUrl = str;
    }

    public void setMaxTransactionAmount(AccountBalance accountBalance) {
        this.maxTransactionAmount = accountBalance;
    }

    public void setMinTransactionAmount(AccountBalance accountBalance) {
        this.minTransactionAmount = accountBalance;
    }

    public void setPartnerBankBalances(ArrayList<net.one97.paytm.nativesdk.paymethods.model.fetchBalance.Body.PartnerBankBalances> arrayList) {
        this.partnerBankBalances = arrayList;
    }

    public void setPayerAccountExists(String str) {
        this.payerAccountExists = str;
    }

    public void setRedeemableInvestmentBalance(double d10) {
        this.redeemableInvestmentBalance = d10;
    }

    public void setRedemptionAllowed(Boolean bool) {
        this.isRedemptionAllowed = bool;
    }

    public void setSubWalletDetails(ArrayList<SubWalletDetail> arrayList) {
        this.subWalletDetails = arrayList;
    }

    public String toString() {
        return "ClassPojo [accountBalance = " + this.accountBalance + ", payerAccountExists = " + this.payerAccountExists + "]";
    }
}
