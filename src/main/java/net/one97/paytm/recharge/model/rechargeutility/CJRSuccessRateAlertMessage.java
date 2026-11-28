package net.one97.paytm.recharge.model.rechargeutility;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRSuccessRateAlertMessage extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("message")
    private String message;

    @SerializedName("operator")
    private String operator;

    public String getMessage() {
        return this.message;
    }

    public String getOperator() {
        return this.operator;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setOperator(String str) {
        this.operator = str;
    }
}
