package net.one97.paytm.common.entity.shopping;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRUrlParams implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private transient JsonObject mBody;

    @SerializedName("method")
    private String method;

    @SerializedName("url")
    private String url;

    public JsonObject getBody() {
        return this.mBody;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }
}
