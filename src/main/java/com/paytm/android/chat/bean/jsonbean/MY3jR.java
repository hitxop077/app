package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR implements IJRDataModel {

    @SerializedName("blockUserId")
    private String blockUserId;

    @SerializedName("markAsFraud")
    private boolean markAsFraud = false;

    @SerializedName("userId")
    private String userId;

    public String getBlockUserId() {
        return this.blockUserId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setBlockUserId(String str) {
        this.blockUserId = str;
    }

    public void setMarkAsFraud(boolean z10) {
        this.markAsFraud = z10;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        return "BlockUserJsonBean{userId=" + this.userId + ", blockUserId=" + this.blockUserId + ", markAsFraud=" + this.markAsFraud + '}';
    }
}
