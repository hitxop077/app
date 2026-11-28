package net.one97.paytm.common.entity.quick_pay;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DeleteQuickPayResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("payload")
    private Payload payload;

    @SerializedName("responseCode")
    private int responseCode;

    @SerializedName("responseMessage")
    private String responseMessage;

    public Payload getPayload() {
        return this.payload;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public void setPayload(Payload payload) {
        this.payload = payload;
    }

    public void setResponseCode(int i10) {
        this.responseCode = i10;
    }

    public void setResponseMessage(String str) {
        this.responseMessage = str;
    }

    public String toString() {
        return "ClassPojo [responseMessage = " + this.responseMessage + ", responseCode = " + this.responseCode + ", payload = " + this.payload + "]";
    }
}
