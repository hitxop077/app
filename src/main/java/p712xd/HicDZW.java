package p712xd;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class HicDZW extends IJRPaytmDataModel {

    @SerializedName("code")
    private String code;

    @SerializedName("message")
    private String message;

    @SerializedName("response")
    private JQAVH response;

    @SerializedName("status")
    private String status;

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public JQAVH getResponse() {
        return this.response;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setResponse(JQAVH jqavh) {
        this.response = jqavh;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "OpenIdResponseModel{code='" + this.code + "', status='" + this.status + "', message='" + this.message + "', response=" + this.response.toString() + '}';
    }
}
