package com.paytm.network.model;

import android.net.Uri;
import android.text.TextUtils;
import com.android.volley.VolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkCustomVolleyError extends VolleyError {
    private String mAlertMessage;
    private String mAlertTitle;
    private NetworkCustomError.ErrorType mParsingError;
    private String mUrl;
    public final com.android.volley.NetworkResponse networkResponse;
    private String uniqueReference;

    public NetworkCustomVolleyError() {
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public NetworkCustomError.ErrorType getErrorType() {
        return this.mParsingError;
    }

    public String getFullUrl() {
        return this.mUrl;
    }

    public String getUniqueReference() {
        return this.uniqueReference;
    }

    public String getUrl() {
        try {
            String str = this.mUrl;
            if (str == null) {
                return null;
            }
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            if (TextUtils.isEmpty(host) && TextUtils.isEmpty(path)) {
                return this.mUrl;
            }
            StringBuilder sb2 = new StringBuilder();
            if (host == null) {
                host = "";
            }
            sb2.append(host);
            if (path == null) {
                path = "";
            }
            sb2.append(path);
            return sb2.toString();
        } catch (Exception unused) {
            return this.mUrl;
        }
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setErrorType(NetworkCustomError.ErrorType errorType) {
        this.mParsingError = errorType;
    }

    public void setUniqueReference(String str) {
        this.uniqueReference = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setmAlertTitle(String str) {
        this.mAlertTitle = str;
    }

    public NetworkCustomVolleyError(com.android.volley.NetworkResponse networkResponse) {
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }

    public NetworkCustomVolleyError(String str) {
        super(str);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public NetworkCustomVolleyError(String str, com.android.volley.NetworkResponse networkResponse) {
        super(str);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }

    public NetworkCustomVolleyError(String str, Throwable th2) {
        super(str, th2);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public NetworkCustomVolleyError(Throwable th2) {
        super(th2);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public NetworkCustomVolleyError(Throwable th2, String str) {
        super(th2);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public NetworkCustomVolleyError(com.android.volley.NetworkResponse networkResponse, String str) {
        super(str);
        this.mParsingError = NetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }
}
