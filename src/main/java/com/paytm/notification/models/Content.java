package com.paytm.notification.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010H\u001a\u00020\u0005H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001e\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR$\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR \u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR \u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR \u0010#\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR \u0010&\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\tR \u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\tR\u001e\u0010,\u001a\u00020-8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u00108\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\tR\u001e\u0010;\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR&\u0010>\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b@\u0010\u0003\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR \u0010E\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\t¨\u0006I"}, d2 = {"Lcom/paytm/notification/models/Content;", "", "<init>", "()V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "inboxTitle", "getInboxTitle", "setInboxTitle", "subText", "getSubText", "setSubText", ScanNPayPaymentsConstants.BODY, "getBody", "setBody", "summary", "getSummary", "setSummary", "subTitle", "getSubTitle$annotations", "getSubTitle", "setSubTitle", "imageSource", "getImageSource", "setImageSource", "largeIcon", "getLargeIcon", "setLargeIcon", "largeIconLeft", "getLargeIconLeft", "setLargeIconLeft", "iconSource", "getIconSource", "setIconSource", "position", "getPosition", "setPosition", "duration", "", "getDuration", "()I", "setDuration", "(I)V", "received", "", "getReceived", "()J", "setReceived", "(J)V", "expiry", "getExpiry", "setExpiry", "priority", "getPriority", "setPriority", "style", "Lcom/paytm/notification/models/Style;", "getStyle$annotations", "getStyle", "()Lcom/paytm/notification/models/Style;", "setStyle", "(Lcom/paytm/notification/models/Style;)V", "sound", "getSound", "setSound", "toString", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Content {

    @SerializedName("duration")
    private int duration;

    @SerializedName("expiry")
    private String expiry;

    @SerializedName("icon_src")
    private String iconSource;

    @SerializedName("img_source")
    private String imageSource;

    @SerializedName("large_icon")
    private String largeIcon;

    @SerializedName("large_icon_left")
    private String largeIconLeft;

    @SerializedName("position")
    private String position;

    @SerializedName("received")
    private long received;

    @SerializedName("sound")
    private String sound;

    @SerializedName("style")
    private Style style;

    @SerializedName("subtext")
    private String subText;

    @SerializedName("summary")
    private String summary;

    @SerializedName("type")
    private String type = "";

    @SerializedName("title")
    private String title = "";

    @SerializedName("inbox_title")
    private String inboxTitle = "";

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private String body = "";

    @SerializedName("subtitle")
    private String subTitle = "";

    @SerializedName("priority")
    private String priority = "";

    public final String getBody() {
        return this.body;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getExpiry() {
        return this.expiry;
    }

    public final String getIconSource() {
        return this.iconSource;
    }

    public final String getImageSource() {
        return this.imageSource;
    }

    public final String getInboxTitle() {
        return this.inboxTitle;
    }

    public final String getLargeIcon() {
        return this.largeIcon;
    }

    public final String getLargeIconLeft() {
        return this.largeIconLeft;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final long getReceived() {
        return this.received;
    }

    public final String getSound() {
        return this.sound;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final void setBody(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.body = str;
    }

    public final void setDuration(int i10) {
        this.duration = i10;
    }

    public final void setExpiry(String str) {
        this.expiry = str;
    }

    public final void setIconSource(String str) {
        this.iconSource = str;
    }

    public final void setImageSource(String str) {
        this.imageSource = str;
    }

    public final void setInboxTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inboxTitle = str;
    }

    public final void setLargeIcon(String str) {
        this.largeIcon = str;
    }

    public final void setLargeIconLeft(String str) {
        this.largeIconLeft = str;
    }

    public final void setPosition(String str) {
        this.position = str;
    }

    public final void setPriority(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.priority = str;
    }

    public final void setReceived(long j10) {
        this.received = j10;
    }

    public final void setSound(String str) {
        this.sound = str;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setSubText(String str) {
        this.subText = str;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }

    public final void setSummary(String str) {
        this.summary = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "Content(type='" + this.type + "', title='" + this.title + "', inboxTitle='" + this.inboxTitle + "', subText=" + this.subText + ", body='" + this.body + "', summary=" + this.summary + ", subTitle='" + this.subTitle + "', imageSource=" + this.imageSource + ", largeIcon=" + this.largeIcon + ", iconSource=" + this.iconSource + ", position=" + this.position + ", duration=" + this.duration + ", received=" + this.received + ", expiry=" + this.expiry + ", priority='" + this.priority + "', style=" + this.style + ", sound=" + this.sound + ", largeIconLeft=" + this.largeIconLeft + ")";
    }

    @Deprecated(message = "deprecated in v2")
    public static /* synthetic */ void getStyle$annotations() {
    }

    @Deprecated(message = "Deprecated in v2")
    public static /* synthetic */ void getSubTitle$annotations() {
    }
}
