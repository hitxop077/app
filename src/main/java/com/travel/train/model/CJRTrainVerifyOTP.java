package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainVerifyOTP extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("serialVersionUID")
    private static final long serialVersionUID = 1;

    @SerializedName("status")
    private CJRVerifyOTPStatus VerifyOTPStatus;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private CJRVerifyOTPDetails mOTPDetails;

    public CJRVerifyOTPDetails getOTPDetails() {
        return this.mOTPDetails;
    }

    public CJRVerifyOTPStatus getVerifyOTPStatus() {
        return this.VerifyOTPStatus;
    }
}
