package com.paytm.notification.models.db;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b(\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001e\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR \u0010\u001c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001e\u0010%\u001a\u00020\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R \u0010(\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R \u0010+\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R \u0010.\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!R \u00101\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R \u00104\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!R\"\u00107\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001e\u0010=\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001e\u0010@\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0013\"\u0004\bB\u0010\u0015R \u0010C\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R \u0010F\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001f\"\u0004\bH\u0010!R \u0010I\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001e\u0010L\u001a\u00020M8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010N\"\u0004\bO\u0010PR\u001e\u0010Q\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\tR \u0010T\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u001f\"\u0004\bV\u0010!R \u0010W\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u001f\"\u0004\bY\u0010!R\"\u0010Z\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b[\u00109\"\u0004\b\\\u0010;R \u0010]\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u001f\"\u0004\b_\u0010!R \u0010`\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u001f\"\u0004\bb\u0010!R \u0010c\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u001f\"\u0004\be\u0010!R \u0010f\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\u001f\"\u0004\bh\u0010!R \u0010i\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u001f\"\u0004\bk\u0010!R \u0010l\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u001f\"\u0004\bn\u0010!R \u0010o\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u001f\"\u0004\bq\u0010!R \u0010r\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u001f\"\u0004\bt\u0010!¨\u0006u"}, d2 = {"Lcom/paytm/notification/models/db/NotificationData;", "", "<init>", "()V", "date", "", "getDate", "()J", "setDate", "(J)V", "priority", "", "getPriority", "()Ljava/lang/Integer;", "setPriority", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "statusPush", "getStatusPush", "()I", "setStatusPush", "(I)V", "statusFlash", "getStatusFlash", "setStatusFlash", "displayTime", "getDisplayTime", "setDisplayTime", "campaignId", "", "getCampaignId", "()Ljava/lang/String;", "setCampaignId", "(Ljava/lang/String;)V", "pushId", "getPushId", "setPushId", "type", "getType", "setType", "title", "getTitle", "setTitle", "message", "getMessage", "setMessage", "deepLink", "getDeepLink", "setDeepLink", SFMiYa.EXTRAS, "getExtras", "setExtras", "channelId", "getChannelId", "setChannelId", "receiveTime", "getReceiveTime", "()Ljava/lang/Long;", "setReceiveTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "expiry", "getExpiry", "setExpiry", "notificationId", "getNotificationId", "setNotificationId", "subText", "getSubText", "setSubText", "largeIconUrl", "getLargeIconUrl", "setLargeIconUrl", "deepLinkType", "getDeepLinkType", "setDeepLinkType", "isRichPush", "", "()Z", "setRichPush", "(Z)V", "serverReceiveTime", "getServerReceiveTime", "setServerReceiveTime", "messageId", "getMessageId", "setMessageId", "senderId", "getSenderId", "setSenderId", "sendTime", "getSendTime", "setSendTime", "notificationClient", "getNotificationClient", "setNotificationClient", "campaignType", "getCampaignType", "setCampaignType", "cohort", "getCohort", "setCohort", "key1", "getKey1", "setKey1", "key2", "getKey2", "setKey2", "key3", "getKey3", "setKey3", "pushContext", "getPushContext", "setPushContext", "pushGroupId", "getPushGroupId", "setPushGroupId", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationData {

    @SerializedName("campaignId")
    private String campaignId;

    @SerializedName("campaign_type")
    private String campaignType;

    @SerializedName("channelId")
    private String channelId;

    @SerializedName("cohort")
    private String cohort;

    @SerializedName("date")
    private long date;

    @SerializedName("deepLink")
    private String deepLink;

    @SerializedName("deepLinkType")
    private String deepLinkType;

    @SerializedName("displayTime")
    private long displayTime;

    @SerializedName("expiry")
    private long expiry;

    @SerializedName(SFMiYa.EXTRAS)
    private String extras;

    @SerializedName("isRichPush")
    private boolean isRichPush;

    @SerializedName("key_1")
    private String key1;

    @SerializedName("key_2")
    private String key2;

    @SerializedName("key_3")
    private String key3;

    @SerializedName("largeIconUrl")
    private String largeIconUrl;

    @SerializedName("message")
    private String message;

    @SerializedName("messageId")
    private String messageId;

    @SerializedName("notificationClient")
    private String notificationClient;

    @SerializedName("push_context")
    private String pushContext;

    @SerializedName("push_group_id")
    private String pushGroupId;

    @SerializedName("pushId")
    private String pushId;

    @SerializedName("receiveTime")
    private Long receiveTime;

    @SerializedName("sendTime")
    private Long sendTime;

    @SerializedName("senderId")
    private String senderId;

    @SerializedName("serverReceiveTime")
    private long serverReceiveTime;

    @SerializedName("statusFlash")
    private int statusFlash;

    @SerializedName("statusPush")
    private int statusPush;

    @SerializedName("subText")
    private String subText;

    @SerializedName("title")
    private String title;

    @SerializedName("priority")
    private Integer priority = 0;

    @SerializedName("type")
    private String type = "";

    @SerializedName("notificationId")
    private int notificationId = -1;

    public final String getCampaignId() {
        return this.campaignId;
    }

    public final String getCampaignType() {
        return this.campaignType;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final String getCohort() {
        return this.cohort;
    }

    public final long getDate() {
        return this.date;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final String getDeepLinkType() {
        return this.deepLinkType;
    }

    public final long getDisplayTime() {
        return this.displayTime;
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final String getExtras() {
        return this.extras;
    }

    public final String getKey1() {
        return this.key1;
    }

    public final String getKey2() {
        return this.key2;
    }

    public final String getKey3() {
        return this.key3;
    }

    public final String getLargeIconUrl() {
        return this.largeIconUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getNotificationClient() {
        return this.notificationClient;
    }

    public final int getNotificationId() {
        return this.notificationId;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getPushContext() {
        return this.pushContext;
    }

    public final String getPushGroupId() {
        return this.pushGroupId;
    }

    public final String getPushId() {
        return this.pushId;
    }

    public final Long getReceiveTime() {
        return this.receiveTime;
    }

    public final Long getSendTime() {
        return this.sendTime;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final long getServerReceiveTime() {
        return this.serverReceiveTime;
    }

    public final int getStatusFlash() {
        return this.statusFlash;
    }

    public final int getStatusPush() {
        return this.statusPush;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isRichPush, reason: from getter */
    public final boolean getIsRichPush() {
        return this.isRichPush;
    }

    public final void setCampaignId(String str) {
        this.campaignId = str;
    }

    public final void setCampaignType(String str) {
        this.campaignType = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setCohort(String str) {
        this.cohort = str;
    }

    public final void setDate(long j10) {
        this.date = j10;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setDeepLinkType(String str) {
        this.deepLinkType = str;
    }

    public final void setDisplayTime(long j10) {
        this.displayTime = j10;
    }

    public final void setExpiry(long j10) {
        this.expiry = j10;
    }

    public final void setExtras(String str) {
        this.extras = str;
    }

    public final void setKey1(String str) {
        this.key1 = str;
    }

    public final void setKey2(String str) {
        this.key2 = str;
    }

    public final void setKey3(String str) {
        this.key3 = str;
    }

    public final void setLargeIconUrl(String str) {
        this.largeIconUrl = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMessageId(String str) {
        this.messageId = str;
    }

    public final void setNotificationClient(String str) {
        this.notificationClient = str;
    }

    public final void setNotificationId(int i10) {
        this.notificationId = i10;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setPushContext(String str) {
        this.pushContext = str;
    }

    public final void setPushGroupId(String str) {
        this.pushGroupId = str;
    }

    public final void setPushId(String str) {
        this.pushId = str;
    }

    public final void setReceiveTime(Long l10) {
        this.receiveTime = l10;
    }

    public final void setRichPush(boolean z10) {
        this.isRichPush = z10;
    }

    public final void setSendTime(Long l10) {
        this.sendTime = l10;
    }

    public final void setSenderId(String str) {
        this.senderId = str;
    }

    public final void setServerReceiveTime(long j10) {
        this.serverReceiveTime = j10;
    }

    public final void setStatusFlash(int i10) {
        this.statusFlash = i10;
    }

    public final void setStatusPush(int i10) {
        this.statusPush = i10;
    }

    public final void setSubText(String str) {
        this.subText = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
