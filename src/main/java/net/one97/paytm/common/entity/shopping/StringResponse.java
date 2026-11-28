package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class StringResponse extends CJRDataModelItem {

    @SerializedName("response")
    private String response;

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        return StringResponse.class.getName();
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String str) {
        this.response = str;
    }
}
