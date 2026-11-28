package net.one97.paytm.common.entity.verifier;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRVerifierHead implements IJRDataModel {

    @SerializedName("accessToken")
    private String accessToken;

    @SerializedName("clientId")
    private String clientId;

    @SerializedName("function")
    private String function;

    @SerializedName("reqMsgId")
    private String reqMsgId;

    @SerializedName("respTime")
    private String respTime;

    @SerializedName("version")
    private String version;

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getFunction() {
        return this.function;
    }

    public String getReqMsgId() {
        return this.reqMsgId;
    }

    public String getRespTime() {
        return this.respTime;
    }

    public String getVersion() {
        return this.version;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setFunction(String str) {
        this.function = str;
    }

    public void setReqMsgId(String str) {
        this.reqMsgId = str;
    }

    public void setRespTime(String str) {
        this.respTime = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
