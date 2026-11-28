package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGetValidateResendOTP extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mErrorMsg;

    @SerializedName("status")
    private String mStatus;

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public String getStatus() {
        return this.mStatus;
    }
}
