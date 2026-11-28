package com.paytm.android.ebd.utils;

import android.net.Uri;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR extends VolleyError {
    private boolean isCustomError;
    private boolean isRequestSent;
    private String mAlertMessage;
    private String mAlertTitle;
    String mErrorCode;
    private NetworkCustomError.ErrorType mErrorType;
    private AAnYcst mRetryActions;
    private String mUrl;
    public NetworkResponse networkResponse;
    private int statusCode;
    private String uniqueReference;
    private String value;

    public MY3jR() {
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = null;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public String getErrorBodyForLogging() {
        return "UpiPluginCustomVolleyError =  | Error Code ->" + getmErrorCode() + " | Alert Message ->" + getAlertMessage() + " | Alert title ->" + getAlertTitle() + " | Url ->" + getFullUrl();
    }

    public String getFullUrl() {
        return this.mUrl;
    }

    public NetworkResponse getNetworkResponse() {
        return this.networkResponse;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getUniqueReference() {
        return this.uniqueReference;
    }

    public String getUrl() {
        try {
            Uri uri = Uri.parse(this.mUrl);
            return uri.getHost() + uri.getPath();
        } catch (Exception unused) {
            return this.mUrl;
        }
    }

    public String getValue() {
        return this.value;
    }

    public String getmErrorCode() {
        return this.mErrorCode;
    }

    public NetworkCustomError.ErrorType getmErrorType() {
        return this.mErrorType;
    }

    public AAnYcst getmRetryActions() {
        return this.mRetryActions;
    }

    public boolean isCustomError() {
        return this.isCustomError;
    }

    public boolean isRequestSent() {
        return this.isRequestSent;
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setCustomError(boolean z10) {
        this.isCustomError = z10;
    }

    public void setRequestSent(boolean z10) {
        this.isRequestSent = z10;
    }

    public void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public void setUniqueReference(String str) {
        this.uniqueReference = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public void setmAlertTitle(String str) {
        this.mAlertTitle = str;
    }

    public void setmErrorCode(String str) {
        this.mErrorCode = str;
    }

    public void setmErrorType(NetworkCustomError.ErrorType errorType) {
        this.mErrorType = errorType;
    }

    public void setmRetryActions(AAnYcst aAnYcst) {
        this.mRetryActions = aAnYcst;
    }

    public MY3jR(NetworkResponse networkResponse) {
        super(networkResponse);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = networkResponse;
    }

    public MY3jR(String str) {
        super(str);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = null;
    }

    public MY3jR(String str, Throwable th2) {
        super(str, th2);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = null;
    }

    public MY3jR(Throwable th2) {
        super(th2);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = null;
    }

    public MY3jR(Throwable th2, String str) {
        super(th2);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = null;
    }

    public MY3jR(String str, String str2, String str3, AAnYcst aAnYcst) {
        AAnYcst aAnYcst2 = AAnYcst.RETRY;
        this.mErrorCode = str;
        this.mAlertTitle = str2;
        this.mAlertMessage = str3;
        this.mRetryActions = aAnYcst;
    }

    public MY3jR(String str, String str2) {
        this.mRetryActions = AAnYcst.DISMISS;
        this.mErrorCode = str;
        this.mAlertMessage = str2;
    }

    public MY3jR(NetworkResponse networkResponse, String str) {
        super(str);
        this.mRetryActions = AAnYcst.DISMISS;
        this.networkResponse = networkResponse;
    }
}
