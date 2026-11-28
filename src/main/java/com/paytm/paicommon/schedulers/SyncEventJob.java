package com.paytm.paicommon.schedulers;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.gson.Gson;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.paicommon.XR9Xco;
import com.paytm.taskpilot.Task;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.QLaNltKD;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/paytm/paicommon/schedulers/SyncEventJob;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "eszJ2B0a", "Landroid/content/Context;", "aXYSYCVY", "Landroidx/work/WorkerParameters;", "getWorkerParams", "()Landroidx/work/WorkerParameters;", "eLbhX59K", "MY3jR", "paicommon_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyncEventJob extends Task {

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static int zDWsfFRp;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public final WorkerParameters workerParams;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SyncEventJob.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            LNd998w.MY3jR mY3jREszJ2B0a = SyncEventJob.INSTANCE.eszJ2B0a(SyncEventJob.this.getInputData().oZ7qYn("SYNC_EVENT_JOB_DATA_KEY"));
            XR9Xco xR9Xco = XR9Xco.eszJ2B0a;
            Context context = SyncEventJob.this.appContext;
            this.label = 1;
            Object objEszJ2B0a = xR9Xco.eszJ2B0a(context, mY3jREszJ2B0a, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super androidx.work.XR9Xco.MY3jR> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.paicommon.schedulers.SyncEventJob$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY() {
            return SyncEventJob.zDWsfFRp;
        }

        public final void eLbhX59K(int i10) {
            SyncEventJob.zDWsfFRp = i10;
        }

        public final LNd998w.MY3jR eszJ2B0a(String str) {
            try {
                Object objFromJson = new Gson().fromJson(str, (Class<Object>) LNd998w.MY3jR.class);
                Intrinsics.checkNotNull(objFromJson);
                return (LNd998w.MY3jR) objFromJson;
            } catch (Exception e10) {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
                bv3FS.zDWsfFRp(mY3jR).zDWsfFRp(e10, "deserializeFromJson() error", new Object[0]);
                return mY3jR;
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncEventJob(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.appContext = appContext;
        this.workerParams = workerParams;
    }

    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        return HicDZW.dUI84(JmXmcSi.eszJ2B0a.eLbhX59K(), new AAnYcst(null), continuation);
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
