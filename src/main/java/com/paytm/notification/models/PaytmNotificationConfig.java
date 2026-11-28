package com.paytm.notification.models;

import android.graphics.Color;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\bd\u0018\u0000 \u008b\u00012\u00020\u0001:\u0004\u008a\u0001\u008b\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0007\u0010\u0085\u0001\u001a\u00020(J\u001c\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00182\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0003\u0010\u0088\u0001J\t\u0010\u0089\u0001\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR \u0010\u0011\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR \u0010\u0014\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\"\u0010!\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010\u001cR\"\u0010$\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001cR\"\u0010'\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\"\u00101\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b2\u0010\u001a\"\u0004\b3\u0010\u001cR \u00104\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u000b\"\u0004\b6\u0010\rR \u00107\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u000b\"\u0004\b9\u0010\rR \u0010:\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000b\"\u0004\b<\u0010\rR\"\u0010=\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b>\u0010\u001a\"\u0004\b?\u0010\u001cR \u0010@\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u000b\"\u0004\bB\u0010\rR \u0010C\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u000b\"\u0004\bE\u0010\rR \u0010F\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u000b\"\u0004\bH\u0010\rR \u0010I\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u000b\"\u0004\bK\u0010\rR \u0010L\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u000b\"\u0004\bN\u0010\rR \u0010O\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u000b\"\u0004\bQ\u0010\rR\"\u0010R\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\bS\u0010\u001a\"\u0004\bT\u0010\u001cR\"\u0010U\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\bV\u0010\u001a\"\u0004\bW\u0010\u001cR\"\u0010X\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bY\u0010*\"\u0004\bZ\u0010,R\"\u0010[\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b\\\u0010*\"\u0004\b]\u0010,R \u0010^\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u000b\"\u0004\b`\u0010\rR \u0010a\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u000b\"\u0004\bc\u0010\rR \u0010d\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u000b\"\u0004\bf\u0010\rR \u0010g\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u000b\"\u0004\bi\u0010\rR\"\u0010j\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bk\u0010*\"\u0004\bl\u0010,R \u0010m\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u000b\"\u0004\bo\u0010\rR\"\u0010p\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bq\u0010*\"\u0004\br\u0010,R \u0010s\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u000b\"\u0004\bu\u0010\rR \u0010v\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u000b\"\u0004\bx\u0010\rR \u0010y\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u000b\"\u0004\b{\u0010\rR \u0010|\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u000b\"\u0004\b~\u0010\rR$\u0010\u007f\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0081\u000e¢\u0006\u0012\n\u0002\u0010-\u001a\u0005\b\u0080\u0001\u0010*\"\u0005\b\u0081\u0001\u0010,R#\u0010\u0082\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u000b\"\u0005\b\u0084\u0001\u0010\r¨\u0006\u008c\u0001"}, d2 = {"Lcom/paytm/notification/models/PaytmNotificationConfig;", "", "builder", "Lcom/paytm/notification/models/PaytmNotificationConfig$Builder;", "<init>", "(Lcom/paytm/notification/models/PaytmNotificationConfig$Builder;)V", "getBuilder", "()Lcom/paytm/notification/models/PaytmNotificationConfig$Builder;", "appId", "", "getAppId$paytmnotification_paytmRelease", "()Ljava/lang/String;", "setAppId$paytmnotification_paytmRelease", "(Ljava/lang/String;)V", "senderId", "getSenderId$paytmnotification_paytmRelease", "setSenderId$paytmnotification_paytmRelease", "appKey", "getAppKey$paytmnotification_paytmRelease", "setAppKey$paytmnotification_paytmRelease", "apiKey", "getApiKey$paytmnotification_paytmRelease", "setApiKey$paytmnotification_paytmRelease", "flashPrimaryColor", "", "getFlashPrimaryColor$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "setFlashPrimaryColor$paytmnotification_paytmRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "flashPrimaryColorFromResource", "getFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "setFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "flashSecondaryColor", "getFlashSecondaryColor$paytmnotification_paytmRelease", "setFlashSecondaryColor$paytmnotification_paytmRelease", "flashSecondaryColorFromResource", "getFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "setFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "showFlashFromPush", "", "getShowFlashFromPush$paytmnotification_paytmRelease", "()Ljava/lang/Boolean;", "setShowFlashFromPush$paytmnotification_paytmRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "notificationAccentColor", "getNotificationAccentColor$paytmnotification_paytmRelease", "setNotificationAccentColor$paytmnotification_paytmRelease", "notificationAccentColorFromResource", "getNotificationAccentColorFromResource$paytmnotification_paytmRelease", "setNotificationAccentColorFromResource$paytmnotification_paytmRelease", "appVersion", "getAppVersion$paytmnotification_paytmRelease", "setAppVersion$paytmnotification_paytmRelease", "clientName", "getClientName$paytmnotification_paytmRelease", "setClientName$paytmnotification_paytmRelease", SFMiYa.KEY_SECRET, "getSecret$paytmnotification_paytmRelease", "setSecret$paytmnotification_paytmRelease", "msgIcon", "getMsgIcon$paytmnotification_paytmRelease", "setMsgIcon$paytmnotification_paytmRelease", "loginMode", "getLoginMode$paytmnotification_paytmRelease", "setLoginMode$paytmnotification_paytmRelease", "configEndPoints", "getConfigEndPoints$paytmnotification_paytmRelease", "setConfigEndPoints$paytmnotification_paytmRelease", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "getCustomerId$paytmnotification_paytmRelease", "setCustomerId$paytmnotification_paytmRelease", "serverEndPoints", "getServerEndPoints$paytmnotification_paytmRelease", "setServerEndPoints$paytmnotification_paytmRelease", "flashEndPoint", "getFlashEndPoint$paytmnotification_paytmRelease", "setFlashEndPoint$paytmnotification_paytmRelease", "eventBatchEndPoint", "getEventBatchEndPoint$paytmnotification_paytmRelease", "setEventBatchEndPoint$paytmnotification_paytmRelease", "eventBatchFrequency", "getEventBatchFrequency$paytmnotification_paytmRelease", "setEventBatchFrequency$paytmnotification_paytmRelease", "eventBatchSize", "getEventBatchSize$paytmnotification_paytmRelease", "setEventBatchSize$paytmnotification_paytmRelease", "isFlashEnabled", "isFlashEnabled$paytmnotification_paytmRelease", "setFlashEnabled$paytmnotification_paytmRelease", "isPushEnabled", "isPushEnabled$paytmnotification_paytmRelease", "setPushEnabled$paytmnotification_paytmRelease", "remoteConfig", "getRemoteConfig$paytmnotification_paytmRelease", "setRemoteConfig$paytmnotification_paytmRelease", "deviceId", "getDeviceId$paytmnotification_paytmRelease", "setDeviceId$paytmnotification_paytmRelease", "appLanguage", "getAppLanguage$paytmnotification_paytmRelease", "setAppLanguage$paytmnotification_paytmRelease", "buildFlavour", "getBuildFlavour$paytmnotification_paytmRelease", "setBuildFlavour$paytmnotification_paytmRelease", "showDebugLogs", "getShowDebugLogs$paytmnotification_paytmRelease", "setShowDebugLogs$paytmnotification_paytmRelease", "bankPushEndPoint", "getBankPushEndPoint$paytmnotification_paytmRelease", "setBankPushEndPoint$paytmnotification_paytmRelease", "isBankPushEnabled", "isBankPushEnabled$paytmnotification_paytmRelease", "setBankPushEnabled$paytmnotification_paytmRelease", "bankPushSecret", "getBankPushSecret$paytmnotification_paytmRelease", "setBankPushSecret$paytmnotification_paytmRelease", "isStickyPushEnable", "isStickyPushEnable$paytmnotification_paytmRelease", "setStickyPushEnable$paytmnotification_paytmRelease", "isStickyTimerPush", "isStickyTimerPush$paytmnotification_paytmRelease", "setStickyTimerPush$paytmnotification_paytmRelease", "pushCleanAge", "getPushCleanAge$paytmnotification_paytmRelease", "setPushCleanAge$paytmnotification_paytmRelease", "isCompressionEnabled", "isCompressionEnabled$paytmnotification_paytmRelease", "setCompressionEnabled$paytmnotification_paytmRelease", "serverEndPointFull", "getServerEndPointFull$paytmnotification_paytmRelease", "setServerEndPointFull$paytmnotification_paytmRelease", "handleLogin", "parseColor", "hexColor", "(Ljava/lang/String;)Ljava/lang/Integer;", "toString", "Builder", "Companion", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmNotificationConfig {
    public static final String CLIENT_LOGIN = "loginSdk";
    public static final String SERVER_LOGIN = "loginApp";

    @SerializedName("apiKey")
    private String apiKey;

    @SerializedName("appId")
    private String appId;

    @SerializedName("appKey")
    private String appKey;

    @SerializedName("appLanguage")
    private String appLanguage;

    @SerializedName("appVersion")
    private String appVersion;

    @SerializedName("bankPushEndPoint")
    private String bankPushEndPoint;

    @SerializedName("bankPushSecret")
    private String bankPushSecret;

    @SerializedName("buildFlavour")
    private String buildFlavour;
    private final Builder builder;

    @SerializedName("clientName")
    private String clientName;

    @SerializedName("configEndPoints")
    private String configEndPoints;

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("deviceId")
    private String deviceId;

    @SerializedName("eventBatchEndPoint")
    private String eventBatchEndPoint;

    @SerializedName("eventBatchFrequency")
    private Integer eventBatchFrequency;

    @SerializedName("eventBatchSize")
    private Integer eventBatchSize;

    @SerializedName("flashEndPoint")
    private String flashEndPoint;

    @SerializedName("flashPrimaryColor")
    private Integer flashPrimaryColor;

    @SerializedName("flashPrimaryColorFromResource")
    private Integer flashPrimaryColorFromResource;

    @SerializedName("flashSecondaryColor")
    private Integer flashSecondaryColor;

    @SerializedName("flashSecondaryColorFromResource")
    private Integer flashSecondaryColorFromResource;

    @SerializedName("isBankPushEnabled")
    private Boolean isBankPushEnabled;

    @SerializedName("isCompressionEnabled")
    private Boolean isCompressionEnabled;

    @SerializedName("isFlashEnabled")
    private Boolean isFlashEnabled;

    @SerializedName("isPushEnabled")
    private Boolean isPushEnabled;

    @SerializedName("stickyNotification")
    private String isStickyPushEnable;

    @SerializedName("stickyTimerPush")
    private String isStickyTimerPush;

    @SerializedName("loginMode")
    private String loginMode;

    @SerializedName("msgIcon")
    private Integer msgIcon;

    @SerializedName("notificationAccentColor")
    private Integer notificationAccentColor;

    @SerializedName("notificationAccentColorFromResource")
    private Integer notificationAccentColorFromResource;

    @SerializedName("pushCleanAge")
    private String pushCleanAge;

    @SerializedName("remoteConfig")
    private String remoteConfig;

    @SerializedName(SFMiYa.KEY_SECRET)
    private String secret;

    @SerializedName("senderId")
    private String senderId;

    @SerializedName("serverEndPointFull")
    private String serverEndPointFull;

    @SerializedName("serverEndPoints")
    private String serverEndPoints;

    @SerializedName("showDebugLogs")
    private Boolean showDebugLogs;

    @SerializedName("showFlashFromPush")
    private Boolean showFlashFromPush;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010c\u001a\u00020dJ\u000e\u0010e\u001a\u00020\u00002\u0006\u0010`\u001a\u00020\u0005J\u000e\u0010f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010g\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010h\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010i\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010j\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010k\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010j\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010k\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010l\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u001aJ\u000e\u0010m\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u001aJ\u000e\u0010n\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010n\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u001aJ\u000e\u0010o\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u001aJ\u000e\u00102\u001a\u00020\u00002\u0006\u00102\u001a\u000203J\u0010\u0010p\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010\u0005J\u0010\u0010q\u001a\u00020\u00002\b\u0010?\u001a\u0004\u0018\u00010\u0005J\u0010\u0010r\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010\u0005J\u0015\u0010s\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010tJ\u0010\u0010u\u001a\u00020\u00002\b\u0010H\u001a\u0004\u0018\u00010\u0005J\u0010\u0010v\u001a\u00020\u00002\b\u0010K\u001a\u0004\u0018\u00010\u0005J\u000e\u0010w\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0005J\u0014\u0010x\u001a\u0004\u0018\u00010\u00052\b\u0010y\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010z\u001a\u00020\u00002\b\u0010{\u001a\u0004\u0018\u00010\u0005J\u0010\u0010|\u001a\u00020\u00002\b\u0010}\u001a\u0004\u0018\u00010\u0005J\u0010\u0010~\u001a\u00020\u00002\b\u0010T\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u007f\u001a\u00020\u00002\u0006\u0010Z\u001a\u000203J\u0011\u0010\u0080\u0001\u001a\u00020\u00002\b\u0010y\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\u0081\u0001\u001a\u00020\u00002\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0005R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR \u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR \u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR \u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\"\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\"\u0010#\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR\"\u0010&\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR \u0010)\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\tR\"\u0010,\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\"\u0010/\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b0\u0010\u001c\"\u0004\b1\u0010\u001eR\"\u00102\u001a\u0004\u0018\u0001038\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u00109\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR \u0010<\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\tR \u0010?\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0007\"\u0004\bA\u0010\tR \u0010B\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\tR\"\u0010E\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010\u001eR \u0010H\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\tR \u0010K\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0007\"\u0004\bM\u0010\tR \u0010N\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0007\"\u0004\bP\u0010\tR \u0010Q\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\tR \u0010T\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0007\"\u0004\bV\u0010\tR \u0010W\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\tR\"\u0010Z\u001a\u0004\u0018\u0001038\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b[\u00105\"\u0004\b\\\u00107R \u0010]\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u0007\"\u0004\b_\u0010\tR \u0010`\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u0007\"\u0004\bb\u0010\t¨\u0006\u0083\u0001"}, d2 = {"Lcom/paytm/notification/models/PaytmNotificationConfig$Builder;", "", "<init>", "()V", "appId", "", "getAppId$paytmnotification_paytmRelease", "()Ljava/lang/String;", "setAppId$paytmnotification_paytmRelease", "(Ljava/lang/String;)V", "senderId", "getSenderId$paytmnotification_paytmRelease", "setSenderId$paytmnotification_paytmRelease", "appKey", "getAppKey$paytmnotification_paytmRelease", "setAppKey$paytmnotification_paytmRelease", "apiKey", "getApiKey$paytmnotification_paytmRelease", "setApiKey$paytmnotification_paytmRelease", "flashPrimaryColor", "getFlashPrimaryColor$paytmnotification_paytmRelease", "setFlashPrimaryColor$paytmnotification_paytmRelease", "flashSecondaryColor", "getFlashSecondaryColor$paytmnotification_paytmRelease", "setFlashSecondaryColor$paytmnotification_paytmRelease", "flashPrimaryColorInt", "", "getFlashPrimaryColorInt$paytmnotification_paytmRelease", "()Ljava/lang/Integer;", "setFlashPrimaryColorInt$paytmnotification_paytmRelease", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "flashSecondaryColorInt", "getFlashSecondaryColorInt$paytmnotification_paytmRelease", "setFlashSecondaryColorInt$paytmnotification_paytmRelease", "flashPrimaryColorFromResource", "getFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "setFlashPrimaryColorFromResource$paytmnotification_paytmRelease", "flashSecondaryColorFromResource", "getFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "setFlashSecondaryColorFromResource$paytmnotification_paytmRelease", "notificationAccentColor", "getNotificationAccentColor$paytmnotification_paytmRelease", "setNotificationAccentColor$paytmnotification_paytmRelease", "notificationAccentColorInt", "getNotificationAccentColorInt$paytmnotification_paytmRelease", "setNotificationAccentColorInt$paytmnotification_paytmRelease", "notificationAccentColorFromResource", "getNotificationAccentColorFromResource$paytmnotification_paytmRelease", "setNotificationAccentColorFromResource$paytmnotification_paytmRelease", "showFlashFromPush", "", "getShowFlashFromPush$paytmnotification_paytmRelease", "()Ljava/lang/Boolean;", "setShowFlashFromPush$paytmnotification_paytmRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "deviceId", "getDeviceId$paytmnotification_paytmRelease", "setDeviceId$paytmnotification_paytmRelease", "appVersion", "getAppVersion$paytmnotification_paytmRelease", "setAppVersion$paytmnotification_paytmRelease", "clientName", "getClientName$paytmnotification_paytmRelease", "setClientName$paytmnotification_paytmRelease", SFMiYa.KEY_SECRET, "getSecret$paytmnotification_paytmRelease", "setSecret$paytmnotification_paytmRelease", "msgIcon", "getMsgIcon$paytmnotification_paytmRelease", "setMsgIcon$paytmnotification_paytmRelease", "loginMode", "getLoginMode$paytmnotification_paytmRelease", "setLoginMode$paytmnotification_paytmRelease", "configEndPoints", "getConfigEndPoints$paytmnotification_paytmRelease", "setConfigEndPoints$paytmnotification_paytmRelease", "bankPushSecret", "getBankPushSecret$paytmnotification_paytmRelease", "setBankPushSecret$paytmnotification_paytmRelease", "stickyPush", "getStickyPush$paytmnotification_paytmRelease", "setStickyPush$paytmnotification_paytmRelease", "stickyTimerPush", "getStickyTimerPush$paytmnotification_paytmRelease", "setStickyTimerPush$paytmnotification_paytmRelease", "pushCleanAge", "getPushCleanAge$paytmnotification_paytmRelease", "setPushCleanAge$paytmnotification_paytmRelease", "isCompressionEnabled", "isCompressionEnabled$paytmnotification_paytmRelease", "setCompressionEnabled$paytmnotification_paytmRelease", "serverEndPointFull", "getServerEndPointFull$paytmnotification_paytmRelease", "setServerEndPointFull$paytmnotification_paytmRelease", "remoteConfig", "getRemoteConfig$paytmnotification_paytmRelease", "setRemoteConfig$paytmnotification_paytmRelease", "build", "Lcom/paytm/notification/models/PaytmNotificationConfig;", "setRemoteConfig", "setAppId", "setSenderId", "setAppKey", "setApiKey", "setFlashPrimaryColor", "setFlashSecondaryColor", "setFlashPrimaryColorFromResource", "setFlashSecondaryColorFromResource", "setNotificationAccentColor", "setNotificationAccentColorFromResource", "setAppVersion", "setClientName", "setSecret", "setMsgIcon", "(Ljava/lang/Integer;)Lcom/paytm/notification/models/PaytmNotificationConfig$Builder;", "setSDKMode", "setConfigEndPoints", "setDeviceId", "getStringWithoutSlashInTheEnd", "serverEndPoints", "setBankPushSecret", "bankSecret", "setStickyNotification", "sticky", "setStickyTimerPush", "setIsCompressionEnabled", "setSeverEndPointFull", "setPushCleanAge", "age", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @SerializedName("apiKey")
        private String apiKey;

        @SerializedName("appId")
        private String appId;

        @SerializedName("appKey")
        private String appKey;

        @SerializedName("appVersion")
        private String appVersion;

        @SerializedName("bankPushSecret")
        private String bankPushSecret;

        @SerializedName("clientName")
        private String clientName;

        @SerializedName("configEndPoints")
        private String configEndPoints;

        @SerializedName("deviceId")
        private String deviceId;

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

        @SerializedName("isCompressionEnabled")
        private Boolean isCompressionEnabled;

        @SerializedName("loginMode")
        private String loginMode;

        @SerializedName("msgIcon")
        private Integer msgIcon;

        @SerializedName("notificationAccentColor")
        private String notificationAccentColor;

        @SerializedName("notificationAccentColorFromResource")
        private Integer notificationAccentColorFromResource;

        @SerializedName("notificationAccentColorInt")
        private Integer notificationAccentColorInt;

        @SerializedName("pushCleanAge")
        private String pushCleanAge;

        @SerializedName("remoteConfig")
        private String remoteConfig;

        @SerializedName(SFMiYa.KEY_SECRET)
        private String secret;

        @SerializedName("senderId")
        private String senderId;

        @SerializedName("serverEndPointFull")
        private String serverEndPointFull;

        @SerializedName("showFlashFromPush")
        private Boolean showFlashFromPush;

        @SerializedName("stickyNotification")
        private String stickyPush;

        @SerializedName("stickyTimerPush")
        private String stickyTimerPush;

        private final String getStringWithoutSlashInTheEnd(String serverEndPoints) {
            return (TextUtils.isEmpty(serverEndPoints) || serverEndPoints == null || !StringsKt.endsWith$default(serverEndPoints, "/", false, 2, (Object) null)) ? serverEndPoints : getStringWithoutSlashInTheEnd(StringsKt.dropLast(serverEndPoints, 1));
        }

        public final PaytmNotificationConfig build() {
            return new PaytmNotificationConfig(this, null);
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

        /* JADX INFO: renamed from: getAppVersion$paytmnotification_paytmRelease, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        /* JADX INFO: renamed from: getBankPushSecret$paytmnotification_paytmRelease, reason: from getter */
        public final String getBankPushSecret() {
            return this.bankPushSecret;
        }

        /* JADX INFO: renamed from: getClientName$paytmnotification_paytmRelease, reason: from getter */
        public final String getClientName() {
            return this.clientName;
        }

        /* JADX INFO: renamed from: getConfigEndPoints$paytmnotification_paytmRelease, reason: from getter */
        public final String getConfigEndPoints() {
            return this.configEndPoints;
        }

        /* JADX INFO: renamed from: getDeviceId$paytmnotification_paytmRelease, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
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

        /* JADX INFO: renamed from: getLoginMode$paytmnotification_paytmRelease, reason: from getter */
        public final String getLoginMode() {
            return this.loginMode;
        }

        /* JADX INFO: renamed from: getMsgIcon$paytmnotification_paytmRelease, reason: from getter */
        public final Integer getMsgIcon() {
            return this.msgIcon;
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

        /* JADX INFO: renamed from: getPushCleanAge$paytmnotification_paytmRelease, reason: from getter */
        public final String getPushCleanAge() {
            return this.pushCleanAge;
        }

        /* JADX INFO: renamed from: getRemoteConfig$paytmnotification_paytmRelease, reason: from getter */
        public final String getRemoteConfig() {
            return this.remoteConfig;
        }

        /* JADX INFO: renamed from: getSecret$paytmnotification_paytmRelease, reason: from getter */
        public final String getSecret() {
            return this.secret;
        }

        /* JADX INFO: renamed from: getSenderId$paytmnotification_paytmRelease, reason: from getter */
        public final String getSenderId() {
            return this.senderId;
        }

        /* JADX INFO: renamed from: getServerEndPointFull$paytmnotification_paytmRelease, reason: from getter */
        public final String getServerEndPointFull() {
            return this.serverEndPointFull;
        }

        /* JADX INFO: renamed from: getShowFlashFromPush$paytmnotification_paytmRelease, reason: from getter */
        public final Boolean getShowFlashFromPush() {
            return this.showFlashFromPush;
        }

        /* JADX INFO: renamed from: getStickyPush$paytmnotification_paytmRelease, reason: from getter */
        public final String getStickyPush() {
            return this.stickyPush;
        }

        /* JADX INFO: renamed from: getStickyTimerPush$paytmnotification_paytmRelease, reason: from getter */
        public final String getStickyTimerPush() {
            return this.stickyTimerPush;
        }

        /* JADX INFO: renamed from: isCompressionEnabled$paytmnotification_paytmRelease, reason: from getter */
        public final Boolean getIsCompressionEnabled() {
            return this.isCompressionEnabled;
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

        public final Builder setAppVersion(String appVersion) {
            this.appVersion = appVersion;
            return this;
        }

        public final void setAppVersion$paytmnotification_paytmRelease(String str) {
            this.appVersion = str;
        }

        public final Builder setBankPushSecret(String bankSecret) {
            this.bankPushSecret = bankSecret;
            return this;
        }

        public final void setBankPushSecret$paytmnotification_paytmRelease(String str) {
            this.bankPushSecret = str;
        }

        public final Builder setClientName(String clientName) {
            this.clientName = clientName;
            return this;
        }

        public final void setClientName$paytmnotification_paytmRelease(String str) {
            this.clientName = str;
        }

        public final void setCompressionEnabled$paytmnotification_paytmRelease(Boolean bool) {
            this.isCompressionEnabled = bool;
        }

        public final Builder setConfigEndPoints(String configEndPoints) {
            this.configEndPoints = getStringWithoutSlashInTheEnd(configEndPoints);
            return this;
        }

        public final void setConfigEndPoints$paytmnotification_paytmRelease(String str) {
            this.configEndPoints = str;
        }

        public final Builder setDeviceId(String deviceId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            this.deviceId = deviceId;
            return this;
        }

        public final void setDeviceId$paytmnotification_paytmRelease(String str) {
            this.deviceId = str;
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

        public final Builder setIsCompressionEnabled(boolean isCompressionEnabled) {
            this.isCompressionEnabled = Boolean.valueOf(isCompressionEnabled);
            return this;
        }

        public final void setLoginMode$paytmnotification_paytmRelease(String str) {
            this.loginMode = str;
        }

        public final Builder setMsgIcon(Integer msgIcon) {
            this.msgIcon = msgIcon;
            return this;
        }

        public final void setMsgIcon$paytmnotification_paytmRelease(Integer num) {
            this.msgIcon = num;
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

        public final Builder setPushCleanAge(String age) {
            this.pushCleanAge = age;
            return this;
        }

        public final void setPushCleanAge$paytmnotification_paytmRelease(String str) {
            this.pushCleanAge = str;
        }

        public final Builder setRemoteConfig(String remoteConfig) {
            Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
            this.remoteConfig = remoteConfig;
            return this;
        }

        public final void setRemoteConfig$paytmnotification_paytmRelease(String str) {
            this.remoteConfig = str;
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

        public final Builder setSenderId(String senderId) {
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            this.senderId = senderId;
            return this;
        }

        public final void setSenderId$paytmnotification_paytmRelease(String str) {
            this.senderId = str;
        }

        public final void setServerEndPointFull$paytmnotification_paytmRelease(String str) {
            this.serverEndPointFull = str;
        }

        public final Builder setSeverEndPointFull(String serverEndPoints) {
            this.serverEndPointFull = serverEndPoints;
            return this;
        }

        public final void setShowFlashFromPush$paytmnotification_paytmRelease(Boolean bool) {
            this.showFlashFromPush = bool;
        }

        public final Builder setStickyNotification(String sticky) {
            this.stickyPush = sticky;
            return this;
        }

        public final void setStickyPush$paytmnotification_paytmRelease(String str) {
            this.stickyPush = str;
        }

        public final Builder setStickyTimerPush(String stickyTimerPush) {
            this.stickyTimerPush = stickyTimerPush;
            return this;
        }

        public final void setStickyTimerPush$paytmnotification_paytmRelease(String str) {
            this.stickyTimerPush = str;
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

    public /* synthetic */ PaytmNotificationConfig(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private final Integer parseColor(String hexColor) {
        if (hexColor == null) {
            return null;
        }
        try {
            return Integer.valueOf(Color.parseColor(hexColor));
        } catch (Exception unused) {
            return null;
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

    /* JADX INFO: renamed from: getAppLanguage$paytmnotification_paytmRelease, reason: from getter */
    public final String getAppLanguage() {
        return this.appLanguage;
    }

    /* JADX INFO: renamed from: getAppVersion$paytmnotification_paytmRelease, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: getBankPushEndPoint$paytmnotification_paytmRelease, reason: from getter */
    public final String getBankPushEndPoint() {
        return this.bankPushEndPoint;
    }

    /* JADX INFO: renamed from: getBankPushSecret$paytmnotification_paytmRelease, reason: from getter */
    public final String getBankPushSecret() {
        return this.bankPushSecret;
    }

    /* JADX INFO: renamed from: getBuildFlavour$paytmnotification_paytmRelease, reason: from getter */
    public final String getBuildFlavour() {
        return this.buildFlavour;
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

    /* JADX INFO: renamed from: getCustomerId$paytmnotification_paytmRelease, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: getDeviceId$paytmnotification_paytmRelease, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: getEventBatchEndPoint$paytmnotification_paytmRelease, reason: from getter */
    public final String getEventBatchEndPoint() {
        return this.eventBatchEndPoint;
    }

    /* JADX INFO: renamed from: getEventBatchFrequency$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getEventBatchFrequency() {
        return this.eventBatchFrequency;
    }

    /* JADX INFO: renamed from: getEventBatchSize$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getEventBatchSize() {
        return this.eventBatchSize;
    }

    /* JADX INFO: renamed from: getFlashEndPoint$paytmnotification_paytmRelease, reason: from getter */
    public final String getFlashEndPoint() {
        return this.flashEndPoint;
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

    /* JADX INFO: renamed from: getLoginMode$paytmnotification_paytmRelease, reason: from getter */
    public final String getLoginMode() {
        return this.loginMode;
    }

    /* JADX INFO: renamed from: getMsgIcon$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getMsgIcon() {
        return this.msgIcon;
    }

    /* JADX INFO: renamed from: getNotificationAccentColor$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getNotificationAccentColor() {
        return this.notificationAccentColor;
    }

    /* JADX INFO: renamed from: getNotificationAccentColorFromResource$paytmnotification_paytmRelease, reason: from getter */
    public final Integer getNotificationAccentColorFromResource() {
        return this.notificationAccentColorFromResource;
    }

    /* JADX INFO: renamed from: getPushCleanAge$paytmnotification_paytmRelease, reason: from getter */
    public final String getPushCleanAge() {
        return this.pushCleanAge;
    }

    /* JADX INFO: renamed from: getRemoteConfig$paytmnotification_paytmRelease, reason: from getter */
    public final String getRemoteConfig() {
        return this.remoteConfig;
    }

    /* JADX INFO: renamed from: getSecret$paytmnotification_paytmRelease, reason: from getter */
    public final String getSecret() {
        return this.secret;
    }

    /* JADX INFO: renamed from: getSenderId$paytmnotification_paytmRelease, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* JADX INFO: renamed from: getServerEndPointFull$paytmnotification_paytmRelease, reason: from getter */
    public final String getServerEndPointFull() {
        return this.serverEndPointFull;
    }

    /* JADX INFO: renamed from: getServerEndPoints$paytmnotification_paytmRelease, reason: from getter */
    public final String getServerEndPoints() {
        return this.serverEndPoints;
    }

    /* JADX INFO: renamed from: getShowDebugLogs$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getShowDebugLogs() {
        return this.showDebugLogs;
    }

    /* JADX INFO: renamed from: getShowFlashFromPush$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getShowFlashFromPush() {
        return this.showFlashFromPush;
    }

    public final boolean handleLogin() {
        String str = this.loginMode;
        return str == null || Intrinsics.areEqual(str, "loginSdk");
    }

    /* JADX INFO: renamed from: isBankPushEnabled$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getIsBankPushEnabled() {
        return this.isBankPushEnabled;
    }

    /* JADX INFO: renamed from: isCompressionEnabled$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getIsCompressionEnabled() {
        return this.isCompressionEnabled;
    }

    /* JADX INFO: renamed from: isFlashEnabled$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getIsFlashEnabled() {
        return this.isFlashEnabled;
    }

    /* JADX INFO: renamed from: isPushEnabled$paytmnotification_paytmRelease, reason: from getter */
    public final Boolean getIsPushEnabled() {
        return this.isPushEnabled;
    }

    /* JADX INFO: renamed from: isStickyPushEnable$paytmnotification_paytmRelease, reason: from getter */
    public final String getIsStickyPushEnable() {
        return this.isStickyPushEnable;
    }

    /* JADX INFO: renamed from: isStickyTimerPush$paytmnotification_paytmRelease, reason: from getter */
    public final String getIsStickyTimerPush() {
        return this.isStickyTimerPush;
    }

    public final void setApiKey$paytmnotification_paytmRelease(String str) {
        this.apiKey = str;
    }

    public final void setAppId$paytmnotification_paytmRelease(String str) {
        this.appId = str;
    }

    public final void setAppKey$paytmnotification_paytmRelease(String str) {
        this.appKey = str;
    }

    public final void setAppLanguage$paytmnotification_paytmRelease(String str) {
        this.appLanguage = str;
    }

    public final void setAppVersion$paytmnotification_paytmRelease(String str) {
        this.appVersion = str;
    }

    public final void setBankPushEnabled$paytmnotification_paytmRelease(Boolean bool) {
        this.isBankPushEnabled = bool;
    }

    public final void setBankPushEndPoint$paytmnotification_paytmRelease(String str) {
        this.bankPushEndPoint = str;
    }

    public final void setBankPushSecret$paytmnotification_paytmRelease(String str) {
        this.bankPushSecret = str;
    }

    public final void setBuildFlavour$paytmnotification_paytmRelease(String str) {
        this.buildFlavour = str;
    }

    public final void setClientName$paytmnotification_paytmRelease(String str) {
        this.clientName = str;
    }

    public final void setCompressionEnabled$paytmnotification_paytmRelease(Boolean bool) {
        this.isCompressionEnabled = bool;
    }

    public final void setConfigEndPoints$paytmnotification_paytmRelease(String str) {
        this.configEndPoints = str;
    }

    public final void setCustomerId$paytmnotification_paytmRelease(String str) {
        this.customerId = str;
    }

    public final void setDeviceId$paytmnotification_paytmRelease(String str) {
        this.deviceId = str;
    }

    public final void setEventBatchEndPoint$paytmnotification_paytmRelease(String str) {
        this.eventBatchEndPoint = str;
    }

    public final void setEventBatchFrequency$paytmnotification_paytmRelease(Integer num) {
        this.eventBatchFrequency = num;
    }

    public final void setEventBatchSize$paytmnotification_paytmRelease(Integer num) {
        this.eventBatchSize = num;
    }

    public final void setFlashEnabled$paytmnotification_paytmRelease(Boolean bool) {
        this.isFlashEnabled = bool;
    }

    public final void setFlashEndPoint$paytmnotification_paytmRelease(String str) {
        this.flashEndPoint = str;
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

    public final void setLoginMode$paytmnotification_paytmRelease(String str) {
        this.loginMode = str;
    }

    public final void setMsgIcon$paytmnotification_paytmRelease(Integer num) {
        this.msgIcon = num;
    }

    public final void setNotificationAccentColor$paytmnotification_paytmRelease(Integer num) {
        this.notificationAccentColor = num;
    }

    public final void setNotificationAccentColorFromResource$paytmnotification_paytmRelease(Integer num) {
        this.notificationAccentColorFromResource = num;
    }

    public final void setPushCleanAge$paytmnotification_paytmRelease(String str) {
        this.pushCleanAge = str;
    }

    public final void setPushEnabled$paytmnotification_paytmRelease(Boolean bool) {
        this.isPushEnabled = bool;
    }

    public final void setRemoteConfig$paytmnotification_paytmRelease(String str) {
        this.remoteConfig = str;
    }

    public final void setSecret$paytmnotification_paytmRelease(String str) {
        this.secret = str;
    }

    public final void setSenderId$paytmnotification_paytmRelease(String str) {
        this.senderId = str;
    }

    public final void setServerEndPointFull$paytmnotification_paytmRelease(String str) {
        this.serverEndPointFull = str;
    }

    public final void setServerEndPoints$paytmnotification_paytmRelease(String str) {
        this.serverEndPoints = str;
    }

    public final void setShowDebugLogs$paytmnotification_paytmRelease(Boolean bool) {
        this.showDebugLogs = bool;
    }

    public final void setShowFlashFromPush$paytmnotification_paytmRelease(Boolean bool) {
        this.showFlashFromPush = bool;
    }

    public final void setStickyPushEnable$paytmnotification_paytmRelease(String str) {
        this.isStickyPushEnable = str;
    }

    public final void setStickyTimerPush$paytmnotification_paytmRelease(String str) {
        this.isStickyTimerPush = str;
    }

    public String toString() {
        String str = this.appId;
        String str2 = "";
        if (str != null) {
            str2 = "appId=" + str + ", ";
        }
        String str3 = this.senderId;
        if (str3 != null) {
            str2 = str2 + "senderId=" + str3 + ", ";
        }
        String str4 = this.appKey;
        if (str4 != null) {
            str2 = str2 + "appKey=" + str4 + ", ";
        }
        String str5 = this.apiKey;
        if (str5 != null) {
            str2 = str2 + "apiKey=" + str5 + ", ";
        }
        Integer num = this.flashPrimaryColor;
        if (num != null) {
            str2 = str2 + "flashPrimaryColor=" + num + ", ";
        }
        Integer num2 = this.flashPrimaryColorFromResource;
        if (num2 != null) {
            str2 = str2 + "flashPrimaryColorFromResource=" + num2 + ", ";
        }
        Integer num3 = this.flashSecondaryColor;
        if (num3 != null) {
            str2 = str2 + "flashSecondaryColor=" + num3 + ", ";
        }
        Integer num4 = this.flashSecondaryColorFromResource;
        if (num4 != null) {
            str2 = str2 + "flashSecondaryColorFromResource=" + num4 + ", ";
        }
        Boolean bool = this.showFlashFromPush;
        if (bool != null) {
            str2 = str2 + "showFlashFromPush=" + bool + ", ";
        }
        Integer num5 = this.notificationAccentColor;
        if (num5 != null) {
            str2 = str2 + "notificationAccentColor=" + num5 + ", ";
        }
        Integer num6 = this.notificationAccentColorFromResource;
        if (num6 != null) {
            str2 = str2 + "notificationAccentColorFromResource=" + num6 + ", ";
        }
        String str6 = this.appVersion;
        if (str6 != null) {
            str2 = str2 + "appVersion=" + str6 + ", ";
        }
        String str7 = this.clientName;
        if (str7 != null) {
            str2 = str2 + "clientName=" + str7 + ", ";
        }
        String str8 = this.secret;
        if (str8 != null) {
            str2 = str2 + "secret=" + str8 + ", ";
        }
        Integer num7 = this.msgIcon;
        if (num7 != null) {
            str2 = str2 + "msgIcon=" + num7 + ", ";
        }
        String str9 = this.loginMode;
        if (str9 != null) {
            str2 = str2 + "loginMode=" + str9 + ", ";
        }
        String str10 = this.configEndPoints;
        if (str10 != null) {
            str2 = str2 + "configEndPoints=" + str10 + ", ";
        }
        String str11 = this.customerId;
        if (str11 != null) {
            str2 = str2 + "customerId=" + str11 + ", ";
        }
        String str12 = this.serverEndPoints;
        if (str12 != null) {
            str2 = str2 + "serverEndPoints=" + str12 + ", ";
        }
        String str13 = this.flashEndPoint;
        if (str13 != null) {
            str2 = str2 + "flashEndPoint=" + str13 + ", ";
        }
        String str14 = this.eventBatchEndPoint;
        if (str14 != null) {
            str2 = str2 + "eventBatchEndPoint=" + str14 + ", ";
        }
        String str15 = this.serverEndPointFull;
        if (str15 != null) {
            str2 = str2 + "serverEndPointFull=" + str15 + ", ";
        }
        Integer num8 = this.eventBatchFrequency;
        if (num8 != null) {
            str2 = str2 + "eventBatchFrequency=" + num8 + ", ";
        }
        Integer num9 = this.eventBatchSize;
        if (num9 != null) {
            str2 = str2 + "eventBatchSize=" + num9 + ", ";
        }
        Boolean bool2 = this.isFlashEnabled;
        if (bool2 != null) {
            str2 = str2 + "isFlashEnabled=" + bool2 + ", ";
        }
        Boolean bool3 = this.isPushEnabled;
        if (bool3 != null) {
            str2 = str2 + "isPushEnabled=" + bool3 + ", ";
        }
        String str16 = this.deviceId;
        if (str16 != null) {
            str2 = str2 + "deviceId=" + str16 + ", ";
        }
        String str17 = this.appLanguage;
        if (str17 != null) {
            str2 = str2 + "appLanguage=" + str17 + ", ";
        }
        Boolean bool4 = this.showDebugLogs;
        if (bool4 != null) {
            str2 = str2 + "showDebugLogs=" + bool4 + ", ";
        }
        String str18 = this.bankPushEndPoint;
        if (str18 != null) {
            str2 = str2 + "bankPushEndPoint=" + str18 + ", ";
        }
        Boolean bool5 = this.isBankPushEnabled;
        if (bool5 != null) {
            str2 = str2 + "isBankPushEnabled=" + bool5 + ", ";
        }
        String str19 = this.bankPushSecret;
        if (str19 != null) {
            str2 = str2 + "bankPushSecret=" + str19 + " ";
        }
        String str20 = this.isStickyPushEnable;
        if (str20 != null) {
            str2 = str2 + "isStickyPushEnable=" + str20 + " ";
        }
        String str21 = this.isStickyTimerPush;
        if (str21 != null) {
            str2 = str2 + "isStickyTimerPush=" + str21 + " ";
        }
        Boolean bool6 = this.isCompressionEnabled;
        if (bool6 != null) {
            str2 = str2 + "isCompressionEnabled=" + bool6 + " ";
        }
        String str22 = this.serverEndPointFull;
        if (str22 != null) {
            str2 = str2 + "serverEndPointFull=" + str22 + " ";
        }
        String str23 = this.pushCleanAge;
        if (str23 == null) {
            return str2;
        }
        return str2 + "pushCleanAge=" + str23 + " ";
    }

    private PaytmNotificationConfig(Builder builder) {
        Integer notificationAccentColorInt;
        Integer flashSecondaryColorInt;
        Integer flashPrimaryColorInt;
        this.builder = builder;
        this.appId = builder.getAppId();
        this.senderId = builder.getSenderId();
        this.appKey = builder.getAppKey();
        this.apiKey = builder.getApiKey();
        this.flashPrimaryColor = parseColor(builder.getFlashPrimaryColor());
        if (builder.getFlashPrimaryColorInt() != null && ((flashPrimaryColorInt = builder.getFlashPrimaryColorInt()) == null || flashPrimaryColorInt.intValue() != 0)) {
            this.flashPrimaryColor = builder.getFlashPrimaryColorInt();
        }
        this.flashPrimaryColorFromResource = builder.getFlashPrimaryColorFromResource();
        this.flashSecondaryColor = parseColor(builder.getFlashSecondaryColor());
        if (builder.getFlashSecondaryColorInt() != null && ((flashSecondaryColorInt = builder.getFlashSecondaryColorInt()) == null || flashSecondaryColorInt.intValue() != 0)) {
            this.flashSecondaryColor = builder.getFlashSecondaryColorInt();
        }
        this.flashSecondaryColorFromResource = builder.getFlashSecondaryColorFromResource();
        this.notificationAccentColor = parseColor(builder.getNotificationAccentColor());
        if (builder.getNotificationAccentColorInt() != null && ((notificationAccentColorInt = builder.getNotificationAccentColorInt()) == null || notificationAccentColorInt.intValue() != 0)) {
            this.notificationAccentColor = builder.getNotificationAccentColorInt();
        }
        this.notificationAccentColorFromResource = builder.getNotificationAccentColorFromResource();
        this.showFlashFromPush = builder.getShowFlashFromPush();
        this.appVersion = builder.getAppVersion();
        this.clientName = builder.getClientName();
        this.secret = builder.getSecret();
        this.msgIcon = builder.getMsgIcon();
        this.loginMode = builder.getLoginMode();
        this.configEndPoints = builder.getConfigEndPoints();
        this.deviceId = builder.getDeviceId();
        this.bankPushSecret = builder.getBankPushSecret();
        this.isStickyPushEnable = builder.getStickyPush();
        this.isStickyTimerPush = builder.getStickyTimerPush();
        this.pushCleanAge = builder.getPushCleanAge();
        this.isCompressionEnabled = builder.getIsCompressionEnabled();
        this.serverEndPointFull = builder.getServerEndPointFull();
        this.remoteConfig = builder.getRemoteConfig();
    }
}
