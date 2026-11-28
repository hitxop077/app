package p553s3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class LNd998w extends IJRPaytmDataModel {

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String mBankName;

    @SerializedName("branch")
    private String mBranch;

    @SerializedName("city")
    private String mCity;

    @SerializedName("ifscCode")
    private String mIfscCode;

    @SerializedName("state")
    private String mState;

    @SerializedName("uniqueBankName")
    private String mUniqueBankName;

    public String getBankName() {
        return this.mBankName;
    }

    public String getBranch() {
        return this.mBranch;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getIfscCode() {
        return this.mIfscCode;
    }

    public String getState() {
        return this.mState;
    }

    public String getUniqueBankName() {
        return this.mUniqueBankName;
    }

    public void setBankName(String str) {
        this.mBankName = str;
    }

    public void setBranch(String str) {
        this.mBranch = str;
    }

    public void setCity(String str) {
        this.mCity = str;
    }

    public void setIfscCode(String str) {
        this.mIfscCode = str;
    }

    public void setState(String str) {
        this.mState = str;
    }

    public void setUniqueBankName(String str) {
        this.mUniqueBankName = str;
    }
}
