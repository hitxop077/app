package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PassbookAuthResponseModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.ACCESS_TOKEN_EXTRA)
    private String access_token;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_description")
    private String mError_description;

    @SerializedName("expires")
    private String mExpires;

    @SerializedName("resourceOwnerId")
    private String mResourceOwnerId;

    @SerializedName("scope")
    private String mScope;

    public String getAccessToken() {
        return this.access_token;
    }

    public String getError() {
        return this.mError;
    }

    public String getErrorDescription() {
        return this.mError_description;
    }

    public String getExpires() {
        return this.mExpires;
    }

    public String getResourceOwnerId() {
        return this.mResourceOwnerId;
    }

    public String getScope() {
        return this.mScope;
    }
}
