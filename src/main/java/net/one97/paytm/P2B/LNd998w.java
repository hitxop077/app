package net.one97.paytm.P2B;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("addMoneyDestination")
    private String addMoneyDestination;

    @SerializedName("allowedBalance")
    private String allowedBalance;

    @SerializedName("currentbalance")
    private String currentbalance;

    @SerializedName("isLimitApplicable")
    private boolean isLimitApplicable;

    @SerializedName("limitBreachedType")
    private String limitBreachedType;

    @SerializedName("limitMessage")
    private String limitMessage;

    @SerializedName("maxTxnAmount")
    private String maxTxnAmount;

    @SerializedName("message")
    private String message;

    @SerializedName("response")
    private Object response;

    @SerializedName("trustFactor")
    private String trustFactor;

    @SerializedName("walletOperationType")
    private String walletOperationType;

    @SerializedName("walletRbiType")
    private String walletRbiType;

    public String getAddMoneyDestination() {
        return this.addMoneyDestination;
    }

    public String getAllowedBalance() {
        return this.allowedBalance;
    }

    public String getCurrentbalance() {
        return this.currentbalance;
    }

    public String getLimitBreachedType() {
        return this.limitBreachedType;
    }

    public String getLimitMessage() {
        return this.limitMessage;
    }

    public String getMaxTxnAmount() {
        return this.maxTxnAmount;
    }

    public String getMessage() {
        return this.message;
    }

    public Object getResponse() {
        return this.response;
    }

    public String getTrustFactor() {
        return this.trustFactor;
    }

    public String getWalletOperationType() {
        return this.walletOperationType;
    }

    public String getWalletRbiType() {
        return this.walletRbiType;
    }

    public boolean isLimitApplicable() {
        return this.isLimitApplicable;
    }

    public void setAddMoneyDestination(String str) {
        this.addMoneyDestination = str;
    }

    public void setAllowedBalance(String str) {
        this.allowedBalance = str;
    }

    public void setCurrentbalance(String str) {
        this.currentbalance = str;
    }

    public void setLimitApplicable(boolean z10) {
        this.isLimitApplicable = z10;
    }

    public void setLimitBreachedType(String str) {
        this.limitBreachedType = str;
    }

    public void setLimitMessage(String str) {
        this.limitMessage = str;
    }

    public void setMaxTxnAmount(String str) {
        this.maxTxnAmount = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setResponse(Object obj) {
        this.response = obj;
    }

    public void setTrustFactor(String str) {
        this.trustFactor = str;
    }

    public void setWalletOperationType(String str) {
        this.walletOperationType = str;
    }

    public void setWalletRbiType(String str) {
        this.walletRbiType = str;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
