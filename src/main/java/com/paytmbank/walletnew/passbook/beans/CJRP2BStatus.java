package com.paytmbank.walletnew.passbook.beans;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.MYv3LMK;
import com.paytmbank.walletnew.Z0E0Z;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRP2BStatus extends MYv3LMK {

    @SerializedName("response")
    private Z0E0Z mResponse;

    @SerializedName("statusCode")
    private String mStatusCode;

    public Z0E0Z getResponse() {
        return this.mResponse;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }
}
