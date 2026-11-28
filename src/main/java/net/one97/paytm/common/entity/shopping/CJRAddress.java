package net.one97.paytm.common.entity.shopping;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAddress extends IJRPaytmDataModel implements IJRDataModel {
    public static final String RESPONSE_STATUS_FAILURE = "Failure";
    private static final long serialVersionUID = 1;

    @SerializedName("areaName")
    private String areaName;

    @SerializedName("areaType")
    private String areaType;

    @SerializedName("id_str")
    private String idStr;

    @SerializedName("location")
    private CJRLocation location;

    @SerializedName(SFMiYa.KEY_ADDRESS_1)
    private String mAddress1;

    @SerializedName(SFMiYa.KEY_ADDRESS_2)
    private String mAddress2;

    @SerializedName("id")
    private String mAddressId;

    @SerializedName("city")
    private String mCity;

    @SerializedName(AdRevenueScheme.COUNTRY)
    private String mCountry;

    @SerializedName("countryCode")
    private String mCountryCode;

    @SerializedName("ERROR")
    private String mError;

    @SerializedName(SFMiYa.KEY_FULLADDRESS)
    private String mFulladdress;

    @SerializedName("mIsChecked")
    private boolean mIsChecked;

    @SerializedName(SFMiYa.KEY_IS_DELETED)
    private boolean mIsDeleted;

    @SerializedName("message")
    private String mMessage;

    @SerializedName("mobile")
    private String mMobile;

    @SerializedName("name")
    private String mName;

    @SerializedName(SFMiYa.KEY_PIN)
    private String mPin;

    @SerializedName("priority")
    private int mPriority;

    @SerializedName("responseCode")
    private String mResponseCode;

    @SerializedName("state")
    private String mState;

    @SerializedName("status")
    private String mStatus;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("type")
    private String type;

    public boolean equals(Object obj) {
        try {
            return this.mAddressId.equals(((CJRAddress) obj).mAddressId);
        } catch (Exception unused) {
            return false;
        }
    }

    public String getAddress1() {
        return this.mAddress1;
    }

    public String getAddress2() {
        return this.mAddress2;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public String getAreaType() {
        return this.areaType;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getCountryCode() {
        return this.mCountryCode;
    }

    public String getError() {
        return this.mError;
    }

    public String getFulladdress() {
        return this.mFulladdress;
    }

    public String getId() {
        return this.mAddressId;
    }

    public String getIdStr() {
        return this.idStr;
    }

    public boolean getIsDeleted() {
        return this.mIsDeleted;
    }

    public CJRLocation getLocation() {
        return this.location;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getMobile() {
        return this.mMobile;
    }

    public String getName() {
        return this.mName;
    }

    public String getPin() {
        return this.mPin;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public String getResponseCode() {
        return this.mResponseCode;
    }

    public String getState() {
        return this.mState;
    }

    public String getStatus() {
        return this.mStatus;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getType() {
        return this.type;
    }

    public boolean isChecked() {
        return this.mIsChecked;
    }

    public boolean isDeleted() {
        return this.mIsDeleted;
    }

    public void setAddress1(String str) {
        this.mAddress1 = str;
    }

    public void setAddress2(String str) {
        this.mAddress2 = str;
    }

    public void setAreaName(String str) {
        this.areaName = str;
    }

    public void setAreaType(String str) {
        this.areaType = str;
    }

    public void setCity(String str) {
        this.mCity = str;
    }

    public void setCountry(String str) {
        this.mCountry = str;
    }

    public void setCountryCode(String str) {
        this.mCountryCode = str;
    }

    public void setFulladdress(String str) {
        this.mFulladdress = str;
    }

    public void setId(String str) {
        this.mAddressId = str;
    }

    public void setIdStr(String str) {
        this.idStr = str;
    }

    public void setIsChecked(boolean z10) {
        this.mIsChecked = z10;
    }

    public void setLocation(CJRLocation cJRLocation) {
        this.location = cJRLocation;
    }

    public void setMobile(String str) {
        this.mMobile = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setPin(String str) {
        this.mPin = str;
    }

    public void setPriority(int i10) {
        this.mPriority = i10;
    }

    public void setState(String str) {
        this.mState = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
