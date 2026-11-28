package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.CJRStatusError;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRCancelRequest extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("status")
    private CJRStatusError mStatus;

    public CJRStatusError getmStatus() {
        return this.mStatus;
    }
}
