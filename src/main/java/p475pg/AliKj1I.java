package p475pg;

import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AliKj1I extends IJRPaytmDataModel {

    @SerializedName("countryCode")
    private String countryCode;

    @SerializedName("message")
    private String message;

    @SerializedName("mobile")
    private String mobile;

    @SerializedName("oauthCode")
    private String oauthCode;

    @SerializedName("passwordViolation")
    private boolean passwordViolation;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("stateToken")
    private String stateToken;

    @SerializedName("status")
    private String status;

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getOauthCode() {
        return this.oauthCode;
    }

    public boolean getPasswordViolation() {
        return this.passwordViolation;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getStateToken() {
        return this.stateToken;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setOauthCode(String str) {
        this.oauthCode = str;
    }

    public void setPasswordViolation(boolean z10) {
        this.passwordViolation = z10;
    }

    public void setResponseCode(String str) {
        this.responseCode = str;
    }

    public void setStateToken(String str) {
        this.stateToken = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "status: " + this.status + ", responseCode: " + this.responseCode + ", countryCode: " + this.countryCode + ", mobile: " + this.mobile + SMGb.IRGXQrrK + this.stateToken + ", message: " + this.message + ", oauthCode: " + this.oauthCode;
    }
}
