package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QLaNltKD extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("bankAccount")
    private String mBankAccount;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String mBankName;

    @SerializedName("ifsc")
    private String mIfsc;

    @SerializedName(p497q7.SFMiYa.KEY_CONTACT_IMAGEURL)
    private String mImageUrl;

    @SerializedName("mobile")
    private String mMobile;

    @SerializedName("name")
    private String mName;

    @SerializedName("oauthCustId")
    private String mOauthCustId;

    @SerializedName("userId")
    private String mUserId;

    @SerializedName("vpa")
    private String mVpa;

    public QLaNltKD() {
    }

    public String getmBankAccount() {
        return this.mBankAccount;
    }

    public String getmBankName() {
        return this.mBankName;
    }

    public String getmIfsc() {
        return this.mIfsc;
    }

    public String getmImageUrl() {
        return this.mImageUrl;
    }

    public String getmMobile() {
        return this.mMobile;
    }

    public String getmName() {
        return this.mName;
    }

    public String getmOauthCustId() {
        return this.mOauthCustId;
    }

    public String getmUserId() {
        return this.mUserId;
    }

    public String getmVpa() {
        return this.mVpa;
    }

    public void setmBankAccount(String str) {
        this.mBankAccount = str;
    }

    public void setmBankName(String str) {
        this.mBankName = str;
    }

    public void setmIfsc(String str) {
        this.mIfsc = str;
    }

    public void setmImageUrl(String str) {
        this.mImageUrl = str;
    }

    public void setmMobile(String str) {
        this.mMobile = str;
    }

    public void setmName(String str) {
        this.mName = str;
    }

    public void setmOauthCustId(String str) {
        this.mOauthCustId = str;
    }

    public void setmUserId(String str) {
        this.mUserId = str;
    }

    public void setmVpa(String str) {
        this.mVpa = str;
    }

    public QLaNltKD(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.mUserId = str;
        this.mOauthCustId = str2;
        this.mName = str3;
        this.mBankAccount = str4;
        this.mIfsc = str5;
        this.mBankName = str6;
        this.mMobile = str7;
        this.mImageUrl = str8;
        this.mVpa = str9;
    }
}
