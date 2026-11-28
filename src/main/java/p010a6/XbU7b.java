package p010a6;

import Z5.AAnYcst;
import Z5.N1vNRFSd;
import Z5.RFQ3AA8;
import android.content.Context;
import com.paytm.notification.PushAppDatabase;
import com.paytm.notification.XR9Xco;
import kotlin.jvm.internal.Intrinsics;
import p190g6.MY3jR;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final AAnYcst aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RFQ3AA8(PushAppDatabase.INSTANCE.eszJ2B0a(context).eImdmIyv());
    }

    public final com.paytm.notification.RFQ3AA8 dUI84(Context context, MY3jR jobSchedulerPush) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobSchedulerPush, "jobSchedulerPush");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new com.paytm.notification.RFQ3AA8(applicationContext, jobSchedulerPush);
    }

    public final com.paytm.notification.data.net.MY3jR eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.paytm.notification.data.net.AAnYcst(context);
    }

    public final p070c6.MY3jR eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new p070c6.XbU7b(context);
    }

    public final com.paytm.paicommon.schedulers.MY3jR ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.paytm.paicommon.schedulers.MY3jR(context, LNd998w.MY3jR.PUSH_SIGNAL);
    }

    public final Y5.MY3jR oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PushAppDatabase.INSTANCE.eszJ2B0a(context).eImdmIyv();
    }

    public final MY3jR osx7Pl0E(Context context, com.paytm.paicommon.schedulers.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        return new MY3jR(jobScheduler);
    }

    public final XR9Xco q1ORKN(Context context, AAnYcst analyticsRepo, Z5.LNd998w pushConfigRepo, N1vNRFSd pushRepo, MY3jR jobSchedulerPush, X5.MY3jR notificationIdRepo, com.paytm.notification.ui.MY3jR notificationDisplayAdapter, Y5.MY3jR notificationDao) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(analyticsRepo, "analyticsRepo");
        Intrinsics.checkNotNullParameter(pushConfigRepo, "pushConfigRepo");
        Intrinsics.checkNotNullParameter(pushRepo, "pushRepo");
        Intrinsics.checkNotNullParameter(jobSchedulerPush, "jobSchedulerPush");
        Intrinsics.checkNotNullParameter(notificationIdRepo, "notificationIdRepo");
        Intrinsics.checkNotNullParameter(notificationDisplayAdapter, "notificationDisplayAdapter");
        Intrinsics.checkNotNullParameter(notificationDao, "notificationDao");
        return new XR9Xco(context, jobSchedulerPush, analyticsRepo, pushConfigRepo, pushRepo, notificationIdRepo, notificationDisplayAdapter, notificationDao);
    }

    public final Z5.LNd998w qLLw0g(com.paytm.notification.data.net.MY3jR eventRestApi) {
        Intrinsics.checkNotNullParameter(eventRestApi, "eventRestApi");
        return new p160f6.MY3jR(eventRestApi);
    }

    public final com.paytm.notification.ui.MY3jR rjljd6i() {
        return new com.paytm.notification.ui.LNd998w();
    }

    public final N1vNRFSd uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Z5.XbU7b(PushAppDatabase.INSTANCE.eszJ2B0a(context).mK94T());
    }

    public final p040b6.MY3jR zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new p040b6.MY3jR(context);
    }

    public final X5.MY3jR zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new X5.AAnYcst(context);
    }
}
