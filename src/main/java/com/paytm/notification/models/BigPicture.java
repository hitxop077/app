package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u0005H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/paytm/notification/models/BigPicture;", "", "<init>", "()V", "alert", "", "getAlert", "()Ljava/lang/String;", "setAlert", "(Ljava/lang/String;)V", "interactive", "Lcom/paytm/notification/models/Interactive;", "getInteractive", "()Lcom/paytm/notification/models/Interactive;", "setInteractive", "(Lcom/paytm/notification/models/Interactive;)V", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "getUrlType", "setUrlType", "style", "Lcom/paytm/notification/models/Style;", "getStyle", "()Lcom/paytm/notification/models/Style;", "setStyle", "(Lcom/paytm/notification/models/Style;)V", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BigPicture {

    @SerializedName("alert")
    private String alert;

    @SerializedName("interactive")
    private Interactive interactive;

    @SerializedName("style")
    private Style style;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
    private String urlType;

    public final String getAlert() {
        return this.alert;
    }

    public final Interactive getInteractive() {
        return this.interactive;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final void setAlert(String str) {
        this.alert = str;
    }

    public final void setInteractive(Interactive interactive) {
        this.interactive = interactive;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setUrlType(String str) {
        this.urlType = str;
    }

    public String toString() {
        return "BigPicture(alert=" + this.alert + ", interactive=" + this.interactive + ", urlType=" + this.urlType + ", style=" + this.style + ")";
    }
}
