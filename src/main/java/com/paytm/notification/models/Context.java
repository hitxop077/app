package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u0005H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/paytm/notification/models/Context;", "", "<init>", "()V", "pushId", "", "getPushId", "()Ljava/lang/String;", "setPushId", "(Ljava/lang/String;)V", "utmMedium", "getUtmMedium", "setUtmMedium", "utmContent", "getUtmContent", "setUtmContent", SDKConstants.KEY_UTM_SOURCE_MANDATE, "getUtmSource", "setUtmSource", "silent", "", "getSilent", "()Ljava/lang/Boolean;", "setSilent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "display_importance", "getDisplay_importance", "setDisplay_importance", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Context {

    @SerializedName("silent")
    private Boolean silent;

    @SerializedName("push_id")
    private String pushId = "";

    @SerializedName("utm_medium")
    private String utmMedium = "";

    @SerializedName("utm_content")
    private String utmContent = "";

    @SerializedName("utm_source")
    private String utmSource = "";

    @SerializedName("display_importance")
    private String display_importance = "";

    public final String getDisplay_importance() {
        return this.display_importance;
    }

    public final String getPushId() {
        return this.pushId;
    }

    public final Boolean getSilent() {
        return this.silent;
    }

    public final String getUtmContent() {
        return this.utmContent;
    }

    public final String getUtmMedium() {
        return this.utmMedium;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public final void setDisplay_importance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.display_importance = str;
    }

    public final void setPushId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pushId = str;
    }

    public final void setSilent(Boolean bool) {
        this.silent = bool;
    }

    public final void setUtmContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.utmContent = str;
    }

    public final void setUtmMedium(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.utmMedium = str;
    }

    public final void setUtmSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.utmSource = str;
    }

    public String toString() {
        return "Context(pushId='" + this.pushId + "', utmMedium='" + this.utmMedium + "', utmContent='" + this.utmContent + "', utmSource='" + this.utmSource + "', silent=" + this.silent + ", display_importance='" + this.display_importance + "')";
    }
}
