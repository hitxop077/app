package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRPromoCodeErrorStatus extends IJRPaytmDataModel {

    @SerializedName("message")
    private CJRPromoMessage message;

    @SerializedName("result")
    private String result;

    public CJRPromoMessage getMessage() {
        return this.message;
    }

    public String getResult() {
        return this.result;
    }
}
