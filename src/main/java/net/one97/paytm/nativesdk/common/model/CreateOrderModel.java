package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CreateOrderModel extends BaseDataModel {

    @SerializedName("methodType")
    private String methodType;

    @SerializedName("url")
    private String url;

    @SerializedName("headers")
    private HashMap<String, String> headers = new HashMap<>();

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private JSONObject body = new JSONObject();

    public JSONObject getBody() {
        return this.body;
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public String getMethodType() {
        return this.methodType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBody(JSONObject jSONObject) {
        this.body = jSONObject;
    }

    public void setHeaders(HashMap<String, String> map) {
        this.headers = map;
    }

    public void setMethodType(String str) {
        this.methodType = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
