package com.paytm.notification.models;

import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.annotations.SerializedName;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u0000 =2\u00020\u0001:\u0001=BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJb\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010%\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010.R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u00102R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u00106R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010%\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u0010(R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00109\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/paytm/notification/models/MethodQueueObject;", "", "", "methodType", SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "Lcom/paytm/notification/models/PaytmNotificationConfig;", "paytmNotificationConfig", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;", "notificationInterceptor", "fcmToken", "", "notificationSoundEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/notification/models/PaytmNotificationConfig;Lcom/google/firebase/messaging/RemoteMessage;Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/paytm/notification/models/PaytmNotificationConfig;", "component4", "()Lcom/google/firebase/messaging/RemoteMessage;", "component5", "()Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;", "component6", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/notification/models/PaytmNotificationConfig;Lcom/google/firebase/messaging/RemoteMessage;Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;Ljava/lang/String;Z)Lcom/paytm/notification/models/MethodQueueObject;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMethodType", "setMethodType", "(Ljava/lang/String;)V", "getCustomerId", "setCustomerId", "Lcom/paytm/notification/models/PaytmNotificationConfig;", "getPaytmNotificationConfig", "setPaytmNotificationConfig", "(Lcom/paytm/notification/models/PaytmNotificationConfig;)V", "Lcom/google/firebase/messaging/RemoteMessage;", "getRemoteMessage", "setRemoteMessage", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;", "getNotificationInterceptor", "setNotificationInterceptor", "(Lcom/paytm/notification/fcm/PaytmNotificationService$AAnYcst;)V", "getFcmToken", "setFcmToken", "Z", "getNotificationSoundEnabled", "setNotificationSoundEnabled", "(Z)V", "Companion", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MethodQueueObject {
    public static final String GET_FCM_TOKEN_JOB = "GET_FCM_TOKEN_JOB";
    public static final String GET_MSG_COUNT_AND_LOG_SDK_VERSION_CHANGE = "GET_MSG_COUNT_AND_LOG_SDK_VERSION_CHANGE";
    public static final String INIT_COMPONENT = "INIT_COMPONENT";
    public static final String LOGIN_JOB = "LOGIN_JOB";
    public static final String LOGOUT = "LOGOUT";
    public static final String LOGOUT_JOB = "LOGOUT_JOB";
    public static final String ON_ACTIVITY_RESUME_AFTER_PAUSE = "ON_ACTIVITY_RESUME_AFTER_PAUSE";
    public static final String ON_MESSAGE_RECEIVED = "ON_MESSAGE_RECEIVED";
    public static final String ON_NEW_FCM_TOKEN = "ON_NEW_FCM_TOKEN";
    public static final String SEND_ACTIVITY_LOG = "SEND_ACTIVITY_LOG";
    public static final String SET_SOUND_NOTIF_USER_PREF = "SET_SOUND_NOTIF_USER_PREF";
    public static final String SYNC_FLASH_STATUS_JOB = "SYNC_FLASH_STATUS_JOB";
    public static final String UPDATE_CONFIG = "UPDATE_CONFIG";
    public static final String UPDATE_CUSTOMER_ID = "UPDATE_CUSTOMER_ID";

    @SerializedName(SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID)
    private String customerId;

    @SerializedName("fcmToken")
    private String fcmToken;

    @SerializedName("methodType")
    private String methodType;

    @SerializedName("notificationInterceptor")
    private PaytmNotificationService.AAnYcst notificationInterceptor;

    @SerializedName("notificationSoundEnabled")
    private boolean notificationSoundEnabled;

    @SerializedName("paytmNotificationConfig")
    private PaytmNotificationConfig paytmNotificationConfig;

    @SerializedName("remoteMessage")
    private RemoteMessage remoteMessage;

    public MethodQueueObject() {
        this(null, null, null, null, null, null, false, 127, null);
    }

    public static /* synthetic */ MethodQueueObject copy$default(MethodQueueObject methodQueueObject, String str, String str2, PaytmNotificationConfig paytmNotificationConfig, RemoteMessage remoteMessage, PaytmNotificationService.AAnYcst aAnYcst, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = methodQueueObject.methodType;
        }
        if ((i10 & 2) != 0) {
            str2 = methodQueueObject.customerId;
        }
        if ((i10 & 4) != 0) {
            paytmNotificationConfig = methodQueueObject.paytmNotificationConfig;
        }
        if ((i10 & 8) != 0) {
            remoteMessage = methodQueueObject.remoteMessage;
        }
        if ((i10 & 16) != 0) {
            aAnYcst = methodQueueObject.notificationInterceptor;
        }
        if ((i10 & 32) != 0) {
            str3 = methodQueueObject.fcmToken;
        }
        if ((i10 & 64) != 0) {
            z10 = methodQueueObject.notificationSoundEnabled;
        }
        String str4 = str3;
        boolean z11 = z10;
        PaytmNotificationService.AAnYcst aAnYcst2 = aAnYcst;
        PaytmNotificationConfig paytmNotificationConfig2 = paytmNotificationConfig;
        return methodQueueObject.copy(str, str2, paytmNotificationConfig2, remoteMessage, aAnYcst2, str4, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethodType() {
        return this.methodType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaytmNotificationConfig getPaytmNotificationConfig() {
        return this.paytmNotificationConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RemoteMessage getRemoteMessage() {
        return this.remoteMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PaytmNotificationService.AAnYcst getNotificationInterceptor() {
        return this.notificationInterceptor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFcmToken() {
        return this.fcmToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getNotificationSoundEnabled() {
        return this.notificationSoundEnabled;
    }

    public final MethodQueueObject copy(String methodType, String customerId, PaytmNotificationConfig paytmNotificationConfig, RemoteMessage remoteMessage, PaytmNotificationService.AAnYcst notificationInterceptor, String fcmToken, boolean notificationSoundEnabled) {
        return new MethodQueueObject(methodType, customerId, paytmNotificationConfig, remoteMessage, notificationInterceptor, fcmToken, notificationSoundEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MethodQueueObject)) {
            return false;
        }
        MethodQueueObject methodQueueObject = (MethodQueueObject) other;
        return Intrinsics.areEqual(this.methodType, methodQueueObject.methodType) && Intrinsics.areEqual(this.customerId, methodQueueObject.customerId) && Intrinsics.areEqual(this.paytmNotificationConfig, methodQueueObject.paytmNotificationConfig) && Intrinsics.areEqual(this.remoteMessage, methodQueueObject.remoteMessage) && Intrinsics.areEqual(this.notificationInterceptor, methodQueueObject.notificationInterceptor) && Intrinsics.areEqual(this.fcmToken, methodQueueObject.fcmToken) && this.notificationSoundEnabled == methodQueueObject.notificationSoundEnabled;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getFcmToken() {
        return this.fcmToken;
    }

    public final String getMethodType() {
        return this.methodType;
    }

    public final PaytmNotificationService.AAnYcst getNotificationInterceptor() {
        return this.notificationInterceptor;
    }

    public final boolean getNotificationSoundEnabled() {
        return this.notificationSoundEnabled;
    }

    public final PaytmNotificationConfig getPaytmNotificationConfig() {
        return this.paytmNotificationConfig;
    }

    public final RemoteMessage getRemoteMessage() {
        return this.remoteMessage;
    }

    public int hashCode() {
        String str = this.methodType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.customerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PaytmNotificationConfig paytmNotificationConfig = this.paytmNotificationConfig;
        int iHashCode3 = (iHashCode2 + (paytmNotificationConfig == null ? 0 : paytmNotificationConfig.hashCode())) * 31;
        RemoteMessage remoteMessage = this.remoteMessage;
        int iHashCode4 = (iHashCode3 + (remoteMessage == null ? 0 : remoteMessage.hashCode())) * 31;
        PaytmNotificationService.AAnYcst aAnYcst = this.notificationInterceptor;
        int iHashCode5 = (iHashCode4 + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        String str3 = this.fcmToken;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.notificationSoundEnabled);
    }

    public final void setCustomerId(String str) {
        this.customerId = str;
    }

    public final void setFcmToken(String str) {
        this.fcmToken = str;
    }

    public final void setMethodType(String str) {
        this.methodType = str;
    }

    public final void setNotificationInterceptor(PaytmNotificationService.AAnYcst aAnYcst) {
        this.notificationInterceptor = aAnYcst;
    }

    public final void setNotificationSoundEnabled(boolean z10) {
        this.notificationSoundEnabled = z10;
    }

    public final void setPaytmNotificationConfig(PaytmNotificationConfig paytmNotificationConfig) {
        this.paytmNotificationConfig = paytmNotificationConfig;
    }

    public final void setRemoteMessage(RemoteMessage remoteMessage) {
        this.remoteMessage = remoteMessage;
    }

    public String toString() {
        return "MethodQueueObject(methodType=" + this.methodType + ", customerId=" + this.customerId + ", paytmNotificationConfig=" + this.paytmNotificationConfig + ", remoteMessage=" + this.remoteMessage + ", notificationInterceptor=" + this.notificationInterceptor + ", fcmToken=" + this.fcmToken + ", notificationSoundEnabled=" + this.notificationSoundEnabled + ")";
    }

    public MethodQueueObject(String str, String str2, PaytmNotificationConfig paytmNotificationConfig, RemoteMessage remoteMessage, PaytmNotificationService.AAnYcst aAnYcst, String str3, boolean z10) {
        this.methodType = str;
        this.customerId = str2;
        this.paytmNotificationConfig = paytmNotificationConfig;
        this.remoteMessage = remoteMessage;
        this.notificationInterceptor = aAnYcst;
        this.fcmToken = str3;
        this.notificationSoundEnabled = z10;
    }

    public /* synthetic */ MethodQueueObject(String str, String str2, PaytmNotificationConfig paytmNotificationConfig, RemoteMessage remoteMessage, PaytmNotificationService.AAnYcst aAnYcst, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : paytmNotificationConfig, (i10 & 8) != 0 ? null : remoteMessage, (i10 & 16) != 0 ? null : aAnYcst, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? true : z10);
    }
}
