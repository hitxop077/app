package com.paytm.notification.models;

import android.graphics.Color;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated(message = "PaytmNotificationConfig replaces NotificationProjectConfig")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u00012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010/\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010\t2\u0006\u00101\u001a\u00020\tH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\"\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\"\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\"\u0010\"\u001a\u0004\u0018\u00010#8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\"\u0010,\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010\u0017¨\u00063"}, d2 = {"Lcom/paytm/notification/models/NotificationProjectConfig;", "", "builder", "Lcom/paytm/notification/models/NotificationProjectConfig$Builder;", "<init>", "(Lcom/paytm/notification/models/NotificationProjectConfig$Builder;)V", "getBuilder", "()Lcom/paytm/notification/models/NotificationProjectConfig$Builder;", "appId", "", "getAppId$paytmnotification_paytmRelease", "()Ljava/lang/String;", "senderId", "getSenderId$paytmnotification_paytmRelease", "appKey", "getAppKey$paytmnotification_paytmRelease", "apiKey", "getApiKey$paytmnotification_paytmRelease", "flashPrimaryColor", "", "getFlashPrimaryColor$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "setFlashPrimaryColor$paytmnotification_paytmRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "flashPrimaryColorFromResource", "getFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "setFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "flashSecondaryColor", "getFlashSecondaryColor$paytmnotification_paytmRelease", "setFlashSecondaryColor$paytmnotification_paytmRelease", "flashSecondaryColorFromResource", "getFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "setFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "showFlashFromPush", "", "getShowFlashFromPush$paytmnotification_paytmRelease", "()Ljava/lang/Boolean;", "setShowFlashFromPush$paytmnotification_paytmRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "notificationAccentColor", "getNotificationAccentColor$paytmnotification_paytmRelease", "setNotificationAccentColor$paytmnotification_paytmRelease", "notificationAccentColorFromResource", "getNotificationAccentColorFromResource$paytmnotification_paytmRelease", "setNotificationAccentColorFromResource$paytmnotification_paytmRelease", "parseColor", "hexColor", "defaultColor", "Builder", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationProjectConfig {

    @SerializedName("apiKey")
    private final String apiKey;

    @SerializedName("appId")
    private final String appId;

    @SerializedName("appKey")
    private final String appKey;
    private final Builder builder;

    @SerializedName("flashPrimaryColor")
    private Integer flashPrimaryColor;

    @SerializedName("flashPrimaryColorFromResource")
    private Integer flashPrimaryColorFromResource;

    @SerializedName("flashSecondaryColor")
    private Integer flashSecondaryColor;

    @SerializedName("flashSecondaryColorFromResource")
    private Integer flashSecondaryColorFromResource;

    @SerializedName("notificationAccentColor")
    private Integer notificationAccentColor;

    @SerializedName("notificationAccentColorFromResource")
    private Integer notificationAccentColorFromResource;

    @SerializedName("senderId")
    private final String senderId;

    @SerializedName("showFlashFromPush")
    private Boolean showFlashFromPush;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010<\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010=\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010?\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010?\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0017J\u000e\u0010@\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0017J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010B\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0017J\u000e\u0010C\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0005J\u000e\u0010C\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u0017J\u000e\u0010D\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\"\u0010 \u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\"\u0010#\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R \u0010*\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\tR\"\u0010-\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010\u001bR\"\u00100\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR\"\u00103\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\"\u00106\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u0010\u001b¨\u0006E"}, d2 = {"Lcom/paytm/notification/models/NotificationProjectConfig$Builder;", "", "<init>", "()V", "appId", "", "getAppId$paytmnotification_paytmRelease", "()Ljava/lang/String;", "setAppId$paytmnotification_paytmRelease", "(Ljava/lang/String;)V", "senderId", "getSenderId$paytmnotification_paytmRelease", "setSenderId$paytmnotification_paytmRelease", "appKey", "getAppKey$paytmnotification_paytmRelease", "setAppKey$paytmnotification_paytmRelease", "apiKey", "getApiKey$paytmnotification_paytmRelease", "setApiKey$paytmnotification_paytmRelease", "flashPrimaryColor", "getFlashPrimaryColor$paytmnotification_paytmRelease", "setFlashPrimaryColor$paytmnotification_paytmRelease", "flashPrimaryColorFromResource", "", "getFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "setFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "flashSecondaryColor", "getFlashSecondaryColor$paytmnotification_paytmRelease", "setFlashSecondaryColor$paytmnotification_paytmRelease", "flashSecondaryColorFromResource", "getFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "setFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "showFlashFromPush", "", "getShowFlashFromPush$paytmnotification_paytmRelease", "()Ljava/lang/Boolean;", "setShowFlashFromPush$paytmnotification_paytmRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "notificationAccentColor", "getNotificationAccentColor$paytmnotification_paytmRelease", "setNotificationAccentColor$paytmnotification_paytmRelease", "notificationAccentColorFromResource", "getNotificationAccentColorFromResource$paytmnotification_paytmRelease", "setNotificationAccentColorFromResource$paytmnotification_paytmRelease", "flashPrimaryColorInt", "getFlashPrimaryColorInt$paytmnotification_paytmRelease", "setFlashPrimaryColorInt$paytmnotification_paytmRelease", "flashSecondaryColorInt", "getFlashSecondaryColorInt$paytmnotification_paytmRelease", "setFlashSecondaryColorInt$paytmnotification_paytmRelease", "notificationAccentColorInt", "getNotificationAccentColorInt$paytmnotification_paytmRelease", "setNotificationAccentColorInt$paytmnotification_paytmRelease", "build", "Lcom/paytm/notification/models/NotificationProjectConfig;", "setAppId", "setSenderId", "setAppKey", "setApiKey", "setFlashPrimaryColor", "setFlashSecondaryColor", "setFlashPrimaryColorFromResource", "setFlashSecondaryColorFromResource", "setNotificationAccentColor", "setNotificationAccentColorFromResource", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @SerializedName("apiKey")
        private String apiKey;

        @SerializedName("appId")
        private String appId;

        @SerializedName("appKey")
        private String appKey;

        @SerializedName("flashPrimaryColor")
        private String flashPrimaryColor;

        @SerializedName("flashPrimaryColorFromResource")
        private Integer flashPrimaryColorFromResource;

        @SerializedName("flashPrimaryColorInt")
        private Integer flashPrimaryColorInt;

        @SerializedName("flashSecondaryColor")
        private String flashSecondaryColor;

        @SerializedName("flashSecondaryColorFromResource")
        private Integer flashSecondaryColorFromResource;

        @SerializedName("flashSecondaryColorInt")
        private Integer flashSecondaryColorInt;

        @SerializedName("notificationAccentColor")
        private String notificationAccentColor;

        @SerializedName("notificationAccentColorFromResource")
        private Integer notificationAccentColorFromResource;

        @SerializedName("notificationAccentColorInt")
        private Integer notificationAccentColorInt;

        @SerializedName("senderId")
        private String senderId;

        @SerializedName("showFlashFromPush")
        private Boolean showFlashFromPush;

        public final NotificationProjectConfig build() {
            return new NotificationProjectConfig(this, null);
        }

        /* JADX INFO: renamed from: getApiKey$paytmnotification_paytmRelease, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        /* JADX INFO: renamed from: getAppId$paytmnotification_paytmRelease, reason: from getter */
        public final String getAppId() {
            return this.appId;
        }

        /* JADX INFO: renamed from: getAppKey$paytmnotification_paytmRelease, reason: from getter */
        public final String getAppKey() {
            return this.appKey;
        }

        /* JADX INFO: renamed from: getFlashPrimaryColor$paytmnotification_paytmRelease, reason: from getter */
        public final String getFlashPrimaryColor() {
            return this.flashPrimaryColor;
        }

        /* JADX INFO: renamed from: getFlashPrimaryColorFromResource$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getFlashPrimaryColorFromResource() {
            return this.flashPrimaryColorFromResource;
        }

        /* JADX INFO: renamed from: getFlashPrimaryColorInt$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getFlashPrimaryColorInt() {
            return this.flashPrimaryColorInt;
        }

        /* JADX INFO: renamed from: getFlashSecondaryColor$paytmnotification_paytmRelease, reason: from getter */
        public final String getFlashSecondaryColor() {
            return this.flashSecondaryColor;
        }

        /* JADX INFO: renamed from: getFlashSecondaryColorFromResource$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getFlashSecondaryColorFromResource() {
            return this.flashSecondaryColorFromResource;
        }

        /* JADX INFO: renamed from: getFlashSecondaryColorInt$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getFlashSecondaryColorInt() {
            return this.flashSecondaryColorInt;
        }

        /* JADX INFO: renamed from: getNotificationAccentColor$paytmnotification_paytmRelease, reason: from getter */
        public final String getNotificationAccentColor() {
            return this.notificationAccentColor;
        }

        /* JADX INFO: renamed from: getNotificationAccentColorFromResource$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getNotificationAccentColorFromResource() {
            return this.notificationAccentColorFromResource;
        }

        /* JADX INFO: renamed from: getNotificationAccentColorInt$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getNotificationAccentColorInt() {
            return this.notificationAccentColorInt;
        }

        /* JADX INFO: renamed from: getSenderId$paytmnotification_paytmRelease, reason: from getter */
        public final String getSenderId() {
            return this.senderId;
        }

        /* JADX INFO: renamed from: getShowFlashFromPush$paytmnotification_paytmRelease, reason: from getter */
        public final Boolean getShowFlashFromPush() {
            return this.showFlashFromPush;
        }

        public final Builder setApiKey(String apiKey) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            this.apiKey = apiKey;
            return this;
        }

        public final void setApiKey$paytmnotification_paytmRelease(String str) {
            this.apiKey = str;
        }

        public final Builder setAppId(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.appId = appId;
            return this;
        }

        public final void setAppId$paytmnotification_paytmRelease(String str) {
            this.appId = str;
        }

        public final Builder setAppKey(String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.appKey = appKey;
            return this;
        }

        public final void setAppKey$paytmnotification_paytmRelease(String str) {
            this.appKey = str;
        }

        public final Builder setFlashPrimaryColor(String flashPrimaryColor) {
            Intrinsics.checkNotNullParameter(flashPrimaryColor, "flashPrimaryColor");
            this.flashPrimaryColor = flashPrimaryColor;
            return this;
        }

        public final void setFlashPrimaryColor$paytmnotification_paytmRelease(String str) {
            this.flashPrimaryColor = str;
        }

        public final Builder setFlashPrimaryColorFromResource(int flashPrimaryColorFromResource) {
            this.flashPrimaryColorFromResource = Integer.valueOf(flashPrimaryColorFromResource);
            return this;
        }

        public final void setFlashPrimaryColorFromResource$paytmnotification_paytmRelease(Integer num) {
            this.flashPrimaryColorFromResource = num;
        }

        public final void setFlashPrimaryColorInt$paytmnotification_paytmRelease(Integer num) {
            this.flashPrimaryColorInt = num;
        }

        public final Builder setFlashSecondaryColor(String flashSecondaryColor) {
            Intrinsics.checkNotNullParameter(flashSecondaryColor, "flashSecondaryColor");
            this.flashSecondaryColor = flashSecondaryColor;
            return this;
        }

        public final void setFlashSecondaryColor$paytmnotification_paytmRelease(String str) {
            this.flashSecondaryColor = str;
        }

        public final Builder setFlashSecondaryColorFromResource(int flashSecondaryColorFromResource) {
            this.flashSecondaryColorFromResource = Integer.valueOf(flashSecondaryColorFromResource);
            return this;
        }

        public final void setFlashSecondaryColorFromResource$paytmnotification_paytmRelease(Integer num) {
            this.flashSecondaryColorFromResource = num;
        }

        public final void setFlashSecondaryColorInt$paytmnotification_paytmRelease(Integer num) {
            this.flashSecondaryColorInt = num;
        }

        public final Builder setNotificationAccentColor(String notificationAccentColor) {
            Intrinsics.checkNotNullParameter(notificationAccentColor, "notificationAccentColor");
            this.notificationAccentColor = notificationAccentColor;
            return this;
        }

        public final void setNotificationAccentColor$paytmnotification_paytmRelease(String str) {
            this.notificationAccentColor = str;
        }

        public final Builder setNotificationAccentColorFromResource(int notificationAccentColorFromResource) {
            this.notificationAccentColorFromResource = Integer.valueOf(notificationAccentColorFromResource);
            return this;
        }

        public final void setNotificationAccentColorFromResource$paytmnotification_paytmRelease(Integer num) {
            this.notificationAccentColorFromResource = num;
        }

        public final void setNotificationAccentColorInt$paytmnotification_paytmRelease(Integer num) {
            this.notificationAccentColorInt = num;
        }

        public final Builder setSenderId(String senderId) {
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            this.senderId = senderId;
            return this;
        }

        public final void setSenderId$paytmnotification_paytmRelease(String str) {
            this.senderId = str;
        }

        public final void setShowFlashFromPush$paytmnotification_paytmRelease(Boolean bool) {
            this.showFlashFromPush = bool;
        }

        public final Builder showFlashFromPush(boolean showFlashFromPush) {
            this.showFlashFromPush = Boolean.valueOf(showFlashFromPush);
            return this;
        }

        public final Builder setFlashPrimaryColor(int flashPrimaryColorInt) {
            this.flashPrimaryColorInt = Integer.valueOf(flashPrimaryColorInt);
            return this;
        }

        public final Builder setFlashSecondaryColor(int flashSecondaryColorInt) {
            this.flashSecondaryColorInt = Integer.valueOf(flashSecondaryColorInt);
            return this;
        }

        public final Builder setNotificationAccentColor(int notificationAccentColorInt) {
            this.notificationAccentColorInt = Integer.valueOf(notificationAccentColorInt);
            return this;
        }
    }

    public /* synthetic */ NotificationProjectConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final int parseColor(String hexColor, String defaultColor) {
        try {
            return Color.parseColor(hexColor);
        } catch (Exception unused) {
            return Color.parseColor(defaultColor);
        }
    }

    /* JADX INFO: renamed from: getApiKey$paytmnotification_paytmRelease, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    /* JADX INFO: renamed from: getAppId$paytmnotification_paytmRelease, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: getAppKey$paytmnotification_paytmRelease, reason: from getter */
    public final String getAppKey() {
        return this.appKey;
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    /* JADX INFO: renamed from: getFlashPrimaryColor$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getFlashPrimaryColor() {
        return this.flashPrimaryColor;
    }

    /* JADX INFO: renamed from: getFlashPrimaryColorFromResource$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getFlashPrimaryColorFromResource() {
        return this.flashPrimaryColorFromResource;
    }

    /* JADX INFO: renamed from: getFlashSecondaryColor$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getFlashSecondaryColor() {
        return this.flashSecondaryColor;
    }

    /* JADX INFO: renamed from: getFlashSecondaryColorFromResource$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getFlashSecondaryColorFromResource() {
        return this.flashSecondaryColorFromResource;
    }

    /* JADX INFO: renamed from: getNotificationAccentColor$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getNotificationAccentColor() {
        return this.notificationAccentColor;
    }

    /* JADX INFO: renamed from: getNotificationAccentColorFromResource$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getNotificationAccentColorFromResource() {
        return this.notificationAccentColorFromResource;
    }

    /* JADX INFO: renamed from: getSenderId$paytmnotification_paytmRelease, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* JADX INFO: renamed from: getShowFlashFromPush$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getShowFlashFromPush() {
        return this.showFlashFromPush;
    }

    public final void setFlashPrimaryColor$paytmnotification_paytmRelease(Integer num) {
        this.flashPrimaryColor = num;
    }

    public final void setFlashPrimaryColorFromResource$paytmnotification_paytmRelease(Integer num) {
        this.flashPrimaryColorFromResource = num;
    }

    public final void setFlashSecondaryColor$paytmnotification_paytmRelease(Integer num) {
        this.flashSecondaryColor = num;
    }

    public final void setFlashSecondaryColorFromResource$paytmnotification_paytmRelease(Integer num) {
        this.flashSecondaryColorFromResource = num;
    }

    public final void setNotificationAccentColor$paytmnotification_paytmRelease(Integer num) {
        this.notificationAccentColor = num;
    }

    public final void setNotificationAccentColorFromResource$paytmnotification_paytmRelease(Integer num) {
        this.notificationAccentColorFromResource = num;
    }

    public final void setShowFlashFromPush$paytmnotification_paytmRelease(Boolean bool) {
        this.showFlashFromPush = bool;
    }

    private NotificationProjectConfig(Builder builder) {
        Integer notificationAccentColorInt;
        Integer flashSecondaryColorInt;
        Integer flashPrimaryColorInt;
        this.builder = builder;
        this.appId = builder.getAppId();
        this.senderId = builder.getSenderId();
        this.appKey = builder.getAppKey();
        this.apiKey = builder.getApiKey();
        this.flashPrimaryColor = Integer.valueOf(parseColor(builder.getFlashPrimaryColor(), SFConstants.SF_WHITE_COLOR_CONSTANT));
        if (builder.getFlashPrimaryColorInt() != null && ((flashPrimaryColorInt = builder.getFlashPrimaryColorInt()) == null || flashPrimaryColorInt.intValue() != 0)) {
            this.flashPrimaryColor = builder.getFlashPrimaryColorInt();
        }
        this.flashPrimaryColorFromResource = builder.getFlashPrimaryColorFromResource();
        this.flashSecondaryColor = Integer.valueOf(parseColor(builder.getFlashSecondaryColor(), "#504efa"));
        if (builder.getFlashSecondaryColorInt() != null && ((flashSecondaryColorInt = builder.getFlashSecondaryColorInt()) == null || flashSecondaryColorInt.intValue() != 0)) {
            this.flashSecondaryColor = builder.getFlashSecondaryColorInt();
        }
        this.flashSecondaryColorFromResource = builder.getFlashSecondaryColorFromResource();
        this.notificationAccentColor = Integer.valueOf(parseColor(builder.getNotificationAccentColor(), "#012b72"));
        if (builder.getNotificationAccentColorInt() != null && ((notificationAccentColorInt = builder.getNotificationAccentColorInt()) == null || notificationAccentColorInt.intValue() != 0)) {
            this.notificationAccentColor = builder.getNotificationAccentColorInt();
        }
        this.notificationAccentColorFromResource = builder.getNotificationAccentColorFromResource();
        this.showFlashFromPush = builder.getShowFlashFromPush();
    }
}
