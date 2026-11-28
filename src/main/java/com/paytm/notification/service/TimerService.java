package com.paytm.notification.service;

import Tm.Ulw.WLAGPlVMjw;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.IBinder;
import android.text.Html;
import android.text.Spanned;
import android.widget.RemoteViews;
import com.google.gson.Gson;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.LksRT6;
import com.paytm.notification.RkdvoZ;
import com.paytm.notification.models.Buttons;
import com.paytm.notification.models.Content;
import com.paytm.notification.models.Interactive;
import com.paytm.notification.models.Notification;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.receivers.ActionReceiver;
import com.paytm.notification.service.TimerService;
import com.paytm.notification.ui.NotificationTrampolineActivity;
import com.paytm.notification.utils.LNd998w;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.ItemViewHolderFactory;
import p282j6.Bv3FS;
import p497q7.SFMiYa;
import p618u7.MY3jR;
import ypmo8tp.Jg4Z0Io9;
import ypmo8tp.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 b2\u00020\u0001:\u0002cdB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b'\u0010(J%\u0010*\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0)*\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u0002002\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u0002062\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000104H\u0002¢\u0006\u0004\b7\u00108J#\u00109\u001a\u0004\u0018\u0001062\u0006\u00101\u001a\u0002002\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b=\u0010>R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010JR\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010JR\u0016\u0010V\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\\\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\u0018\u0010_\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^¨\u0006e"}, d2 = {"Lcom/paytm/notification/service/TimerService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onDestroy", "rtsRj", "Lypmo8tp/O5Z56VT6$N1vNRFSd;", "nyeBEo", "()Lypmo8tp/O5Z56VT6$N1vNRFSd;", "mBuilder", "", "timerData", "z3luKc", "(Lypmo8tp/O5Z56VT6$N1vNRFSd;J)V", "n84TFkA9", "notificationBuilder", "egsKh", "(Lypmo8tp/O5Z56VT6$N1vNRFSd;)V", "layout", "Landroid/widget/RemoteViews;", "c1pvtY", "(I)Landroid/widget/RemoteViews;", "oyaOvpOs", "jdF33N", "", "url", "Landroid/graphics/Bitmap;", "wtGiK9b", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/paytm/notification/service/TimerService$AAnYcst;", "sMxPLer", "(J)Lcom/paytm/notification/service/TimerService$AAnYcst;", "Lcom/paytm/notification/models/PushMessage;", "pushMessage", "eTQUrp", "(Lcom/paytm/notification/models/PushMessage;)Landroid/content/Intent;", "Landroid/content/Context;", "context", "jAM6dcNA", "(Landroid/content/Context;Lypmo8tp/O5Z56VT6$N1vNRFSd;Lcom/paytm/notification/models/PushMessage;)V", "Ljava/lang/Class;", "serviceClass", "Landroid/app/PendingIntent;", "bsO5Vo", "(Ljava/lang/Class;)Landroid/app/PendingIntent;", "mK94T", "(Landroid/content/Context;Lcom/paytm/notification/models/PushMessage;)Landroid/app/PendingIntent;", "text", "Landroid/text/Spanned;", "fk0tr", "(Ljava/lang/String;)Landroid/text/Spanned;", "njNibPNp", "Landroid/content/Context;", "Lypmo8tp/Jg4Z0Io9;", "vo5p9AUA", "Lypmo8tp/Jg4Z0Io9;", "notificationManager", "Landroid/os/CountDownTimer;", "gmzPK", "Landroid/os/CountDownTimer;", "countDownTimer", "zYD7SXW6", "J", "updateFrequency", "LZ5/AAnYcst;", "xINpNt2d", "LZ5/AAnYcst;", "eImdmIyv", "()LZ5/AAnYcst;", "analyticRepo", "fdmP9GD", "remainingTime", "vskcqLTQ", "I", "currentProgress", "", "pz7TsV", "Z", "hasProgress", "dNE3s", "hasImage", "i2VlO", "Landroid/graphics/Bitmap;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "zigsCJW", "iconOnTheRight", "ca3iT", "MY3jR", "AAnYcst", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TimerService extends Service {
    public static final String bBHqyf;
    public static Uri cOkM2;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static boolean kEFka3;
    public static int lw3QOa;
    public static String nhkrxQ;
    public static int qLTwSRg;
    public static String sRtu3PUY;
    public static PushMessage xnFvJEz;
    public static int ytgMq;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean hasImage;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public long remainingTime;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public CountDownTimer countDownTimer;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Bitmap icon;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Context context;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean hasProgress;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Jg4Z0Io9 notificationManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int currentProgress;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Bitmap iconOnTheRight;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final long updateFrequency = 1000;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Z5.AAnYcst analyticRepo = GU39Hcg.aXYSYCVY.uYRSwDm().eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst {
        public final Object aXYSYCVY;
        public final Object eLbhX59K;
        public final Object eszJ2B0a;

        public AAnYcst(Object obj, Object obj2, Object obj3) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = obj2;
            this.eLbhX59K = obj3;
        }

        public final Object aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final Object eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final Object eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
            Object obj3 = this.eLbhX59K;
            return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
        }

        public String toString() {
            return "Quadruple(hour=" + this.eszJ2B0a + ", minute=" + this.aXYSYCVY + ", second=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: renamed from: com.paytm.notification.service.TimerService$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PushMessage aXYSYCVY() {
            return TimerService.xnFvJEz;
        }

        public final void dUI84(int i10) {
            TimerService.lw3QOa = i10;
        }

        public final String eLbhX59K() {
            return TimerService.sRtu3PUY;
        }

        public final int eszJ2B0a() {
            return TimerService.ytgMq;
        }

        public final boolean ivfTYNl() {
            return TimerService.kEFka3;
        }

        public final void oZ7qYn(int i10) {
            TimerService.ytgMq = i10;
        }

        public final void osx7Pl0E(int i10) {
            TimerService.qLTwSRg = i10;
        }

        public final void q1ORKN(boolean z10) {
            TimerService.kEFka3 = z10;
        }

        public final void qLLw0g(Uri uri) {
            TimerService.cOkM2 = uri;
        }

        public final void rjljd6i(PushMessage pushMessage) {
            TimerService.xnFvJEz = pushMessage;
        }

        public final void uTIfLNK0(Context context, PushMessage pushMessageData, Intent intent, int i10, int i11) {
            Notification notification;
            Content content;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(pushMessageData, "pushMessageData");
            Intrinsics.checkNotNullParameter(intent, "intent");
            rjljd6i(pushMessageData);
            Integer notificationId = pushMessageData.getNotificationId();
            oZ7qYn(notificationId != null ? notificationId.intValue() : 1);
            PushMessage pushMessageAXYSYCVY = aXYSYCVY();
            zPJpxWz((pushMessageAXYSYCVY == null || (notification = pushMessageAXYSYCVY.getNotification()) == null || (content = notification.getContent()) == null) ? null : content.getSound());
            qLLw0g(LNd998w.eszJ2B0a.sMxPLer(eLbhX59K(), context));
            dUI84(i10);
            osx7Pl0E(i11);
            try {
                MY3jR.zDWsfFRp(context, intent);
                q1ORKN(true);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public final void uYRSwDm(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            q1ORKN(false);
            context.stopService(new Intent(context, (Class<?>) TimerService.class));
        }

        public final String zDWsfFRp() {
            return TimerService.bBHqyf;
        }

        public final void zPJpxWz(String str) {
            TimerService.sRtu3PUY = str;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends CountDownTimer {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ O5Z56VT6.N1vNRFSd eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, O5Z56VT6.N1vNRFSd n1vNRFSd, long j11, long j12) {
            super(j11, j12);
            this.aXYSYCVY = j10;
            this.eLbhX59K = n1vNRFSd;
        }

        public static final void aXYSYCVY(TimerService timerService) {
            timerService.getAnalyticRepo().oZ7qYn(TimerService.INSTANCE.eszJ2B0a());
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
            final TimerService timerService = TimerService.this;
            jmXmcSi.eszJ2B0a(new Runnable() { // from class: h6.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    TimerService.RFQ3AA8.aXYSYCVY(timerService);
                }
            });
            TimerService.this.stopSelf();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TimerService.INSTANCE.q1ORKN(true);
            TimerService.this.remainingTime = j10 / ((long) 1000);
            TimerService timerService = TimerService.this;
            timerService.currentProgress = (int) ((timerService.remainingTime / this.aXYSYCVY) * ((double) 100));
            TimerService.this.egsKh(this.eLbhX59K);
        }
    }

    static {
        String simpleName = TimerService.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        bBHqyf = simpleName;
        nhkrxQ = com.paytm.notification.ui.LNd998w.eLbhX59K.eszJ2B0a();
    }

    public static final void gA0EO(TimerService timerService) {
        Notification notification;
        Content content;
        Notification notification2;
        Content content2;
        PushMessage pushMessage = xnFvJEz;
        String largeIcon = null;
        timerService.icon = timerService.wtGiK9b((pushMessage == null || (notification2 = pushMessage.getNotification()) == null || (content2 = notification2.getContent()) == null) ? null : content2.getImageSource());
        PushMessage pushMessage2 = xnFvJEz;
        if (pushMessage2 != null && (notification = pushMessage2.getNotification()) != null && (content = notification.getContent()) != null) {
            largeIcon = content.getLargeIcon();
        }
        Bitmap bitmapWtGiK9b = timerService.wtGiK9b(largeIcon);
        timerService.iconOnTheRight = bitmapWtGiK9b;
        timerService.hasImage = (timerService.icon == null && bitmapWtGiK9b == null) ? false : true;
    }

    public final PendingIntent bsO5Vo(Class serviceClass) {
        Intent intent = new Intent(this, (Class<?>) serviceClass);
        intent.setAction("action_dismiss_timer");
        PendingIntent service = PendingIntent.getService(this, 1, intent, MY3jR.aXYSYCVY(this));
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return service;
    }

    public final RemoteViews c1pvtY(int layout) {
        Content content;
        Content content2;
        RemoteViews remoteViews = new RemoteViews(getPackageName(), layout);
        PushMessage pushMessage = xnFvJEz;
        String body = null;
        Notification notification = pushMessage != null ? pushMessage.getNotification() : null;
        remoteViews.setTextViewText(RkdvoZ.tv_title, fk0tr((notification == null || (content2 = notification.getContent()) == null) ? null : content2.getTitle()));
        int i10 = RkdvoZ.sub_title;
        if (notification != null && (content = notification.getContent()) != null) {
            body = content.getBody();
        }
        remoteViews.setTextViewText(i10, fk0tr(body));
        remoteViews.setViewVisibility(RkdvoZ.timer_clock_container, 0);
        AAnYcst aAnYcstSMxPLer = sMxPLer(this.remainingTime);
        String str = (String) aAnYcstSMxPLer.eszJ2B0a();
        String str2 = (String) aAnYcstSMxPLer.aXYSYCVY();
        String str3 = (String) aAnYcstSMxPLer.eLbhX59K();
        remoteViews.setTextViewText(RkdvoZ.tv_timer_text, str + SFMiYa.COLON + str2 + SFMiYa.COLON + str3);
        if (this.hasProgress) {
            int i11 = RkdvoZ.push_progress_bar;
            remoteViews.setViewVisibility(i11, 0);
            remoteViews.setProgressBar(i11, 100, this.currentProgress, false);
        }
        if (this.hasImage) {
            remoteViews.setViewVisibility(RkdvoZ.timer_image_container, 0);
            int i12 = RkdvoZ.timer_push_image;
            Bitmap bitmap = this.iconOnTheRight;
            if (bitmap == null) {
                bitmap = this.icon;
            }
            remoteViews.setImageViewBitmap(i12, bitmap);
        }
        return remoteViews;
    }

    /* JADX INFO: renamed from: eImdmIyv, reason: from getter */
    public final Z5.AAnYcst getAnalyticRepo() {
        return this.analyticRepo;
    }

    public final Intent eTQUrp(PushMessage pushMessage) {
        try {
            return new Intent(this, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.DISMISSED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", pushMessage != null ? pushMessage.getNotificationId() : null).putExtra(WLAGPlVMjw.iqDUkcu, bBHqyf).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return null;
        }
    }

    public final void egsKh(O5Z56VT6.N1vNRFSd notificationBuilder) {
        if (notificationBuilder != null) {
            notificationBuilder.q1ORKN(oyaOvpOs(qLTwSRg));
            notificationBuilder.mTWLV(c1pvtY(lw3QOa));
            Jg4Z0Io9 jg4Z0Io9 = this.notificationManager;
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.rjljd6i(ytgMq, notificationBuilder.eLbhX59K());
            }
        }
    }

    public final Spanned fk0tr(String text) {
        String strReplace$default = text != null ? StringsKt.replace$default(text, "\n", "<br>", false, 4, (Object) null) : null;
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(strReplace$default, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    public final void jAM6dcNA(Context context, O5Z56VT6.N1vNRFSd notificationBuilder, PushMessage pushMessage) {
        Interactive interactive;
        List<Buttons> buttons;
        Interactive interactive2;
        Notification notification = pushMessage.getNotification();
        if (notification == null || (interactive = notification.getInteractive()) == null || (buttons = interactive.getButtons()) == null) {
            return;
        }
        for (Buttons buttons2 : buttons) {
            Intent intentPutExtra = new Intent(context, (Class<?>) NotificationTrampolineActivity.class).putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(buttons2)).putExtra("NOTIFICATION_ID", pushMessage.getNotificationId()).putExtra("sticky_notification_type", bBHqyf);
            Notification notification2 = pushMessage.getNotification();
            Intent action = intentPutExtra.putExtra("EXTRA_NOTIFICATION_ACTION_BUTTON_GROUP_ID", (notification2 == null || (interactive2 = notification2.getInteractive()) == null) ? null : interactive2.getGroup_id()).addCategory(UUID.randomUUID().toString()).addFlags(268435456).setAction("com.paytm.notification.ACTION_BUTTON_INTERNAL");
            Intrinsics.checkNotNullExpressionValue(action, "setAction(...)");
            notificationBuilder.eszJ2B0a(0, buttons2.getDisplay(), PendingIntent.getActivity(context, 0, action, MY3jR.aXYSYCVY(this)));
        }
    }

    public final void jdF33N() {
        JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: h6.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                TimerService.gA0EO(this.njNibPNp);
            }
        });
    }

    public final PendingIntent mK94T(Context context, PushMessage pushMessage) {
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Intent intentAddFlags = new Intent(context, (Class<?>) NotificationTrampolineActivity.class).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", pushMessage != null ? pushMessage.getNotificationId() : null).putExtra("sticky_notification_type", bBHqyf).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
                Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                return PendingIntent.getActivity(context, 0, intentAddFlags, MY3jR.aXYSYCVY(this));
            }
            Intent intentAddFlags2 = new Intent(context, (Class<?>) ActionReceiver.class).setAction("com.paytm.notification.OPENED_INTERNAL").putExtra("EXTRA_PUSH_SERIALIZED", new Gson().toJson(pushMessage)).putExtra("NOTIFICATION_ID", pushMessage != null ? pushMessage.getNotificationId() : null).putExtra("sticky_notification_type", bBHqyf).addCategory(UUID.randomUUID().toString()).addFlags(268435456);
            Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
            return PendingIntent.getBroadcast(context, 0, intentAddFlags2, MY3jR.aXYSYCVY(this));
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            return null;
        }
    }

    public final O5Z56VT6.N1vNRFSd n84TFkA9() {
        Notification notification;
        Content content;
        Notification notification2;
        Content content2;
        Objects.toString(xnFvJEz);
        PendingIntent pendingIntentBsO5Vo = bsO5Vo(TimerService.class);
        O5Z56VT6.N1vNRFSd n1vNRFSdDUI84 = new O5Z56VT6.N1vNRFSd(this, nhkrxQ).bsO5Vo("Sticky").ceTXybVl(new O5Z56VT6.XbU7b()).fk0tr(true).wtGiK9b(true).dUI84(true);
        PushMessage pushMessage = xnFvJEz;
        O5Z56VT6.N1vNRFSd n1vNRFSdF4bPf = n1vNRFSdDUI84.f4bPf((pushMessage == null || (notification2 = pushMessage.getNotification()) == null || (content2 = notification2.getContent()) == null) ? null : content2.getTitle());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdF4bPf, "setTicker(...)");
        PushMessage pushMessage2 = xnFvJEz;
        String sound = (pushMessage2 == null || (notification = pushMessage2.getNotification()) == null || (content = notification.getContent()) == null) ? null : content.getSound();
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Uri uriSMxPLer = lNd998w.sMxPLer(sound, this.context);
        lNd998w.eImdmIyv(this, com.paytm.notification.ui.LNd998w.eLbhX59K.aXYSYCVY(), n1vNRFSdF4bPf);
        if (Build.VERSION.SDK_INT < 26) {
            n1vNRFSdF4bPf.egsKh(uriSMxPLer == null ? RingtoneManager.getDefaultUri(2) : uriSMxPLer);
        }
        PushMessage pushMessage3 = xnFvJEz;
        if (pushMessage3 == null || pushMessage3.getNotificationIcon() != -1) {
            PushMessage pushMessage4 = xnFvJEz;
            n1vNRFSdF4bPf.z3luKc(pushMessage4 != null ? pushMessage4.getNotificationIcon() : LksRT6.logo);
        } else {
            n1vNRFSdF4bPf.z3luKc(LksRT6.logo);
        }
        n1vNRFSdF4bPf.egsKh(uriSMxPLer);
        Intent intentETQUrp = eTQUrp(xnFvJEz);
        PendingIntent broadcast = intentETQUrp != null ? PendingIntent.getBroadcast(this, 0, intentETQUrp, MY3jR.aXYSYCVY(this)) : null;
        PushMessage pushMessage5 = xnFvJEz;
        if (pushMessage5 != null) {
            if (lNd998w.rJCQt16(pushMessage5)) {
                n1vNRFSdF4bPf.nyeBEo(true).eszJ2B0a(0, "Dismiss", pendingIntentBsO5Vo);
            }
            jAM6dcNA(this, n1vNRFSdF4bPf, pushMessage5);
        }
        n1vNRFSdF4bPf.oyaOvpOs(broadcast);
        n1vNRFSdF4bPf.uTIfLNK0(mK94T(this, xnFvJEz));
        egsKh(n1vNRFSdF4bPf);
        return n1vNRFSdF4bPf;
    }

    public final O5Z56VT6.N1vNRFSd nyeBEo() {
        com.paytm.notification.models.Context context;
        O5Z56VT6.N1vNRFSd n1vNRFSdN84TFkA9 = n84TFkA9();
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        Uri uri = cOkM2;
        String str = sRtu3PUY;
        String str2 = nhkrxQ;
        PushMessage pushMessage = xnFvJEz;
        lNd998w.rjljd6i(this, uri, str, str2, (pushMessage == null || (context = pushMessage.getContext()) == null) ? null : context.getDisplay_importance(), n1vNRFSdN84TFkA9);
        return n1vNRFSdN84TFkA9;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.notificationManager = Jg4Z0Io9.osx7Pl0E(this);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(1);
        Jg4Z0Io9.osx7Pl0E(this).aXYSYCVY(ytgMq);
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.onDestroy();
        rtsRj();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            rtsRj();
            return 0;
        }
        long longExtra = intent.getLongExtra("timer_duration", 0L);
        O5Z56VT6.N1vNRFSd n1vNRFSdNyeBEo = nyeBEo();
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -1436075566:
                    if (action.equals("ACTION_PROGRESS_IMAGE")) {
                        z3luKc(n1vNRFSdNyeBEo, longExtra);
                        this.hasProgress = true;
                        jdF33N();
                    }
                    break;
                case -1145336298:
                    if (action.equals("ACTION_PROGRESS")) {
                        z3luKc(n1vNRFSdNyeBEo, longExtra);
                        this.hasProgress = true;
                    }
                    break;
                case -801913081:
                    if (action.equals("action_dismiss_timer")) {
                        sendBroadcast(eTQUrp(xnFvJEz));
                        CountDownTimer countDownTimer = this.countDownTimer;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        kEFka3 = false;
                        onDestroy();
                    }
                    break;
                case 779781618:
                    if (action.equals("ACTION_IMAGE")) {
                        z3luKc(n1vNRFSdNyeBEo, longExtra);
                        jdF33N();
                    }
                    break;
                case 789832668:
                    if (action.equals("ACTION_TIMER")) {
                        z3luKc(n1vNRFSdNyeBEo, longExtra);
                    }
                    break;
            }
        }
        startForeground(ytgMq, n1vNRFSdNyeBEo.eLbhX59K());
        return 1;
    }

    public final RemoteViews oyaOvpOs(int layout) {
        Content content;
        Content content2;
        RemoteViews remoteViews = new RemoteViews(getPackageName(), layout);
        PushMessage pushMessage = xnFvJEz;
        String body = null;
        Notification notification = pushMessage != null ? pushMessage.getNotification() : null;
        remoteViews.setTextViewText(RkdvoZ.tv_title, fk0tr((notification == null || (content2 = notification.getContent()) == null) ? null : content2.getTitle()));
        int i10 = RkdvoZ.sub_title;
        if (notification != null && (content = notification.getContent()) != null) {
            body = content.getBody();
        }
        remoteViews.setTextViewText(i10, fk0tr(body));
        remoteViews.setViewVisibility(RkdvoZ.timer_clock_container, 0);
        if (this.hasProgress) {
            int i11 = RkdvoZ.push_progress_bar;
            remoteViews.setViewVisibility(i11, 0);
            remoteViews.setProgressBar(i11, 100, this.currentProgress, false);
        } else {
            remoteViews.setViewVisibility(i10, 0);
        }
        AAnYcst aAnYcstSMxPLer = sMxPLer(this.remainingTime);
        String str = (String) aAnYcstSMxPLer.eszJ2B0a();
        String str2 = (String) aAnYcstSMxPLer.aXYSYCVY();
        String str3 = (String) aAnYcstSMxPLer.eLbhX59K();
        remoteViews.setTextViewText(RkdvoZ.tv_timer_text, str + SFMiYa.COLON + str2 + SFMiYa.COLON + str3);
        return remoteViews;
    }

    public final void rtsRj() {
        xnFvJEz = null;
        kEFka3 = false;
        stopSelf();
    }

    public final AAnYcst sMxPLer(long j10) {
        long j11 = 3600;
        long j12 = j10 / j11;
        long j13 = j10 % j11;
        long j14 = 60;
        return new AAnYcst(com.paytm.notification.utils.AAnYcst.eszJ2B0a(j12), com.paytm.notification.utils.AAnYcst.eszJ2B0a(j13 / j14), com.paytm.notification.utils.AAnYcst.eszJ2B0a(j13 % j14));
    }

    public final Bitmap wtGiK9b(String url) {
        if (url == null) {
            return null;
        }
        try {
            Future futureXAepMXB = VVpVRy.MY3jR.C1237MY3jR.xAepMXB(VVpVRy.MY3jR.C1237MY3jR.jwHWK(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this), url, null, 2, null).aXYSYCVY(), 16, 0, null, 6, null), 0, 0, 3, null);
            if (futureXAepMXB != null) {
                return (Bitmap) futureXAepMXB.get();
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void z3luKc(O5Z56VT6.N1vNRFSd mBuilder, long timerData) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(timerData, mBuilder, timerData * ((long) 1000), this.updateFrequency);
        this.countDownTimer = rfq3aa8;
        rfq3aa8.start();
    }
}
