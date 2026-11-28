package net.one97.paytm.common.entity.auth;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LogoutModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("loggedOut")
    private boolean loggedOut;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("status")
    private String status;

    public String getResponseCode() {
        return this.responseCode;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isLoggedOut() {
        return this.loggedOut;
    }
}
