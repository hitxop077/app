package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRQRInfoResponse extends CJRScanPayDataModel implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("response")
    private JSONObject mResponse;

    @SerializedName("statusCode")
    private String mStatusCode;

    @SerializedName("statusMessage")
    private String mStatusMessage;

    public JSONObject getResponse() {
        return this.mResponse;
    }

    public String getStatusCode() {
        return this.mStatusCode;
    }

    public String getStatusMessage() {
        return this.mStatusMessage;
    }

    public void parseJsonString(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.mStatusCode = jSONObject.optString("statusCode");
        this.mStatusMessage = jSONObject.optString("statusMessage");
        this.mResponse = jSONObject.optJSONObject("response");
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        parseJsonString(str);
        return this;
    }
}
