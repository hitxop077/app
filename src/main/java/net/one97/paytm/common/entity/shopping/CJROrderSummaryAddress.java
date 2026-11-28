package net.one97.paytm.common.entity.shopping;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryAddress implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("address")
    private String mAddress;

    @SerializedName("city")
    private String mCity;

    @SerializedName(AdRevenueScheme.COUNTRY)
    private String mCountry;

    @SerializedName(SFMiYa.CUSTOMER_ID_KEY)
    private String mCustomerId;

    @SerializedName(SFMiYa.KEY_FLIGHT_FIRST_NAME)
    private String mFirstName;

    @SerializedName("pincode")
    private String mPinCode;

    @SerializedName("state")
    private String mState;

    public String getAddress() {
        return this.mAddress;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getCustomerId() {
        return this.mCustomerId;
    }

    public String getFirstName() {
        return this.mFirstName;
    }

    public String getPinCode() {
        return this.mPinCode;
    }

    public String getState() {
        return this.mState;
    }
}
