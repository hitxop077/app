package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0012H\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR,\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/paytm/notification/models/Notification;", "", "<init>", "()V", "content", "Lcom/paytm/notification/models/Content;", "getContent", "()Lcom/paytm/notification/models/Content;", "setContent", "(Lcom/paytm/notification/models/Content;)V", "interactive", "Lcom/paytm/notification/models/Interactive;", "getInteractive", "()Lcom/paytm/notification/models/Interactive;", "setInteractive", "(Lcom/paytm/notification/models/Interactive;)V", SFMiYa.EXTRAS, "Ljava/util/HashMap;", "", "getExtras", "()Ljava/util/HashMap;", "setExtras", "(Ljava/util/HashMap;)V", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Notification {

    @SerializedName("content")
    private Content content;

    @SerializedName("extra")
    private HashMap<String, Object> extras;

    @SerializedName("interactive")
    private Interactive interactive;

    public final Content getContent() {
        return this.content;
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final Interactive getInteractive() {
        return this.interactive;
    }

    public final void setContent(Content content) {
        this.content = content;
    }

    public final void setExtras(HashMap<String, Object> map) {
        this.extras = map;
    }

    public final void setInteractive(Interactive interactive) {
        this.interactive = interactive;
    }

    public String toString() {
        return "Notification(content=" + this.content + ", interactive=" + this.interactive + ", extras=" + this.extras + ")";
    }
}
