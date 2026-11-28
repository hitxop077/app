package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletResponseDeserializer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class WalletLimitsResponseModelAddMoneyV2 extends PBNetworkDataModel {

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("metadata")
    @Expose
    private Object metadata;

    @SerializedName("orderId")
    @Expose
    private Object orderId;

    @SerializedName("requestGuid")
    @Expose
    private Object requestGuid;

    @SerializedName("response")
    @Expose
    private Response response;

    @SerializedName("status")
    @Expose
    private Object status;

    @SerializedName("statusCode")
    @Expose
    private String statusCode;

    @SerializedName("statusMessage")
    @Expose
    private String statusMessage;

    @SerializedName("type")
    @Expose
    private Object type;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Response extends PBNetworkDataModel {

        @SerializedName("addMoneyDestination")
        @Expose
        private String addMoneyDestination;

        @SerializedName("allowedBalance")
        @Expose
        private Object allowedBalance;

        @SerializedName("currentbalance")
        @Expose
        private String currentbalance;

        @SerializedName("deepLink")
        @Expose
        private String deepLink;

        @SerializedName("isLimitApplicable")
        @Expose
        private Boolean isLimitApplicable;

        @SerializedName("label")
        @Expose
        private String label;

        @SerializedName("limitMessage")
        @Expose
        private Object limitMessage;

        @SerializedName("message")
        @Expose
        private String message;

        @SerializedName("response")
        @Expose
        private Object response;

        @SerializedName("trustFactor")
        @Expose
        private String trustFactor;

        @SerializedName("walletOperationType")
        @Expose
        private String walletOperationType;

        @SerializedName("walletRbiType")
        @Expose
        private String walletRbiType;

        public String getAddMoneyDestination() {
            return this.addMoneyDestination;
        }

        public Object getAllowedBalance() {
            return this.allowedBalance;
        }

        public String getCurrentbalance() {
            return this.currentbalance;
        }

        public String getDeepLink() {
            return this.deepLink;
        }

        public Boolean getIsLimitApplicable() {
            return this.isLimitApplicable;
        }

        public String getLabel() {
            return this.label;
        }

        public Object getLimitMessage() {
            return this.limitMessage;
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

        public void setAddMoneyDestination(String str) {
            this.addMoneyDestination = str;
        }

        public void setAllowedBalance(Object obj) {
            this.allowedBalance = obj;
        }

        public void setCurrentbalance(String str) {
            this.currentbalance = str;
        }

        public void setDeepLink(String str) {
            this.deepLink = str;
        }

        public void setIsLimitApplicable(Boolean bool) {
            this.isLimitApplicable = bool;
        }

        public void setLabel(String str) {
            this.label = str;
        }

        public void setLimitMessage(Object obj) {
            this.limitMessage = obj;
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
    }

    public String getIv() {
        return this.iv;
    }

    public String getKey() {
        return this.key;
    }

    public Object getMetadata() {
        return this.metadata;
    }

    public Object getOrderId() {
        return this.orderId;
    }

    public Object getRequestGuid() {
        return this.requestGuid;
    }

    public Response getResponse() {
        return this.response;
    }

    public Object getStatus() {
        return this.status;
    }

    public String getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    public Object getType() {
        return this.type;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        try {
            return (WalletLimitsResponseModelAddMoneyV2) new GsonBuilder().registerTypeAdapter(Response.class, new WalletResponseDeserializer(this.key, this.iv, Response.class)).create().fromJson(str, WalletLimitsResponseModelAddMoneyV2.class);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public void setIv(String str) {
        this.iv = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setMetadata(Object obj) {
        this.metadata = obj;
    }

    public void setOrderId(Object obj) {
        this.orderId = obj;
    }

    public void setRequestGuid(Object obj) {
        this.requestGuid = obj;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public void setStatus(Object obj) {
        this.status = obj;
    }

    public void setStatusCode(String str) {
        this.statusCode = str;
    }

    public void setStatusMessage(String str) {
        this.statusMessage = str;
    }

    public void setType(Object obj) {
        this.type = obj;
    }
}
