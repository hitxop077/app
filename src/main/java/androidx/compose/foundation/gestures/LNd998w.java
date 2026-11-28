package androidx.compose.foundation.gestures;

import androidx.compose.foundation.TPlO3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends Gyx10a {
    public N1vNRFSd c7YX1WU9;
    public TPlO3 egwiL;
    public boolean hPPIn;
    public Boolean jac3rpKK;
    public AliKj1I unpHX;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $velocity;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$velocity = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new AAnYcst(this.$velocity, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
        
            if (r8.zDWsfFRp(r3, r1, r7) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L78
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                java.lang.Object r0 = r7.L$0
                androidx.compose.foundation.gestures.LNd998w r0 = (androidx.compose.foundation.gestures.LNd998w) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4c
            L22:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.compose.foundation.gestures.LNd998w r8 = androidx.compose.foundation.gestures.LNd998w.this
                androidx.compose.foundation.TPlO3 r8 = androidx.compose.foundation.gestures.LNd998w.rJf1uA1G(r8)
                if (r8 != 0) goto L56
                androidx.compose.foundation.gestures.LNd998w r8 = androidx.compose.foundation.gestures.LNd998w.this
                androidx.compose.foundation.gestures.N1vNRFSd r1 = androidx.compose.foundation.gestures.LNd998w.b1ka9(r8)
                androidx.compose.foundation.gestures.LNd998w r2 = androidx.compose.foundation.gestures.LNd998w.this
                long r4 = r7.$velocity
                long r4 = androidx.compose.foundation.gestures.LNd998w.smw6jwGK(r2, r4)
                float r2 = androidx.compose.foundation.gestures.LNd998w.ewis9(r2, r4)
                r7.L$0 = r8
                r7.label = r3
                java.lang.Object r1 = r1.fk0tr(r2, r7)
                if (r1 != r0) goto L4a
                goto L77
            L4a:
                r0 = r8
                r8 = r1
            L4c:
                java.lang.Number r8 = (java.lang.Number) r8
                float r8 = r8.floatValue()
                androidx.compose.foundation.gestures.LNd998w.um2Aw(r0, r8)
                goto L78
            L56:
                androidx.compose.foundation.gestures.LNd998w r8 = androidx.compose.foundation.gestures.LNd998w.this
                androidx.compose.foundation.TPlO3 r8 = androidx.compose.foundation.gestures.LNd998w.rJf1uA1G(r8)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                androidx.compose.foundation.gestures.LNd998w r1 = androidx.compose.foundation.gestures.LNd998w.this
                long r3 = r7.$velocity
                long r3 = androidx.compose.foundation.gestures.LNd998w.smw6jwGK(r1, r3)
                androidx.compose.foundation.gestures.LNd998w$AAnYcst$MY3jR r1 = new androidx.compose.foundation.gestures.LNd998w$AAnYcst$MY3jR
                androidx.compose.foundation.gestures.LNd998w r5 = androidx.compose.foundation.gestures.LNd998w.this
                r6 = 0
                r1.<init>(r5, r6)
                r7.label = r2
                java.lang.Object r8 = r8.zDWsfFRp(r3, r1, r7)
                if (r8 != r0) goto L78
            L77:
                return r0
            L78:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.LNd998w.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ long J$0;
            Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.J$0 = ((fxz8mb.LksRT6) obj).yxejkub();
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m69invokesFctU(((fxz8mb.LksRT6) obj).yxejkub(), (Continuation) obj2);
            }

            /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
            public final Object m69invokesFctU(long j10, Continuation<? super fxz8mb.LksRT6> continuation) {
                return ((MY3jR) create(fxz8mb.LksRT6.aXYSYCVY(j10), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                LNd998w lNd998w;
                long j10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 == 1) {
                        j10 = this.J$0;
                        lNd998w = (LNd998w) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException(jGfEYZZVjlBl.jeQleTz);
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    long j11 = this.J$0;
                    LNd998w lNd998w2 = this.this$0;
                    N1vNRFSd n1vNRFSd = lNd998w2.c7YX1WU9;
                    float fBxY7oY = this.this$0.bxY7oY(j11);
                    this.L$0 = lNd998w2;
                    this.J$0 = j11;
                    this.label = 1;
                    Object objFk0tr = n1vNRFSd.fk0tr(fBxY7oY, this);
                    if (objFk0tr == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lNd998w = lNd998w2;
                    obj = objFk0tr;
                    j10 = j11;
                }
                long jCC1u7 = lNd998w.cC1u7(((Number) obj).floatValue());
                float fEImdmIyv = this.this$0.c7YX1WU9.eImdmIyv();
                float fZDWsfFRp = this.this$0.c7YX1WU9.uTIfLNK0().zDWsfFRp();
                if (fEImdmIyv >= this.this$0.c7YX1WU9.uTIfLNK0().osx7Pl0E() || fEImdmIyv <= fZDWsfFRp) {
                    j10 = jCC1u7;
                }
                return fxz8mb.LksRT6.aXYSYCVY(j10);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0335MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.AAnYcst $$this$anchoredDrag;
            final /* synthetic */ LNd998w this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0336MY3jR extends Lambda implements Function1 {
                final /* synthetic */ androidx.compose.foundation.gestures.AAnYcst $$this$anchoredDrag;
                final /* synthetic */ LNd998w this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0336MY3jR(LNd998w lNd998w, androidx.compose.foundation.gestures.AAnYcst aAnYcst) {
                    super(1);
                    this.this$0 = lNd998w;
                    this.$$this$anchoredDrag = aAnYcst;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return fu36n3.W7Cnq5.zDWsfFRp(m70invokeMKHz9U(((fu36n3.W7Cnq5) obj).bsO5Vo()));
                }

                /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
                public final long m70invokeMKHz9U(long j10) {
                    float fC1pvtY = this.this$0.c7YX1WU9.c1pvtY(this.this$0.vvJ24K(j10));
                    LNd998w lNd998w = this.this$0;
                    long jEeLOeo0r = lNd998w.eeLOeo0r(fC1pvtY - lNd998w.c7YX1WU9.eImdmIyv());
                    androidx.compose.foundation.gestures.AAnYcst.aXYSYCVY(this.$$this$anchoredDrag, fC1pvtY, 0.0f, 2, null);
                    return jEeLOeo0r;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0335MY3jR(LNd998w lNd998w, androidx.compose.foundation.gestures.AAnYcst aAnYcst) {
                super(1);
                this.this$0 = lNd998w;
                this.$$this$anchoredDrag = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.AAnYcst) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.AAnYcst aAnYcst) {
                if (this.this$0.egwiL != null) {
                    TPlO3 tPlO3 = this.this$0.egwiL;
                    Intrinsics.checkNotNull(tPlO3);
                    tPlO3.eLbhX59K(this.this$0.qIyFhFZs(aAnYcst.eszJ2B0a()), androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY(), new C0336MY3jR(this.this$0, this.$$this$anchoredDrag));
                } else {
                    androidx.compose.foundation.gestures.AAnYcst aAnYcst2 = this.$$this$anchoredDrag;
                    N1vNRFSd n1vNRFSd = this.this$0.c7YX1WU9;
                    LNd998w lNd998w = this.this$0;
                    androidx.compose.foundation.gestures.AAnYcst.aXYSYCVY(aAnYcst2, n1vNRFSd.c1pvtY(lNd998w.vvJ24K(lNd998w.qIyFhFZs(aAnYcst.eszJ2B0a()))), 0.0f, 2, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super Function1<? super U080F.AAnYcst, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$forEachDelta = function2;
            this.this$0 = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(androidx.compose.foundation.gestures.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$forEachDelta, this.this$0, continuation);
            mY3jR.L$0 = aAnYcst;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.AAnYcst aAnYcst = (androidx.compose.foundation.gestures.AAnYcst) this.L$0;
                Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> function2 = this.$forEachDelta;
                C0335MY3jR c0335MY3jR = new C0335MY3jR(this.this$0, aAnYcst);
                this.label = 1;
                if (function2.invoke(c0335MY3jR, this) == coroutine_suspended) {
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

    public LNd998w(N1vNRFSd n1vNRFSd, AliKj1I aliKj1I, boolean z10, Boolean bool, androidx.compose.foundation.interaction.VVpVRy vVpVRy, TPlO3 tPlO3, boolean z11) {
        super(RFQ3AA8.eszJ2B0a, z10, vVpVRy, aliKj1I);
        this.c7YX1WU9 = n1vNRFSd;
        this.unpHX = aliKj1I;
        this.jac3rpKK = bool;
        this.egwiL = tPlO3;
        this.hPPIn = z11;
    }

    public final void ahGz5t(N1vNRFSd n1vNRFSd, AliKj1I aliKj1I, boolean z10, Boolean bool, androidx.compose.foundation.interaction.VVpVRy vVpVRy, TPlO3 tPlO3, boolean z11) {
        boolean z12;
        boolean z13 = true;
        if (Intrinsics.areEqual(this.c7YX1WU9, n1vNRFSd)) {
            z12 = false;
        } else {
            this.c7YX1WU9 = n1vNRFSd;
            z12 = true;
        }
        if (this.unpHX != aliKj1I) {
            this.unpHX = aliKj1I;
            z12 = true;
        }
        if (Intrinsics.areEqual(this.jac3rpKK, bool)) {
            z13 = z12;
        } else {
            this.jac3rpKK = bool;
        }
        this.hPPIn = z11;
        this.egwiL = tPlO3;
        Gyx10a.mam7B(this, null, z10, vVpVRy, aliKj1I, z13, 1, null);
    }

    public final float bxY7oY(long j10) {
        return this.unpHX == AliKj1I.Vertical ? fxz8mb.LksRT6.rjljd6i(j10) : fxz8mb.LksRT6.oZ7qYn(j10);
    }

    public final long cC1u7(float f10) {
        AliKj1I aliKj1I = this.unpHX;
        float f11 = aliKj1I == AliKj1I.Horizontal ? f10 : 0.0f;
        if (aliKj1I != AliKj1I.Vertical) {
            f10 = 0.0f;
        }
        return fxz8mb.RkdvoZ.eszJ2B0a(f11, f10);
    }

    public final long eeLOeo0r(float f10) {
        AliKj1I aliKj1I = this.unpHX;
        float f11 = aliKj1I == AliKj1I.Horizontal ? f10 : 0.0f;
        if (aliKj1I != AliKj1I.Vertical) {
            f10 = 0.0f;
        }
        return fu36n3.GU39Hcg.eszJ2B0a(f11, f10);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public boolean m9CVKvQy() {
        return this.hPPIn;
    }

    public final long mVyDwN(long j10) {
        return fxz8mb.LksRT6.uTIfLNK0(j10, p9kPGd() ? -1.0f : 1.0f);
    }

    public final boolean p9kPGd() {
        Boolean bool = this.jac3rpKK;
        if (bool == null) {
            return androidx.compose.ui.node.Lx1jI.q1ORKN(this) == fxz8mb.AXWzg4r.Rtl && this.unpHX == AliKj1I.Horizontal;
        }
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void pOWyalWZ(long j10) {
        if (aaT6EaG()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new AAnYcst(j10, null), 3, null);
        }
    }

    public final long qIyFhFZs(long j10) {
        return fu36n3.W7Cnq5.rtsRj(j10, p9kPGd() ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public Object roOlr(Function2 function2, Continuation continuation) {
        Object objZPJpxWz = N1vNRFSd.zPJpxWz(this.c7YX1WU9, null, new MY3jR(function2, this, null), continuation, 1, null);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    public final float vvJ24K(long j10) {
        return this.unpHX == AliKj1I.Vertical ? fu36n3.W7Cnq5.uYRSwDm(j10) : fu36n3.W7Cnq5.uTIfLNK0(j10);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void rjEcYLh(long j10) {
    }
}
