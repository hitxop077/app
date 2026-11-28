package net.one97.paytm.nativesdk.common.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ResultInfo extends BaseDataModel {

    @SerializedName("additionalProperties")
    private Map<String, Object> additionalProperties = new HashMap();

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    private String resultCode;

    @SerializedName("resultMsg")
    private String resultMsg;

    @SerializedName("resultMsgRegional")
    private String resultMsgRegional;

    @SerializedName("resultStatus")
    private String resultStatus;

    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public String getResultMsgRegional() {
        return TextUtils.isEmpty(this.resultMsgRegional) ? this.resultMsg : this.resultMsgRegional;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }

    public void setAdditionalProperty(String str, Object obj) {
        this.additionalProperties.put(str, obj);
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public void setResultMsgRegional(String str) {
        this.resultMsgRegional = str;
    }

    public void setResultStatus(String str) {
        this.resultStatus = str;
    }
}
