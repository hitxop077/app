package com.paytmbank.walletnew.utilitycommon.common.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.WalletResponseDeserializer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SendMoneyV2 extends PBNetworkDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("iv")
    private String iv;

    @SerializedName("key")
    private String key;

    @SerializedName("response")
    private CJRSendMoneyResponseV2 mResponse;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("type")
    private String mType;

    @SerializedName("metadata")
    private Object metadata;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("requestGuid")
    private String reuestGuid;
    private Long txnStartTime;

    public String getIv() {
        return this.iv;
    }

    public String getKey() {
        return this.key;
    }

    public Object getMetadata() {
        return this.metadata;
    }

    public String getName() {
        return null;
    }

    public CJRSendMoneyResponseV2 getResponse() {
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

    public Long getTxnStartTime() {
        return this.txnStartTime;
    }

    public String getType() {
        return this.mType;
    }

    public CJRSendMoneyResponseV2 getmResponse() {
        return this.mResponse;
    }

    public String getmStatus() {
        return this.mStatus;
    }

    public String getmStatusMessage() {
        return this.mStatusMessage;
    }

    public String getorderId() {
        return this.orderId;
    }

    public String getrequestGUID() {
        return this.reuestGuid;
    }

    @Override // com.paytmbank.networkmodule.model.PBNetworkDataModel
    public PBNetworkDataModel parseResponse(String str, Gson gson) {
        SendMoneyV2 sendMoneyV2 = null;
        try {
            Gson gsonCreate = new GsonBuilder().registerTypeAdapter(CJRSendMoneyResponseV2.class, new WalletResponseDeserializer(this.key, this.iv, CJRSendMoneyResponseV2.class)).create();
            SendMoneyV2 sendMoneyV3 = (SendMoneyV2) gsonCreate.fromJson(str, SendMoneyV2.class);
            try {
                sendMoneyV3.txnStartTime = this.txnStartTime;
                gsonCreate.toJson(sendMoneyV3);
                gsonCreate.toJson(sendMoneyV3.mResponse);
                return sendMoneyV3;
            } catch (Exception e10) {
                e = e10;
                sendMoneyV2 = sendMoneyV3;
                e.getMessage();
                return sendMoneyV2;
            }
        } catch (Exception e11) {
            e = e11;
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

    public void setTxnStartTime(Long l10) {
        this.txnStartTime = l10;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setmResponse(CJRSendMoneyResponseV2 cJRSendMoneyResponseV2) {
        this.mResponse = cJRSendMoneyResponseV2;
    }

    public void setmStatus(String str) {
        this.mStatus = str;
    }

    public void setmStatusMessage(String str) {
        this.mStatusMessage = str;
    }
}
