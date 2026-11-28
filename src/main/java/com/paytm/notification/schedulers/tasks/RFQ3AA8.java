package com.paytm.notification.schedulers.tasks;

import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.paytm.notification.GU39Hcg;
import com.paytm.notification.models.JOB_RESULT;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.paicommon.JmXmcSi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.QLaNltKD;
import p183g.VI3TfJlk;
import p183g.W7Cnq5;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ p190g6.MY3jR $jobScheduler;
        final /* synthetic */ Z5.LNd998w $pushConfigRepo;
        final /* synthetic */ Task<String> $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Z5.LNd998w lNd998w, Task<String> task, p190g6.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$pushConfigRepo = lNd998w;
            this.$task = task;
            this.$jobScheduler = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.$pushConfigRepo, this.$task, this.$jobScheduler, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                Context context = this.$context;
                Z5.LNd998w lNd998w = this.$pushConfigRepo;
                Task<String> task = this.$task;
                Intrinsics.checkNotNull(task);
                this.label = 1;
                obj = rfq3aa8.osx7Pl0E(context, lNd998w, task, this);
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
                this.$jobScheduler.zDWsfFRp();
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
    public static final class MY3jR implements OnCompleteListener {
        public final /* synthetic */ Continuation gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ Z5.LNd998w vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.notification.schedulers.tasks.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1179MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ Continuation<JOB_RESULT> $it;
            final /* synthetic */ Z5.LNd998w $pushConfigRepo;
            final /* synthetic */ Task<String> $task;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C1179MY3jR(Context context, Z5.LNd998w lNd998w, Task<String> task, Continuation<? super JOB_RESULT> continuation, Continuation<? super C1179MY3jR> continuation2) {
                super(2, continuation2);
                this.$context = context;
                this.$pushConfigRepo = lNd998w;
                this.$task = task;
                this.$it = continuation;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1179MY3jR(this.$context, this.$pushConfigRepo, this.$task, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
                    Context context = this.$context;
                    Z5.LNd998w lNd998w = this.$pushConfigRepo;
                    Task<String> task = this.$task;
                    Intrinsics.checkNotNull(task);
                    this.label = 1;
                    obj = rfq3aa8.osx7Pl0E(context, lNd998w, task, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$it.resumeWith(Result.m429constructorimpl((JOB_RESULT) obj));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1179MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Context context, Z5.LNd998w lNd998w, Continuation continuation) {
            this.njNibPNp = context;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = continuation;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task task) {
            Intrinsics.checkNotNullParameter(task, "task");
            Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new C1179MY3jR(this.njNibPNp, this.vo5p9AUA, task, this.gmzPK, null), 2, null);
        }
    }

    public static final void ivfTYNl(Context context, Z5.LNd998w lNd998w, p190g6.MY3jR mY3jR, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, JmXmcSi.eszJ2B0a.eLbhX59K(), null, new AAnYcst(context, lNd998w, task, mY3jR, null), 2, null);
    }

    public final W7Cnq5 dUI84(Context context, Z5.LNd998w pushConfigRepo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushConfigRepo, "pushConfigRepo");
        PaytmNotificationConfig config = pushConfigRepo.getConfig();
        if (config == null) {
            throw new IllegalStateException("Config options are not initialized");
        }
        VI3TfJlk.AAnYcst aAnYcst = new VI3TfJlk.AAnYcst();
        String appKey = config.getAppKey();
        Intrinsics.checkNotNull(appKey);
        VI3TfJlk.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K(appKey);
        String appId = config.getAppId();
        Intrinsics.checkNotNull(appId);
        VI3TfJlk.AAnYcst aAnYcstIvfTYNl = aAnYcstELbhX59K.ivfTYNl(appId);
        String apiKey = config.getApiKey();
        Intrinsics.checkNotNull(apiKey);
        VI3TfJlk.AAnYcst aAnYcstZDWsfFRp = aAnYcstIvfTYNl.aXYSYCVY(apiKey).zDWsfFRp(config.getSenderId());
        Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "setGcmSenderId(...)");
        try {
            try {
                return W7Cnq5.yxejkub("paytm_firebase");
            } catch (IllegalStateException unused) {
                W7Cnq5.bsO5Vo(context, aAnYcstZDWsfFRp.eszJ2B0a(), "paytm_firebase");
                return W7Cnq5.yxejkub("paytm_firebase");
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "getFireBaseApp() - FirebaseApp.getInstance() fail", new Object[0]);
            return null;
        }
    }

    public final Object eLbhX59K(Context context, Z5.LNd998w lNd998w, Continuation continuation) {
        W7Cnq5 w7Cnq5DUI84 = dUI84(context, lNd998w);
        if (w7Cnq5DUI84 == null) {
            return JOB_RESULT.RETRY;
        }
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        Object objZPJpxWz = w7Cnq5DUI84.zPJpxWz(FirebaseMessaging.class);
        Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type com.google.firebase.messaging.FirebaseMessaging");
        ((FirebaseMessaging) objZPJpxWz).jAM6dcNA().addOnCompleteListener(new MY3jR(context, lNd998w, safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object osx7Pl0E(Context context, Z5.LNd998w lNd998w, Task task, Continuation continuation) {
        if (task.mTWLV()) {
            Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uYRSwDm(task.uTIfLNK0(), "executionImpl() - Firebase getInstanceId cancelled", new Object[0]);
            return JOB_RESULT.DO_NOT_RETRY;
        }
        if (!task.jAM6dcNA()) {
            Exception excUTIfLNK0 = task.uTIfLNK0();
            if (Intrinsics.areEqual(excUTIfLNK0 != null ? excUTIfLNK0.getMessage() : null, "SERVICE_NOT_AVAILABLE")) {
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).uYRSwDm(task.uTIfLNK0(), "executionImpl() - Firebase getInstanceId failed", new Object[0]);
            } else {
                p070c6.MY3jR mY3jRELbhX59K = GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K();
                Exception excUTIfLNK1 = task.uTIfLNK0();
                mY3jRELbhX59K.eszJ2B0a("GetToken Fail: " + (excUTIfLNK1 != null ? excUTIfLNK1.getMessage() : null));
                Bv3FS.eszJ2B0a.zDWsfFRp(p6.LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(task.uTIfLNK0(), "executionImpl() - Firebase getInstanceId failed", new Object[0]);
            }
            return JOB_RESULT.RETRY;
        }
        String str = (String) task.uYRSwDm();
        Bv3FS bv3FS = Bv3FS.eszJ2B0a;
        p6.LNd998w.MY3jR mY3jR = p6.LNd998w.MY3jR.PUSH_SIGNAL;
        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("FCM Token: " + str, new Object[0]);
        GU39Hcg.aXYSYCVY.uYRSwDm().eLbhX59K().ivfTYNl(str);
        if (str != null && str.length() != 0) {
            return N1vNRFSd.eszJ2B0a.zPJpxWz(context, str, lNd998w, continuation);
        }
        bv3FS.zDWsfFRp(mY3jR).aXYSYCVY("executionImpl() - Firebase has returned null token: " + str, new Object[0]);
        return JOB_RESULT.RETRY;
    }

    public final void zDWsfFRp(final Context context, final p190g6.MY3jR jobScheduler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jobScheduler, "jobScheduler");
        jobScheduler.aXYSYCVY("push_get_fcm_token");
        final Z5.LNd998w lNd998wIvfTYNl = GU39Hcg.aXYSYCVY.uYRSwDm().ivfTYNl();
        W7Cnq5 w7Cnq5DUI84 = dUI84(context, lNd998wIvfTYNl);
        if (w7Cnq5DUI84 == null) {
            jobScheduler.zDWsfFRp();
            return;
        }
        Object objZPJpxWz = w7Cnq5DUI84.zPJpxWz(FirebaseMessaging.class);
        Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type com.google.firebase.messaging.FirebaseMessaging");
        ((FirebaseMessaging) objZPJpxWz).jAM6dcNA().addOnCompleteListener(new OnCompleteListener() { // from class: com.paytm.notification.schedulers.tasks.AAnYcst
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                RFQ3AA8.ivfTYNl(context, lNd998wIvfTYNl, jobScheduler, task);
            }
        });
    }
}
