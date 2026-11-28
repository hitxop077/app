package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.SerializedName;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UserInfo {

    @SerializedName("authorization")
    private String authorization;

    @SerializedName("deviceIP")
    private String deviceIP;

    @SerializedName("dob")
    private String dob;

    @SerializedName("email")
    private String email;

    @SerializedName(SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private String firstName;

    @SerializedName(SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private String lastName;

    @SerializedName("mobileNo")
    private String mobileNo;

    @SerializedName("sso_token")
    private String sso_token;

    @SerializedName("userId")
    private String userId;

    public String getAuthorization() {
        return this.authorization;
    }

    public String getDeviceIP() {
        return this.deviceIP;
    }

    public String getDob() {
        return this.dob;
    }

    public String getEmail() {
        return this.email;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMobileNo() {
        return this.mobileNo;
    }

    public String getSso_token() {
        return this.sso_token;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setAuthorization(String str) {
        this.authorization = str;
    }

    public void setDeviceIP(String str) {
        this.deviceIP = str;
    }

    public void setDob(String str) {
        this.dob = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setMobileNo(String str) {
        this.mobileNo = str;
    }

    public void setSso_token(String str) {
        this.sso_token = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
