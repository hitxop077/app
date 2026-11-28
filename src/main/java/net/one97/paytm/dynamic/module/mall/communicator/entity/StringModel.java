package net.one97.paytm.dynamic.module.mall.communicator.entity;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class StringModel extends IJRPaytmDataModel {

    @SerializedName("data")
    private String data;

    public String getData() {
        return this.data;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        this.data = str;
        return this;
    }
}
