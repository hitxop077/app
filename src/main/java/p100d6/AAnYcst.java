package p100d6;

import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.Click;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Context;
import com.paytm.notification.models.Interactive;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.utils.LNd998w;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final PushMessage aXYSYCVY(PushMessage pushMessage) {
        Content content;
        Notification notification;
        Interactive interactive;
        Interactive interactive2;
        Click click;
        Interactive interactive3;
        Click click2;
        Content content2;
        Content content3;
        Content content4;
        Content content5;
        Content content6;
        Content content7;
        Content content8;
        String type;
        Content content9;
        String body;
        Content content10;
        Content content11;
        String title;
        Content content12;
        Content content13;
        Intrinsics.checkNotNullParameter(pushMessage, "<this>");
        Notification notification2 = pushMessage.getNotification();
        pushMessage.setReceiveTime(Long.valueOf((notification2 == null || (content13 = notification2.getContent()) == null) ? new Date().getTime() : content13.getReceived()));
        Notification notification3 = pushMessage.getNotification();
        String str = "";
        if (notification3 != null && (content11 = notification3.getContent()) != null) {
            Notification notification4 = pushMessage.getNotification();
            if (notification4 == null || (content12 = notification4.getContent()) == null || (title = content12.getTitle()) == null) {
                title = "";
            }
            content11.setTitle(title);
        }
        Notification notification5 = pushMessage.getNotification();
        if (notification5 != null && (content9 = notification5.getContent()) != null) {
            Notification notification6 = pushMessage.getNotification();
            if (notification6 == null || (content10 = notification6.getContent()) == null || (body = content10.getBody()) == null) {
                body = "";
            }
            content9.setBody(body);
        }
        Notification notification7 = pushMessage.getNotification();
        if (notification7 != null && (content7 = notification7.getContent()) != null) {
            Notification notification8 = pushMessage.getNotification();
            if (notification8 != null && (content8 = notification8.getContent()) != null && (type = content8.getType()) != null) {
                str = type;
            }
            content7.setType(str);
        }
        Context context = pushMessage.getContext();
        int i10 = 0;
        List<Buttons> buttons = null;
        if ((context != null ? Intrinsics.areEqual(context.getSilent(), Boolean.TRUE) : false) || pushMessage.getBadge() != null) {
            if (pushMessage.getNotification() == null) {
                pushMessage.setNotification(new Notification());
            }
            Notification notification9 = pushMessage.getNotification();
            if ((notification9 != null ? notification9.getContent() : null) == null && (notification = pushMessage.getNotification()) != null) {
                notification.setContent(new Content());
            }
            Notification notification10 = pushMessage.getNotification();
            if (notification10 != null && (content = notification10.getContent()) != null) {
                content.setType("silent");
            }
        }
        Notification notification11 = pushMessage.getNotification();
        if (notification11 != null && (content5 = notification11.getContent()) != null) {
            Notification notification12 = pushMessage.getNotification();
            content5.setDuration((notification12 == null || (content6 = notification12.getContent()) == null) ? -1 : content6.getDuration());
        }
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Notification notification13 = pushMessage.getNotification();
        pushMessage.setExpiry(lNd998w.oZ7qYn((notification13 == null || (content4 = notification13.getContent()) == null) ? null : content4.getExpiry()));
        Notification notification14 = pushMessage.getNotification();
        if ((notification14 != null ? notification14.getExtras() : null) != null) {
            Notification notification15 = pushMessage.getNotification();
            pushMessage.setExtras(notification15 != null ? notification15.getExtras() : null);
        }
        Notification notification16 = pushMessage.getNotification();
        if (notification16 != null && (content2 = notification16.getContent()) != null) {
            Notification notification17 = pushMessage.getNotification();
            content2.setReceived((notification17 == null || (content3 = notification17.getContent()) == null) ? 0L : content3.getReceived());
        }
        Context context2 = pushMessage.getContext();
        pushMessage.setPushId(context2 != null ? context2.getPushId() : null);
        for (Object obj : pushMessage.getCampaigns()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i10 == 0) {
                pushMessage.setCampaignId(str2);
            } else {
                pushMessage.setCampaignId(pushMessage.getCampaignId() + SFMiYa.COLON + str2);
            }
            i10 = i11;
        }
        Notification notification18 = pushMessage.getNotification();
        pushMessage.setUrl((notification18 == null || (interactive3 = notification18.getInteractive()) == null || (click2 = interactive3.getClick()) == null) ? null : click2.getValue());
        Notification notification19 = pushMessage.getNotification();
        pushMessage.setUrlType((notification19 == null || (interactive2 = notification19.getInteractive()) == null || (click = interactive2.getClick()) == null) ? null : click.getType());
        pushMessage.setActions(eszJ2B0a(pushMessage));
        Notification notification20 = pushMessage.getNotification();
        if (notification20 != null && (interactive = notification20.getInteractive()) != null) {
            buttons = interactive.getButtons();
        }
        if (buttons != null) {
            pushMessage.setRichPush(true);
        }
        return pushMessage;
    }

    public static final ArrayList eszJ2B0a(PushMessage pushMessage) {
        Interactive interactive;
        List<Buttons> buttons;
        ArrayList arrayList = new ArrayList();
        Notification notification = pushMessage.getNotification();
        if (notification != null && (interactive = notification.getInteractive()) != null && (buttons = interactive.getButtons()) != null) {
            for (Buttons buttons2 : buttons) {
                arrayList.add(new LNd998w.MY3jR(buttons2.getDisplay(), buttons2.getValue(), buttons2.getType(), buttons2.getExtraInfo()));
            }
        }
        return arrayList;
    }
}
