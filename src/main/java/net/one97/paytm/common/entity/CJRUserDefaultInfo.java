package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUserDefaultInfo extends IJRPaytmDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("countryCode")
    private String mCountryCode;

    @SerializedName("customerCreationDate")
    private String mCustomerCreationDate;

    @SerializedName("customerStatus")
    private String mCustomerStatus;

    @SerializedName("displayName")
    private String mDisplayName;

    @SerializedName("dob")
    private String mDob;

    @SerializedName("email")
    private String mEmail;

    @SerializedName("emailNotificationEnabled")
    private boolean mEmailNotificationEnabled;

    @SerializedName("emailVerificationStatus")
    private boolean mEmailVerificationStatus;

    @SerializedName(SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private String mFirstName;

    @SerializedName("gender")
    private String mGender;

    @SerializedName(SFMiYa.IS_KYC)
    private boolean mIsKyc;

    @SerializedName(SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private String mLastName;

    @SerializedName(HicDZW.KEY_PHONE)
    private String mPhone;

    @SerializedName("phoneVerificationStatus")
    private boolean mPhoneVerificationStatus;

    @SerializedName("userPicture")
    private String mUserPicture;

    public String getCountryCode() {
        return this.mCountryCode;
    }

    public String getCustomerCreationDate() {
        return this.mCustomerCreationDate;
    }

    public String getCustomerStatus() {
        return this.mCustomerStatus;
    }

    public String getDisplayName() {
        return this.mDisplayName;
    }

    public String getDob() {
        return this.mDob;
    }

    public String getEmail() {
        return this.mEmail;
    }

    public String getFirstName() {
        return this.mFirstName;
    }

    public String getGender() {
        return this.mGender;
    }

    public String getLastName() {
        return this.mLastName;
    }

    public String getPhone() {
        return this.mPhone;
    }

    public String getUserPicture() {
        return this.mUserPicture;
    }

    public boolean isEmailNotificationEnabled() {
        return this.mEmailNotificationEnabled;
    }

    public boolean isEmailVerificationStatus() {
        return this.mEmailVerificationStatus;
    }

    public boolean isKyc() {
        return this.mIsKyc;
    }

    public boolean isPhoneVerificationStatus() {
        return this.mPhoneVerificationStatus;
    }

    public void setCountryCode(String str) {
        this.mCountryCode = str;
    }

    public void setCustomerCreationDate(String str) {
        this.mCustomerCreationDate = str;
    }

    public void setCustomerStatus(String str) {
        this.mCustomerStatus = str;
    }

    public void setDisplayName(String str) {
        this.mDisplayName = str;
    }

    public void setDob(String str) {
        this.mDob = str;
    }

    public void setEmail(String str) {
        this.mEmail = str;
    }

    public void setEmailNotificationEnabled(boolean z10) {
        this.mEmailNotificationEnabled = z10;
    }

    public void setEmailVerificationStatus(boolean z10) {
        this.mEmailVerificationStatus = z10;
    }

    public void setFirstName(String str) {
        this.mFirstName = str;
    }

    public void setGender(String str) {
        this.mGender = str;
    }

    public void setIsKyc(boolean z10) {
        this.mIsKyc = z10;
    }

    public void setLastName(String str) {
        this.mLastName = str;
    }

    public void setPhone(String str) {
        this.mPhone = str;
    }

    public void setPhoneVerificationStatus(boolean z10) {
        this.mPhoneVerificationStatus = z10;
    }

    public void setUserPicture(String str) {
        this.mUserPicture = str;
    }
}
