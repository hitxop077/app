package net.one97.paytm.common.entity.paymentpreference;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentMethodPreferenceResponseData implements IJRDataModel {

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName("status")
    private String status;

    public String getPayMethod() {
        return this.payMethod;
    }

    public String getStatus() {
        return this.status;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
