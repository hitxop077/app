package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class UpiConsentResponse extends BaseDataModel {

    @SerializedName("respCode")
    private String respCode;

    @SerializedName("respMessage")
    private String respMessage;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private String seqNo;

    @SerializedName("status")
    private String status;

    public String getRespCode() {
        return this.respCode;
    }

    public String getRespMessage() {
        return this.respMessage;
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    public String getStatus() {
        return this.status;
    }

    public void setRespCode(String str) {
        this.respCode = str;
    }

    public void setRespMessage(String str) {
        this.respMessage = str;
    }

    public void setSeqNo(String str) {
        this.seqNo = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "status:" + this.status + ",respCode:" + this.respCode;
    }
}
