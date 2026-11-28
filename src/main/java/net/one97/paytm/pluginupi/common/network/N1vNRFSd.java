package net.one97.paytm.pluginupi.common.network;

import android.net.Uri;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class N1vNRFSd extends VolleyError {
    private boolean isCustomError;
    private boolean isRequestSent;
    private String mAlertMessage;
    private String mAlertTitle;
    String mErrorCode;
    private NetworkCustomError.ErrorType mErrorType;
    private Lx1jI.MY3jR mRetryActions;
    private String mUrl;
    public NetworkResponse networkResponse;
    private int rawErrorCode;
    private int statusCode;
    private String uniqueReference;
    private String value;

    public N1vNRFSd() {
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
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

    public int getRawErrorCode() {
        return this.rawErrorCode;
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

    public Lx1jI.MY3jR getmRetryActions() {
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

    public void setRawErrorCode(int i10) {
        this.rawErrorCode = i10;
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

    public void setmRetryActions(Lx1jI.MY3jR mY3jR) {
        this.mRetryActions = mY3jR;
    }

    public N1vNRFSd(NetworkResponse networkResponse) {
        super(networkResponse);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = networkResponse;
    }

    public N1vNRFSd(String str) {
        super(str);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = null;
    }

    public N1vNRFSd(String str, Throwable th2) {
        super(str, th2);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = null;
    }

    public N1vNRFSd(Throwable th2) {
        super(th2);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = null;
    }

    public N1vNRFSd(Throwable th2, String str) {
        super(th2);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = null;
    }

    public N1vNRFSd(String str, String str2, String str3, Lx1jI.MY3jR mY3jR) {
        this.rawErrorCode = 0;
        Lx1jI.MY3jR mY3jR2 = Lx1jI.MY3jR.RETRY;
        this.mErrorCode = str;
        this.mAlertTitle = str2;
        this.mAlertMessage = str3;
        this.mRetryActions = mY3jR;
    }

    public N1vNRFSd(String str, String str2) {
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.mErrorCode = str;
        this.mAlertMessage = str2;
    }

    public N1vNRFSd(NetworkResponse networkResponse, String str) {
        super(str);
        this.rawErrorCode = 0;
        this.mRetryActions = Lx1jI.MY3jR.DISMISS;
        this.networkResponse = networkResponse;
    }
}
