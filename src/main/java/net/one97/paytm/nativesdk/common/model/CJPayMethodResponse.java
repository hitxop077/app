package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CJPayMethodResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    @SerializedName("upi_profile")
    private UpiCombinationResponse upiCombinationResponse;

    public Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public UpiCombinationResponse getUpiCombinationResponse() {
        return this.upiCombinationResponse;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    public void setUpiCombinationResponse(UpiCombinationResponse upiCombinationResponse) {
        this.upiCombinationResponse = upiCombinationResponse;
    }

    public String toString() {
        return "ClassPojo [body = " + this.body + ", head = " + this.head + "]";
    }
}
