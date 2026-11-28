package net.one97.paytm.common.entity.paymentpreference;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class PaymentMethodResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("data")
    private ArrayList<PaymentMethodPreferenceResponseData> data;

    @SerializedName("isSwap")
    private boolean isSwap;

    @SerializedName("message")
    private String message;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private String status;

    public ArrayList<PaymentMethodPreferenceResponseData> getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isSwap() {
        return this.isSwap;
    }

    public void setData(ArrayList<PaymentMethodPreferenceResponseData> arrayList) {
        this.data = arrayList;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setResponseCode(String str) {
        this.responseCode = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSwap(boolean z10) {
        this.isSwap = z10;
    }
}
