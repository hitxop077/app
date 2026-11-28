package com.paytm.notification;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.MethodQueueObject;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.callback.ChannelProviderCallback;
import com.paytm.notification.models.callback.ChannelReadyCallback;
import com.paytm.notification.models.callback.ConfigChannelReadyCallback;
import com.paytm.notification.models.callback.ConfigReadyCallback;
import com.paytm.notification.models.callback.ErrorReportCallback;
import com.paytm.notification.models.callback.TokenUpdateCallback;
import com.paytm.notification.models.callback.testing.AnalyticsStatusCallback;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static LinkedList bsO5Vo;
    public static String c1pvtY;
    public static ChannelProviderCallback dUI84;
    public static final Object eImdmIyv;
    public static p010a6.N1vNRFSd eLbhX59K;
    public static volatile GU39Hcg ivfTYNl;
    public static final ReentrantLock jAM6dcNA;
    public static Boolean mTWLV;
    public static final long n84TFkA9;
    public static ErrorReportCallback oZ7qYn;
    public static boolean osx7Pl0E;
    public static final long oyaOvpOs;
    public static ConfigReadyCallback q1ORKN;
    public static AnalyticsStatusCallback qLLw0g;
    public static boolean rJCQt16;
    public static p496q6.AAnYcst rjljd6i;
    public static Handler rtsRj;
    public static boolean sMxPLer;
    public static ChannelReadyCallback uTIfLNK0;
    public static ConfigChannelReadyCallback uYRSwDm;
    public static Boolean yxejkub;
    public static Context zDWsfFRp;
    public static TokenUpdateCallback zPJpxWz;
    public boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class AAnYcst implements p496q6.MY3jR {
            @Override // p496q6.MY3jR
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ErrorReportCallback errorReportCallbackZPJpxWz = GU39Hcg.aXYSYCVY.zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onError(throwable);
                }
            }

            @Override // p496q6.MY3jR
            public void onErrorLog(String logMsg) {
                Intrinsics.checkNotNullParameter(logMsg, "logMsg");
                ErrorReportCallback errorReportCallbackZPJpxWz = GU39Hcg.aXYSYCVY.zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onErrorLog(logMsg);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ PaytmNotificationConfig $paytmNotificationConfig;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(PaytmNotificationConfig paytmNotificationConfig, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.$paytmNotificationConfig = paytmNotificationConfig;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.$paytmNotificationConfig, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                    mY3jR.uYRSwDm().osx7Pl0E().zPJpxWz(this.$paytmNotificationConfig);
                    mY3jR.uYRSwDm().ivfTYNl().rJCQt16(this.$paytmNotificationConfig);
                    String remoteConfig = this.$paytmNotificationConfig.getRemoteConfig();
                    if (remoteConfig == null || remoteConfig.length() == 0) {
                        com.paytm.notification.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.uYRSwDm().osx7Pl0E();
                        this.label = 1;
                        if (rfq3aa8Osx7Pl0E.osx7Pl0E(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.$paytmNotificationConfig.getRemoteConfig();
                        Object objFromJson = new Gson().fromJson(this.$paytmNotificationConfig.getRemoteConfig(), (Class<Object>) HashMap.class);
                        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                        HashMap map = (HashMap) objFromJson;
                        Objects.toString(map);
                        Z5.LNd998w lNd998wIvfTYNl = mY3jR.uYRSwDm().ivfTYNl();
                        PaytmNotificationConfig paytmNotificationConfigOsx7Pl0E = com.paytm.notification.schedulers.tasks.MY3jR.eszJ2B0a.osx7Pl0E(map);
                        Objects.toString(paytmNotificationConfigOsx7Pl0E);
                        paytmNotificationConfigOsx7Pl0E.setStickyTimerPush$paytmnotification_paytmRelease(this.$paytmNotificationConfig.getIsStickyTimerPush());
                        paytmNotificationConfigOsx7Pl0E.setPushCleanAge$paytmnotification_paytmRelease(this.$paytmNotificationConfig.getPushCleanAge());
                        lNd998wIvfTYNl.qLLw0g(paytmNotificationConfigOsx7Pl0E);
                        PaytmNotificationConfig config = lNd998wIvfTYNl.getConfig();
                        Objects.toString(config);
                        com.paytm.paicommon.HicDZW.AAnYcst aAnYcst = com.paytm.paicommon.HicDZW.bsO5Vo;
                        p6.RFQ3AA8.MY3jR mY3jRGA0EO = new p6.RFQ3AA8.MY3jR().gA0EO(config.getEventBatchEndPoint());
                        Integer eventBatchFrequency = config.getEventBatchFrequency();
                        aAnYcst.fIz14cTt(mY3jRGA0EO.ceTXybVl(Boxing.boxInt(eventBatchFrequency != null ? eventBatchFrequency.intValue() : 180)).egsKh(config.getEventBatchSize()).eLbhX59K(config.getBankPushEndPoint()).uTIfLNK0(config.getIsBankPushEnabled()).zDWsfFRp(config.getBankPushSecret()).jdF33N(config.getServerEndPointFull()).oZ7qYn(), p6.LNd998w.MY3jR.PUSH_SIGNAL);
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
                GU39Hcg gU39HcgUTIfLNK0 = mY3jR2.uTIfLNK0();
                if (gU39HcgUTIfLNK0 == null) {
                    return null;
                }
                mY3jR2.uYRSwDm().osx7Pl0E().dUI84(gU39HcgUTIfLNK0);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.notification.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class CountDownTimerC1174MY3jR extends CountDownTimer {
            public CountDownTimerC1174MY3jR() {
                super(10000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                if (mY3jR.mK94T()) {
                    return;
                }
                ErrorReportCallback errorReportCallbackZPJpxWz = mY3jR.zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onErrorLog("[PushSDK SDK] CountDownTimer: 10s passed. enableDiskAccess() is called.");
                }
                mY3jR.osx7Pl0E();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j10) {
                if (GU39Hcg.aXYSYCVY.mK94T()) {
                    cancel();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static final class RFQ3AA8 implements p496q6.MY3jR {
            @Override // p496q6.MY3jR
            public void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                ErrorReportCallback errorReportCallbackZPJpxWz = GU39Hcg.aXYSYCVY.zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onError(throwable);
                }
            }

            @Override // p496q6.MY3jR
            public void onErrorLog(String logMsg) {
                Intrinsics.checkNotNullParameter(logMsg, "logMsg");
                ErrorReportCallback errorReportCallbackZPJpxWz = GU39Hcg.aXYSYCVY.zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onErrorLog(logMsg);
                }
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void dUI84() {
            synchronized (GU39Hcg.class) {
                try {
                    MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                    if (mY3jR.uTIfLNK0() == null) {
                        Context contextRjljd6i = mY3jR.rjljd6i();
                        Intrinsics.checkNotNull(contextRjljd6i);
                        mY3jR.sMxPLer(contextRjljd6i);
                    }
                    while (true) {
                        MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
                        if (mY3jR2.qLLw0g().isEmpty()) {
                            Unit unit = Unit.INSTANCE;
                        } else {
                            MethodQueueObject methodQueueObject = (MethodQueueObject) mY3jR2.qLLw0g().poll();
                            try {
                                String methodType = methodQueueObject.getMethodType();
                                if (methodType != null) {
                                    switch (methodType.hashCode()) {
                                        case -2043999862:
                                            if (methodType.equals(MethodQueueObject.LOGOUT)) {
                                                mY3jR2.jdF33N();
                                            }
                                            break;
                                        case -1934479706:
                                            if (methodType.equals(MethodQueueObject.UPDATE_CUSTOMER_ID)) {
                                                String customerId = methodQueueObject.getCustomerId();
                                                Intrinsics.checkNotNull(customerId);
                                                mY3jR2.bzHsCEa(customerId);
                                            }
                                            break;
                                        case -1885650917:
                                            if (methodType.equals(MethodQueueObject.SET_SOUND_NOTIF_USER_PREF)) {
                                                mY3jR2.uYRSwDm().ivfTYNl().q1ORKN(methodQueueObject.getNotificationSoundEnabled());
                                            }
                                            break;
                                        case -1055966901:
                                            if (methodType.equals(MethodQueueObject.SEND_ACTIVITY_LOG)) {
                                                mY3jR2.egsKh();
                                            }
                                            break;
                                        case -760129377:
                                            if (methodType.equals(MethodQueueObject.GET_FCM_TOKEN_JOB)) {
                                                mY3jR2.uYRSwDm().dUI84().zDWsfFRp();
                                            }
                                            break;
                                        case -355335304:
                                            if (methodType.equals(MethodQueueObject.UPDATE_CONFIG)) {
                                                PaytmNotificationConfig paytmNotificationConfig = methodQueueObject.getPaytmNotificationConfig();
                                                Intrinsics.checkNotNull(paytmNotificationConfig);
                                                mY3jR2.hOK23P5(paytmNotificationConfig);
                                            }
                                            break;
                                        case -107087306:
                                            if (methodType.equals(MethodQueueObject.GET_MSG_COUNT_AND_LOG_SDK_VERSION_CHANGE)) {
                                                mY3jR2.eTQUrp();
                                            }
                                            break;
                                        case -12352664:
                                            if (methodType.equals(MethodQueueObject.LOGOUT_JOB)) {
                                                mY3jR2.uYRSwDm().dUI84().osx7Pl0E();
                                            }
                                            break;
                                        case 111306137:
                                            if (methodType.equals(MethodQueueObject.ON_MESSAGE_RECEIVED) && mY3jR2.rjljd6i() != null && methodQueueObject.getRemoteMessage() != null) {
                                                PaytmNotificationService.Companion mY3jR3 = PaytmNotificationService.INSTANCE;
                                                Context contextRjljd6i2 = mY3jR2.rjljd6i();
                                                Intrinsics.checkNotNull(contextRjljd6i2);
                                                RemoteMessage remoteMessage = methodQueueObject.getRemoteMessage();
                                                Intrinsics.checkNotNull(remoteMessage);
                                                PaytmNotificationService.AAnYcst notificationInterceptor = methodQueueObject.getNotificationInterceptor();
                                                Intrinsics.checkNotNull(notificationInterceptor);
                                                mY3jR3.eszJ2B0a(contextRjljd6i2, remoteMessage, notificationInterceptor);
                                            }
                                            break;
                                        case 414777771:
                                            if (methodType.equals(MethodQueueObject.ON_NEW_FCM_TOKEN) && mY3jR2.rjljd6i() != null && methodQueueObject.getFcmToken() != null) {
                                                PaytmNotificationService.Companion mY3jR4 = PaytmNotificationService.INSTANCE;
                                                Context contextRjljd6i3 = mY3jR2.rjljd6i();
                                                Intrinsics.checkNotNull(contextRjljd6i3);
                                                String fcmToken = methodQueueObject.getFcmToken();
                                                Intrinsics.checkNotNull(fcmToken);
                                                mY3jR4.aXYSYCVY(contextRjljd6i3, fcmToken);
                                            }
                                            break;
                                        case 449146990:
                                            if (methodType.equals(MethodQueueObject.INIT_COMPONENT)) {
                                                mY3jR2.oyaOvpOs();
                                            }
                                            break;
                                        case 1068595623:
                                            if (methodType.equals(MethodQueueObject.LOGIN_JOB)) {
                                                mY3jR2.uYRSwDm().dUI84().ivfTYNl();
                                            }
                                            break;
                                        case 1198038723:
                                            if (methodType.equals(MethodQueueObject.SYNC_FLASH_STATUS_JOB)) {
                                                mY3jR2.uYRSwDm().aXYSYCVY().oZ7qYn();
                                            }
                                            break;
                                    }
                                }
                            } catch (Exception e10) {
                                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void gOqrBax(String str) {
            GU39Hcg.aXYSYCVY.bzHsCEa(str);
        }

        public static final void rtsRj(long j10, ErrorReportCallback errorReportCallback, Context context, PaytmNotificationConfig paytmNotificationConfig) {
            synchronized (GU39Hcg.class) {
                if (errorReportCallback != null) {
                    try {
                        errorReportCallback.onErrorLog("[PushSDK] init()");
                    } catch (Exception e10) {
                        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                    }
                }
                MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                if (mY3jR.mK94T()) {
                    mY3jR.sMxPLer(context);
                    mY3jR.hOK23P5(paytmNotificationConfig);
                    Unit unit = Unit.INSTANCE;
                    System.currentTimeMillis();
                    return;
                }
                LinkedList linkedListQLLw0g = mY3jR.qLLw0g();
                MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
                methodQueueObject.setMethodType(MethodQueueObject.UPDATE_CONFIG);
                methodQueueObject.setPaytmNotificationConfig(paytmNotificationConfig);
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType() + " -  " + methodQueueObject.getPaytmNotificationConfig(), new Object[0]);
                linkedListQLLw0g.offer(methodQueueObject);
            }
        }

        public static final void wtGiK9b() {
            GU39Hcg.aXYSYCVY.jdF33N();
        }

        public final void aNB31q(p010a6.N1vNRFSd n1vNRFSd) {
            Intrinsics.checkNotNullParameter(n1vNRFSd, "<set-?>");
            GU39Hcg.eLbhX59K = n1vNRFSd;
        }

        public final void bsO5Vo(Context context, PaytmNotificationConfig paytmNotificationConfig) {
            com.paytm.paicommon.HicDZW.AAnYcst aAnYcst = com.paytm.paicommon.HicDZW.bsO5Vo;
            boolean zYxejkub = yxejkub();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            p496q6.AAnYcst aAnYcstQ1ORKN = q1ORKN();
            boolean z10 = !mK94T();
            p375m6.AAnYcst aAnYcst2 = new p375m6.AAnYcst();
            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
            aAnYcst.c1pvtY(context, "push-10.86.4-1", zYxejkub, rfq3aa8, aAnYcstQ1ORKN, null, z10, aAnYcst2, mY3jR, null);
            aAnYcst.fIz14cTt(new p6.RFQ3AA8.MY3jR().aXYSYCVY(paytmNotificationConfig.getAppVersion()).rjljd6i(paytmNotificationConfig.getClientName()).qLLw0g(paytmNotificationConfig.getDeviceId()).nyeBEo(paytmNotificationConfig.getSecret()).eszJ2B0a(paytmNotificationConfig.getAppLanguage()).eImdmIyv(1).z3luKc(Integer.valueOf((int) TimeUnit.DAYS.toSeconds(7L))).oZ7qYn(), mY3jR);
        }

        public final void bzHsCEa(String str) {
            synchronized (GU39Hcg.class) {
                try {
                    try {
                        MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                        ErrorReportCallback errorReportCallbackZPJpxWz = mY3jR.zPJpxWz();
                        if (errorReportCallbackZPJpxWz != null) {
                            errorReportCallbackZPJpxWz.onErrorLog("[PushSDK] logIn()");
                        }
                        ErrorReportCallback errorReportCallbackZPJpxWz2 = mY3jR.zPJpxWz();
                        if (errorReportCallbackZPJpxWz2 != null) {
                            errorReportCallbackZPJpxWz2.onSetUserIdentifier(str == null ? "" : str);
                        }
                    } catch (Exception e10) {
                        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                    }
                    GU39Hcg gU39HcgUTIfLNK0 = GU39Hcg.aXYSYCVY.uTIfLNK0();
                    if (gU39HcgUTIfLNK0 != null) {
                        gU39HcgUTIfLNK0.aNB31q(str);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final GU39Hcg c1pvtY(Context context) {
            if (uTIfLNK0() == null && context != null) {
                ceTXybVl(context.getApplicationContext());
                sMxPLer(context);
            }
            return uTIfLNK0();
        }

        public final void ceTXybVl(Context context) {
            GU39Hcg.zDWsfFRp = context;
        }

        public final void d3penA(ConfigReadyCallback configReadyCallback) {
            Intrinsics.checkNotNullParameter(configReadyCallback, "configReadyCallback");
            GU39Hcg.q1ORKN = configReadyCallback;
        }

        public final boolean eImdmIyv() {
            return uTIfLNK0() == null || GU39Hcg.osx7Pl0E;
        }

        public final void eTQUrp() {
            try {
                String strJAM6dcNA = uYRSwDm().ivfTYNl().jAM6dcNA();
                if (strJAM6dcNA != null && Intrinsics.areEqual(strJAM6dcNA, "push-10.86.4-1")) {
                    return;
                }
                uYRSwDm().eLbhX59K().eszJ2B0a("SDK version update(): " + strJAM6dcNA + " to push-10.86.4-1");
                ErrorReportCallback errorReportCallbackZPJpxWz = zPJpxWz();
                if (errorReportCallbackZPJpxWz != null) {
                    errorReportCallbackZPJpxWz.onErrorLog("SDK version update(): " + strJAM6dcNA + " to push-10.86.4-1");
                }
                uYRSwDm().ivfTYNl().uYRSwDm("push-10.86.4-1");
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public final void egsKh() {
            if (!mK94T()) {
                LinkedList linkedListQLLw0g = qLLw0g();
                MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
                methodQueueObject.setMethodType(MethodQueueObject.SEND_ACTIVITY_LOG);
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType() + " ", new Object[0]);
                linkedListQLLw0g.offer(methodQueueObject);
                return;
            }
            try {
                Long lRtsRj = uYRSwDm().ivfTYNl().rtsRj();
                long jLongValue = lRtsRj != null ? lRtsRj.longValue() : 0L;
                if (jLongValue == 0) {
                    if (jLongValue == 0) {
                        uYRSwDm().ivfTYNl().yxejkub(1L);
                    }
                } else {
                    if ((yxejkub() || System.currentTimeMillis() - jLongValue <= GU39Hcg.oyaOvpOs) && (!yxejkub() || System.currentTimeMillis() - jLongValue <= GU39Hcg.n84TFkA9)) {
                        return;
                    }
                    uYRSwDm().eLbhX59K().osx7Pl0E();
                    uYRSwDm().ivfTYNl().yxejkub(System.currentTimeMillis());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }

        public final void f4bPf(boolean z10) {
            GU39Hcg.sMxPLer = z10;
        }

        public final void fIz14cTt(boolean z10) {
            GU39Hcg.rJCQt16 = z10;
        }

        public final void fk0tr(boolean z10) {
            ConfigChannelReadyCallback configChannelReadyCallback;
            GU39Hcg.jAM6dcNA.lock();
            try {
                GU39Hcg.mTWLV = Boolean.valueOf(z10);
                ChannelReadyCallback channelReadyCallback = GU39Hcg.uTIfLNK0;
                if (channelReadyCallback != null) {
                    channelReadyCallback.onChannelReady(z10);
                }
                Boolean bool = GU39Hcg.yxejkub;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(GU39Hcg.mTWLV, bool2) && (configChannelReadyCallback = GU39Hcg.uYRSwDm) != null) {
                    configChannelReadyCallback.onConfigChannelReady(true);
                }
            } finally {
                GU39Hcg.jAM6dcNA.unlock();
            }
        }

        public final void gA0EO(String channelId) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Channel id: " + channelId, new Object[0]);
            ChannelProviderCallback channelProviderCallback = GU39Hcg.dUI84;
            if (channelProviderCallback != null) {
                channelProviderCallback.onChannelCreated(channelId);
            }
            GU39Hcg.dUI84 = null;
        }

        public final void hOK23P5(PaytmNotificationConfig paytmNotificationConfig) {
            try {
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }

        public final synchronized void ivfTYNl() {
            try {
                f4bPf(false);
                if (!yxejkub()) {
                    new CountDownTimerC1174MY3jR().start();
                }
                com.paytm.paicommon.HicDZW.bsO5Vo.uTIfLNK0(p6.LNd998w.MY3jR.PUSH_SIGNAL);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void jAM6dcNA(final Context context, final PaytmNotificationConfig paytmNotificationConfig, ChannelProviderCallback channelProviderCallback, boolean z10, final ErrorReportCallback errorReportCallback, p496q6.AAnYcst aAnYcst, boolean z11, TokenUpdateCallback tokenUpdateCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(paytmNotificationConfig, "paytmNotificationConfig");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            MY3jR mY3jR = GU39Hcg.aXYSYCVY;
            mY3jR.fIz14cTt(z10);
            try {
                mY3jR.myMyVU(errorReportCallback);
                mY3jR.sgXstV(aAnYcst);
                mY3jR.m7KrVcu(tokenUpdateCallback);
                GU39Hcg.dUI84 = channelProviderCallback;
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
            if (z11) {
                ivfTYNl();
            }
            n84TFkA9(context);
            bsO5Vo(context, paytmNotificationConfig);
            System.currentTimeMillis();
            com.paytm.paicommon.JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.notification.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.MY3jR.rtsRj(jCurrentTimeMillis, errorReportCallback, context, paytmNotificationConfig);
                }
            });
        }

        public final void jdF33N() {
            synchronized (GU39Hcg.class) {
                GU39Hcg gU39HcgUTIfLNK0 = GU39Hcg.aXYSYCVY.uTIfLNK0();
                if (gU39HcgUTIfLNK0 != null) {
                    gU39HcgUTIfLNK0.ydGaB1bU();
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public final void m7KrVcu(TokenUpdateCallback tokenUpdateCallback) {
            GU39Hcg.zPJpxWz = tokenUpdateCallback;
        }

        public final boolean mK94T() {
            return GU39Hcg.sMxPLer;
        }

        public final TokenUpdateCallback mTWLV() {
            return GU39Hcg.zPJpxWz;
        }

        public final void myMyVU(ErrorReportCallback errorReportCallback) {
            GU39Hcg.oZ7qYn = errorReportCallback;
        }

        public final void n84TFkA9(Context context) {
            synchronized (GU39Hcg.eImdmIyv) {
                if (context != null) {
                    try {
                        MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                        mY3jR.ceTXybVl(context.getApplicationContext());
                        if (GU39Hcg.eLbhX59K == null) {
                            mY3jR.aNB31q(p010a6.RFQ3AA8.eszJ2B0a().aXYSYCVY(new p010a6.MY3jR(context)).eszJ2B0a());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
                if (mY3jR2.rJCQt16() == null) {
                    HandlerThread handlerThread = new HandlerThread("PaiPushSDK");
                    handlerThread.start();
                    mY3jR2.rrOpSI(new Handler(handlerThread.getLooper()));
                }
                AAnYcst aAnYcst = new AAnYcst();
                if (mY3jR2.yxejkub()) {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).yxejkub(new n6.AAnYcst.MY3jR(aAnYcst));
                } else {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).yxejkub(new p405n6.MY3jR(aAnYcst));
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final void nyeBEo() {
            if (mK94T()) {
                Handler handlerRJCQt16 = rJCQt16();
                if (handlerRJCQt16 != null) {
                    handlerRJCQt16.post(new Runnable() { // from class: com.paytm.notification.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            GU39Hcg.MY3jR.wtGiK9b();
                        }
                    });
                    return;
                }
                return;
            }
            LinkedList linkedListQLLw0g = qLLw0g();
            MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
            methodQueueObject.setMethodType(MethodQueueObject.LOGOUT);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType() + " ", new Object[0]);
            linkedListQLLw0g.offer(methodQueueObject);
        }

        public final AnalyticsStatusCallback oZ7qYn() {
            return GU39Hcg.qLLw0g;
        }

        public final synchronized void osx7Pl0E() {
            try {
                if (!mK94T()) {
                    f4bPf(true);
                    Handler handlerRJCQt16 = rJCQt16();
                    if (handlerRJCQt16 != null) {
                        handlerRJCQt16.post(new Runnable() { // from class: com.paytm.notification.N1vNRFSd
                            @Override // java.lang.Runnable
                            public final void run() {
                                GU39Hcg.MY3jR.dUI84();
                            }
                        });
                    }
                }
                com.paytm.paicommon.HicDZW.bsO5Vo.uYRSwDm(p6.LNd998w.MY3jR.PUSH_SIGNAL);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void oyaOvpOs() {
            if (mK94T()) {
                GU39Hcg.c1pvtY = uYRSwDm().ivfTYNl().oyaOvpOs();
                if (GU39Hcg.c1pvtY != null) {
                    String str = GU39Hcg.c1pvtY;
                    Intrinsics.checkNotNull(str);
                    gA0EO(str);
                    return;
                }
                return;
            }
            LinkedList linkedListQLLw0g = qLLw0g();
            MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
            methodQueueObject.setMethodType(MethodQueueObject.INIT_COMPONENT);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType(), new Object[0]);
            linkedListQLLw0g.offer(methodQueueObject);
        }

        public final p496q6.AAnYcst q1ORKN() {
            return GU39Hcg.rjljd6i;
        }

        public final LinkedList qLLw0g() {
            return GU39Hcg.bsO5Vo;
        }

        public final Handler rJCQt16() {
            return GU39Hcg.rtsRj;
        }

        public final Context rjljd6i() {
            return GU39Hcg.zDWsfFRp;
        }

        public final void rrOpSI(Handler handler) {
            GU39Hcg.rtsRj = handler;
        }

        public final void sMxPLer(Context context) {
            GU39Hcg gU39HcgUTIfLNK0;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                ceTXybVl(context.getApplicationContext());
                if (uTIfLNK0() == null) {
                    synchronized (GU39Hcg.class) {
                        MY3jR mY3jR = GU39Hcg.aXYSYCVY;
                        if (mY3jR.uTIfLNK0() == null) {
                            mY3jR.ydGaB1bU(new GU39Hcg(defaultConstructorMarker));
                            mY3jR.oyaOvpOs();
                            if (!mY3jR.mK94T()) {
                                LinkedList linkedListQLLw0g = mY3jR.qLLw0g();
                                MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
                                methodQueueObject.setMethodType(MethodQueueObject.GET_MSG_COUNT_AND_LOG_SDK_VERSION_CHANGE);
                                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType(), new Object[0]);
                                linkedListQLLw0g.offer(methodQueueObject);
                                return;
                            }
                            mY3jR.eTQUrp();
                            mY3jR.egsKh();
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (Exception e10) {
                if (uTIfLNK0() != null && (gU39HcgUTIfLNK0 = uTIfLNK0()) != null) {
                    gU39HcgUTIfLNK0.sgXstV();
                }
                ydGaB1bU(null);
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
            }
        }

        public final void sVizei(boolean z10) {
            if (mK94T()) {
                uYRSwDm().ivfTYNl().q1ORKN(z10);
                return;
            }
            LinkedList linkedListQLLw0g = qLLw0g();
            MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
            methodQueueObject.setMethodType(MethodQueueObject.SET_SOUND_NOTIF_USER_PREF);
            methodQueueObject.setNotificationSoundEnabled(z10);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("[methodQueue] " + methodQueueObject.getMethodType() + " -  " + methodQueueObject.getNotificationSoundEnabled(), new Object[0]);
            linkedListQLLw0g.offer(methodQueueObject);
        }

        public final void sgXstV(p496q6.AAnYcst aAnYcst) {
            GU39Hcg.rjljd6i = aAnYcst;
        }

        public final GU39Hcg uTIfLNK0() {
            return GU39Hcg.ivfTYNl;
        }

        public final p010a6.N1vNRFSd uYRSwDm() {
            p010a6.N1vNRFSd n1vNRFSd = GU39Hcg.eLbhX59K;
            if (n1vNRFSd != null) {
                return n1vNRFSd;
            }
            Intrinsics.throwUninitializedPropertyAccessException("pushComponent");
            return null;
        }

        public final void ydGaB1bU(GU39Hcg gU39Hcg) {
            GU39Hcg.ivfTYNl = gU39Hcg;
        }

        public final boolean yxejkub() {
            return GU39Hcg.rJCQt16;
        }

        public final void z3luKc(boolean z10) {
            ConfigChannelReadyCallback configChannelReadyCallback;
            GU39Hcg.jAM6dcNA.lock();
            try {
                GU39Hcg.yxejkub = Boolean.valueOf(z10);
                ConfigReadyCallback configReadyCallback = GU39Hcg.q1ORKN;
                if (configReadyCallback != null) {
                    configReadyCallback.onConfigReady(z10);
                }
                Boolean bool = GU39Hcg.yxejkub;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(GU39Hcg.mTWLV, bool2) && (configChannelReadyCallback = GU39Hcg.uYRSwDm) != null) {
                    configChannelReadyCallback.onConfigChannelReady(true);
                }
            } finally {
                GU39Hcg.jAM6dcNA.unlock();
            }
        }

        public final ErrorReportCallback zPJpxWz() {
            return GU39Hcg.oZ7qYn;
        }

        public MY3jR() {
        }

        public final void yiLiUsMh(final String customerId) {
            Intrinsics.checkNotNullParameter(customerId, "customerId");
            if (customerId.length() == 0) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).aXYSYCVY("updateCustomerId() error: customerId cannot be empty", new Object[0]);
                throw new IllegalArgumentException("updateCustomerId() error: customerId cannot be empty");
            }
            if (mK94T()) {
                Handler handlerRJCQt16 = rJCQt16();
                if (handlerRJCQt16 != null) {
                    handlerRJCQt16.post(new Runnable() { // from class: com.paytm.notification.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            GU39Hcg.MY3jR.gOqrBax(customerId);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedList linkedListQLLw0g = qLLw0g();
            MethodQueueObject methodQueueObject = new MethodQueueObject(null, null, null, null, null, null, false, 127, null);
            methodQueueObject.setMethodType(MethodQueueObject.UPDATE_CUSTOMER_ID);
            methodQueueObject.setCustomerId(customerId);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a(vCeOCsg.EBnqBkpqjJ + methodQueueObject.getMethodType() + " -  " + methodQueueObject.getCustomerId(), new Object[0]);
            linkedListQLLw0g.offer(methodQueueObject);
        }
    }

    static {
        Boolean bool = Boolean.FALSE;
        yxejkub = bool;
        mTWLV = bool;
        jAM6dcNA = new ReentrantLock();
        oyaOvpOs = TimeUnit.DAYS.toMillis(2L);
        n84TFkA9 = TimeUnit.MINUTES.toMillis(1L);
        bsO5Vo = new LinkedList();
        sMxPLer = true;
        eImdmIyv = new Object();
    }

    public /* synthetic */ GU39Hcg(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final void aNB31q(String str) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("Paytm notifications initialized.... ", new Object[0]);
        MY3jR mY3jR = aXYSYCVY;
        mY3jR.uYRSwDm().osx7Pl0E().q1ORKN(str);
        if (!this.eszJ2B0a) {
            if (Intrinsics.areEqual(mY3jR.uYRSwDm().ivfTYNl().getConfig().getIsFlashEnabled(), Boolean.TRUE)) {
                mY3jR.uYRSwDm().aXYSYCVY().eLbhX59K();
            } else {
                mY3jR.uYRSwDm().aXYSYCVY().aXYSYCVY();
            }
        }
        this.eszJ2B0a = true;
    }

    public final void sgXstV() {
        try {
            MY3jR mY3jR = aXYSYCVY;
            mY3jR.uYRSwDm().dUI84().eszJ2B0a();
            mY3jR.uYRSwDm().aXYSYCVY().eszJ2B0a();
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public final void ydGaB1bU() {
        try {
            ErrorReportCallback errorReportCallback = oZ7qYn;
            if (errorReportCallback != null) {
                errorReportCallback.onErrorLog("[PushSDK] logout()");
            }
            ErrorReportCallback errorReportCallback2 = oZ7qYn;
            if (errorReportCallback2 != null) {
                errorReportCallback2.onSetUserIdentifier("");
            }
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
        MY3jR mY3jR = aXYSYCVY;
        mY3jR.uYRSwDm().eLbhX59K().eszJ2B0a("Logout()");
        mY3jR.uYRSwDm().osx7Pl0E().rjljd6i();
        mY3jR.uYRSwDm().aXYSYCVY().aXYSYCVY();
        mY3jR.uYRSwDm().zDWsfFRp().mTWLV();
        mY3jR.uYRSwDm().aXYSYCVY().osx7Pl0E();
        this.eszJ2B0a = false;
    }

    public GU39Hcg() {
    }
}
