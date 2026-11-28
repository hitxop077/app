package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class H8UuVVi extends SFMiYa {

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
}
