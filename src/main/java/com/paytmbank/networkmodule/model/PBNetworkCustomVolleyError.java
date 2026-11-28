package com.paytmbank.networkmodule.model;

import android.net.Uri;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkCustomVolleyError extends VolleyError {
    private String mAlertMessage;
    private String mAlertTitle;
    private PBNetworkCustomError.ErrorType mParsingError;
    private String mUrl;
    public final NetworkResponse networkResponse;
    private String uniqueReference;

    public PBNetworkCustomVolleyError() {
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public PBNetworkCustomError.ErrorType getErrorType() {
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
            Uri uri = Uri.parse(this.mUrl.toString());
            return uri.getHost() + uri.getPath();
        } catch (Exception unused) {
            return this.mUrl;
        }
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setErrorType(PBNetworkCustomError.ErrorType errorType) {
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

    public PBNetworkCustomVolleyError(NetworkResponse networkResponse) {
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }

    public PBNetworkCustomVolleyError(String str) {
        super(str);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public PBNetworkCustomVolleyError(String str, NetworkResponse networkResponse) {
        super(str);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }

    public PBNetworkCustomVolleyError(String str, Throwable th2) {
        super(str, th2);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public PBNetworkCustomVolleyError(Throwable th2) {
        super(th2);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public PBNetworkCustomVolleyError(Throwable th2, String str) {
        super(th2);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = null;
    }

    public PBNetworkCustomVolleyError(NetworkResponse networkResponse, String str) {
        super(str);
        this.mParsingError = PBNetworkCustomError.ErrorType.NetworkError;
        this.networkResponse = networkResponse;
    }
}
