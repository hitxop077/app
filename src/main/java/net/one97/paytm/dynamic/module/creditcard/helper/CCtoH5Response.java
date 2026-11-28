package net.one97.paytm.dynamic.module.creditcard.helper;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CCtoH5Response extends IJRPaytmDataModel {

    @SerializedName("data")
    private TokenModel data;

    public void setData(TokenModel tokenModel) {
        this.data = tokenModel;
    }
}
