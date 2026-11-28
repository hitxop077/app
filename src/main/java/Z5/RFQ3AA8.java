package Z5;

import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.models.db.NotificationData;
import com.paytm.paicommon.HicDZW;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements AAnYcst {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Y5.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(Y5.MY3jR notificationDao) {
        Intrinsics.checkNotNullParameter(notificationDao, "notificationDao");
        this.eszJ2B0a = notificationDao;
    }

    @Override // Z5.AAnYcst
    public void aXYSYCVY(PushMessage pushMessage) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push image failed to display][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationImageDisplayFailed", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void bsO5Vo(NotificationData notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        this.eszJ2B0a.aXYSYCVY(notificationData);
    }

    @Override // Z5.AAnYcst
    public void c1pvtY(PushMessage pushMessage) {
        String title;
        Content content;
        Content content2;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        pushMessage.getPushId();
        pushMessage.getMessageId();
        Object notificationId = pushMessage.getNotificationId();
        if (notificationId == null) {
            notificationId = "-1";
        }
        Notification notification = pushMessage.getNotification();
        if (notification != null && (content2 = notification.getContent()) != null) {
            content2.getTitle();
        }
        notificationId.toString();
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId2 = pushMessage.getNotificationId();
        Object obj = notificationId2 != null ? notificationId2 : "-1";
        Notification notification2 = pushMessage.getNotification();
        if (notification2 == null || (content = notification2.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Received][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationReceived", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
        com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY("Push Received", mY3jR, pushMessage.getPushId());
    }

    @Override // Z5.AAnYcst
    public void dUI84(int i10, String groupId, String label, String deepLinkType, String deeplinkUrl) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(deepLinkType, "deepLinkType");
        Intrinsics.checkNotNullParameter(deeplinkUrl, "deeplinkUrl");
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationClicked action ignored notification not found in local db", new Object[0]);
            return;
        }
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = notificationDataIvfTYNl.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = notificationDataIvfTYNl.getMessageId();
        String str = messageId != null ? messageId : "-1";
        Integer numValueOf = Integer.valueOf(i10);
        String title = notificationDataIvfTYNl.getTitle();
        if (title == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Clicked][p:" + pushId + " m:" + str + " n:" + numValueOf + "] " + title);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationClicked", Z5.MY3jR.eszJ2B0a.osx7Pl0E(notificationDataIvfTYNl, groupId, label, deepLinkType, deeplinkUrl), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }

    @Override // Z5.AAnYcst
    public void eImdmIyv(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationTimeExpired", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationTimeExpired action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void eLbhX59K() {
        HicDZW.bsO5Vo.m7KrVcu(p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void eTQUrp(PushMessage pushMessage) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Duplicate Push Received][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).oZ7qYn("DUPLICATE PUSH was found and ignored - sending analytic event duplicatePushNotificationReceived", new Object[0]);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        aAnYcst.zPJpxWz(new Lx1jI("duplicatePushNotificationReceived", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100), mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }

    @Override // Z5.AAnYcst
    public void eszJ2B0a(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl == null) {
            GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K().eLbhX59K("[Push Dismissed] Fail! Notification id (" + i10 + ") not found in local db");
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationDismissed action ignored notification not found in local db", new Object[0]);
            return;
        }
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = notificationDataIvfTYNl.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = notificationDataIvfTYNl.getMessageId();
        String str = messageId != null ? messageId : "-1";
        Integer numValueOf = Integer.valueOf(i10);
        String title = notificationDataIvfTYNl.getTitle();
        if (title == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Dismissed][p:" + pushId + " m:" + str + " n:" + numValueOf + "] " + title);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationDismissed", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
        fk0tr(i10);
    }

    public final void fk0tr(int i10) {
        if (Intrinsics.areEqual(GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl().getConfig().getClientName(), "android-pgg")) {
            return;
        }
        this.eszJ2B0a.osx7Pl0E(i10);
    }

    @Override // Z5.AAnYcst
    public List gA0EO() {
        return this.eszJ2B0a.get();
    }

    @Override // Z5.AAnYcst
    public void ivfTYNl(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationTimerFailure", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationTimerFailure action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void jAM6dcNA(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationSticky", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationSticky action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void jdF33N(PushMessage pushMessage) {
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        pushMessage.getPushId();
        Notification notification = pushMessage.getNotification();
        if (notification != null && (content = notification.getContent()) != null) {
            content.getSound();
        }
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationSoundDisabled", Z5.MY3jR.eszJ2B0a.dUI84(pushMessage), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void mK94T(PushMessage pushMessage, String reason) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(reason, "reason");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push disabled][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationDisabled", Z5.MY3jR.eszJ2B0a.eLbhX59K(pushMessage, reason), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void mTWLV(int i10, int i11, boolean z10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        String str = z10 ? "Prev" : "Next";
        if (notificationDataIvfTYNl == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("Carousel navigation event ignored: notification " + i10 + " not found in local db", new Object[0]);
            return;
        }
        String str2 = z10 ? "CarouselPrevButtonClicked" : "CarouselNextButtonClicked";
        HashMap mapIvfTYNl = Z5.MY3jR.eszJ2B0a.ivfTYNl(notificationDataIvfTYNl, Integer.valueOf(i11));
        notificationDataIvfTYNl.getPushId();
        Objects.toString(mapIvfTYNl);
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = notificationDataIvfTYNl.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = notificationDataIvfTYNl.getMessageId();
        mY3jRELbhX59K.eLbhX59K("[Carousel " + str + "][p:" + pushId + " m:" + (messageId != null ? messageId : "-1") + " n:" + i10 + "] pos=" + i11);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI(str2, mapIvfTYNl, 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }

    @Override // Z5.AAnYcst
    public void n84TFkA9(PushMessage pushMessage) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Displayed][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationDisplayed", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void nyeBEo(PushMessage pushMessage) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push icon failed to display][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationIconDisplayFailed", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void oZ7qYn(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationTimeAutoExpired", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationTimeAutoExpired action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void osx7Pl0E(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationProgressBar", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationProgressBar action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void oyaOvpOs(int i10, boolean z10, Integer num) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl == null) {
            GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K().eLbhX59K("[Push Opened] Fail! Notification id (" + i10 + ") not found in local db");
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationClicked action ignored notification not found in local db", new Object[0]);
            return;
        }
        HashMap mapIvfTYNl = Z5.MY3jR.eszJ2B0a.ivfTYNl(notificationDataIvfTYNl, num);
        notificationDataIvfTYNl.getPushId();
        Objects.toString(mapIvfTYNl);
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = notificationDataIvfTYNl.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = notificationDataIvfTYNl.getMessageId();
        String str = messageId != null ? messageId : "-1";
        Integer numValueOf = Integer.valueOf(i10);
        String title = notificationDataIvfTYNl.getTitle();
        if (title == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Opened][p:" + pushId + " m:" + str + " n:" + numValueOf + "] " + title);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationClicked", mapIvfTYNl, 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
        if (z10) {
            this.eszJ2B0a.osx7Pl0E(i10);
        }
    }

    @Override // Z5.AAnYcst
    public void q1ORKN(PushMessage pushMessage) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        mY3jRELbhX59K.eLbhX59K("[Silent Push Received][p:" + pushId + " m:" + messageId + " n:" + (notificationId != null ? notificationId : "-1") + "] ");
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("silentPushReceived", Z5.MY3jR.eszJ2B0a.eszJ2B0a(pushMessage), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }

    @Override // Z5.AAnYcst
    public void qLLw0g(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushTimerToNormal", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushTimerToNormal action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void rJCQt16(PushMessage pushMessage, String reason) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(reason, "reason");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Display Failed][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title + " Reason: " + reason);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationDisplayFailed", Z5.MY3jR.eszJ2B0a.eLbhX59K(pushMessage, reason), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void rjljd6i(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl != null) {
            HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationTimer", Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
        } else {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationTimer action ignored notification not found in local db", new Object[0]);
        }
    }

    @Override // Z5.AAnYcst
    public void rtsRj(PushMessage pushMessage, boolean z10) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationSoundPlayed", Z5.MY3jR.eszJ2B0a.oZ7qYn(pushMessage, z10), 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void sMxPLer(PushMessage pushMessage, String str) {
        String title;
        Content content;
        Content content2;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        pushMessage.getPushId();
        pushMessage.getMessageId();
        Object notificationId = pushMessage.getNotificationId();
        if (notificationId == null) {
            notificationId = "-1";
        }
        Notification notification = pushMessage.getNotification();
        if (notification != null && (content2 = notification.getContent()) != null) {
            content2.getTitle();
        }
        notificationId.toString();
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId2 = pushMessage.getNotificationId();
        Object obj = notificationId2 != null ? notificationId2 : "-1";
        Notification notification2 = pushMessage.getNotification();
        if (notification2 == null || (content = notification2.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Replaceable Push Received][p:" + pushId + " rp:" + str + " m:" + messageId + " n:" + obj + "] " + title);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushReplaceableNotificationReceived", Z5.MY3jR.eszJ2B0a.zDWsfFRp(pushMessage, str), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        com.paytm.paicommon.util.LNd998w.eszJ2B0a.aXYSYCVY("Replaceable Push Received", mY3jR, pushMessage.getPushId());
    }

    @Override // Z5.AAnYcst
    public void uTIfLNK0(PushMessage pushMessage, String reason) {
        String title;
        Content content;
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(reason, "reason");
        p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
        String pushId = pushMessage.getPushId();
        if (pushId == null) {
            pushId = "-1";
        }
        String messageId = pushMessage.getMessageId();
        if (messageId == null) {
            messageId = "-1";
        }
        Integer notificationId = pushMessage.getNotificationId();
        Object obj = notificationId != null ? notificationId : "-1";
        Notification notification = pushMessage.getNotification();
        if (notification == null || (content = notification.getContent()) == null || (title = content.getTitle()) == null) {
            title = "";
        }
        mY3jRELbhX59K.eLbhX59K("[Push Refused][p:" + pushId + " m:" + messageId + " n:" + obj + "] " + title + " Reason: " + reason);
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationRefused", Z5.MY3jR.eszJ2B0a.eLbhX59K(pushMessage, reason), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }

    @Override // Z5.AAnYcst
    public void uYRSwDm() {
        Calendar calendar = Calendar.getInstance();
        PaytmNotificationConfig config = GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl().getConfig();
        if (!Intrinsics.areEqual(config.getClientName(), "android-pgg")) {
            calendar.add(5, -1);
            this.eszJ2B0a.zDWsfFRp(calendar.getTime().getTime());
        } else {
            String pushCleanAge = config.getPushCleanAge();
            calendar.add(5, pushCleanAge != null ? -Integer.parseInt(pushCleanAge) : -7);
            this.eszJ2B0a.zDWsfFRp(calendar.getTime().getTime());
        }
    }

    @Override // Z5.AAnYcst
    public void wtGiK9b(Map eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushNotificationApiCall", eventMap, 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).oZ7qYn("pushNotificationApiCall : adding event to push-signal", new Object[0]);
    }

    @Override // Z5.AAnYcst
    public void yxejkub(int i10, int i11) {
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Notification status changed to " + i11, new Object[0]);
        this.eszJ2B0a.eLbhX59K(i10, i11);
    }

    @Override // Z5.AAnYcst
    public void zDWsfFRp(int i10) {
        NotificationData notificationDataIvfTYNl = this.eszJ2B0a.ivfTYNl(i10);
        if (notificationDataIvfTYNl == null) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).oZ7qYn("pushNotificationCarousel action ignored notification not found in local db", new Object[0]);
            return;
        }
        HashMap mapAXYSYCVY = Z5.MY3jR.eszJ2B0a.aXYSYCVY(notificationDataIvfTYNl);
        notificationDataIvfTYNl.getPushId();
        Objects.toString(mapAXYSYCVY);
        HicDZW.bsO5Vo.zPJpxWz(new Lx1jI("pushNotificationCarousel", mapAXYSYCVY, 100), p6.LNd998w.MY3jR.PUSH_SIGNAL);
    }

    @Override // Z5.AAnYcst
    public void zPJpxWz(ArrayList log) {
        Intrinsics.checkNotNullParameter(log, "log");
        HicDZW.AAnYcst aAnYcst = HicDZW.bsO5Vo;
        Lx1jI lx1jI = new Lx1jI("pushActivityLog", Z5.MY3jR.eszJ2B0a.rjljd6i(log), 100);
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        aAnYcst.zPJpxWz(lx1jI, mY3jR);
        aAnYcst.m7KrVcu(mY3jR);
    }
}
