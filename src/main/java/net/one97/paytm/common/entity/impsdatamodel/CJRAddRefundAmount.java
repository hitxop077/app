package net.one97.paytm.common.entity.impsdatamodel;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAddRefundAmount extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRAccountBodyResponse body;

    public CJRAccountBodyResponse getBody() {
        return this.body;
    }

    public void setBody(CJRAccountBodyResponse cJRAccountBodyResponse) {
        this.body = cJRAccountBodyResponse;
    }
}
