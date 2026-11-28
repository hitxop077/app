package net.one97.paytm.searchv2.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends IJRPaytmDataModel {

    @SerializedName("digital")
    private N1vNRFSd digital;

    @SerializedName("user_query")
    private String userQuery;

    public N1vNRFSd getDigital() {
        return this.digital;
    }

    public String getUserQuery() {
        return this.userQuery;
    }

    public void setDigital(N1vNRFSd n1vNRFSd) {
        this.digital = n1vNRFSd;
    }

    public void setUserQuery(String str) {
        this.userQuery = str;
    }
}
