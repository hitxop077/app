package com.paytm.notification.models;

import Ac.RFQ3AA8;
import android.os.Bundle;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p100d6.LNd998w;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u001d\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0018R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00105\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0015\u001a\u0004\b6\u0010\u0013\"\u0004\b7\u0010\u0018R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\u0002088\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u000f\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u0015\u001a\u0004\bK\u0010\u0013\"\u0004\bL\u0010\u0018R*\u0010O\u001a\n\u0012\u0004\u0012\u00020N\u0018\u00010M8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010U\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bU\u0010\u0006\"\u0004\bW\u0010XR$\u0010Y\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010\u0015\u001a\u0004\bZ\u0010\u0013\"\u0004\b[\u0010\u0018R\"\u0010\\\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010)\u001a\u0004\b]\u0010+\"\u0004\b^\u0010-R$\u0010_\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010\u0015\u001a\u0004\b`\u0010\u0013\"\u0004\ba\u0010\u0018R$\u0010b\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010\u0015\u001a\u0004\bc\u0010\u0013\"\u0004\bd\u0010\u0018R$\u0010e\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010\u0015\u001a\u0004\bf\u0010\u0013\"\u0004\bg\u0010\u0018R0\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0018\u00010h8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010o\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010\u0015\u001a\u0004\bp\u0010\u0013\"\u0004\bq\u0010\u0018R0\u0010s\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010y\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R&\u0010\u007f\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010\u0015\u001a\u0005\b\u0080\u0001\u0010\u0013\"\u0005\b\u0081\u0001\u0010\u0018R(\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010\u0015\u001a\u0005\b\u0083\u0001\u0010\u0013\"\u0005\b\u0084\u0001\u0010\u0018R(\u0010\u0085\u0001\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010:\u001a\u0005\b\u0086\u0001\u0010<\"\u0005\b\u0087\u0001\u0010>R(\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u0088\u0001\u0010\u0015\u001a\u0005\b\u0089\u0001\u0010\u0013\"\u0005\b\u008a\u0001\u0010\u0018R(\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010\u0015\u001a\u0005\b\u008c\u0001\u0010\u0013\"\u0005\b\u008d\u0001\u0010\u0018¨\u0006\u008f\u0001"}, d2 = {"Lcom/paytm/notification/models/PushMessage;", "", "<init>", "()V", "", "isSilent", "()Z", "isPush", "isFlash", "isInBox", "isLiveActivityNotification", "isExpired$paytmnotification_paytmRelease", "isExpired", "Landroid/os/Bundle;", "getPushBundle$paytmnotification_paytmRelease", "()Landroid/os/Bundle;", "getPushBundle", "", "toString", "()Ljava/lang/String;", "notificationClient", "Ljava/lang/String;", "getNotificationClient", "setNotificationClient", "(Ljava/lang/String;)V", "", "campaigns", "Ljava/util/List;", "getCampaigns", "()Ljava/util/List;", "setCampaigns", "(Ljava/util/List;)V", "Lcom/paytm/notification/models/Context;", "context", "Lcom/paytm/notification/models/Context;", "getContext", "()Lcom/paytm/notification/models/Context;", "setContext", "(Lcom/paytm/notification/models/Context;)V", "", "version", "I", "getVersion", "()I", "setVersion", "(I)V", "Lcom/paytm/notification/models/Notification;", "notification", "Lcom/paytm/notification/models/Notification;", "getNotification", "()Lcom/paytm/notification/models/Notification;", "setNotification", "(Lcom/paytm/notification/models/Notification;)V", "userId", "getUserId", "setUserId", "", "receiveTime", "Ljava/lang/Long;", "getReceiveTime", "()Ljava/lang/Long;", "setReceiveTime", "(Ljava/lang/Long;)V", "expiry", "J", "getExpiry", "()J", "setExpiry", "(J)V", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "getBundle", "setBundle", "(Landroid/os/Bundle;)V", "campaignId", "getCampaignId", "setCampaignId", "Ljava/util/ArrayList;", "Ld6/LNd998w$MY3jR;", "actions", "Ljava/util/ArrayList;", "getActions", "()Ljava/util/ArrayList;", "setActions", "(Ljava/util/ArrayList;)V", "isRichPush", "Z", "setRichPush", "(Z)V", "channelId", "getChannelId", "setChannelId", "notificationIcon", "getNotificationIcon", "setNotificationIcon", "badge", "getBadge", "setBadge", "audience", "getAudience", "setAudience", "audience_type", "getAudience_type", "setAudience_type", "Ljava/util/HashMap;", SFMiYa.EXTRAS, "Ljava/util/HashMap;", "getExtras", "()Ljava/util/HashMap;", "setExtras", "(Ljava/util/HashMap;)V", "pushId", "getPushId", "setPushId", "", Item.CTA_URL_TYPE_MAP, "Ljava/util/Map;", "getMap", "()Ljava/util/Map;", "setMap", "(Ljava/util/Map;)V", "notificationId", "Ljava/lang/Integer;", "getNotificationId", "()Ljava/lang/Integer;", "setNotificationId", "(Ljava/lang/Integer;)V", "messageId", "getMessageId", "setMessageId", "senderId", "getSenderId", "setSenderId", "sendTime", "getSendTime", "setSendTime", "url", "getUrl", "setUrl", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "getUrlType", "setUrlType", "Companion", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PushMessage {

    @SerializedName("actions")
    private ArrayList<LNd998w.MY3jR> actions;

    @SerializedName("audience")
    private String audience;

    @SerializedName("audience_type")
    private String audience_type;

    @SerializedName("badge")
    private String badge;

    @SerializedName(ScanNPayPaymentsConstants.KEY_BUNDLE)
    private Bundle bundle;

    @SerializedName("campaignId")
    private String campaignId;

    @SerializedName("channelId")
    private String channelId;

    @SerializedName("context")
    private Context context;

    @SerializedName("expiry")
    private long expiry;

    @SerializedName(SFMiYa.EXTRAS)
    private HashMap<String, Object> extras;

    @SerializedName("isRichPush")
    private boolean isRichPush;

    @SerializedName(Item.CTA_URL_TYPE_MAP)
    private Map<String, String> map;

    @SerializedName("messageId")
    private String messageId;

    @SerializedName("notification")
    private Notification notification;

    @SerializedName("notificationClient")
    private String notificationClient;

    @SerializedName("notificationId")
    private Integer notificationId;

    @SerializedName("pushId")
    private String pushId;

    @SerializedName("sendTime")
    private Long sendTime;

    @SerializedName("senderId")
    private String senderId;

    @SerializedName("url")
    private String url;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE)
    private String urlType;

    @SerializedName("userId")
    private String userId;

    @SerializedName("version")
    private int version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PUSH = "push";
    private static final String FLASH = "flash";
    private static final String PUSH_INAPP = "PushandInApp";
    private static final String INBOX = RFQ3AA8.GTM_VALUE_INBOX_VERTICAL_NAME;
    private static final String SILENT = "silent";
    private static final String LIVE_ACTIVITY_NOTIFICATION = "liveActivityNotification";
    private static final String IMPORTANCE_MIN = "min";
    private static final String IMPORTANCE_LOW = "low";
    private static final String IMPORTANCE_NORMAL = "normal";
    private static final String IMPORTANCE_HIGH = "high";

    @SerializedName("campaigns")
    private List<String> campaigns = new ArrayList();

    @SerializedName("receiveTime")
    private Long receiveTime = 0L;

    @SerializedName("notificationIcon")
    private int notificationIcon = -1;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/paytm/notification/models/PushMessage$Companion;", "", "<init>", "()V", "PUSH", "", "getPUSH", "()Ljava/lang/String;", "FLASH", "getFLASH", "PUSH_INAPP", "getPUSH_INAPP", "INBOX", "getINBOX", "SILENT", "getSILENT", "LIVE_ACTIVITY_NOTIFICATION", "getLIVE_ACTIVITY_NOTIFICATION", "IMPORTANCE_MIN", "getIMPORTANCE_MIN", "IMPORTANCE_LOW", "getIMPORTANCE_LOW", "IMPORTANCE_NORMAL", "getIMPORTANCE_NORMAL", "IMPORTANCE_HIGH", "getIMPORTANCE_HIGH", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getFLASH() {
            return PushMessage.FLASH;
        }

        public final String getIMPORTANCE_HIGH() {
            return PushMessage.IMPORTANCE_HIGH;
        }

        public final String getIMPORTANCE_LOW() {
            return PushMessage.IMPORTANCE_LOW;
        }

        public final String getIMPORTANCE_MIN() {
            return PushMessage.IMPORTANCE_MIN;
        }

        public final String getIMPORTANCE_NORMAL() {
            return PushMessage.IMPORTANCE_NORMAL;
        }

        public final String getINBOX() {
            return PushMessage.INBOX;
        }

        public final String getLIVE_ACTIVITY_NOTIFICATION() {
            return PushMessage.LIVE_ACTIVITY_NOTIFICATION;
        }

        public final String getPUSH() {
            return PushMessage.PUSH;
        }

        public final String getPUSH_INAPP() {
            return PushMessage.PUSH_INAPP;
        }

        public final String getSILENT() {
            return PushMessage.SILENT;
        }

        private Companion() {
        }
    }

    public final ArrayList<LNd998w.MY3jR> getActions() {
        return this.actions;
    }

    public final String getAudience() {
        return this.audience;
    }

    public final String getAudience_type() {
        return this.audience_type;
    }

    public final String getBadge() {
        return this.badge;
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final String getCampaignId() {
        return this.campaignId;
    }

    public final List<String> getCampaigns() {
        return this.campaigns;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Context getContext() {
        return this.context;
    }

    public final long getExpiry() {
        return this.expiry;
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final Map<String, String> getMap() {
        return this.map;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final Notification getNotification() {
        return this.notification;
    }

    public final String getNotificationClient() {
        return this.notificationClient;
    }

    public final int getNotificationIcon() {
        return this.notificationIcon;
    }

    public final Integer getNotificationId() {
        return this.notificationId;
    }

    public final Bundle getPushBundle$paytmnotification_paytmRelease() {
        if (this.bundle == null) {
            this.bundle = new Bundle();
            Notification notification = this.notification;
            if ((notification != null ? notification.getExtras() : null) != null) {
                Notification notification2 = this.notification;
                HashMap<String, Object> extras = notification2 != null ? notification2.getExtras() : null;
                Intrinsics.checkNotNull(extras);
                for (Map.Entry<String, Object> entry : extras.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    Bundle bundle = this.bundle;
                    Intrinsics.checkNotNull(bundle);
                    bundle.putString(key, value != null ? value.toString() : null);
                }
            }
        }
        Bundle bundle2 = this.bundle;
        Intrinsics.checkNotNull(bundle2);
        return bundle2;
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

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean isExpired$paytmnotification_paytmRelease() {
        long j10 = this.expiry;
        return j10 != 0 && j10 < new Date().getTime();
    }

    public final boolean isFlash() {
        Content content;
        Notification notification = this.notification;
        return Intrinsics.areEqual((notification == null || (content = notification.getContent()) == null) ? null : content.getType(), FLASH);
    }

    public final boolean isInBox() {
        Content content;
        Notification notification = this.notification;
        return Intrinsics.areEqual((notification == null || (content = notification.getContent()) == null) ? null : content.getType(), INBOX);
    }

    public final boolean isLiveActivityNotification() {
        Content content;
        Notification notification = this.notification;
        return Intrinsics.areEqual((notification == null || (content = notification.getContent()) == null) ? null : content.getType(), LIVE_ACTIVITY_NOTIFICATION);
    }

    public final boolean isPush() {
        Content content;
        Notification notification = this.notification;
        return Intrinsics.areEqual((notification == null || (content = notification.getContent()) == null) ? null : content.getType(), PUSH);
    }

    /* JADX INFO: renamed from: isRichPush, reason: from getter */
    public final boolean getIsRichPush() {
        return this.isRichPush;
    }

    public final boolean isSilent() {
        Content content;
        Notification notification = this.notification;
        return Intrinsics.areEqual((notification == null || (content = notification.getContent()) == null) ? null : content.getType(), SILENT);
    }

    public final void setActions(ArrayList<LNd998w.MY3jR> arrayList) {
        this.actions = arrayList;
    }

    public final void setAudience(String str) {
        this.audience = str;
    }

    public final void setAudience_type(String str) {
        this.audience_type = str;
    }

    public final void setBadge(String str) {
        this.badge = str;
    }

    public final void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public final void setCampaignId(String str) {
        this.campaignId = str;
    }

    public final void setCampaigns(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.campaigns = list;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setExpiry(long j10) {
        this.expiry = j10;
    }

    public final void setExtras(HashMap<String, Object> map) {
        this.extras = map;
    }

    public final void setMap(Map<String, String> map) {
        this.map = map;
    }

    public final void setMessageId(String str) {
        this.messageId = str;
    }

    public final void setNotification(Notification notification) {
        this.notification = notification;
    }

    public final void setNotificationClient(String str) {
        this.notificationClient = str;
    }

    public final void setNotificationIcon(int i10) {
        this.notificationIcon = i10;
    }

    public final void setNotificationId(Integer num) {
        this.notificationId = num;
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

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlType(String str) {
        this.urlType = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setVersion(int i10) {
        this.version = i10;
    }

    public String toString() {
        return "PushMessage(campaigns=" + this.campaigns + ", context=" + this.context + ", version=" + this.version + ", notification=" + this.notification + ", userId=" + this.userId + ", receiveTime=" + this.receiveTime + ", expiry=" + this.expiry + ", bundle=" + this.bundle + ", campaignId=" + this.campaignId + ", actions=" + this.actions + ", isRichPush=" + this.isRichPush + ", channelId=" + this.channelId + ", notificationIcon=" + this.notificationIcon + ", badge=" + this.badge + ", audience=" + this.audience + ", audience_type=" + this.audience_type + ", extras=" + this.extras + ", pushId=" + this.pushId + ", map=" + this.map + ", notificationId=" + this.notificationId + ", messageId=" + this.messageId + ", senderId=" + this.senderId + ", sendTime=" + this.sendTime + ", url=" + this.url + ", urlType=" + this.urlType + ")";
    }
}
