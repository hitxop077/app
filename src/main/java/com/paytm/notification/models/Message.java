package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/paytm/notification/models/Message;", "", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", ScanNPayPaymentsConstants.BODY, "getBody", "setBody", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "getUrlType", "setUrlType", "expiry", "getExpiry", "setExpiry", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Message {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private String body;

    @SerializedName("expiry")
    private String expiry;

    @SerializedName("title")
    private String title;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
    private String urlType;

    public final String getBody() {
        return this.body;
    }

    public final String getExpiry() {
        return this.expiry;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final void setExpiry(String str) {
        this.expiry = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrlType(String str) {
        this.urlType = str;
    }

    public String toString() {
        return "Message(title=" + this.title + ", body=" + this.body + ", urlType=" + this.urlType + ", expiry=" + this.expiry + ")";
    }
}
