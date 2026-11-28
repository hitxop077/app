package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.TEyEX;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends androidx.compose.ui.JQAVH.RFQ3AA8 implements Kuh1mAB7, RNKsLmd, fxz8mb.LNd998w {
    public Object cOkM2;
    public U080F gzG2nSGx;
    public IDClkQ0 lw3QOa;
    public Object[] sRtu3PUY;
    public Object xnFvJEz;
    public Function2 ytgMq;
    public U080F qLTwSRg = BgOcqi.eszJ2B0a;
    public final androidx.compose.runtime.collection.AAnYcst kEFka3 = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
    public final androidx.compose.runtime.collection.AAnYcst nhkrxQ = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
    public long aunfN = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Gyx10a.values().length];
            try {
                iArr[Gyx10a.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Gyx10a.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Gyx10a.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ECK8f.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2YtuWpJ = ECK8f.this.ytuWpJ();
                ECK8f eCK8f = ECK8f.this;
                this.label = 1;
                if (function2YtuWpJ.invoke(eCK8f, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements androidx.compose.ui.input.pointer.AAnYcst, fxz8mb.LNd998w, Continuation {
        public kotlinx.coroutines.SFMiYa gmzPK;
        public final Continuation njNibPNp;
        public final /* synthetic */ ECK8f vo5p9AUA;
        public Gyx10a zYD7SXW6 = Gyx10a.Main;
        public final CoroutineContext xINpNt2d = EmptyCoroutineContext.INSTANCE;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ long $timeMillis;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(long j10, MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$timeMillis = j10;
                this.this$0 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$timeMillis, this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(1, r8) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 1
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L38
                L14:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L1c:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L2f
                L20:
                    kotlin.ResultKt.throwOnFailure(r9)
                    long r6 = r8.$timeMillis
                    long r6 = r6 - r2
                    r8.label = r5
                    java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r8)
                    if (r9 != r0) goto L2f
                    goto L37
                L2f:
                    r8.label = r4
                    java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r2, r8)
                    if (r9 != r0) goto L38
                L37:
                    return r0
                L38:
                    androidx.compose.ui.input.pointer.ECK8f$MY3jR r9 = r8.this$0
                    kotlinx.coroutines.SFMiYa r9 = androidx.compose.ui.input.pointer.ECK8f.MY3jR.bsO5Vo(r9)
                    if (r9 == 0) goto L54
                    kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
                    androidx.compose.ui.input.pointer.NUIvmoc r0 = new androidx.compose.ui.input.pointer.NUIvmoc
                    long r1 = r8.$timeMillis
                    r0.<init>(r1)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                    java.lang.Object r0 = kotlin.Result.m429constructorimpl(r0)
                    r9.resumeWith(r0)
                L54:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.ECK8f.MY3jR.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.ECK8f$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0514MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public C0514MY3jR(Continuation<? super C0514MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.htsFy(0L, null, this);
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
                return MY3jR.this.pjLCAo(0L, null, this);
            }
        }

        public MY3jR(Continuation continuation) {
            this.njNibPNp = continuation;
            this.vo5p9AUA = ECK8f.this;
        }

        @Override // fxz8mb.Bv3FS
        public float aNB31q(long j10) {
            return this.vo5p9AUA.aNB31q(j10);
        }

        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public long aXYSYCVY() {
            return ECK8f.this.aunfN;
        }

        @Override // fxz8mb.LNd998w
        public int e0iijGfH(float f10) {
            return this.vo5p9AUA.e0iijGfH(f10);
        }

        @Override // fxz8mb.Bv3FS
        public long elpzZmY(float f10) {
            return this.vo5p9AUA.elpzZmY(f10);
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return this.xINpNt2d;
        }

        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return this.vo5p9AUA.getDensity();
        }

        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public TEyEX getViewConfiguration() {
            return ECK8f.this.getViewConfiguration();
        }

        public final void hOK23P5(U080F u080f, Gyx10a gyx10a) {
            kotlinx.coroutines.SFMiYa sFMiYa;
            if (gyx10a != this.zYD7SXW6 || (sFMiYa = this.gmzPK) == null) {
                return;
            }
            this.gmzPK = null;
            sFMiYa.resumeWith(Result.m429constructorimpl(u080f));
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return this.vo5p9AUA.hdY4U1I();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.IDClkQ0] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public Object htsFy(long j10, Function2 function2, Continuation continuation) {
            C0514MY3jR c0514MY3jR;
            kotlinx.coroutines.SFMiYa sFMiYa;
            if (continuation instanceof C0514MY3jR) {
                c0514MY3jR = (C0514MY3jR) continuation;
                int i10 = c0514MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0514MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c0514MY3jR = new C0514MY3jR(continuation);
                }
            } else {
                c0514MY3jR = new C0514MY3jR(continuation);
            }
            Object objInvoke = c0514MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c0514MY3jR.label;
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(objInvoke);
                    if (j10 <= 0 && (sFMiYa = this.gmzPK) != null) {
                        Result.Companion companion = Result.INSTANCE;
                        sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new NUIvmoc(j10))));
                    }
                    IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(ECK8f.this.lAA5v0F(), null, null, new AAnYcst(j10, this, null), 3, null);
                    c0514MY3jR.L$0 = iDClkQ0ZDWsfFRp;
                    c0514MY3jR.label = 1;
                    objInvoke = function2.invoke(this, c0514MY3jR);
                    j10 = iDClkQ0ZDWsfFRp;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    IDClkQ0 iDClkQ0 = (IDClkQ0) c0514MY3jR.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    j10 = iDClkQ0;
                }
                j10.dUI84(androidx.compose.ui.input.pointer.RFQ3AA8.INSTANCE);
                return objInvoke;
            } catch (Throwable th2) {
                j10.dUI84(androidx.compose.ui.input.pointer.RFQ3AA8.INSTANCE);
                throw th2;
            }
        }

        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public Object iqeJCB(Gyx10a gyx10a, Continuation continuation) throws Throwable {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            this.zYD7SXW6 = gyx10a;
            this.gmzPK = vI3TfJlk;
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        }

        @Override // fxz8mb.LNd998w
        public float n84TFkA9(int i10) {
            return this.vo5p9AUA.n84TFkA9(i10);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public Object pjLCAo(long j10, Function2 function2, Continuation continuation) {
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
            Object obj = rfq3aa8.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = rfq3aa8.label;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                rfq3aa8.label = 1;
                Object objHtsFy = htsFy(j10, function2, rfq3aa8);
                return objHtsFy == coroutine_suspended ? coroutine_suspended : objHtsFy;
            } catch (NUIvmoc unused) {
                return null;
            }
        }

        @Override // fxz8mb.LNd998w
        public float r1Qlf(long j10) {
            return this.vo5p9AUA.r1Qlf(j10);
        }

        @Override // fxz8mb.LNd998w
        public long r5PETn(long j10) {
            return this.vo5p9AUA.r5PETn(j10);
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
            androidx.compose.runtime.collection.AAnYcst aAnYcst = ECK8f.this.kEFka3;
            ECK8f eCK8f = ECK8f.this;
            synchronized (aAnYcst) {
                eCK8f.kEFka3.nyeBEo(this);
                Unit unit = Unit.INSTANCE;
            }
            this.njNibPNp.resumeWith(obj);
        }

        @Override // fxz8mb.LNd998w
        public long rrOpSI(float f10) {
            return this.vo5p9AUA.rrOpSI(f10);
        }

        public final void sVizei(Throwable th2) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.gmzPK;
            if (sFMiYa != null) {
                sFMiYa.osx7Pl0E(th2);
            }
            this.gmzPK = null;
        }

        @Override // fxz8mb.LNd998w
        public long sgXstV(long j10) {
            return this.vo5p9AUA.sgXstV(j10);
        }

        @Override // fxz8mb.LNd998w
        public float u4hrVG5i(float f10) {
            return this.vo5p9AUA.u4hrVG5i(f10);
        }

        @Override // fxz8mb.LNd998w
        public int vY04b(long j10) {
            return this.vo5p9AUA.vY04b(j10);
        }

        @Override // fxz8mb.LNd998w
        public float wsnPLH(float f10) {
            return this.vo5p9AUA.wsnPLH(f10);
        }

        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public long wzitIAJ8() {
            return ECK8f.this.wzitIAJ8();
        }

        @Override // androidx.compose.ui.input.pointer.AAnYcst
        public U080F yRR2N() {
            return ECK8f.this.qLTwSRg;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ MY3jR $handlerCoroutine;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(MY3jR mY3jR) {
            super(1);
            this.$handlerCoroutine = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            this.$handlerCoroutine.sVizei(th2);
        }
    }

    public ECK8f(Object obj, Object obj2, Object[] objArr, Function2 function2) {
        this.xnFvJEz = obj;
        this.cOkM2 = obj2;
        this.sRtu3PUY = objArr;
        this.ytgMq = function2;
    }

    public long aXYSYCVY() {
        return this.aunfN;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        U080F u080f = this.gzG2nSGx;
        if (u080f == null) {
            return;
        }
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((IMpOqqn) listELbhX59K.get(i10)).rjljd6i()) {
                List listELbhX59K2 = u080f.eLbhX59K();
                ArrayList arrayList = new ArrayList(listELbhX59K2.size());
                int size2 = listELbhX59K2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    IMpOqqn iMpOqqn = (IMpOqqn) listELbhX59K2.get(i11);
                    arrayList.add(new IMpOqqn(iMpOqqn.osx7Pl0E(), iMpOqqn.yxejkub(), iMpOqqn.oZ7qYn(), false, iMpOqqn.zPJpxWz(), iMpOqqn.yxejkub(), iMpOqqn.oZ7qYn(), iMpOqqn.rjljd6i(), iMpOqqn.rjljd6i(), 0, 0L, 1536, (DefaultConstructorMarker) null));
                }
                U080F u080f2 = new U080F(arrayList);
                this.qLTwSRg = u080f2;
                mpAwBV(u080f2, Gyx10a.Initial);
                mpAwBV(u080f2, Gyx10a.Main);
                mpAwBV(u080f2, Gyx10a.Final);
                this.gzG2nSGx = null;
                return;
            }
        }
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return androidx.compose.ui.node.Lx1jI.uTIfLNK0(this).ydGaB1bU().getDensity();
    }

    @Override // androidx.compose.ui.input.pointer.RNKsLmd
    public TEyEX getViewConfiguration() {
        return androidx.compose.ui.node.Lx1jI.uTIfLNK0(this).asrpyB();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return androidx.compose.ui.node.Lx1jI.uTIfLNK0(this).ydGaB1bU().hdY4U1I();
    }

    @Override // androidx.compose.ui.input.pointer.Kuh1mAB7
    public void iQJlO() {
        IDClkQ0 iDClkQ0 = this.lw3QOa;
        if (iDClkQ0 != null) {
            iDClkQ0.dUI84(new AfGFIA());
            this.lw3QOa = null;
        }
    }

    @Override // androidx.compose.ui.input.pointer.RNKsLmd
    public Object jQ1un5PA(Function2 function2, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        MY3jR mY3jR = new MY3jR(vI3TfJlk);
        synchronized (this.kEFka3) {
            this.kEFka3.eLbhX59K(mY3jR);
            Continuation<Unit> continuationCreateCoroutine = ContinuationKt.createCoroutine(function2, mY3jR, mY3jR);
            Result.Companion companion = Result.INSTANCE;
            continuationCreateCoroutine.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
        vI3TfJlk.wtGiK9b(new RFQ3AA8(mY3jR));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(U080F u080f, Gyx10a gyx10a, long j10) {
        this.aunfN = j10;
        if (gyx10a == Gyx10a.Initial) {
            this.qLTwSRg = u080f;
        }
        if (this.lw3QOa == null) {
            this.lw3QOa = kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new LNd998w(null), 1, null);
        }
        mpAwBV(u080f, gyx10a);
        List listELbhX59K = u080f.eLbhX59K();
        int size = listELbhX59K.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!VI3TfJlk.zDWsfFRp((IMpOqqn) listELbhX59K.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            u080f = null;
        }
        this.gzG2nSGx = u080f;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        iQJlO();
        super.lJEvO();
    }

    public final void mpAwBV(U080F u080f, Gyx10a gyx10a) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst;
        int iBsO5Vo;
        synchronized (this.kEFka3) {
            androidx.compose.runtime.collection.AAnYcst aAnYcst2 = this.nhkrxQ;
            aAnYcst2.zDWsfFRp(aAnYcst2.bsO5Vo(), this.kEFka3);
        }
        try {
            int i10 = AAnYcst.eszJ2B0a[gyx10a.ordinal()];
            if (i10 == 1 || i10 == 2) {
                androidx.compose.runtime.collection.AAnYcst aAnYcst3 = this.nhkrxQ;
                int iBsO5Vo2 = aAnYcst3.bsO5Vo();
                if (iBsO5Vo2 > 0) {
                    Object[] objArrOyaOvpOs = aAnYcst3.oyaOvpOs();
                    int i11 = 0;
                    do {
                        ((MY3jR) objArrOyaOvpOs[i11]).hOK23P5(u080f, gyx10a);
                        i11++;
                    } while (i11 < iBsO5Vo2);
                }
            } else if (i10 == 3 && (iBsO5Vo = (aAnYcst = this.nhkrxQ).bsO5Vo()) > 0) {
                int i12 = iBsO5Vo - 1;
                Object[] objArrOyaOvpOs2 = aAnYcst.oyaOvpOs();
                do {
                    ((MY3jR) objArrOyaOvpOs2[i12]).hOK23P5(u080f, gyx10a);
                    i12--;
                } while (i12 >= 0);
            }
        } finally {
            this.nhkrxQ.q1ORKN();
        }
    }

    public final void mtvoSHYx(Object obj, Object obj2, Object[] objArr, Function2 function2) {
        boolean z10 = !Intrinsics.areEqual(this.xnFvJEz, obj);
        this.xnFvJEz = obj;
        if (!Intrinsics.areEqual(this.cOkM2, obj2)) {
            z10 = true;
        }
        this.cOkM2 = obj2;
        Object[] objArr2 = this.sRtu3PUY;
        if (objArr2 != null && objArr == null) {
            z10 = true;
        }
        if (objArr2 == null && objArr != null) {
            z10 = true;
        }
        boolean z11 = (objArr2 == null || objArr == null || Arrays.equals(objArr, objArr2)) ? z10 : true;
        this.sRtu3PUY = objArr;
        if (z11) {
            iQJlO();
        }
        this.ytgMq = function2;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void t6NhO2() {
        iQJlO();
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void vBYu1() {
        iQJlO();
    }

    public long wzitIAJ8() {
        long jR5PETn = r5PETn(getViewConfiguration().dUI84());
        long jAXYSYCVY = aXYSYCVY();
        return fu36n3.SFMiYa.eszJ2B0a(Math.max(0.0f, fu36n3.VVpVRy.rjljd6i(jR5PETn) - fxz8mb.NUIvmoc.dUI84(jAXYSYCVY)) / 2.0f, Math.max(0.0f, fu36n3.VVpVRy.dUI84(jR5PETn) - fxz8mb.NUIvmoc.osx7Pl0E(jAXYSYCVY)) / 2.0f);
    }

    public Function2 ytuWpJ() {
        return this.ytgMq;
    }
}
