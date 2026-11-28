package p100d6;

import com.paytm.notification.models.Click;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Context;
import com.paytm.notification.models.Interactive;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.models.db.NotificationData;
import com.paytm.notification.utils.LNd998w;
import kotlin.jvm.internal.Intrinsics;
import p010a6.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final NotificationData eszJ2B0a(PushMessage pushMessage, N1vNRFSd pushComponent) {
        String type;
        Content content;
        Content content2;
        Interactive interactive;
        Click click;
        Interactive interactive2;
        Click click2;
        Content content3;
        Content content4;
        Content content5;
        Content content6;
        Content content7;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(pushComponent, "pushComponent");
        NotificationData notificationData = new NotificationData();
        Notification notification = pushMessage.getNotification();
        String type2 = null;
        notificationData.setTitle((notification == null || (content7 = notification.getContent()) == null) ? null : content7.getTitle());
        Notification notification2 = pushMessage.getNotification();
        notificationData.setMessage((notification2 == null || (content6 = notification2.getContent()) == null) ? null : content6.getBody());
        notificationData.setChannelId(pushMessage.getChannelId());
        notificationData.setCampaignId(pushMessage.getCampaignId());
        Context context = pushMessage.getContext();
        notificationData.setPushId(context != null ? context.getPushId() : null);
        notificationData.setReceiveTime(pushMessage.getReceiveTime());
        notificationData.setExpiry(pushMessage.getExpiry());
        notificationData.setPriority(0);
        Notification notification3 = pushMessage.getNotification();
        if (notification3 == null || (content5 = notification3.getContent()) == null || (type = content5.getType()) == null) {
            type = "";
        }
        notificationData.setType(type);
        Integer notificationId = pushMessage.getNotificationId();
        notificationData.setNotificationId(notificationId != null ? notificationId.intValue() : -1);
        notificationData.setChannelId(pushMessage.getChannelId());
        Notification notification4 = pushMessage.getNotification();
        notificationData.setSubText((notification4 == null || (content4 = notification4.getContent()) == null) ? null : content4.getSubText());
        if (Intrinsics.areEqual(pushComponent.ivfTYNl().getConfig().getClientName(), "android-pgg")) {
            Notification notification5 = pushMessage.getNotification();
            notificationData.setLargeIconUrl((notification5 == null || (content3 = notification5.getContent()) == null) ? null : content3.getImageSource());
        } else {
            Notification notification6 = pushMessage.getNotification();
            notificationData.setLargeIconUrl((notification6 == null || (content = notification6.getContent()) == null) ? null : content.getLargeIcon());
        }
        Notification notification7 = pushMessage.getNotification();
        notificationData.setDeepLink((notification7 == null || (interactive2 = notification7.getInteractive()) == null || (click2 = interactive2.getClick()) == null) ? null : click2.getValue());
        Notification notification8 = pushMessage.getNotification();
        if (notification8 != null && (interactive = notification8.getInteractive()) != null && (click = interactive.getClick()) != null) {
            type2 = click.getType();
        }
        notificationData.setDeepLinkType(type2);
        notificationData.setRichPush(pushMessage.getIsRichPush());
        Notification notification9 = pushMessage.getNotification();
        notificationData.setServerReceiveTime((notification9 == null || (content2 = notification9.getContent()) == null) ? 0L : content2.getReceived());
        notificationData.setMessageId(pushMessage.getMessageId());
        notificationData.setSendTime(pushMessage.getSendTime());
        notificationData.setSenderId(pushMessage.getSenderId());
        notificationData.setNotificationClient(pushMessage.getNotificationClient());
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        notificationData.setCampaignType(lNd998w.bsO5Vo(pushMessage, "campaign_type"));
        notificationData.setCohort(lNd998w.bsO5Vo(pushMessage, "cohort"));
        notificationData.setKey1(lNd998w.bsO5Vo(pushMessage, "key_1"));
        notificationData.setKey2(lNd998w.bsO5Vo(pushMessage, "key_2"));
        notificationData.setKey3(lNd998w.bsO5Vo(pushMessage, "key_3"));
        notificationData.setPushContext(lNd998w.bsO5Vo(pushMessage, "push_context"));
        notificationData.setPushGroupId(lNd998w.bsO5Vo(pushMessage, "push_group_id"));
        return notificationData;
    }
}
