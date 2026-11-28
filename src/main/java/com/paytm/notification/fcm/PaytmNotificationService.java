package com.paytm.notification.fcm;

import Z5.LNd998w;
import android.content.Context;
import android.os.Handler;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.MethodQueueObject;
import com.paytm.notification.models.PushMessage;
import com.paytm.notification.schedulers.tasks.N1vNRFSd;
import com.paytm.paicommon.JmXmcSi;
import java.util.Date;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0002\u0016\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/paytm/notification/fcm/PaytmNotificationService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "Lcom/google/firebase/messaging/RemoteMessage;", "remoteMessage", "", "onMessageReceived", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "uYRSwDm", "Lcom/paytm/notification/models/PushMessage;", "pushMessage", "", "notificationId", "", "yxejkub", "(Lcom/paytm/notification/models/PushMessage;I)Z", "", "token", "onNewToken", "(Ljava/lang/String;)V", "njNibPNp", "AAnYcst", "MY3jR", "paytmnotification_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaytmNotificationService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public interface AAnYcst {
        boolean eszJ2B0a(PushMessage pushMessage, int i10);
    }

    /* JADX INFO: renamed from: com.paytm.notification.fcm.PaytmNotificationService$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.notification.fcm.PaytmNotificationService$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1176MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $applicationContext;
            final /* synthetic */ String $token;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1176MY3jR(Context context, String str, Continuation<? super C1176MY3jR> continuation) {
                super(2, continuation);
                this.$applicationContext = context;
                this.$token = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1176MY3jR(this.$applicationContext, this.$token, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        GU39Hcg.MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                        if (mY3jR.c1pvtY(this.$applicationContext) != null) {
                            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                            Context context = this.$applicationContext;
                            String str = this.$token;
                            LNd998w lNd998wIvfTYNl = mY3jR.uYRSwDm().ivfTYNl();
                            this.label = 1;
                            if (n1vNRFSd.zPJpxWz(context, str, lNd998wIvfTYNl, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e10) {
                    Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1176MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context applicationContext, String token) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(token, "token");
            JQAVH.aXYSYCVY(null, new C1176MY3jR(applicationContext, token, null), 1, null);
        }

        public final void eszJ2B0a(Context applicationContext, RemoteMessage remoteMessage, AAnYcst notificationInterceptor) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
            Intrinsics.checkNotNullParameter(notificationInterceptor, "notificationInterceptor");
            GU39Hcg.MY3jR mY3jR = GU39Hcg.aXYSYCVY;
            if (mY3jR.c1pvtY(applicationContext) != null) {
                mY3jR.uYRSwDm().zDWsfFRp().n84TFkA9(remoteMessage, notificationInterceptor);
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 implements AAnYcst {
        public RFQ3AA8() {
        }

        @Override // com.paytm.notification.fcm.PaytmNotificationService.AAnYcst
        public boolean eszJ2B0a(PushMessage pushMessage, int i10) {
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            return PaytmNotificationService.this.yxejkub(pushMessage, i10);
        }
    }

    public static final void jAM6dcNA(PaytmNotificationService paytmNotificationService, String str) {
        Companion companion = INSTANCE;
        Context applicationContext = paytmNotificationService.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.aXYSYCVY(applicationContext, str);
    }

    public static final void mTWLV(PaytmNotificationService paytmNotificationService, RemoteMessage remoteMessage, RFQ3AA8 rfq3aa8) {
        Companion companion = INSTANCE;
        Context applicationContext = paytmNotificationService.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.eszJ2B0a(applicationContext, remoteMessage, rfq3aa8);
    }

    public static final void rJCQt16(RemoteMessage remoteMessage) {
        p100d6.LNd998w lNd998w = p100d6.LNd998w.eszJ2B0a;
        Map mapQLLw0g = remoteMessage.qLLw0g();
        Intrinsics.checkNotNullExpressionValue(mapQLLw0g, "getData(...)");
        GU39Hcg.aXYSYCVY.uYRSwDm().eszJ2B0a().uTIfLNK0(lNd998w.eszJ2B0a(mapQLLw0g), "remoteMessage.data is empty");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(final RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("From: " + remoteMessage.q1ORKN(), new Object[0]);
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("Message id : " + remoteMessage.yxejkub(), new Object[0]);
            Map mapQLLw0g = remoteMessage.qLLw0g();
            Intrinsics.checkNotNullExpressionValue(mapQLLw0g, "getData(...)");
            if (mapQLLw0g.isEmpty()) {
                JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.fcm.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        PaytmNotificationService.rJCQt16(remoteMessage);
                    }
                });
                return;
            }
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("Message data payload: " + remoteMessage.qLLw0g(), new Object[0]);
            remoteMessage.qLLw0g().put("receiveTIme", String.valueOf(new Date().getTime()));
            if (!StringsKt.equals((String) remoteMessage.qLLw0g().get("provider"), "paytm", true)) {
                uYRSwDm(remoteMessage);
                return;
            }
            final RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            GU39Hcg.MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
            if (mY3jR2.mK94T()) {
                Handler handlerRJCQt16 = mY3jR2.rJCQt16();
                if (handlerRJCQt16 != null) {
                    handlerRJCQt16.post(new Runnable() { // from class: com.paytm.notification.fcm.AAnYcst
                        @Override // java.lang.Runnable
                        public final void run() {
                            PaytmNotificationService.mTWLV(this.njNibPNp, remoteMessage, rfq3aa8);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedList linkedListQLLw0g = mY3jR2.qLLw0g();
            MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
            methodQueueObject.setMethodType(MethodQueueObject.ON_MESSAGE_RECEIVED);
            methodQueueObject.setRemoteMessage(remoteMessage);
            methodQueueObject.setNotificationInterceptor(rfq3aa8);
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType(), new Object[0]);
            linkedListQLLw0g.offer(methodQueueObject);
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(final String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        GU39Hcg.MY3jR mY3jR = GU39Hcg.aXYSYCVY;
        if (mY3jR.mK94T()) {
            Handler handlerRJCQt16 = mY3jR.rJCQt16();
            if (handlerRJCQt16 != null) {
                handlerRJCQt16.post(new Runnable() { // from class: com.paytm.notification.fcm.MY3jR
                    @Override // java.lang.Runnable
                    public final void run() {
                        PaytmNotificationService.jAM6dcNA(this.njNibPNp, token);
                    }
                });
                return;
            }
            return;
        }
        LinkedList linkedListQLLw0g = mY3jR.qLLw0g();
        MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
        methodQueueObject.setMethodType(MethodQueueObject.ON_NEW_FCM_TOKEN);
        methodQueueObject.setFcmToken(token);
        Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType(), new Object[0]);
        linkedListQLLw0g.offer(methodQueueObject);
    }

    public void uYRSwDm(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
    }

    public boolean yxejkub(PushMessage pushMessage, int notificationId) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        return false;
    }
}
