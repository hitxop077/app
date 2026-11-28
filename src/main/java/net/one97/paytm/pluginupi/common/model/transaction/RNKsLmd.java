package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RNKsLmd extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("message")
    private String message;

    @SerializedName("type")
    private String type;

    public RNKsLmd(String str, String str2) {
        this.type = str;
        this.message = str2;
    }

    public String getMessage() {
        return this.message;
    }

    public String getType() {
        return this.type;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
