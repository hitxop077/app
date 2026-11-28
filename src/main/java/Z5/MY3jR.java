package Z5;

import com.paytm.notification.models.Content;
import com.paytm.notification.models.Context;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.models.db.NotificationData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final HashMap aXYSYCVY(NotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        HashMap map = new HashMap();
        Object campaignId = notificationData.getCampaignId();
        Object obj = -1;
        if (campaignId == null) {
            campaignId = obj;
        }
        map.put("campaignId", campaignId);
        Object pushId = notificationData.getPushId();
        map.put("pushId", pushId != null ? pushId : -1);
        String type = notificationData.getType();
        if (type == null) {
            type = "";
        }
        map.put("pushType", type);
        if (notificationData.getMessageId() != null) {
            String messageId = notificationData.getMessageId();
            Intrinsics.checkNotNull(messageId);
            map.put("msgId", messageId);
        }
        if (notificationData.getSenderId() != null) {
            String senderId = notificationData.getSenderId();
            Intrinsics.checkNotNull(senderId);
            map.put("senderId", senderId);
        }
        if (notificationData.getSendTime() != null) {
            Long sendTime = notificationData.getSendTime();
            Intrinsics.checkNotNull(sendTime);
            map.put("sendTime", sendTime);
        }
        if (notificationData.getNotificationClient() != null) {
            String notificationClient = notificationData.getNotificationClient();
            Intrinsics.checkNotNull(notificationClient);
            map.put("notificationClient", notificationClient);
        }
        if (notificationData.getCampaignType() != null) {
            String campaignType = notificationData.getCampaignType();
            Intrinsics.checkNotNull(campaignType);
            map.put("campaign_type", campaignType);
        }
        if (notificationData.getCohort() != null) {
            String cohort = notificationData.getCohort();
            Intrinsics.checkNotNull(cohort);
            map.put("cohort", cohort);
        }
        if (notificationData.getKey1() != null) {
            String key1 = notificationData.getKey1();
            Intrinsics.checkNotNull(key1);
            map.put("key_1", key1);
        }
        if (notificationData.getKey2() != null) {
            String key2 = notificationData.getKey2();
            Intrinsics.checkNotNull(key2);
            map.put("key_2", key2);
        }
        if (notificationData.getKey3() != null) {
            String key3 = notificationData.getKey3();
            Intrinsics.checkNotNull(key3);
            map.put("key_3", key3);
        }
        if (notificationData.getPushContext() != null) {
            String pushContext = notificationData.getPushContext();
            Intrinsics.checkNotNull(pushContext);
            map.put("push_context", pushContext);
        }
        return map;
    }

    public final Map dUI84(PushMessage pushMessage) {
        String sound;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HashMap mapEszJ2B0a = eszJ2B0a(pushMessage);
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (sound = content.getSound()) == null) {
            sound = "";
        }
        mapEszJ2B0a.put("sound", sound);
        return mapEszJ2B0a;
    }

    public final Map eLbhX59K(PushMessage pushMessage, String reason) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap mapEszJ2B0a = eszJ2B0a(pushMessage);
        mapEszJ2B0a.put("reason", reason);
        return mapEszJ2B0a;
    }

    public final HashMap eszJ2B0a(PushMessage pushMessage) {
        String type;
        Content content;
        Object pushId;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HashMap map = new HashMap();
        Object campaignId = pushMessage.getCampaignId();
        Object obj = -1;
        if (campaignId == null) {
            campaignId = obj;
        }
        map.put("campaignId", campaignId);
        Context context = pushMessage.getContext();
        if (context != null && (pushId = context.getPushId()) != null) {
            obj = pushId;
        }
        map.put("pushId", obj);
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (type = content.getType()) == null) {
            type = "";
        }
        map.put("pushType", type);
        if (pushMessage.isSilent()) {
            map.put("isSilent", Boolean.valueOf(pushMessage.isSilent()));
        }
        if (pushMessage.getMessageId() != null) {
            String messageId = pushMessage.getMessageId();
            Intrinsics.checkNotNull(messageId);
            map.put("msgId", messageId);
        }
        if (pushMessage.getSenderId() != null) {
            String senderId = pushMessage.getSenderId();
            Intrinsics.checkNotNull(senderId);
            map.put("senderId", senderId);
        }
        if (pushMessage.getSendTime() != null) {
            Long sendTime = pushMessage.getSendTime();
            Intrinsics.checkNotNull(sendTime);
            map.put("sendTime", sendTime);
        }
        if (pushMessage.getNotificationClient() != null) {
            String notificationClient = pushMessage.getNotificationClient();
            Intrinsics.checkNotNull(notificationClient);
            map.put("notificationClient", notificationClient);
        }
        com.paytm.notification.utils.LNd998w lNd998w = com.paytm.notification.utils.LNd998w.eszJ2B0a;
        String strBsO5Vo = lNd998w.bsO5Vo(pushMessage, "campaign_type");
        if (strBsO5Vo != null) {
            map.put("campaign_type", strBsO5Vo);
        }
        String strBsO5Vo2 = lNd998w.bsO5Vo(pushMessage, "cohort");
        if (strBsO5Vo2 != null) {
            map.put("cohort", strBsO5Vo2);
        }
        String strBsO5Vo3 = lNd998w.bsO5Vo(pushMessage, "key_1");
        if (strBsO5Vo3 != null) {
            map.put("key_1", strBsO5Vo3);
        }
        String strBsO5Vo4 = lNd998w.bsO5Vo(pushMessage, "key_2");
        if (strBsO5Vo4 != null) {
            map.put("key_2", strBsO5Vo4);
        }
        String strBsO5Vo5 = lNd998w.bsO5Vo(pushMessage, "key_3");
        if (strBsO5Vo5 != null) {
            map.put("key_3", strBsO5Vo5);
        }
        String strBsO5Vo6 = lNd998w.bsO5Vo(pushMessage, "push_context");
        if (strBsO5Vo6 != null) {
            map.put("push_context", strBsO5Vo6);
        }
        return map;
    }

    public final HashMap ivfTYNl(NotificationData notificationData, Integer num) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        HashMap mapAXYSYCVY = aXYSYCVY(notificationData);
        if (num != null) {
            mapAXYSYCVY.put("item_pos", num);
        }
        return mapAXYSYCVY;
    }

    public final Map oZ7qYn(PushMessage pushMessage, boolean z10) {
        String sound;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HashMap mapEszJ2B0a = eszJ2B0a(pushMessage);
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (sound = content.getSound()) == null) {
            sound = "";
        }
        mapEszJ2B0a.put("sound", sound);
        mapEszJ2B0a.put("isCustomSoundFound", Boolean.valueOf(z10));
        return mapEszJ2B0a;
    }

    public final Map osx7Pl0E(NotificationData notificationData, String groupId, String label, String deepLinkType, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(deepLinkType, "deepLinkType");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        HashMap mapAXYSYCVY = aXYSYCVY(notificationData);
        mapAXYSYCVY.put("deepLinkType", deepLinkType);
        mapAXYSYCVY.put("deepLinkLabel", label);
        mapAXYSYCVY.put(SFMiYa.DEEP_LINK_URL, deeplinkUrl);
        mapAXYSYCVY.put("groupId", groupId);
        return mapAXYSYCVY;
    }

    public final Map rjljd6i(ArrayList log) {
        Intrinsics.checkNotNullParameter(log, "log");
        HashMap map = new HashMap();
        map.put("log", log);
        return map;
    }

    public final Map zDWsfFRp(PushMessage pushMessage, String str) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HashMap mapEszJ2B0a = eszJ2B0a(pushMessage);
        if (str != null) {
            mapEszJ2B0a.put("replacedPushId", str);
        }
        String strYxejkub = com.paytm.notification.utils.LNd998w.eszJ2B0a.yxejkub(pushMessage);
        if (strYxejkub == null) {
            strYxejkub = "";
        }
        mapEszJ2B0a.put("pushGroupId", strYxejkub);
        return mapEszJ2B0a;
    }
}
