package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRVerifyOTPStatus extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("result")
    private String mResult;

    @SerializedName("message")
    private CJRVerifyOTPMessage mVerifyOTPMessage;

    public CJRVerifyOTPMessage getResendOTPMessage() {
        return this.mVerifyOTPMessage;
    }

    public String getResult() {
        return this.mResult;
    }
}
