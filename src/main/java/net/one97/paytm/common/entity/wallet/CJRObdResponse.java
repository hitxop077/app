package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRObdResponse extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("orderId")
    private String mOrderId;

    @SerializedName("requestGuid")
    private String mRequestGuid;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    public String getOrderId() {
        return this.mOrderId;
    }

    public String getRequestGuid() {
        return this.mRequestGuid;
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
}
