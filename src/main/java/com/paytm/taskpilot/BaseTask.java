package com.paytm.taskpilot;

import Ac.Bv3FS;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import androidx.work.YcaGN;
import com.paytm.taskpilot.helper.TaskPilotHelper;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH¦@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010#J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u0010:\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/paytm/taskpilot/BaseTask;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTaskInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "doWork", "Lcom/paytm/taskpilot/Lx1jI;", "taskSpec", "", "reason", "bsO5Vo", "(Lcom/paytm/taskpilot/Lx1jI;Ljava/lang/String;)V", "Li7/RFQ3AA8;", "taskMetrics", "", "startTime", "mK94T", "(Li7/RFQ3AA8;J)V", "rtsRj", "(Li7/RFQ3AA8;Lcom/paytm/taskpilot/Lx1jI;)V", "", "oZ7qYn", "(Lcom/paytm/taskpilot/Lx1jI;)Z", "jobName", "verticalName", "rJCQt16", "(Ljava/lang/String;Ljava/lang/String;)V", "uYRSwDm", "()Lcom/paytm/taskpilot/Lx1jI;", "uTIfLNK0", "(Lcom/paytm/taskpilot/Lx1jI;)Li7/RFQ3AA8;", "rjljd6i", "c1pvtY", "(Lcom/paytm/taskpilot/Lx1jI;)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Lk7/XbU7b;", "processInfoCollector$delegate", "Lkotlin/Lazy;", "q1ORKN", "()Lk7/XbU7b;", "processInfoCollector", "<set-?>", "isPerfStatEnabled$delegate", "Lkotlin/properties/ReadWriteProperty;", "mTWLV", "()Z", "sMxPLer", "(Z)V", "isPerfStatEnabled", "android-module-taskpilot_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseTask extends CoroutineWorker {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaseTask.class, "isPerfStatEnabled", "isPerfStatEnabled()Z", 0))};
    private final String TAG;

    /* JADX INFO: renamed from: isPerfStatEnabled$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isPerfStatEnabled;

    /* JADX INFO: renamed from: processInfoCollector$delegate, reason: from kotlin metadata */
    private final Lazy processInfoCollector;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<IDClkQ0> $job;
        final /* synthetic */ Lx1jI $taskSpec;
        int label;
        final /* synthetic */ BaseTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Lx1jI lx1jI, BaseTask baseTask, Ref.ObjectRef<IDClkQ0> objectRef, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$taskSpec = lx1jI;
            this.this$0 = baseTask;
            this.$job = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$taskSpec, this.this$0, this.$job, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jAXYSYCVY = this.$taskSpec.aXYSYCVY() * ((long) 1000);
                this.label = 1;
                if (VX4rr.aXYSYCVY(jAXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.c1pvtY(this.$taskSpec);
            IDClkQ0 iDClkQ0 = this.$job.element;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseTask.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTask(Context appContext, WorkerParameters workerParams) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.TAG = "TaskPilotTAG";
        this.processInfoCollector = LazyKt.lazy(new Function0() { // from class: com.paytm.taskpilot.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.n84TFkA9();
            }
        });
        this.isPerfStatEnabled = Delegates.INSTANCE.notNull();
    }

    public static final Unit eImdmIyv(Lx1jI lx1jI) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            h7.AAnYcst.MY3jR.eszJ2B0a(aAnYcstEszJ2B0a, "CANCELLED", lx1jI.ivfTYNl(), lx1jI.osx7Pl0E(), 0, lx1jI.aXYSYCVY(), "Timeout Occurred", "", null, 128, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(String str, String str2) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            h7.AAnYcst.MY3jR.eszJ2B0a(aAnYcstEszJ2B0a, "FAILED", str, str2, 0, 0L, "Not running as Blacklisted Job:" + str, "", null, 128, null);
        }
        return Unit.INSTANCE;
    }

    public static final p314k7.XbU7b n84TFkA9() {
        return new p314k7.XbU7b();
    }

    public static final Unit oyaOvpOs(Lx1jI lx1jI, p253i7.RFQ3AA8 rfq3aa8) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.aXYSYCVY("SUCCESS", lx1jI.ivfTYNl(), lx1jI.osx7Pl0E(), 0, rfq3aa8 != null ? rfq3aa8.yxejkub() : -1L, "", "", rfq3aa8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit qLLw0g(BaseTask baseTask, Ref.ObjectRef objectRef, long j10) throws IllegalAccessException {
        if (baseTask.mTWLV()) {
            baseTask.q1ORKN().dUI84();
        }
        baseTask.mK94T((p253i7.RFQ3AA8) objectRef.element, j10);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Long] */
    public static final Unit yxejkub(Ref.ObjectRef objectRef, BaseTask baseTask, String str, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3) {
        long jOsx7Pl0E = baseTask.getInputData().osx7Pl0E("job_enqueue_time", -1L);
        objectRef.element = jOsx7Pl0E == -1 ? 0 : Long.valueOf(jOsx7Pl0E);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
        Context applicationContext = baseTask.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        objectRef2.element = taskPilotHelper.osx7Pl0E(applicationContext, str, (Long) objectRef.element, jCurrentTimeMillis);
        objectRef3.element = Long.valueOf(jCurrentTimeMillis);
        Objects.toString(objectRef2.element);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, i7.RFQ3AA8] */
    public static final Unit zPJpxWz(BaseTask baseTask, Lx1jI lx1jI, Ref.ObjectRef objectRef) {
        baseTask.sMxPLer(p314k7.N1vNRFSd.eszJ2B0a.rjljd6i(lx1jI.ivfTYNl()));
        if (baseTask.mTWLV()) {
            baseTask.q1ORKN().oZ7qYn();
        }
        objectRef.element = baseTask.uTIfLNK0(lx1jI);
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(Lx1jI taskSpec, String reason) {
        Ac.HicDZW.eLbhX59K("Task Job Name: " + taskSpec.ivfTYNl() + " Reason: " + reason + ": " + taskSpec);
        Bv3FS.eszJ2B0a.dUI84(getApplicationContext(), "TaskPilot", MapsKt.hashMapOf(TuplesKt.to("JobName", taskSpec.ivfTYNl()), TuplesKt.to("Reason", reason)), "release");
    }

    public final void c1pvtY(final Lx1jI taskSpec) {
        taskSpec.ivfTYNl();
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.eImdmIyv(taskSpec);
            }
        });
        bsO5Vo(taskSpec, "Timeout Occurred");
        YcaGN.MY3jR mY3jR = YcaGN.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        YcaGN ycaGNEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
        UUID id2 = getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        ycaGNEszJ2B0a.oZ7qYn(id2);
    }

    public abstract Object doTaskInternal(Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4, types: [T, kotlinx.coroutines.IDClkQ0] */
    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation<? super XR9Xco.MY3jR> continuation) {
        MY3jR mY3jR;
        final Lx1jI lx1jIUYRSwDm;
        final Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        final BaseTask baseTask;
        final long j10;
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
        Object objDoTaskInternal = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDoTaskInternal);
            XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
            lx1jIUYRSwDm = uYRSwDm();
            objectRef = new Ref.ObjectRef();
            p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BaseTask.zPJpxWz(this.njNibPNp, lx1jIUYRSwDm, objectRef);
                }
            });
            bsO5Vo(lx1jIUYRSwDm, "Task Started");
            if (!oZ7qYn(lx1jIUYRSwDm)) {
                return mY3jREszJ2B0a;
            }
            objectRef2 = new Ref.ObjectRef();
            objectRef2.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(lx1jIUYRSwDm, this, objectRef2, null), 3, null);
            lx1jIUYRSwDm.ivfTYNl();
            lx1jIUYRSwDm.aXYSYCVY();
            long jCurrentTimeMillis = System.currentTimeMillis();
            mY3jR.L$0 = this;
            mY3jR.L$1 = lx1jIUYRSwDm;
            mY3jR.L$2 = objectRef;
            mY3jR.L$3 = objectRef2;
            mY3jR.J$0 = jCurrentTimeMillis;
            mY3jR.label = 1;
            objDoTaskInternal = doTaskInternal(mY3jR);
            if (objDoTaskInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseTask = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = mY3jR.J$0;
            objectRef2 = (Ref.ObjectRef) mY3jR.L$3;
            objectRef = (Ref.ObjectRef) mY3jR.L$2;
            lx1jIUYRSwDm = (Lx1jI) mY3jR.L$1;
            baseTask = (BaseTask) mY3jR.L$0;
            ResultKt.throwOnFailure(objDoTaskInternal);
        }
        XR9Xco.MY3jR mY3jR2 = (XR9Xco.MY3jR) objDoTaskInternal;
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.qLLw0g(this.njNibPNp, objectRef, j10);
            }
        });
        IDClkQ0.MY3jR.eszJ2B0a((IDClkQ0) objectRef2.element, null, 1, null);
        baseTask.rtsRj((p253i7.RFQ3AA8) objectRef.element, lx1jIUYRSwDm);
        return mY3jR2;
    }

    public final void mK94T(p253i7.RFQ3AA8 taskMetrics, long startTime) {
        String strZPJpxWz;
        Long lValueOf;
        if (taskMetrics == null) {
            return;
        }
        taskMetrics.eImdmIyv(System.currentTimeMillis() - startTime);
        p497q7.XR9Xco xR9Xco = p497q7.XR9Xco.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        taskMetrics.oyaOvpOs(xR9Xco.eLbhX59K(applicationContext));
        taskMetrics.rtsRj(taskMetrics.eLbhX59K() - taskMetrics.rjljd6i());
        taskMetrics.n84TFkA9(xR9Xco.zPJpxWz() ? "FG" : "BG");
        if (Intrinsics.areEqual(taskMetrics.zPJpxWz(), taskMetrics.zDWsfFRp())) {
            strZPJpxWz = taskMetrics.zPJpxWz();
        } else {
            strZPJpxWz = taskMetrics.zPJpxWz() + taskMetrics.zDWsfFRp();
        }
        taskMetrics.c1pvtY(strZPJpxWz);
        if (mTWLV()) {
            taskMetrics.jAM6dcNA(q1ORKN().eszJ2B0a());
            taskMetrics.bsO5Vo(q1ORKN().aXYSYCVY().uTIfLNK0());
            Long lOZ7qYn = taskMetrics.oZ7qYn();
            if (lOZ7qYn != null) {
                long jLongValue = lOZ7qYn.longValue();
                Long lQLLw0g = taskMetrics.qLLw0g();
                lValueOf = Long.valueOf(jLongValue - (lQLLw0g != null ? lQLLw0g.longValue() : 0L));
            } else {
                lValueOf = null;
            }
            taskMetrics.sMxPLer(lValueOf);
        }
        taskMetrics.toString();
    }

    public final boolean mTWLV() {
        return ((Boolean) this.isPerfStatEnabled.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final boolean oZ7qYn(Lx1jI taskSpec) {
        if (!TaskPilotHelper.eszJ2B0a.uYRSwDm(taskSpec.ivfTYNl())) {
            return true;
        }
        rJCQt16(taskSpec.ivfTYNl(), taskSpec.osx7Pl0E());
        rjljd6i(taskSpec.ivfTYNl(), taskSpec.osx7Pl0E());
        return false;
    }

    public abstract void onTimeout();

    public final p314k7.XbU7b q1ORKN() {
        return (p314k7.XbU7b) this.processInfoCollector.getValue();
    }

    public final void rJCQt16(final String jobName, final String verticalName) {
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.jAM6dcNA(jobName, verticalName);
            }
        });
    }

    public final void rjljd6i(String jobName, String verticalName) {
        YcaGN.MY3jR mY3jR = YcaGN.eszJ2B0a;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eszJ2B0a(applicationContext).osx7Pl0E(jobName + "_" + verticalName);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        mY3jR.eszJ2B0a(applicationContext2).dUI84(jobName);
        Context applicationContext3 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
        YcaGN ycaGNEszJ2B0a = mY3jR.eszJ2B0a(applicationContext3);
        UUID id2 = getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        ycaGNEszJ2B0a.oZ7qYn(id2);
    }

    public final void rtsRj(final p253i7.RFQ3AA8 taskMetrics, final Lx1jI taskSpec) {
        taskSpec.ivfTYNl();
        taskSpec.aXYSYCVY();
        Objects.toString(taskMetrics);
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.oyaOvpOs(taskSpec, taskMetrics);
            }
        });
        bsO5Vo(taskSpec, "Task Finished");
    }

    public final void sMxPLer(boolean z10) {
        this.isPerfStatEnabled.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z10));
    }

    public final p253i7.RFQ3AA8 uTIfLNK0(Lx1jI taskSpec) {
        p497q7.XR9Xco xR9Xco = p497q7.XR9Xco.eszJ2B0a;
        String str = xR9Xco.zPJpxWz() ? "FG" : "BG";
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        int iELbhX59K = xR9Xco.eLbhX59K(applicationContext);
        int iDSqtT = p497q7.Lx1jI.dSqtT(getApplicationContext());
        Long lELbhX59K = taskSpec.eLbhX59K();
        String str2 = str;
        Long lZDWsfFRp = taskSpec.zDWsfFRp();
        Long lEszJ2B0a = taskSpec.eszJ2B0a();
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        boolean zQLLw0g = xR9Xco.qLLw0g(applicationContext2);
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new p253i7.RFQ3AA8(str2, iELbhX59K, iDSqtT, lELbhX59K, lZDWsfFRp, lEszJ2B0a, zQLLw0g, name, mTWLV() ? q1ORKN().eLbhX59K().uTIfLNK0() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Lx1jI uYRSwDm() {
        String strOZ7qYn = getInputData().oZ7qYn("job_name");
        if (strOZ7qYn == null) {
            strOZ7qYn = null;
        }
        if (strOZ7qYn == null) {
            TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
            String name = getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            strOZ7qYn = taskPilotHelper.q1ORKN(name);
        }
        final String str = strOZ7qYn;
        Intrinsics.checkNotNullExpressionValue(getId().toString(), "toString(...)");
        String strOZ7qYn2 = getInputData().oZ7qYn("vertical_name");
        String str2 = strOZ7qYn2 != null ? strOZ7qYn2 : null;
        if (str2 == null) {
            str2 = "NA";
        }
        long jOsx7Pl0E = getInputData().osx7Pl0E("allowed_execution_time", p161f7.MY3jR.eszJ2B0a.eszJ2B0a());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTask.yxejkub(objectRef, this, str, objectRef3, objectRef2);
            }
        });
        return new Lx1jI(str, str2, jOsx7Pl0E, (Long) objectRef.element, (Long) objectRef2.element, (Long) objectRef3.element);
    }
}
