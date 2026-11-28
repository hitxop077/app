package com.paytm.notification.models;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/paytm/notification/models/ExtraInfo;", "", "<init>", "()V", "deepLink", "", "getDeepLink", "()Ljava/lang/String;", "setDeepLink", "(Ljava/lang/String;)V", "httpRequest", "Lcom/google/gson/JsonObject;", "getHttpRequest", "()Lcom/google/gson/JsonObject;", "setHttpRequest", "(Lcom/google/gson/JsonObject;)V", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExtraInfo {

    /* JADX INFO: renamed from: deepLink, reason: from kotlin metadata and from toString */
    @SerializedName("deepLink")
    private String url;

    @SerializedName("httpRequest")
    private JsonObject httpRequest;

    /* JADX INFO: renamed from: getDeepLink, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final JsonObject getHttpRequest() {
        return this.httpRequest;
    }

    public final void setDeepLink(String str) {
        this.url = str;
    }

    public final void setHttpRequest(JsonObject jsonObject) {
        this.httpRequest = jsonObject;
    }

    public String toString() {
        return "ExtraInfo(url=" + this.url + ", httpRequest=" + this.httpRequest + ")";
    }
}
