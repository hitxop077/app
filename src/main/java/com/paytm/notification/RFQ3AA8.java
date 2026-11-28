package com.paytm.notification;

import android.content.Context;
import com.paytm.notification.models.JOB_RESULT;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.schedulers.jobs.LoginJob;
import com.paytm.notification.schedulers.jobs.LogoutJob;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final p190g6.MY3jR aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Z5.LNd998w lNd998wIvfTYNl = GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl();
                        PaytmNotificationConfig config = lNd998wIvfTYNl.getConfig();
                        if (config != null) {
                            config.setCustomerId$paytmnotification_paytmRelease(null);
                        }
                        lNd998wIvfTYNl.aXYSYCVY();
                        com.paytm.paicommon.HicDZW.bsO5Vo.nyeBEo(p6.LNd998w.MY3jR.PUSH_SIGNAL);
                        com.paytm.notification.schedulers.tasks.N1vNRFSd n1vNRFSd = com.paytm.notification.schedulers.tasks.N1vNRFSd.eszJ2B0a;
                        Context context = RFQ3AA8.this.eszJ2B0a;
                        this.label = 1;
                        obj = n1vNRFSd.rjljd6i(context, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((JOB_RESULT) obj) == JOB_RESULT.RETRY) {
                        RFQ3AA8.this.aXYSYCVY.osx7Pl0E();
                    }
                } catch (Exception e10) {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "Sync token job scheduling failed on Logout", new Object[0]);
                }
            } catch (Exception e11) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e11);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $lastCustomerId;
        final /* synthetic */ PaytmNotificationConfig $paytmNotificationConfig;
        final /* synthetic */ Z5.LNd998w $pushConfigRepo;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(PaytmNotificationConfig paytmNotificationConfig, String str, Z5.LNd998w lNd998w, RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$paytmNotificationConfig = paytmNotificationConfig;
            this.$lastCustomerId = str;
            this.$pushConfigRepo = lNd998w;
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$paytmNotificationConfig, this.$lastCustomerId, this.$pushConfigRepo, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$paytmNotificationConfig.handleLogin() && ((this.$lastCustomerId != null && this.$paytmNotificationConfig.getCustomerId() != null && !Intrinsics.areEqual(this.$lastCustomerId, this.$paytmNotificationConfig.getCustomerId())) || ((this.$lastCustomerId == null && this.$paytmNotificationConfig.getCustomerId() != null) || (this.$lastCustomerId != null && this.$paytmNotificationConfig.getCustomerId() == null)))) {
                    this.$pushConfigRepo.mTWLV(false);
                    com.paytm.notification.schedulers.tasks.N1vNRFSd n1vNRFSd = com.paytm.notification.schedulers.tasks.N1vNRFSd.eszJ2B0a;
                    Context context = this.this$0.eszJ2B0a;
                    this.label = 1;
                    obj = n1vNRFSd.oZ7qYn(context, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((JOB_RESULT) obj) == JOB_RESULT.RETRY) {
                try {
                    this.this$0.aXYSYCVY.ivfTYNl();
                } catch (Exception e10) {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(Context context, p190g6.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        this.eszJ2B0a = context;
        this.aXYSYCVY = jobScheduler;
    }

    public static final void oZ7qYn(RFQ3AA8 rfq3aa8) {
        try {
            com.paytm.notification.schedulers.tasks.RFQ3AA8.eszJ2B0a.zDWsfFRp(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public static final void uTIfLNK0(RFQ3AA8 rfq3aa8, String str) {
        try {
            rfq3aa8.qLLw0g(str);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }

    public void dUI84(GU39Hcg paytmNotifications) {
        Intrinsics.checkNotNullParameter(paytmNotifications, "paytmNotifications");
        com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.oZ7qYn(this.njNibPNp);
            }
        });
    }

    public final void ivfTYNl(String str, PaytmNotificationConfig paytmNotificationConfig, Z5.LNd998w lNd998w) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, com.paytm.paicommon.JmXmcSi.eszJ2B0a.eLbhX59K(), null, new MY3jR(paytmNotificationConfig, str, lNd998w, this, null), 2, null);
    }

    public Object osx7Pl0E(Continuation continuation) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("fetch config starts", new Object[0]);
        Object objELbhX59K = com.paytm.notification.schedulers.tasks.MY3jR.eszJ2B0a.eLbhX59K(this.aXYSYCVY, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public void q1ORKN(final String customerId) {
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        this.aXYSYCVY.aXYSYCVY(LogoutJob.INSTANCE.eszJ2B0a());
        com.paytm.paicommon.JmXmcSi.eszJ2B0a.aXYSYCVY(new Runnable() { // from class: com.paytm.notification.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.uTIfLNK0(this.njNibPNp, customerId);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:3:0x0001, B:5:0x0025, B:11:0x0030, B:12:0x004c), top: B:17:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0030, please report this as an issue */
    public final synchronized void qLLw0g(String str) {
        try {
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
            bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("update customerid starts", new Object[0]);
            GU39Hcg.MY3jR mY3jR2 = GU39Hcg.aXYSYCVY;
            Z5.LNd998w lNd998wIvfTYNl = mY3jR2.uYRSwDm().ivfTYNl();
            PaytmNotificationConfig config = lNd998wIvfTYNl.getConfig();
            String customerId = config.getCustomerId();
            if (customerId != null && !Intrinsics.areEqual(customerId, str)) {
                mY3jR2.uYRSwDm().eLbhX59K().eszJ2B0a("Login(): " + str);
            } else if (customerId == null) {
                mY3jR2.uYRSwDm().eLbhX59K().eszJ2B0a("Login(): " + str);
            }
            config.setCustomerId$paytmnotification_paytmRelease(str);
            PaytmNotificationConfig paytmNotificationConfigBuild = new PaytmNotificationConfig.Builder().build();
            paytmNotificationConfigBuild.setCustomerId$paytmnotification_paytmRelease(str);
            lNd998wIvfTYNl.qLLw0g(paytmNotificationConfigBuild);
            ivfTYNl(customerId, config, lNd998wIvfTYNl);
            com.paytm.paicommon.HicDZW.bsO5Vo.mK94T(str, mY3jR);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void rjljd6i() {
        this.aXYSYCVY.aXYSYCVY(LoginJob.INSTANCE.eszJ2B0a());
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, com.paytm.paicommon.JmXmcSi.eszJ2B0a.eLbhX59K(), null, new AAnYcst(null), 2, null);
    }

    public synchronized void zPJpxWz(PaytmNotificationConfig paytmNotificationConfig) {
        Intrinsics.checkNotNullParameter(paytmNotificationConfig, "paytmNotificationConfig");
        try {
            GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl().qLLw0g(paytmNotificationConfig);
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eszJ2B0a("update config successful", new Object[0]);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).eLbhX59K(e10);
        }
    }
}
