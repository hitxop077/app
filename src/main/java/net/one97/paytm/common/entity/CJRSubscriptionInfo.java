package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRSubscriptionInfo extends IJRPaytmDataModel {

    @SerializedName("message")
    private String message;

    @SerializedName(SFMiYa.SUBSCRIPTION_ID)
    private String subscriptionId;

    public String getMessage() {
        return this.message;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }
}
