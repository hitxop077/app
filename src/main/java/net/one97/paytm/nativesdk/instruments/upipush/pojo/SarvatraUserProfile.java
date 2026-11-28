package net.one97.paytm.nativesdk.instruments.upipush.pojo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SarvatraUserProfile extends BaseDataModel {

    @SerializedName("response")
    @Expose
    private BaseDataModel response;

    @SerializedName("status")
    @Expose
    private String status;

    public BaseDataModel getResponse() {
        return this.response;
    }

    public String getStatus() {
        return this.status;
    }

    public void setResponse(BaseDataModel baseDataModel) {
        this.response = baseDataModel;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
