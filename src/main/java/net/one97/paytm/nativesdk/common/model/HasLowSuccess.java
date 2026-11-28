package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class HasLowSuccess extends BaseDataModel {

    @SerializedName("additionalProperties")
    private Map<String, Object> additionalProperties = new HashMap();

    @SerializedName("msg")
    private String msg;

    @SerializedName("msgRegional")
    private String msgRegional;

    @SerializedName("status")
    private boolean status;

    public HasLowSuccess(boolean z10, String str) {
        this.status = z10;
        this.msg = str;
    }

    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getMsgRegional() {
        return TextUtils.isEmpty(this.msgRegional) ? this.msg : this.msgRegional;
    }

    public boolean getStatus() {
        return this.status;
    }

    public void setAdditionalProperty(String str, Object obj) {
        this.additionalProperties.put(str, obj);
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setMsgRegional(String str) {
        this.msgRegional = str;
    }

    public void setStatus(boolean z10) {
        this.status = z10;
    }
}
