package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPromocodeErrorResponse extends IJRPaytmDataModel {

    @SerializedName("code")
    private int code;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String error;

    @SerializedName("internal_code")
    private String internalCode;

    @SerializedName("status")
    private CJRPromoCodeErrorStatus status;

    public Integer getCode() {
        return Integer.valueOf(this.code);
    }

    public String getError() {
        return this.error;
    }

    public String getInternalCode() {
        return this.internalCode;
    }

    public CJRPromoCodeErrorStatus getStatus() {
        return this.status;
    }

    public void setCode(Integer num) {
        this.code = num.intValue();
    }

    public void setError(String str) {
        this.error = str;
    }

    public void setInternalCode(String str) {
        this.internalCode = str;
    }

    public void setStatus(CJRPromoCodeErrorStatus cJRPromoCodeErrorStatus) {
        this.status = cJRPromoCodeErrorStatus;
    }
}
