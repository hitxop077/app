package androidx.work.impl;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Q5YIo {
    public final Context aXYSYCVY;
    public final androidx.work.RFQ3AA8 dUI84;
    public final String eLbhX59K;
    public final weea2.JmXmcSi eszJ2B0a;
    public final androidx.work.XR9Xco ivfTYNl;
    public final androidx.work.AAnYcst oZ7qYn;
    public final k5en3m.AAnYcst osx7Pl0E;
    public final weea2.AAnYcst q1ORKN;
    public final weea2.Jg4Z0Io9 qLLw0g;
    public final w9r8y.MY3jR rjljd6i;
    public final List uTIfLNK0;
    public final String uYRSwDm;
    public final kotlinx.coroutines.IMpOqqn yxejkub;
    public final WorkerParameters.MY3jR zDWsfFRp;
    public final WorkDatabase zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {

        /* JADX INFO: renamed from: androidx.work.impl.Q5YIo$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0731AAnYcst extends AAnYcst {
            public final androidx.work.XR9Xco.MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0731AAnYcst(androidx.work.XR9Xco.MY3jR result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.eszJ2B0a = result;
            }

            public final androidx.work.XR9Xco.MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AAnYcst {
            public final androidx.work.XR9Xco.MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.work.XR9Xco.MY3jR result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.eszJ2B0a = result;
            }

            public final androidx.work.XR9Xco.MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public /* synthetic */ MY3jR(androidx.work.XR9Xco.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? new androidx.work.XR9Xco.MY3jR.C0729MY3jR() : mY3jR);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends AAnYcst {
            public final int eszJ2B0a;

            public RFQ3AA8(int i10) {
                super(null);
                this.eszJ2B0a = i10;
            }

            public final int eszJ2B0a() {
                return this.eszJ2B0a;
            }

            public /* synthetic */ RFQ3AA8(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? -256 : i10);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Q5YIo.this.bsO5Vo(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final k5en3m.AAnYcst aXYSYCVY;
        public final Context dUI84;
        public final w9r8y.MY3jR eLbhX59K;
        public final androidx.work.RFQ3AA8 eszJ2B0a;
        public final weea2.JmXmcSi ivfTYNl;
        public androidx.work.XR9Xco oZ7qYn;
        public final List osx7Pl0E;
        public WorkerParameters.MY3jR rjljd6i;
        public final WorkDatabase zDWsfFRp;

        public MY3jR(Context context, androidx.work.RFQ3AA8 configuration, k5en3m.AAnYcst workTaskExecutor, w9r8y.MY3jR foregroundProcessor, WorkDatabase workDatabase, weea2.JmXmcSi workSpec, List tags) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
            Intrinsics.checkNotNullParameter(foregroundProcessor, "foregroundProcessor");
            Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
            Intrinsics.checkNotNullParameter(workSpec, "workSpec");
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.eszJ2B0a = configuration;
            this.aXYSYCVY = workTaskExecutor;
            this.eLbhX59K = foregroundProcessor;
            this.zDWsfFRp = workDatabase;
            this.ivfTYNl = workSpec;
            this.osx7Pl0E = tags;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.dUI84 = applicationContext;
            this.rjljd6i = new WorkerParameters.MY3jR();
        }

        public final Context aXYSYCVY() {
            return this.dUI84;
        }

        public final WorkDatabase dUI84() {
            return this.zDWsfFRp;
        }

        public final androidx.work.RFQ3AA8 eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final Q5YIo eszJ2B0a() {
            return new Q5YIo(this);
        }

        public final WorkerParameters.MY3jR ivfTYNl() {
            return this.rjljd6i;
        }

        public final weea2.JmXmcSi oZ7qYn() {
            return this.ivfTYNl;
        }

        public final List osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public final MY3jR qLLw0g(WorkerParameters.MY3jR mY3jR) {
            if (mY3jR != null) {
                this.rjljd6i = mY3jR;
            }
            return this;
        }

        public final k5en3m.AAnYcst rjljd6i() {
            return this.aXYSYCVY;
        }

        public final w9r8y.MY3jR zDWsfFRp() {
            return this.eLbhX59K;
        }

        public final androidx.work.XR9Xco zPJpxWz() {
            return this.oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ boolean $isTracingEnabled;
        final /* synthetic */ String $traceTag;
        final /* synthetic */ androidx.work.XR9Xco $worker;
        final /* synthetic */ Q5YIo this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.work.XR9Xco xR9Xco, boolean z10, String str, Q5YIo q5YIo) {
            super(1);
            this.$worker = xR9Xco;
            this.$isTracingEnabled = z10;
            this.$traceTag = str;
            this.this$0 = q5YIo;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 instanceof ZnYtB8l) {
                this.$worker.stop(((ZnYtB8l) th2).getReason());
            }
            if (!this.$isTracingEnabled || this.$traceTag == null) {
                return;
            }
            this.this$0.dUI84.uYRSwDm().aXYSYCVY(this.$traceTag, this.this$0.uTIfLNK0().hashCode());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Q5YIo this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Q5YIo q5YIo, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = q5YIo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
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
                Q5YIo q5YIo = this.this$0;
                this.label = 1;
                Object objBsO5Vo = q5YIo.bsO5Vo(this);
                return objBsO5Vo == coroutine_suspended ? coroutine_suspended : objBsO5Vo;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean invokeSuspend$lambda$1(AAnYcst aAnYcst, Q5YIo q5YIo) {
            boolean zN84TFkA9;
            if (aAnYcst instanceof AAnYcst.C0731AAnYcst) {
                zN84TFkA9 = q5YIo.jAM6dcNA(((AAnYcst.C0731AAnYcst) aAnYcst).eszJ2B0a());
            } else if (aAnYcst instanceof AAnYcst.MY3jR) {
                q5YIo.c1pvtY(((AAnYcst.MY3jR) aAnYcst).eszJ2B0a());
                zN84TFkA9 = false;
            } else {
                if (!(aAnYcst instanceof AAnYcst.RFQ3AA8)) {
                    throw new NoWhenBranchMatchedException();
                }
                zN84TFkA9 = q5YIo.n84TFkA9(((AAnYcst.RFQ3AA8) aAnYcst).eszJ2B0a());
            }
            return Boolean.valueOf(zN84TFkA9);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q5YIo.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final AAnYcst mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1;
            androidx.work.XR9Xco.MY3jR mY3jR2 = null;
            byte b10 = 0;
            byte b11 = 0;
            byte b12 = 0;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.IMpOqqn iMpOqqn = Q5YIo.this.yxejkub;
                    MY3jR mY3jR3 = new MY3jR(Q5YIo.this, null);
                    this.label = 1;
                    obj = kotlinx.coroutines.HicDZW.dUI84(iMpOqqn, mY3jR3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                mY3jR = (AAnYcst) obj;
            } catch (ZnYtB8l e10) {
                mY3jR = new AAnYcst.RFQ3AA8(e10.getReason());
            } catch (CancellationException unused) {
                mY3jR = new AAnYcst.MY3jR(mY3jR2, i11, b12 == true ? 1 : 0);
            } catch (Throwable th2) {
                androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(IJQvNt.eszJ2B0a, "Unexpected error in WorkerWrapper", th2);
                mY3jR = new AAnYcst.MY3jR(b11 == true ? 1 : 0, i11, b10 == true ? 1 : 0);
            }
            WorkDatabase workDatabase = Q5YIo.this.zPJpxWz;
            final Q5YIo q5YIo = Q5YIo.this;
            Object objRunInTransaction = workDatabase.runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.CuakH3s9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Q5YIo.RFQ3AA8.invokeSuspend$lambda$1(mY3jR, q5YIo);
                }
            });
            Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…          }\n            )");
            return objRunInTransaction;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.work.VVpVRy $foregroundUpdater;
        final /* synthetic */ androidx.work.XR9Xco $worker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.work.XR9Xco xR9Xco, androidx.work.VVpVRy vVpVRy, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$worker = xR9Xco;
            this.$foregroundUpdater = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Q5YIo.this.new XbU7b(this.$worker, this.$foregroundUpdater, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            XbU7b xbU7b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Context context = Q5YIo.this.aXYSYCVY;
                weea2.JmXmcSi jmXmcSiUTIfLNK0 = Q5YIo.this.uTIfLNK0();
                androidx.work.XR9Xco xR9Xco = this.$worker;
                androidx.work.VVpVRy vVpVRy = this.$foregroundUpdater;
                k5en3m.AAnYcst aAnYcst = Q5YIo.this.osx7Pl0E;
                this.label = 1;
                xbU7b = this;
                if (androidx.work.impl.utils.I1KGSb0S.aXYSYCVY(context, jmXmcSiUTIfLNK0, xR9Xco, vVpVRy, aAnYcst, xbU7b) != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            xbU7b = this;
            String str = IJQvNt.eszJ2B0a;
            Q5YIo q5YIo = Q5YIo.this;
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(str, "Starting work for " + q5YIo.uTIfLNK0().eLbhX59K);
            kh5243.N1vNRFSd n1vNRFSdStartWork = xbU7b.$worker.startWork();
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdStartWork, "worker.startWork()");
            androidx.work.XR9Xco xR9Xco2 = xbU7b.$worker;
            xbU7b.label = 2;
            Object objZDWsfFRp = IJQvNt.zDWsfFRp(n1vNRFSdStartWork, xR9Xco2, this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super androidx.work.XR9Xco.MY3jR> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Q5YIo(MY3jR builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        weea2.JmXmcSi jmXmcSiOZ7qYn = builder.oZ7qYn();
        this.eszJ2B0a = jmXmcSiOZ7qYn;
        this.aXYSYCVY = builder.aXYSYCVY();
        this.eLbhX59K = jmXmcSiOZ7qYn.eszJ2B0a;
        this.zDWsfFRp = builder.ivfTYNl();
        this.ivfTYNl = builder.zPJpxWz();
        this.osx7Pl0E = builder.rjljd6i();
        androidx.work.RFQ3AA8 rfq3aa8ELbhX59K = builder.eLbhX59K();
        this.dUI84 = rfq3aa8ELbhX59K;
        this.oZ7qYn = rfq3aa8ELbhX59K.eszJ2B0a();
        this.rjljd6i = builder.zDWsfFRp();
        WorkDatabase workDatabaseDUI84 = builder.dUI84();
        this.zPJpxWz = workDatabaseDUI84;
        this.qLLw0g = workDatabaseDUI84.bsO5Vo();
        this.q1ORKN = workDatabaseDUI84.rJCQt16();
        List listOsx7Pl0E = builder.osx7Pl0E();
        this.uTIfLNK0 = listOsx7Pl0E;
        this.uYRSwDm = qLLw0g(listOsx7Pl0E);
        this.yxejkub = HUx1xD.aXYSYCVY(null, 1, null);
    }

    public static final Boolean eTQUrp(Q5YIo q5YIo) {
        boolean z10;
        if (q5YIo.qLLw0g.ivfTYNl(q5YIo.eLbhX59K) == androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED) {
            q5YIo.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.RUNNING, q5YIo.eLbhX59K);
            q5YIo.qLLw0g.fk0tr(q5YIo.eLbhX59K);
            q5YIo.qLLw0g.eLbhX59K(q5YIo.eLbhX59K, -256);
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public static final Boolean sMxPLer(Q5YIo q5YIo) {
        weea2.JmXmcSi jmXmcSi = q5YIo.eszJ2B0a;
        if (jmXmcSi.aXYSYCVY != androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED) {
            String str = IJQvNt.eszJ2B0a;
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(str, q5YIo.eszJ2B0a.eLbhX59K + " is not in ENQUEUED state. Nothing more to do");
            return Boolean.TRUE;
        }
        if ((!jmXmcSi.uYRSwDm() && !q5YIo.eszJ2B0a.uTIfLNK0()) || q5YIo.oZ7qYn.currentTimeMillis() >= q5YIo.eszJ2B0a.eLbhX59K()) {
            return Boolean.FALSE;
        }
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(IJQvNt.eszJ2B0a, "Delaying execution for " + q5YIo.eszJ2B0a.eLbhX59K + " because it is being executed before schedule.");
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0229  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object bsO5Vo(Continuation continuation) {
        LNd998w lNd998w;
        androidx.work.XbU7b xbU7bEszJ2B0a;
        Q5YIo q5YIo;
        WorkerParameters workerParameters;
        wodoxfe.MY3jR mY3jRMTWLV;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objDUI84 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        byte b10 = 0;
        byte b11 = 0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            boolean zIsEnabled = this.dUI84.uYRSwDm().isEnabled();
            String strQLLw0g = this.eszJ2B0a.qLLw0g();
            if (zIsEnabled && strQLLw0g != null) {
                this.dUI84.uYRSwDm().eLbhX59K(strQLLw0g, this.eszJ2B0a.hashCode());
            }
            Boolean shouldExit = (Boolean) this.zPJpxWz.runInTransaction(new Callable() { // from class: androidx.work.impl.Db8eU7XV
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Q5YIo.sMxPLer(this.njNibPNp);
                }
            });
            Intrinsics.checkNotNullExpressionValue(shouldExit, "shouldExit");
            int i13 = 0;
            if (shouldExit.booleanValue()) {
                return new AAnYcst.RFQ3AA8(i13, i12, defaultConstructorMarker);
            }
            if (this.eszJ2B0a.uYRSwDm()) {
                xbU7bEszJ2B0a = this.eszJ2B0a.ivfTYNl;
            } else {
                androidx.work.SFMiYa sFMiYaAXYSYCVY = this.dUI84.osx7Pl0E().aXYSYCVY(this.eszJ2B0a.zDWsfFRp);
                if (sFMiYaAXYSYCVY == null) {
                    String str = IJQvNt.eszJ2B0a;
                    androidx.work.H8UuVVi.ivfTYNl().eLbhX59K(str, "Could not create Input Merger " + this.eszJ2B0a.zDWsfFRp);
                    return new AAnYcst.MY3jR(b11 == true ? 1 : 0, i12, b10 == true ? 1 : 0);
                }
                xbU7bEszJ2B0a = sFMiYaAXYSYCVY.eszJ2B0a(CollectionsKt.plus((Collection) CollectionsKt.listOf(this.eszJ2B0a.ivfTYNl), (Iterable) this.qLLw0g.oZ7qYn(this.eLbhX59K)));
            }
            androidx.work.XbU7b xbU7b = xbU7bEszJ2B0a;
            UUID uuidFromString = UUID.fromString(this.eLbhX59K);
            List list = this.uTIfLNK0;
            WorkerParameters.MY3jR mY3jR = this.zDWsfFRp;
            weea2.JmXmcSi jmXmcSi = this.eszJ2B0a;
            WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, xbU7b, list, mY3jR, jmXmcSi.qLLw0g, jmXmcSi.osx7Pl0E(), this.dUI84.zDWsfFRp(), this.dUI84.yxejkub(), this.osx7Pl0E, this.dUI84.rJCQt16(), new androidx.work.impl.utils.O0DWnU(this.zPJpxWz, this.osx7Pl0E), new androidx.work.impl.utils.QChIE25g(this.zPJpxWz, this.rjljd6i, this.osx7Pl0E));
            androidx.work.XR9Xco xR9XcoAXYSYCVY = this.ivfTYNl;
            if (xR9XcoAXYSYCVY == null) {
                try {
                    xR9XcoAXYSYCVY = this.dUI84.rJCQt16().aXYSYCVY(this.aXYSYCVY, this.eszJ2B0a.eLbhX59K, workerParameters2);
                } catch (Throwable th2) {
                    String str2 = IJQvNt.eszJ2B0a;
                    androidx.work.H8UuVVi.ivfTYNl().eLbhX59K(str2, "Could not create Worker " + this.eszJ2B0a.eLbhX59K);
                    wodoxfe.MY3jR mY3jRJAM6dcNA = this.dUI84.jAM6dcNA();
                    if (mY3jRJAM6dcNA != null) {
                        androidx.work.impl.utils.YcaGN.eszJ2B0a(mY3jRJAM6dcNA, new androidx.work.BgOcqi(this.eszJ2B0a.eLbhX59K, workerParameters2, th2), IJQvNt.eszJ2B0a);
                    }
                    return new AAnYcst.MY3jR(null, 1, 0 == true ? 1 : 0);
                }
            }
            xR9XcoAXYSYCVY.setUsed();
            CoroutineContext.Element element = lNd998w.get$context().get(IDClkQ0.eTQUrp);
            Intrinsics.checkNotNull(element);
            IDClkQ0 iDClkQ0 = (IDClkQ0) element;
            iDClkQ0.q1ORKN(new N1vNRFSd(xR9XcoAXYSYCVY, zIsEnabled, strQLLw0g, this));
            if (!mK94T()) {
                return new AAnYcst.RFQ3AA8(0, 1, null);
            }
            int i14 = 1;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            int i15 = 0;
            if (iDClkQ0.isCancelled()) {
                return new AAnYcst.RFQ3AA8(i15, i14, defaultConstructorMarker2);
            }
            androidx.work.VVpVRy vVpVRyAXYSYCVY = workerParameters2.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(vVpVRyAXYSYCVY, "params.foregroundUpdater");
            Executor executorELbhX59K = this.osx7Pl0E.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(executorELbhX59K, "workTaskExecutor.getMainThreadExecutor()");
            kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = Ctz0A.aXYSYCVY(executorELbhX59K);
            try {
                XbU7b xbU7b2 = new XbU7b(xR9XcoAXYSYCVY, vVpVRyAXYSYCVY, null);
                lNd998w.L$0 = this;
                lNd998w.L$1 = workerParameters2;
                lNd998w.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, xbU7b2, lNd998w);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                q5YIo = this;
                workerParameters = workerParameters2;
            } catch (CancellationException e10) {
                e = e10;
                q5YIo = this;
                String str3 = IJQvNt.eszJ2B0a;
                androidx.work.H8UuVVi.ivfTYNl().dUI84(str3, q5YIo.uYRSwDm + " was cancelled", e);
                throw e;
            } catch (Throwable th3) {
                th = th3;
                q5YIo = this;
                workerParameters = workerParameters2;
                String str4 = IJQvNt.eszJ2B0a;
                androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(str4, q5YIo.uYRSwDm + " failed because it threw an exception/error", th);
                mY3jRMTWLV = q5YIo.dUI84.mTWLV();
                if (mY3jRMTWLV != null) {
                    androidx.work.impl.utils.YcaGN.eszJ2B0a(mY3jRMTWLV, new androidx.work.BgOcqi(q5YIo.eszJ2B0a.eLbhX59K, workerParameters, th), IJQvNt.eszJ2B0a);
                }
                return new AAnYcst.MY3jR(null, 1, 0 == true ? 1 : 0);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            workerParameters = (WorkerParameters) lNd998w.L$1;
            q5YIo = (Q5YIo) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(objDUI84);
            } catch (CancellationException e11) {
                e = e11;
                String str5 = IJQvNt.eszJ2B0a;
                androidx.work.H8UuVVi.ivfTYNl().dUI84(str5, q5YIo.uYRSwDm + " was cancelled", e);
                throw e;
            } catch (Throwable th4) {
                th = th4;
                String str6 = IJQvNt.eszJ2B0a;
                androidx.work.H8UuVVi.ivfTYNl().zDWsfFRp(str6, q5YIo.uYRSwDm + " failed because it threw an exception/error", th);
                mY3jRMTWLV = q5YIo.dUI84.mTWLV();
                if (mY3jRMTWLV != null) {
                    androidx.work.impl.utils.YcaGN.eszJ2B0a(mY3jRMTWLV, new androidx.work.BgOcqi(q5YIo.eszJ2B0a.eLbhX59K, workerParameters, th), IJQvNt.eszJ2B0a);
                }
                return new AAnYcst.MY3jR(null, 1, 0 == true ? 1 : 0);
            }
        }
        androidx.work.XR9Xco.MY3jR result = (androidx.work.XR9Xco.MY3jR) objDUI84;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        return new AAnYcst.C0731AAnYcst(result);
    }

    public final boolean c1pvtY(androidx.work.XR9Xco.MY3jR result) {
        Intrinsics.checkNotNullParameter(result, "result");
        mTWLV(this.eLbhX59K);
        androidx.work.XbU7b xbU7bIvfTYNl = ((androidx.work.XR9Xco.MY3jR.C0729MY3jR) result).ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(xbU7bIvfTYNl, "failure.outputData");
        this.qLLw0g.rtsRj(this.eLbhX59K, this.eszJ2B0a.oZ7qYn());
        this.qLLw0g.wtGiK9b(this.eLbhX59K, xbU7bIvfTYNl);
        return false;
    }

    public final boolean eImdmIyv(androidx.work.XR9Xco.MY3jR mY3jR) {
        this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.SUCCEEDED, this.eLbhX59K);
        Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.XbU7b xbU7bIvfTYNl = ((androidx.work.XR9Xco.MY3jR.RFQ3AA8) mY3jR).ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(xbU7bIvfTYNl, "success.outputData");
        this.qLLw0g.wtGiK9b(this.eLbhX59K, xbU7bIvfTYNl);
        long jCurrentTimeMillis = this.oZ7qYn.currentTimeMillis();
        for (String str : this.q1ORKN.eszJ2B0a(this.eLbhX59K)) {
            if (this.qLLw0g.ivfTYNl(str) == androidx.work.QLaNltKD.RFQ3AA8.BLOCKED && this.q1ORKN.aXYSYCVY(str)) {
                String str2 = IJQvNt.eszJ2B0a;
                androidx.work.H8UuVVi.ivfTYNl().osx7Pl0E(str2, "Setting status to enqueued for " + str);
                this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED, str);
                this.qLLw0g.q1ORKN(str, jCurrentTimeMillis);
            }
        }
        return false;
    }

    public final boolean jAM6dcNA(androidx.work.XR9Xco.MY3jR mY3jR) {
        androidx.work.QLaNltKD.RFQ3AA8 rfq3aa8IvfTYNl = this.qLLw0g.ivfTYNl(this.eLbhX59K);
        this.zPJpxWz.n84TFkA9().delete(this.eLbhX59K);
        if (rfq3aa8IvfTYNl == null) {
            return false;
        }
        if (rfq3aa8IvfTYNl == androidx.work.QLaNltKD.RFQ3AA8.RUNNING) {
            return uYRSwDm(mY3jR);
        }
        if (rfq3aa8IvfTYNl.isFinished()) {
            return false;
        }
        return rtsRj(-512);
    }

    public final boolean mK94T() {
        Object objRunInTransaction = this.zPJpxWz.runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.TPlO3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Q5YIo.eTQUrp(this.njNibPNp);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunInTransaction, "workDatabase.runInTransa…e\n            }\n        )");
        return ((Boolean) objRunInTransaction).booleanValue();
    }

    public final void mTWLV(String str) {
        List listMutableListOf = CollectionsKt.mutableListOf(str);
        while (!listMutableListOf.isEmpty()) {
            String str2 = (String) CollectionsKt.removeLast(listMutableListOf);
            if (this.qLLw0g.ivfTYNl(str2) != androidx.work.QLaNltKD.RFQ3AA8.CANCELLED) {
                this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.FAILED, str2);
            }
            listMutableListOf.addAll(this.q1ORKN.eszJ2B0a(str2));
        }
    }

    public final boolean n84TFkA9(int i10) {
        androidx.work.QLaNltKD.RFQ3AA8 rfq3aa8IvfTYNl = this.qLLw0g.ivfTYNl(this.eLbhX59K);
        if (rfq3aa8IvfTYNl == null || rfq3aa8IvfTYNl.isFinished()) {
            String str = IJQvNt.eszJ2B0a;
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(str, "Status for " + this.eLbhX59K + " is " + rfq3aa8IvfTYNl + " ; not doing any work");
            return false;
        }
        String str2 = IJQvNt.eszJ2B0a;
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(str2, "Status for " + this.eLbhX59K + " is " + rfq3aa8IvfTYNl + "; not doing any work and rescheduling for later execution");
        this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED, this.eLbhX59K);
        this.qLLw0g.eLbhX59K(this.eLbhX59K, i10);
        this.qLLw0g.eImdmIyv(this.eLbhX59K, -1L);
        return true;
    }

    public final boolean oyaOvpOs() {
        this.qLLw0g.q1ORKN(this.eLbhX59K, this.oZ7qYn.currentTimeMillis());
        this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED, this.eLbhX59K);
        this.qLLw0g.mTWLV(this.eLbhX59K);
        this.qLLw0g.rtsRj(this.eLbhX59K, this.eszJ2B0a.oZ7qYn());
        this.qLLw0g.oyaOvpOs(this.eLbhX59K);
        this.qLLw0g.eImdmIyv(this.eLbhX59K, -1L);
        return false;
    }

    public final weea2.VVpVRy q1ORKN() {
        return weea2.RkdvoZ.eszJ2B0a(this.eszJ2B0a);
    }

    public final String qLLw0g(List list) {
        return "Work [ id=" + this.eLbhX59K + ", tags={ " + CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) + " } ]";
    }

    public final kh5243.N1vNRFSd rJCQt16() {
        return androidx.work.Jg4Z0Io9.qLLw0g(this.osx7Pl0E.eszJ2B0a().plus(HUx1xD.aXYSYCVY(null, 1, null)), null, new RFQ3AA8(null), 2, null);
    }

    public final boolean rtsRj(int i10) {
        this.qLLw0g.qLLw0g(androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED, this.eLbhX59K);
        this.qLLw0g.q1ORKN(this.eLbhX59K, this.oZ7qYn.currentTimeMillis());
        this.qLLw0g.rtsRj(this.eLbhX59K, this.eszJ2B0a.oZ7qYn());
        this.qLLw0g.eImdmIyv(this.eLbhX59K, -1L);
        this.qLLw0g.eLbhX59K(this.eLbhX59K, i10);
        return true;
    }

    public final weea2.JmXmcSi uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final boolean uYRSwDm(androidx.work.XR9Xco.MY3jR mY3jR) {
        if (mY3jR instanceof androidx.work.XR9Xco.MY3jR.RFQ3AA8) {
            String str = IJQvNt.eszJ2B0a;
            androidx.work.H8UuVVi.ivfTYNl().osx7Pl0E(str, "Worker result SUCCESS for " + this.uYRSwDm);
            return this.eszJ2B0a.uYRSwDm() ? oyaOvpOs() : eImdmIyv(mY3jR);
        }
        if (mY3jR instanceof androidx.work.XR9Xco.MY3jR.AAnYcst) {
            String str2 = IJQvNt.eszJ2B0a;
            androidx.work.H8UuVVi.ivfTYNl().osx7Pl0E(str2, "Worker result RETRY for " + this.uYRSwDm);
            return rtsRj(-256);
        }
        String str3 = IJQvNt.eszJ2B0a;
        androidx.work.H8UuVVi.ivfTYNl().osx7Pl0E(str3, "Worker result FAILURE for " + this.uYRSwDm);
        if (this.eszJ2B0a.uYRSwDm()) {
            return oyaOvpOs();
        }
        if (mY3jR == null) {
            mY3jR = new androidx.work.XR9Xco.MY3jR.C0729MY3jR();
        }
        return c1pvtY(mY3jR);
    }

    public final void yxejkub(int i10) {
        this.yxejkub.dUI84(new ZnYtB8l(i10));
    }
}
