package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class XbU7b extends IJRPaytmDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("expires")
    private String expires;

    @SerializedName(SFMiYa.ACCESS_TOKEN_EXTRA)
    private String mAccessToken;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_description")
    private String mErrorDescription;

    @SerializedName("scope")
    private String mScope;

    @SerializedName("tokenType")
    private String mTokenType;

    @SerializedName("resourceOwnerId")
    private String resourceOwnerId;

    public String getAccessToken() {
        return this.mAccessToken;
    }

    public String getError() {
        return this.mError;
    }

    public String getErrorDescription() {
        return this.mErrorDescription;
    }

    public String getExpires() {
        return this.expires;
    }

    public String getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public String getScope() {
        return this.mScope;
    }

    public String getTokenType() {
        return this.mTokenType;
    }
}
