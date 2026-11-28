package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPhoneStatus extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("isAvailable")
    private boolean isAvailable;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mErrorMessge;

    @SerializedName("phoneNo")
    String mPhoneNo;

    public String getErrorMessge() {
        return this.mErrorMessge;
    }

    public String getPhoneNo() {
        return this.mPhoneNo;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }
}
