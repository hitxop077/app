package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class NUIvmoc extends SFMiYa {

    @SerializedName("additionalProperties")
    private final Map<String, Object> additionalProperties = new HashMap();

    @SerializedName("msg")
    private String msg;

    @SerializedName("status")
    private boolean status;

    public NUIvmoc(boolean z10, String str) {
        this.status = z10;
        this.msg = str;
    }

    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public String getMsg() {
        return this.msg;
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

    public void setStatus(boolean z10) {
        this.status = z10;
    }
}
