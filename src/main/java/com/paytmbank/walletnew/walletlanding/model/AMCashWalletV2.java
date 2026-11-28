package com.paytmbank.walletnew.walletlanding.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletResponseDeserializer;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AMCashWalletV2 extends PBNetworkDataModel implements WalletIJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("orderId")
    private String mOrderId;

    @SerializedName("requestGuid")
    private String mRequestGuid;

    @SerializedName("response")
    private AMCashWalletResponse mResponse;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("type")
    private String mType;

    public String getIv() {
        return this.iv;
    }

    public String getKey() {
        return this.key;
    }

    public Object getOrderId() {
        return this.mOrderId;
    }

    public Object getRequestGuid() {
        return this.mRequestGuid;
    }

    public AMCashWalletResponse getResponse() {
        return this.mResponse;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }

    public String getStatusMessage() {
        return this.mStatusMessage;
    }

    public Object getType() {
        return this.mType;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        try {
            return (AMCashWalletV2) new GsonBuilder().registerTypeAdapter(AMCashWalletResponse.class, new WalletResponseDeserializer(this.key, this.iv, AMCashWalletResponse.class)).create().fromJson(str, AMCashWalletV2.class);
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

    public void setOrderId(String str) {
        this.mOrderId = str;
    }

    public void setRequestGuid(String str) {
        this.mRequestGuid = str;
    }

    public void setResponse(AMCashWalletResponse aMCashWalletResponse) {
        this.mResponse = aMCashWalletResponse;
    }

    public void setStatus(String str) {
        this.mStatus = str;
    }

    public void setStatusCode(String str) {
        this.mStatusCode = str;
    }

    public void setStatusMessage(String str) {
        this.mStatusMessage = str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
