package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRVerifyOTPMessage extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("message")
    private String mMessage;

    @SerializedName("title")
    private String mTilte;

    public String getMessage() {
        return this.mMessage;
    }

    public String getTilte() {
        return this.mTilte;
    }
}
