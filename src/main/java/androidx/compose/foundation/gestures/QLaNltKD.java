package androidx.compose.foundation.gestures;

import androidx.compose.foundation.TPlO3;
import androidx.compose.foundation.ZQB7k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD {
    public TPlO3 aXYSYCVY;
    public H8UuVVi eLbhX59K;
    public UvR31Td eszJ2B0a;
    public boolean ivfTYNl;
    public androidx.compose.ui.input.nestedscroll.AAnYcst osx7Pl0E;
    public AliKj1I zDWsfFRp;
    public int dUI84 = androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY();
    public Qq2TyU2J oZ7qYn = I1KGSb0S.aXYSYCVY;
    public final RFQ3AA8 rjljd6i = new RFQ3AA8();
    public final Function1 zPJpxWz = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $available;
        final /* synthetic */ Ref.LongRef $result;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Qq2TyU2J {
            public final /* synthetic */ PGzD6265 aXYSYCVY;
            public final /* synthetic */ QLaNltKD eszJ2B0a;

            public MY3jR(QLaNltKD qLaNltKD, PGzD6265 pGzD6265) {
                this.eszJ2B0a = qLaNltKD;
                this.aXYSYCVY = pGzD6265;
            }

            @Override // androidx.compose.foundation.gestures.Qq2TyU2J
            public float eszJ2B0a(float f10) {
                QLaNltKD qLaNltKD = this.eszJ2B0a;
                return qLaNltKD.oyaOvpOs(qLaNltKD.eTQUrp(this.aXYSYCVY.eszJ2B0a(qLaNltKD.n84TFkA9(qLaNltKD.nyeBEo(f10)), androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.eszJ2B0a())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.LongRef longRef, long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$result = longRef;
            this.$available = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = QLaNltKD.this.new AAnYcst(this.$result, this.$available, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PGzD6265 pGzD6265, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(pGzD6265, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            Ref.LongRef longRef;
            QLaNltKD qLaNltKD2;
            long j10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(QLaNltKD.this, (PGzD6265) this.L$0);
                qLaNltKD = QLaNltKD.this;
                Ref.LongRef longRef2 = this.$result;
                long j11 = this.$available;
                H8UuVVi h8UuVVi = qLaNltKD.eLbhX59K;
                long j12 = longRef2.element;
                float fOyaOvpOs = qLaNltKD.oyaOvpOs(qLaNltKD.mK94T(j11));
                this.L$0 = qLaNltKD;
                this.L$1 = qLaNltKD;
                this.L$2 = longRef2;
                this.J$0 = j12;
                this.label = 1;
                Object objEszJ2B0a = h8UuVVi.eszJ2B0a(mY3jR, fOyaOvpOs, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                longRef = longRef2;
                obj = objEszJ2B0a;
                qLaNltKD2 = qLaNltKD;
                j10 = j12;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.J$0;
                longRef = (Ref.LongRef) this.L$2;
                qLaNltKD = (QLaNltKD) this.L$1;
                qLaNltKD2 = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            longRef.element = qLaNltKD.jdF33N(j10, qLaNltKD2.oyaOvpOs(((Number) obj).floatValue()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ long J$0;
        long J$1;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = QLaNltKD.this.new LNd998w(continuation);
            lNd998w.J$0 = ((fxz8mb.LksRT6) obj).yxejkub();
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m74invokesFctU(((fxz8mb.LksRT6) obj).yxejkub(), (Continuation) obj2);
        }

        /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
        public final Object m74invokesFctU(long j10, Continuation<? super fxz8mb.LksRT6> continuation) {
            return ((LNd998w) create(fxz8mb.LksRT6.aXYSYCVY(j10), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r0 == r6) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.label
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L35
                if (r0 == r3) goto L2e
                if (r0 == r2) goto L25
                if (r0 != r1) goto L1d
                long r0 = r13.J$1
                long r2 = r13.J$0
                kotlin.ResultKt.throwOnFailure(r14)
                r7 = r2
                r3 = r0
                r0 = r14
                goto L88
            L1d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L25:
                long r2 = r13.J$1
                long r7 = r13.J$0
                kotlin.ResultKt.throwOnFailure(r14)
                r0 = r14
                goto L68
            L2e:
                long r3 = r13.J$0
                kotlin.ResultKt.throwOnFailure(r14)
                r0 = r14
                goto L4c
            L35:
                kotlin.ResultKt.throwOnFailure(r14)
                long r7 = r13.J$0
                androidx.compose.foundation.gestures.QLaNltKD r0 = androidx.compose.foundation.gestures.QLaNltKD.this
                androidx.compose.ui.input.nestedscroll.AAnYcst r0 = androidx.compose.foundation.gestures.QLaNltKD.eLbhX59K(r0)
                r13.J$0 = r7
                r13.label = r3
                java.lang.Object r0 = r0.eLbhX59K(r7, r13)
                if (r0 != r6) goto L4b
                goto L87
            L4b:
                r3 = r7
            L4c:
                fxz8mb.LksRT6 r0 = (fxz8mb.LksRT6) r0
                long r7 = r0.yxejkub()
                long r7 = fxz8mb.LksRT6.qLLw0g(r3, r7)
                androidx.compose.foundation.gestures.QLaNltKD r0 = androidx.compose.foundation.gestures.QLaNltKD.this
                r13.J$0 = r3
                r13.J$1 = r7
                r13.label = r2
                java.lang.Object r0 = r0.uYRSwDm(r7, r13)
                if (r0 != r6) goto L65
                goto L87
            L65:
                r11 = r7
                r7 = r3
                r2 = r11
            L68:
                fxz8mb.LksRT6 r0 = (fxz8mb.LksRT6) r0
                long r9 = r0.yxejkub()
                androidx.compose.foundation.gestures.QLaNltKD r0 = androidx.compose.foundation.gestures.QLaNltKD.this
                androidx.compose.ui.input.nestedscroll.AAnYcst r0 = androidx.compose.foundation.gestures.QLaNltKD.eLbhX59K(r0)
                long r2 = fxz8mb.LksRT6.qLLw0g(r2, r9)
                r13.J$0 = r7
                r13.J$1 = r9
                r13.label = r1
                r5 = r13
                r1 = r2
                r3 = r9
                java.lang.Object r0 = r0.eszJ2B0a(r1, r3, r5)
                if (r0 != r6) goto L88
            L87:
                return r6
            L88:
                fxz8mb.LksRT6 r0 = (fxz8mb.LksRT6) r0
                long r0 = r0.yxejkub()
                long r0 = fxz8mb.LksRT6.qLLw0g(r3, r0)
                long r0 = fxz8mb.LksRT6.qLLw0g(r7, r0)
                fxz8mb.LksRT6 r0 = fxz8mb.LksRT6.aXYSYCVY(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.QLaNltKD.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QLaNltKD.this.uYRSwDm(0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return fu36n3.W7Cnq5.zDWsfFRp(m75invokeMKHz9U(((fu36n3.W7Cnq5) obj).bsO5Vo()));
        }

        /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
        public final long m75invokeMKHz9U(long j10) {
            Qq2TyU2J qq2TyU2J = QLaNltKD.this.oZ7qYn;
            QLaNltKD qLaNltKD = QLaNltKD.this;
            return qLaNltKD.rtsRj(qq2TyU2J, j10, qLaNltKD.dUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PGzD6265 {
        public RFQ3AA8() {
        }

        @Override // androidx.compose.foundation.gestures.PGzD6265
        public long aXYSYCVY(long j10, int i10) {
            return QLaNltKD.this.rtsRj(QLaNltKD.this.oZ7qYn, j10, i10);
        }

        @Override // androidx.compose.foundation.gestures.PGzD6265
        public long eszJ2B0a(long j10, int i10) {
            QLaNltKD.this.dUI84 = i10;
            TPlO3 tPlO3 = QLaNltKD.this.aXYSYCVY;
            if (tPlO3 != null && QLaNltKD.this.yxejkub()) {
                return tPlO3.eLbhX59K(j10, QLaNltKD.this.dUI84, QLaNltKD.this.zPJpxWz);
            }
            return QLaNltKD.this.rtsRj(QLaNltKD.this.oZ7qYn, j10, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<PGzD6265, Continuation<? super Unit>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function2<? super PGzD6265, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = QLaNltKD.this.new XbU7b(this.$block, continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD.this.oZ7qYn = (Qq2TyU2J) this.L$0;
                Function2<PGzD6265, Continuation<? super Unit>, Object> function2 = this.$block;
                RFQ3AA8 rfq3aa8 = QLaNltKD.this.rjljd6i;
                this.label = 1;
                if (function2.invoke(rfq3aa8, this) == coroutine_suspended) {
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
    }

    public QLaNltKD(UvR31Td uvR31Td, TPlO3 tPlO3, H8UuVVi h8UuVVi, AliKj1I aliKj1I, boolean z10, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst) {
        this.eszJ2B0a = uvR31Td;
        this.aXYSYCVY = tPlO3;
        this.eLbhX59K = h8UuVVi;
        this.zDWsfFRp = aliKj1I;
        this.ivfTYNl = z10;
        this.osx7Pl0E = aAnYcst;
    }

    public final Object bsO5Vo(ZQB7k zQB7k, Function2 function2, Continuation continuation) {
        Object objOsx7Pl0E = this.eszJ2B0a.osx7Pl0E(zQB7k, new XbU7b(function2, null), continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }

    public final long c1pvtY(long j10) {
        return this.zDWsfFRp == AliKj1I.Horizontal ? fu36n3.W7Cnq5.dUI84(j10, 0.0f, 0.0f, 1, null) : fu36n3.W7Cnq5.dUI84(j10, 0.0f, 0.0f, 2, null);
    }

    public final long eImdmIyv(long j10) {
        return this.zDWsfFRp == AliKj1I.Horizontal ? fxz8mb.LksRT6.ivfTYNl(j10, 0.0f, 0.0f, 1, null) : fxz8mb.LksRT6.ivfTYNl(j10, 0.0f, 0.0f, 2, null);
    }

    public final float eTQUrp(long j10) {
        return this.zDWsfFRp == AliKj1I.Horizontal ? fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uYRSwDm(j10);
    }

    public final long jAM6dcNA(long j10) {
        return this.eszJ2B0a.eszJ2B0a() ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : nyeBEo(oyaOvpOs(this.eszJ2B0a.eLbhX59K(oyaOvpOs(eTQUrp(j10)))));
    }

    public final long jdF33N(long j10, float f10) {
        return this.zDWsfFRp == AliKj1I.Horizontal ? fxz8mb.LksRT6.ivfTYNl(j10, f10, 0.0f, 2, null) : fxz8mb.LksRT6.ivfTYNl(j10, 0.0f, f10, 1, null);
    }

    public final float mK94T(long j10) {
        return this.zDWsfFRp == AliKj1I.Horizontal ? fxz8mb.LksRT6.oZ7qYn(j10) : fxz8mb.LksRT6.rjljd6i(j10);
    }

    public final boolean mTWLV() {
        return this.zDWsfFRp == AliKj1I.Vertical;
    }

    public final long n84TFkA9(long j10) {
        return this.ivfTYNl ? fu36n3.W7Cnq5.rtsRj(j10, -1.0f) : j10;
    }

    public final long nyeBEo(float f10) {
        if (f10 == 0.0f) {
            return fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        return this.zDWsfFRp == AliKj1I.Horizontal ? fu36n3.GU39Hcg.eszJ2B0a(f10, 0.0f) : fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10);
    }

    public final float oyaOvpOs(float f10) {
        return this.ivfTYNl ? f10 * (-1) : f10;
    }

    public final Object rJCQt16(long j10, Continuation continuation) {
        long jEImdmIyv = eImdmIyv(j10);
        LNd998w lNd998w = new LNd998w(null);
        TPlO3 tPlO3 = this.aXYSYCVY;
        if (tPlO3 == null || !yxejkub()) {
            Object objInvoke = lNd998w.invoke(fxz8mb.LksRT6.aXYSYCVY(jEImdmIyv), continuation);
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
        Object objZDWsfFRp = tPlO3.zDWsfFRp(jEImdmIyv, lNd998w, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final long rtsRj(Qq2TyU2J qq2TyU2J, long j10, int i10) {
        long jZDWsfFRp = this.osx7Pl0E.zDWsfFRp(j10, i10);
        long jRJCQt16 = fu36n3.W7Cnq5.rJCQt16(j10, jZDWsfFRp);
        long jN84TFkA9 = n84TFkA9(nyeBEo(qq2TyU2J.eszJ2B0a(eTQUrp(n84TFkA9(c1pvtY(jRJCQt16))))));
        return fu36n3.W7Cnq5.jAM6dcNA(fu36n3.W7Cnq5.jAM6dcNA(jZDWsfFRp, jN84TFkA9), this.osx7Pl0E.aXYSYCVY(jN84TFkA9, fu36n3.W7Cnq5.rJCQt16(jRJCQt16, jN84TFkA9), i10));
    }

    public final boolean sMxPLer() {
        if (this.eszJ2B0a.eszJ2B0a()) {
            return true;
        }
        TPlO3 tPlO3 = this.aXYSYCVY;
        return tPlO3 != null ? tPlO3.eszJ2B0a() : false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(long j10, Continuation continuation) {
        MY3jR mY3jR;
        Ref.LongRef longRef;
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
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = j10;
            ZQB7k zQB7k = ZQB7k.Default;
            Function2 aAnYcst = new AAnYcst(longRef2, j10, null);
            mY3jR.L$0 = longRef2;
            mY3jR.label = 1;
            if (bsO5Vo(zQB7k, aAnYcst, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            longRef = longRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (Ref.LongRef) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return fxz8mb.LksRT6.aXYSYCVY(longRef.element);
    }

    public final boolean wtGiK9b(UvR31Td uvR31Td, AliKj1I aliKj1I, TPlO3 tPlO3, boolean z10, H8UuVVi h8UuVVi, androidx.compose.ui.input.nestedscroll.AAnYcst aAnYcst) {
        boolean z11;
        boolean z12 = true;
        if (Intrinsics.areEqual(this.eszJ2B0a, uvR31Td)) {
            z11 = false;
        } else {
            this.eszJ2B0a = uvR31Td;
            z11 = true;
        }
        this.aXYSYCVY = tPlO3;
        if (this.zDWsfFRp != aliKj1I) {
            this.zDWsfFRp = aliKj1I;
            z11 = true;
        }
        if (this.ivfTYNl != z10) {
            this.ivfTYNl = z10;
        } else {
            z12 = z11;
        }
        this.eLbhX59K = h8UuVVi;
        this.osx7Pl0E = aAnYcst;
        return z12;
    }

    public final boolean yxejkub() {
        return this.eszJ2B0a.aXYSYCVY() || this.eszJ2B0a.ivfTYNl();
    }
}
