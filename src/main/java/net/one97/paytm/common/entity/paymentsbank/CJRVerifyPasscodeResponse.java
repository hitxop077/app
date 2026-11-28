package net.one97.paytm.common.entity.paymentsbank;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRVerifyPasscodeResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.ACCESS_TOKEN_EXTRA)
    private String mAccessToken;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_description")
    private String mErrorDescription;

    @SerializedName("expires")
    private long mExpires;

    @SerializedName("resourceOwnerId")
    private String mResourceOwnerId;

    @SerializedName("scope")
    private String mScope;

    @SerializedName("responseCodeLocal")
    private int responseCodeLocal;

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public String getError() {
        return this.mError;
    }

    public String getErrorDescription() {
        return this.mErrorDescription;
    }

    public long getExpires() {
        return this.mExpires;
    }

    public String getResourceOwnerId() {
        return this.mResourceOwnerId;
    }

    public int getResponseCodeLocal() {
        return this.responseCodeLocal;
    }

    public String getScope() {
        return this.mScope;
    }

    public void setAccessToken(String str) {
        this.mAccessToken = str;
    }

    public void setError(String str) {
        this.mError = str;
    }

    public void setErrorDescription(String str) {
        this.mErrorDescription = str;
    }

    public void setExpires(long j10) {
        this.mExpires = j10;
    }

    public void setResourceOwnerId(String str) {
        this.mResourceOwnerId = str;
    }

    public void setResponseCodeLocal(int i10) {
        this.responseCodeLocal = i10;
    }

    public void setScope(String str) {
        this.mScope = str;
    }
}
