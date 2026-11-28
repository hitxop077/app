package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRStatus implements IJRDataModel {

    @SerializedName("message")
    private Message mMessage;

    @SerializedName("title")
    private String mResult;

    public Message getmMessage() {
        return this.mMessage;
    }

    public String getmResult() {
        return this.mResult;
    }

    public void setmMessage(Message message) {
        this.mMessage = message;
    }

    public void setmResult(String str) {
        this.mResult = str;
    }
}
