package com.travel.train.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainStatus extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("message")
    @Expose
    private CJRTrainMessage cjrTrainMessage;

    @SerializedName("result")
    @Expose
    private String result;

    public CJRTrainMessage getCJRTrainMessage() {
        return this.cjrTrainMessage;
    }

    public String getResult() {
        return this.result;
    }
}
