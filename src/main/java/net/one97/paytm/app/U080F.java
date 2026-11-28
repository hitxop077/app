package net.one97.paytm.app;

import android.net.Uri;
import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class U080F extends VolleyError {
    private String mAlertMessage;
    private String mAlertTitle;
    private String mErrorCode;
    private String mIternalCode;
    private String mUrl;
    public NetworkResponse networkResponse;
    private int umpErrorCode;
    private String uniqueReference;

    public U080F() {
        this.networkResponse = null;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public String getFullUrl() {
        return this.mUrl;
    }

    public int getUmpErrorCode() {
        return this.umpErrorCode;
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

    public String getmErrorCode() {
        return this.mErrorCode;
    }

    public String getmIternalCode() {
        return this.mIternalCode;
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setUmpErrorCode(int i10) {
        this.umpErrorCode = i10;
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

    public void setmErrorCode(String str) {
        this.mErrorCode = str;
    }

    public void setmIternalCode(String str) {
        this.mIternalCode = str;
    }

    public U080F(NetworkResponse networkResponse) {
        super(networkResponse);
        this.networkResponse = networkResponse;
    }

    public U080F(String str) {
        super(str);
        this.networkResponse = null;
    }

    public U080F(String str, Throwable th2) {
        super(str, th2);
        this.networkResponse = null;
    }

    public U080F(Throwable th2) {
        super(th2);
        this.networkResponse = null;
    }

    public U080F(Throwable th2, String str) {
        super(th2);
        this.networkResponse = null;
    }

    public U080F(NetworkResponse networkResponse, String str) {
        super(str);
        this.networkResponse = networkResponse;
    }
}
