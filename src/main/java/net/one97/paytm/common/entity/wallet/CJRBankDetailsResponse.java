package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import easypay.manager.Constants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRBankDetailsResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private String mBankName;

    @SerializedName("branch")
    private String mBranch;

    @SerializedName("branchAddress")
    private String mBranchAddress;

    @SerializedName("city")
    private String mCity;

    @SerializedName("ifscCode")
    private String mIfscCode;

    @SerializedName("state")
    private String mState;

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

    public String getmBranchAddress() {
        return this.mBranchAddress;
    }
}
