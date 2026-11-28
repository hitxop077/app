package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class TokenModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(SFMiYa.ACCESS_TOKEN_EXTRA)
    private String access_token;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String error;

    @SerializedName("errorCode")
    private int errorCode;

    @SerializedName(SFMiYa.FAV_PRODUCT_ID)
    private String productId;

    public String getAccess_token() {
        return this.access_token;
    }

    public String getError() {
        return this.error;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getProductId() {
        return this.productId;
    }

    public void setAccess_token(String str) {
        this.access_token = str;
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setProductId(String str) {
        this.productId = str;
    }
}
