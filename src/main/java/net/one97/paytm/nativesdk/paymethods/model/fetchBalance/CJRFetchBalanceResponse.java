package net.one97.paytm.nativesdk.paymethods.model.fetchBalance;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CJRFetchBalanceResponse extends BaseDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    public Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    public String toString() {
        return "ClassPojo [body = " + this.body + ", head = " + this.head + "]";
    }
}
