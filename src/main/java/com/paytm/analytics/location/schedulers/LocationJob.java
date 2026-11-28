package com.paytm.analytics.location.schedulers;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.paicommon.HicDZW;
import com.paytm.paicommon.JmXmcSi;
import com.paytm.taskpilot.Task;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/paytm/analytics/location/schedulers/LocationJob;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "eszJ2B0a", "Landroid/content/Context;", "eTQUrp", "()Landroid/content/Context;", "aXYSYCVY", "MY3jR", "paytmanalytics_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationJob extends Task {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context appContext;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationJob.this.doTask(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocationJob.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                LNd998w.MY3jR mY3jR = LNd998w.MY3jR.SIGNAL;
                bv3FS.zDWsfFRp(mY3jR).oZ7qYn("Location Job has started.. ", new Object[0]);
                p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(mY3jR);
                LNd998w lNd998w = LNd998w.eszJ2B0a;
                c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon doWork start  >>> ", new Object[0]);
                HicDZW hicDZWEImdmIyv = HicDZW.bsO5Vo.eImdmIyv(LocationJob.this.getAppContext().getApplicationContext(), mY3jR);
                if (hicDZWEImdmIyv == null) {
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon else start  instnce null >>> ", new Object[0]);
                    bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("SDK Disabled state!!!! Canceling job", new Object[0]);
                    return XR9Xco.MY3jR.eszJ2B0a();
                }
                bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + lNd998w.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfig piacommon doWork start 1  >>> ", new Object[0]);
                p375m6.MY3jR mY3jRYiLiUsMh = hicDZWEImdmIyv.yiLiUsMh();
                if (mY3jRYiLiUsMh != null) {
                    mY3jRYiLiUsMh.osx7Pl0E(LocationJob.this.getAppContext());
                }
                if (mY3jRYiLiUsMh != null) {
                    mY3jRYiLiUsMh.zPJpxWz(LocationJob.this.getAppContext(), false, false, hicDZWEImdmIyv.bzHsCEa());
                }
                return XR9Xco.MY3jR.eLbhX59K();
            } catch (Exception e10) {
                Bv3FS bv3FS2 = Bv3FS.eszJ2B0a;
                LNd998w.MY3jR mY3jR2 = LNd998w.MY3jR.SIGNAL;
                bv3FS2.zDWsfFRp(mY3jR2).eszJ2B0a("(" + LNd998w.eszJ2B0a.eLbhX59K(mY3jR2) + ")(methodQueue) [run] updateConfig piacommon Exception start   >>> " + e10.getMessage(), new Object[0]);
                e10.getMessage();
                bv3FS2.zDWsfFRp(mY3jR2).eLbhX59K(e10);
                return XR9Xco.MY3jR.eszJ2B0a();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationJob(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.appContext = appContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objDUI84 = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwELbhX59K = JmXmcSi.eszJ2B0a.eLbhX59K();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(null);
            aAnYcst.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwELbhX59K, rfq3aa8, aAnYcst);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Intrinsics.checkNotNullExpressionValue(objDUI84, "withContext(...)");
        return objDUI84;
    }

    /* JADX INFO: renamed from: eTQUrp, reason: from getter */
    public final Context getAppContext() {
        return this.appContext;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
