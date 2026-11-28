package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class IsDisabled extends BaseDataModel {

    @SerializedName("additionalProperties")
    private Map<String, Object> additionalProperties = new HashMap();

    @SerializedName("merchantAccept")
    private boolean merchantAccept;

    @SerializedName("msg")
    private String msg;

    @SerializedName("msgRegional")
    private String msgRegional;

    @SerializedName("status")
    private boolean status;

    @SerializedName("userAccountExist")
    private boolean userAccountExist;

    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public boolean getMerchantAccept() {
        return this.merchantAccept;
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

    public boolean getUserAccountExist() {
        return this.userAccountExist;
    }

    public void setAdditionalProperty(String str, Object obj) {
        this.additionalProperties.put(str, obj);
    }

    public void setMerchantAccept(boolean z10) {
        this.merchantAccept = z10;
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

    public void setUserAccountExist(boolean z10) {
        this.userAccountExist = z10;
    }

    public String toString() {
        return "ClassPojo [merchantAccept = " + this.merchantAccept + ", status = " + this.status + ", userAccountExist = " + this.userAccountExist + ", msg = " + this.msg + "]";
    }
}
