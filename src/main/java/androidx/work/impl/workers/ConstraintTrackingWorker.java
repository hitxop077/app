package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.BgOcqi;
import androidx.work.CoroutineWorker;
import androidx.work.FsJiNjAN;
import androidx.work.H8UuVVi;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import androidx.work.impl.ZQB7k;
import androidx.work.impl.constraints.HicDZW;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import v1rhqhyl.VVpVRy;
import weea2.Jg4Z0Io9;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\nJ(\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zDWsfFRp", "Landroidx/work/XR9Xco;", "delegate", "Landroidx/work/impl/constraints/HicDZW;", "workConstraintsTracker", "Lweea2/JmXmcSi;", "workSpec", "eLbhX59K", "(Landroidx/work/XR9Xco;Landroidx/work/impl/constraints/HicDZW;Lweea2/JmXmcSi;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eszJ2B0a", "Landroidx/work/WorkerParameters;", "MY3jR", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final WorkerParameters workerParameters;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConstraintTrackingWorker.this.new AAnYcst(continuation);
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
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            this.label = 1;
            Object objZDWsfFRp = constraintTrackingWorker.zDWsfFRp(this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ XR9Xco $delegate;
        final /* synthetic */ HicDZW $workConstraintsTracker;
        final /* synthetic */ JmXmcSi $workSpec;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ AtomicInteger $atomicReason;
            final /* synthetic */ kh5243.N1vNRFSd $future;
            final /* synthetic */ HicDZW $workConstraintsTracker;
            final /* synthetic */ JmXmcSi $workSpec;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(HicDZW hicDZW, JmXmcSi jmXmcSi, AtomicInteger atomicInteger, kh5243.N1vNRFSd n1vNRFSd, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$workConstraintsTracker = hicDZW;
                this.$workSpec = jmXmcSi;
                this.$atomicReason = atomicInteger;
                this.$future = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$workConstraintsTracker, this.$workSpec, this.$atomicReason, this.$future, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    HicDZW hicDZW = this.$workConstraintsTracker;
                    JmXmcSi jmXmcSi = this.$workSpec;
                    this.label = 1;
                    obj = androidx.work.impl.workers.MY3jR.eLbhX59K(hicDZW, jmXmcSi, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$atomicReason.set(((Number) obj).intValue());
                this.$future.cancel(true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(XR9Xco xR9Xco, HicDZW hicDZW, JmXmcSi jmXmcSi, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$delegate = xR9Xco;
            this.$workConstraintsTracker = hicDZW;
            this.$workSpec = jmXmcSi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$delegate, this.$workConstraintsTracker, this.$workSpec, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.IDClkQ0] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            AtomicInteger atomicInteger;
            kh5243.N1vNRFSd n1vNRFSd;
            IDClkQ0 iDClkQ0;
            CancellationException cancellationException;
            boolean z10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r10 = this.label;
            try {
                if (r10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    kh5243.N1vNRFSd n1vNRFSdStartWork = this.$delegate.startWork();
                    Intrinsics.checkNotNullExpressionValue(n1vNRFSdStartWork, "delegate.startWork()");
                    IDClkQ0 iDClkQ0ZDWsfFRp = Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(this.$workConstraintsTracker, this.$workSpec, atomicInteger2, n1vNRFSdStartWork, null), 3, null);
                    try {
                        this.L$0 = atomicInteger2;
                        this.L$1 = n1vNRFSdStartWork;
                        this.L$2 = iDClkQ0ZDWsfFRp;
                        this.label = 1;
                        Object objEszJ2B0a = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(n1vNRFSdStartWork, this);
                        if (objEszJ2B0a == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        n1vNRFSd = n1vNRFSdStartWork;
                        obj = objEszJ2B0a;
                        atomicInteger = atomicInteger2;
                        iDClkQ0 = iDClkQ0ZDWsfFRp;
                    } catch (CancellationException e10) {
                        e = e10;
                        atomicInteger = atomicInteger2;
                        n1vNRFSd = n1vNRFSdStartWork;
                        cancellationException = e;
                        String str = androidx.work.impl.workers.MY3jR.eszJ2B0a;
                        XR9Xco xR9Xco = this.$delegate;
                        H8UuVVi.ivfTYNl().aXYSYCVY(str, "Delegated worker " + xR9Xco.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (n1vNRFSd.isCancelled()) {
                            throw cancellationException;
                        }
                        throw cancellationException;
                    } catch (Throwable th3) {
                        th2 = th3;
                        String str2 = androidx.work.impl.workers.MY3jR.eszJ2B0a;
                        XR9Xco xR9Xco2 = this.$delegate;
                        H8UuVVi.ivfTYNl().aXYSYCVY(str2, "Delegated worker " + xR9Xco2.getClass() + " threw exception in startWork.", th2);
                        throw th2;
                    }
                } else {
                    if (r10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iDClkQ0 = (IDClkQ0) this.L$2;
                    n1vNRFSd = (kh5243.N1vNRFSd) this.L$1;
                    atomicInteger = (AtomicInteger) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException e11) {
                        e = e11;
                        cancellationException = e;
                        String str3 = androidx.work.impl.workers.MY3jR.eszJ2B0a;
                        XR9Xco xR9Xco3 = this.$delegate;
                        H8UuVVi.ivfTYNl().aXYSYCVY(str3, "Delegated worker " + xR9Xco3.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (n1vNRFSd.isCancelled() || !z10) {
                            throw cancellationException;
                        }
                        throw new MY3jR(atomicInteger.get());
                    } catch (Throwable th4) {
                        th2 = th4;
                        String str4 = androidx.work.impl.workers.MY3jR.eszJ2B0a;
                        XR9Xco xR9Xco4 = this.$delegate;
                        H8UuVVi.ivfTYNl().aXYSYCVY(str4, "Delegated worker " + xR9Xco4.getClass() + " threw exception in startWork.", th2);
                        throw th2;
                    }
                }
                XR9Xco.MY3jR mY3jR = (XR9Xco.MY3jR) obj;
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                return mY3jR;
            } catch (Throwable th5) {
                IDClkQ0.MY3jR.eszJ2B0a(r10, null, 1, null);
                throw th5;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CancellationException {
        private final int stopReason;

        public MY3jR(int i10) {
            this.stopReason = i10;
        }

        public final int getStopReason() {
            return this.stopReason;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.eLbhX59K(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ XR9Xco $delegate;
        final /* synthetic */ HicDZW $workConstraintsTracker;
        final /* synthetic */ JmXmcSi $workSpec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(XR9Xco xR9Xco, HicDZW hicDZW, JmXmcSi jmXmcSi, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$delegate = xR9Xco;
            this.$workConstraintsTracker = hicDZW;
            this.$workSpec = jmXmcSi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConstraintTrackingWorker.this.new XbU7b(this.$delegate, this.$workConstraintsTracker, this.$workSpec, continuation);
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
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            XR9Xco xR9Xco = this.$delegate;
            HicDZW hicDZW = this.$workConstraintsTracker;
            JmXmcSi jmXmcSi = this.$workSpec;
            this.label = 1;
            Object objELbhX59K = constraintTrackingWorker.eLbhX59K(xR9Xco, hicDZW, jmXmcSi, this);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super XR9Xco.MY3jR> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context appContext, WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        this.workerParameters = workerParameters;
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation continuation) {
        Executor backgroundExecutor = getBackgroundExecutor();
        Intrinsics.checkNotNullExpressionValue(backgroundExecutor, "backgroundExecutor");
        return kotlinx.coroutines.HicDZW.dUI84(Ctz0A.aXYSYCVY(backgroundExecutor), new AAnYcst(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(XR9Xco xR9Xco, HicDZW hicDZW, JmXmcSi jmXmcSi, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            LNd998w lNd998w = new LNd998w(xR9Xco, hicDZW, jmXmcSi, null);
            rfq3aa8.label = 1;
            objDUI84 = YcaGN.dUI84(lNd998w, rfq3aa8);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        Intrinsics.checkNotNullExpressionValue(objDUI84, "delegate: ListenableWork….cancel()\n        }\n    }");
        return objDUI84;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:61:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zDWsfFRp(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        XR9Xco xR9XcoAXYSYCVY;
        ConstraintTrackingWorker constraintTrackingWorker;
        int stopReason;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        Object objDUI84 = n1vNRFSd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            String strOZ7qYn = getInputData().oZ7qYn("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
                H8UuVVi.ivfTYNl().eLbhX59K(androidx.work.impl.workers.MY3jR.eszJ2B0a, "No worker to delegate to.");
                XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure()");
                return mY3jREszJ2B0a;
            }
            ZQB7k zQB7kEImdmIyv = ZQB7k.eImdmIyv(getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(zQB7kEImdmIyv, "getInstance(applicationContext)");
            Jg4Z0Io9 jg4Z0Io9BsO5Vo = zQB7kEImdmIyv.jdF33N().bsO5Vo();
            String string = getId().toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            JmXmcSi jmXmcSiSMxPLer = jg4Z0Io9BsO5Vo.sMxPLer(string);
            if (jmXmcSiSMxPLer == null) {
                XR9Xco.MY3jR mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure()");
                return mY3jREszJ2B0a2;
            }
            VVpVRy vVpVRyWtGiK9b = zQB7kEImdmIyv.wtGiK9b();
            Intrinsics.checkNotNullExpressionValue(vVpVRyWtGiK9b, "workManagerImpl.trackers");
            HicDZW hicDZW = new HicDZW(vVpVRyWtGiK9b);
            if (!hicDZW.eszJ2B0a(jmXmcSiSMxPLer)) {
                String str = androidx.work.impl.workers.MY3jR.eszJ2B0a;
                H8UuVVi.ivfTYNl().eszJ2B0a(str, "Constraints not met for delegate " + strOZ7qYn + ". Requesting retry.");
                XR9Xco.MY3jR mY3jRAXYSYCVY = XR9Xco.MY3jR.aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "retry()");
                return mY3jRAXYSYCVY;
            }
            String str2 = androidx.work.impl.workers.MY3jR.eszJ2B0a;
            H8UuVVi.ivfTYNl().eszJ2B0a(str2, "Constraints met for delegate " + strOZ7qYn);
            try {
                FsJiNjAN workerFactory = getWorkerFactory();
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                xR9XcoAXYSYCVY = workerFactory.aXYSYCVY(applicationContext, strOZ7qYn, this.workerParameters);
                Executor executorELbhX59K = this.workerParameters.rjljd6i().eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(executorELbhX59K, "workerParameters.taskExecutor.mainThreadExecutor");
                try {
                    UjGBKKw ujGBKKwAXYSYCVY = Ctz0A.aXYSYCVY(executorELbhX59K);
                    XbU7b xbU7b = new XbU7b(xR9XcoAXYSYCVY, hicDZW, jmXmcSiSMxPLer, null);
                    n1vNRFSd2.L$0 = this;
                    n1vNRFSd2.L$1 = xR9XcoAXYSYCVY;
                    n1vNRFSd2.label = 1;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, xbU7b, n1vNRFSd2);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    constraintTrackingWorker = this;
                } catch (CancellationException e10) {
                    e = e10;
                    constraintTrackingWorker = this;
                    if (constraintTrackingWorker.isStopped()) {
                        if (Build.VERSION.SDK_INT < 31) {
                            stopReason = -512;
                        } else if (constraintTrackingWorker.isStopped()) {
                            stopReason = constraintTrackingWorker.getStopReason();
                        } else {
                            if (!(e instanceof MY3jR)) {
                                throw new IllegalStateException("Unreachable");
                            }
                            stopReason = ((MY3jR) e).getStopReason();
                        }
                        xR9XcoAXYSYCVY.stop(stopReason);
                    } else {
                        if (Build.VERSION.SDK_INT < 31) {
                            stopReason = -512;
                        } else if (constraintTrackingWorker.isStopped()) {
                            stopReason = constraintTrackingWorker.getStopReason();
                        } else {
                            if (!(e instanceof MY3jR)) {
                                throw new IllegalStateException("Unreachable");
                            }
                            stopReason = ((MY3jR) e).getStopReason();
                        }
                        xR9XcoAXYSYCVY.stop(stopReason);
                    }
                    if (e instanceof MY3jR) {
                        throw e;
                    }
                    XR9Xco.MY3jR mY3jRAXYSYCVY2 = XR9Xco.MY3jR.aXYSYCVY();
                    Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY2, "{\n            // there a…throw cancelled\n        }");
                    return mY3jRAXYSYCVY2;
                }
            } catch (Throwable th2) {
                H8UuVVi.ivfTYNl().eszJ2B0a(androidx.work.impl.workers.MY3jR.eszJ2B0a, "No worker to delegate to.");
                wodoxfe.MY3jR mY3jRJAM6dcNA = zQB7kEImdmIyv.sMxPLer().jAM6dcNA();
                if (mY3jRJAM6dcNA != null) {
                    androidx.work.impl.utils.YcaGN.eszJ2B0a(mY3jRJAM6dcNA, new BgOcqi(strOZ7qYn, this.workerParameters, th2), androidx.work.impl.workers.MY3jR.eszJ2B0a);
                }
                XR9Xco.MY3jR mY3jREszJ2B0a3 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a3, "failure()");
                return mY3jREszJ2B0a3;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xR9XcoAXYSYCVY = (XR9Xco) n1vNRFSd2.L$1;
            constraintTrackingWorker = (ConstraintTrackingWorker) n1vNRFSd2.L$0;
            try {
                ResultKt.throwOnFailure(objDUI84);
            } catch (CancellationException e11) {
                e = e11;
                if (constraintTrackingWorker.isStopped() || (e instanceof MY3jR)) {
                    if (Build.VERSION.SDK_INT < 31) {
                        stopReason = -512;
                    } else if (constraintTrackingWorker.isStopped()) {
                        stopReason = constraintTrackingWorker.getStopReason();
                    } else {
                        if (!(e instanceof MY3jR)) {
                            throw new IllegalStateException("Unreachable");
                        }
                        stopReason = ((MY3jR) e).getStopReason();
                    }
                    xR9XcoAXYSYCVY.stop(stopReason);
                }
                if (e instanceof MY3jR) {
                    throw e;
                }
                XR9Xco.MY3jR mY3jRAXYSYCVY3 = XR9Xco.MY3jR.aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY3, "{\n            // there a…throw cancelled\n        }");
                return mY3jRAXYSYCVY3;
            }
        }
        return (XR9Xco.MY3jR) objDUI84;
    }
}
