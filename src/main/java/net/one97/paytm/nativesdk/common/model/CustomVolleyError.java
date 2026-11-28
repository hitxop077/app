package net.one97.paytm.nativesdk.common.model;

import com.android.volley.VolleyError;
import com.paytm.network.model.NetworkResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CustomVolleyError extends VolleyError {
    private String errorMsg;
    public NetworkResponse networkResponse;
    private String url;

    public CustomVolleyError() {
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getUrl() {
        return this.url;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public CustomVolleyError(String str) {
        super(str);
    }

    public CustomVolleyError(NetworkResponse networkResponse, String str, String str2) {
        this.networkResponse = networkResponse;
        this.url = str;
        this.errorMsg = str2;
    }

    public CustomVolleyError(com.android.volley.NetworkResponse networkResponse, String str, String str2) {
        super(networkResponse);
        this.url = str;
        this.errorMsg = str2;
    }

    public CustomVolleyError(com.android.volley.NetworkResponse networkResponse, String str) {
        super(networkResponse);
        this.url = str;
        this.errorMsg = this.errorMsg;
    }
}
