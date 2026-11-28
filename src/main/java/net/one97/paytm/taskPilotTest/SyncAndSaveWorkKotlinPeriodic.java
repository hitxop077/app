package net.one97.paytm.taskPilotTest;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.paytm.taskpilot.Task;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/taskPilotTest/SyncAndSaveWorkKotlinPeriodic;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SyncAndSaveWorkKotlinPeriodic extends Task {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncAndSaveWorkKotlinPeriodic.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAndSaveWorkKotlinPeriodic(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            getInputData().zDWsfFRp("delayTime", 0);
            long jZDWsfFRp = ((long) getInputData().zDWsfFRp("delayTime", 0)) * 1000;
            mY3jR.label = 1;
            if (VX4rr.aXYSYCVY(jZDWsfFRp, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
        return mY3jRELbhX59K;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
