package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainTrackingInfo extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("code")
    private int mResponseCode;

    public String getError() {
        return this.mError;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }
}
