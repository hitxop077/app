package net.one97.paytm.nativesdk.instruments.debitCreditcard.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.nativesdk.common.model.Head;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BinResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private net.one97.paytm.nativesdk.common.model.Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private Head head;

    public net.one97.paytm.nativesdk.common.model.Body getBody() {
        return this.body;
    }

    public Head getHead() {
        return this.head;
    }

    public void setBody(net.one97.paytm.nativesdk.common.model.Body body) {
        this.body = body;
    }
}
