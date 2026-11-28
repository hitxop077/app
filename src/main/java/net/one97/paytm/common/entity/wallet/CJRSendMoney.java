package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSendMoney extends CJRDataModelItem {
    private static final long serialVersionUID = 1;

    @SerializedName("response")
    private CJRSendMoneyResponse mResponse;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    @SerializedName("type")
    private String mType;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("requestGuid")
    private String reuestGuid;

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return null;
    }

    public CJRSendMoneyResponse getResponse() {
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

    public CJRSendMoneyResponse getmResponse() {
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

    public void setType(String str) {
        this.mType = str;
    }

    public void setmResponse(CJRSendMoneyResponse cJRSendMoneyResponse) {
        this.mResponse = cJRSendMoneyResponse;
    }

    public void setmStatus(String str) {
        this.mStatus = str;
    }

    public void setmStatusMessage(String str) {
        this.mStatusMessage = str;
    }
}
