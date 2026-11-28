package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainMsgResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRTrainMsgResponseBody body;

    @SerializedName("status")
    private CJRTrainStatus status;

    public CJRTrainMsgResponseBody getBody() {
        return this.body;
    }

    public CJRTrainStatus getStatus() {
        return this.status;
    }
}
