package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSendMoneyToMerchantResponseModel extends CJRDataModelItem {
    public static final String STATUS_SUCCESS = "SUCCESS";
    private static final long serialVersionUID = 1;

    @SerializedName("orderId")
    private String mOrderId;

    @SerializedName("requestGuid")
    private String mRequestGuid;

    @SerializedName("response")
    private CJRSendMoneyToMerchantResponse mResponse;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("type")
    private String mType;

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public String getOrderId() {
        return this.mOrderId;
    }

    public String getRequestGuid() {
        return this.mRequestGuid;
    }

    public CJRSendMoneyToMerchantResponse getResponse() {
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

    public String getType() {
        return this.mType;
    }

    public String toString() {
        return "CJRSendMoneyToMerchantResponseModel{mType='" + this.mType + "', mRequestGuid='" + this.mRequestGuid + "', mOrderId='" + this.mOrderId + "', mStatus='" + this.mStatus + "', mStatusCode='" + this.mStatusCode + "', mStatusMessage='" + this.mStatusMessage + "', mResponse=" + this.mResponse + '}';
    }
}
