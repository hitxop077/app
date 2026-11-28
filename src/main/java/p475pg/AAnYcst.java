package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class AAnYcst extends IJRPaytmDataModel {

    @SerializedName("code")
    private String code;

    @SerializedName(SFMiYa.KEY_PREPROCESS_SSO_TOKEN_ENC)
    private String encSSSOToken;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String error;

    @SerializedName("status")
    private String status;

    public String getCode() {
        return this.code;
    }

    public String getEncSSSOToken() {
        return this.encSSSOToken;
    }

    public String getError() {
        return this.error;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEncSSSOToken(String str) {
        this.encSSSOToken = str;
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
