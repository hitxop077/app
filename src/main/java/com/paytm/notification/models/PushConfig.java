package com.paytm.notification.models;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated(message = "PaytmNotificationConfig replaces PushConfig")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0000X\u0081\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u00020\u00168\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0000X\u0081\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000b¨\u0006!"}, d2 = {"Lcom/paytm/notification/models/PushConfig;", "", "builder", "Lcom/paytm/notification/models/PushConfig$Builder;", "<init>", "(Lcom/paytm/notification/models/PushConfig$Builder;)V", "getBuilder", "()Lcom/paytm/notification/models/PushConfig$Builder;", "appVersion", "", "getAppVersion$paytmnotification_paytmRelease", "()Ljava/lang/String;", "clientName", "getClientName$paytmnotification_paytmRelease", SFMiYa.KEY_SECRET, "getSecret$paytmnotification_paytmRelease", "msgIcon", "", "getMsgIcon$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", SDKConstants.KEY_STAGING_API, "", "getStaging$paytmnotification_paytmRelease$annotations", "()V", "getStaging$paytmnotification_paytmRelease", "()Z", "loginMode", "getLoginMode$paytmnotification_paytmRelease", "configEndPoints", "getConfigEndPoints$paytmnotification_paytmRelease", "Builder", "SDKMode", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushConfig {
    public static final String CLIENT_LOGIN = "loginSdk";

    /* JADX INFO: renamed from: SDKMode, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SERVER_LOGIN = "loginApp";

    @SerializedName("appVersion")
    private final String appVersion;
    private final Builder builder;

    @SerializedName("clientName")
    private final String clientName;

    @SerializedName("configEndPoints")
    private final String configEndPoints;

    @SerializedName("loginMode")
    private final String loginMode;

    @SerializedName("msgIcon")
    private final Integer msgIcon;

    @SerializedName(SFMiYa.KEY_SECRET)
    private final String secret;

    @SerializedName(SDKConstants.KEY_STAGING_API)
    private final boolean staging;

    /* JADX INFO: renamed from: com.paytm.notification.models.PushConfig$SDKMode, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/paytm/notification/models/PushConfig$SDKMode;", "", "<init>", "()V", "CLIENT_LOGIN", "", "getCLIENT_LOGIN$annotations", "SERVER_LOGIN", "getSERVER_LOGIN$annotations", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Deprecated(message = "Use PaytmNotificationConfig.CLIENT_LOGIN")
        public static /* synthetic */ void getCLIENT_LOGIN$annotations() {
        }

        @Deprecated(message = "Use PaytmNotificationConfig.SERVER_LOGIN")
        public static /* synthetic */ void getSERVER_LOGIN$annotations() {
        }
    }

    public /* synthetic */ PushConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX INFO: renamed from: getAppVersion$paytmnotification_paytmRelease, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    /* JADX INFO: renamed from: getClientName$paytmnotification_paytmRelease, reason: from getter */
    public final String getClientName() {
        return this.clientName;
    }

    /* JADX INFO: renamed from: getConfigEndPoints$paytmnotification_paytmRelease, reason: from getter */
    public final String getConfigEndPoints() {
        return this.configEndPoints;
    }

    /* JADX INFO: renamed from: getLoginMode$paytmnotification_paytmRelease, reason: from getter */
    public final String getLoginMode() {
        return this.loginMode;
    }

    /* JADX INFO: renamed from: getMsgIcon$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getMsgIcon() {
        return this.msgIcon;
    }

    /* JADX INFO: renamed from: getSecret$paytmnotification_paytmRelease, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: getStaging$paytmnotification_paytmRelease, reason: from getter */
    public final boolean getStaging() {
        return this.staging;
    }

    private PushConfig(Builder builder) {
        this.builder = builder;
        this.appVersion = builder.getAppVersion();
        this.clientName = builder.getClientName();
        this.secret = builder.getSecret();
        this.msgIcon = builder.getMsgIcon();
        this.staging = builder.getStaging();
        this.loginMode = builder.getLoginMode();
        this.configEndPoints = builder.getConfigEndPoints();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010$\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010%\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010&\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0015\u0010'\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010*\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010+\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0005J\u0014\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010.\u001a\u00020/R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0007\"\u0004\b \u0010\tR \u0010!\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0007\"\u0004\b#\u0010\t¨\u00060"}, d2 = {"Lcom/paytm/notification/models/PushConfig$Builder;", "", "<init>", "()V", "appVersion", "", "getAppVersion$paytmnotification_paytmRelease", "()Ljava/lang/String;", "setAppVersion$paytmnotification_paytmRelease", "(Ljava/lang/String;)V", "clientName", "getClientName$paytmnotification_paytmRelease", "setClientName$paytmnotification_paytmRelease", SFMiYa.KEY_SECRET, "getSecret$paytmnotification_paytmRelease", "setSecret$paytmnotification_paytmRelease", "msgIcon", "", "getMsgIcon$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "setMsgIcon$paytmnotification_paytmRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", SDKConstants.KEY_STAGING_API, "", "getStaging$paytmnotification_paytmRelease$annotations", "getStaging$paytmnotification_paytmRelease", "()Z", "setStaging$paytmnotification_paytmRelease", "(Z)V", "loginMode", "getLoginMode$paytmnotification_paytmRelease", "setLoginMode$paytmnotification_paytmRelease", "configEndPoints", "getConfigEndPoints$paytmnotification_paytmRelease", "setConfigEndPoints$paytmnotification_paytmRelease", "setAppVersion", "setClientName", "setSecret", "setMsgIcon", "(Ljava/lang/Integer;)Lcom/paytm/notification/models/PushConfig$Builder;", "setStaging", "setSDKMode", "setConfigEndPoints", "getStringWithoutSlashInTheEnd", "serverEndPoints", "build", "Lcom/paytm/notification/models/PushConfig;", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @SerializedName("appVersion")
        private String appVersion;

        @SerializedName("clientName")
        private String clientName;

        @SerializedName("configEndPoints")
        private String configEndPoints;

        @SerializedName("loginMode")
        private String loginMode = "loginApp";

        @SerializedName("msgIcon")
        private Integer msgIcon;

        @SerializedName(SFMiYa.KEY_SECRET)
        private String secret;

        @SerializedName(SDKConstants.KEY_STAGING_API)
        private boolean staging;

        private final String getStringWithoutSlashInTheEnd(String serverEndPoints) {
            return (TextUtils.isEmpty(serverEndPoints) || serverEndPoints == null || !StringsKt.endsWith$default(serverEndPoints, "/", false, 2, (Object) null)) ? serverEndPoints : getStringWithoutSlashInTheEnd(StringsKt.dropLast(serverEndPoints, 1));
        }

        public final PushConfig build() {
            return new PushConfig(this, null);
        }

        /* JADX INFO: renamed from: getAppVersion$paytmnotification_paytmRelease, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        /* JADX INFO: renamed from: getClientName$paytmnotification_paytmRelease, reason: from getter */
        public final String getClientName() {
            return this.clientName;
        }

        /* JADX INFO: renamed from: getConfigEndPoints$paytmnotification_paytmRelease, reason: from getter */
        public final String getConfigEndPoints() {
            return this.configEndPoints;
        }

        /* JADX INFO: renamed from: getLoginMode$paytmnotification_paytmRelease, reason: from getter */
        public final String getLoginMode() {
            return this.loginMode;
        }

        /* JADX INFO: renamed from: getMsgIcon$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getMsgIcon() {
            return this.msgIcon;
        }

        /* JADX INFO: renamed from: getSecret$paytmnotification_paytmRelease, reason: from getter */
        public final String getSecret() {
            return this.secret;
        }

        /* JADX INFO: renamed from: getStaging$paytmnotification_paytmRelease, reason: from getter */
        public final boolean getStaging() {
            return this.staging;
        }

        public final Builder setAppVersion(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }

        public final void setAppVersion$paytmnotification_paytmRelease(String str) {
            this.appVersion = str;
        }

        public final Builder setClientName(String clientName) {
            this.clientName = clientName;
            return this;
        }

        public final void setClientName$paytmnotification_paytmRelease(String str) {
            this.clientName = str;
        }

        public final Builder setConfigEndPoints(String configEndPoints) {
            this.configEndPoints = getStringWithoutSlashInTheEnd(configEndPoints);
            return this;
        }

        public final void setConfigEndPoints$paytmnotification_paytmRelease(String str) {
            this.configEndPoints = str;
        }

        public final void setLoginMode$paytmnotification_paytmRelease(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.loginMode = str;
        }

        public final Builder setMsgIcon(Integer msgIcon) {
            this.msgIcon = msgIcon;
            return this;
        }

        public final void setMsgIcon$paytmnotification_paytmRelease(Integer num) {
            this.msgIcon = num;
        }

        public final Builder setSDKMode(String loginMode) {
            if (loginMode == null) {
                loginMode = "loginApp";
            }
            this.loginMode = loginMode;
            return this;
        }

        public final Builder setSecret(String secret) {
            this.secret = secret;
            return this;
        }

        public final void setSecret$paytmnotification_paytmRelease(String str) {
            this.secret = str;
        }

        @Deprecated(message = "Note: This method is deprecated. To show debug logs, enable showDebugLogs at init(context: Context, pushConfig: PushConfig, projectConfig: NotificationProjectConfig, channelProviderCallback: ChannelProviderCallback?, showDebugLogs: Boolean, errorReportCallback: ErrorReportCallback?)")
        public final Builder setStaging(boolean staging) {
            this.staging = staging;
            return this;
        }

        public final void setStaging$paytmnotification_paytmRelease(boolean z10) {
            this.staging = z10;
        }

        @Deprecated(message = "Note: This method is deprecated. To show debug logs, enable showDebugLogs at init(context: Context, pushConfig: PushConfig, projectConfig: NotificationProjectConfig, channelProviderCallback: ChannelProviderCallback?, showDebugLogs: Boolean, errorReportCallback: ErrorReportCallback?)")
        public static /* synthetic */ void getStaging$paytmnotification_paytmRelease$annotations() {
        }
    }

    @Deprecated(message = "Note: This method is deprecated. To show debug logs, enable showDebugLogs at init(context: Context, pushConfig: PushConfig, projectConfig: NotificationProjectConfig, channelProviderCallback: ChannelProviderCallback?, showDebugLogs: Boolean, errorReportCallback: ErrorReportCallback?)")
    public static /* synthetic */ void getStaging$paytmnotification_paytmRelease$annotations() {
    }
}
