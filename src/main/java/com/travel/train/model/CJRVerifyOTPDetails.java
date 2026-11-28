package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRVerifyOTPDetails implements IJRDataModel {

    @SerializedName("status")
    private String mStatus;

    @SerializedName("userId")
    private String mUserID;

    public String getStatus() {
        return this.mStatus;
    }

    public String getUserID() {
        return this.mUserID;
    }
}
