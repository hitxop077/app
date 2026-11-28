package androidx.compose.material.ripple;

import androidx.compose.animation.core.AjKBk;
import androidx.compose.animation.core.ZKBAd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.LzHtV;
import easypay.manager.Constants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public final float aXYSYCVY;
    public final androidx.compose.animation.core.MY3jR dUI84;
    public final boolean eLbhX59K;
    public fu36n3.W7Cnq5 eszJ2B0a;
    public fu36n3.W7Cnq5 ivfTYNl;
    public final androidx.compose.animation.core.MY3jR oZ7qYn;
    public final androidx.compose.animation.core.MY3jR osx7Pl0E;
    public final FjjWA4N qLLw0g;
    public final H8UuVVi rjljd6i;
    public Float zDWsfFRp;
    public final FjjWA4N zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0457AAnYcst extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0457AAnYcst(GU39Hcg gU39Hcg, Continuation<? super C0457AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0457AAnYcst(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.this$0.dUI84;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.EASY_PAY_GENERIC_CALLBACK, 0, ZKBAd.zDWsfFRp(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0457AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.this$0.osx7Pl0E;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(75, 0, ZKBAd.ivfTYNl(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(GU39Hcg gU39Hcg, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.this$0.oZ7qYn;
                    Float fBoxFloat = Boxing.boxFloat(1.0f);
                    AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.EASY_PAY_GENERIC_CALLBACK, 0, ZKBAd.ivfTYNl(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = GU39Hcg.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(GU39Hcg.this, null), 3, null);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C0457AAnYcst(GU39Hcg.this, null), 3, null);
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new RFQ3AA8(GU39Hcg.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return GU39Hcg.this.zDWsfFRp(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.this$0.osx7Pl0E;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, 0, ZKBAd.ivfTYNl(), 2, null);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, ajKBkUYRSwDm, null, null, this, 12, null) == coroutine_suspended) {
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
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = GU39Hcg.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, null, null, new MY3jR(GU39Hcg.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ GU39Hcg(fu36n3.W7Cnq5 w7Cnq5, float f10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(w7Cnq5, f10, z10);
    }

    public final Object dUI84(Continuation continuation) {
        Object objDUI84 = YcaGN.dUI84(new RFQ3AA8(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void ivfTYNl(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, long j10) {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = Float.valueOf(HicDZW.aXYSYCVY(xbU7b.eszJ2B0a()));
        }
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = fu36n3.W7Cnq5.zDWsfFRp(xbU7b.gGesuy64());
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = fu36n3.W7Cnq5.zDWsfFRp(fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) / 2.0f, fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a()) / 2.0f));
        }
        float fFloatValue = (!rjljd6i() || zPJpxWz()) ? ((Number) this.osx7Pl0E.uYRSwDm()).floatValue() : 1.0f;
        Float f10 = this.zDWsfFRp;
        Intrinsics.checkNotNull(f10);
        float fAXYSYCVY = bz1me5.AAnYcst.aXYSYCVY(f10.floatValue(), this.aXYSYCVY, ((Number) this.dUI84.uYRSwDm()).floatValue());
        fu36n3.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        Intrinsics.checkNotNull(w7Cnq5);
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(w7Cnq5.bsO5Vo());
        fu36n3.W7Cnq5 w7Cnq6 = this.ivfTYNl;
        Intrinsics.checkNotNull(w7Cnq6);
        float fAXYSYCVY2 = bz1me5.AAnYcst.aXYSYCVY(fUTIfLNK0, fu36n3.W7Cnq5.uTIfLNK0(w7Cnq6.bsO5Vo()), ((Number) this.oZ7qYn.uYRSwDm()).floatValue());
        fu36n3.W7Cnq5 w7Cnq7 = this.eszJ2B0a;
        Intrinsics.checkNotNull(w7Cnq7);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(w7Cnq7.bsO5Vo());
        fu36n3.W7Cnq5 w7Cnq8 = this.ivfTYNl;
        Intrinsics.checkNotNull(w7Cnq8);
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(fAXYSYCVY2, bz1me5.AAnYcst.aXYSYCVY(fUYRSwDm, fu36n3.W7Cnq5.uYRSwDm(w7Cnq8.bsO5Vo()), ((Number) this.oZ7qYn.uYRSwDm()).floatValue()));
        long jUTIfLNK0 = ANa7XE.uTIfLNK0(j10, ANa7XE.mTWLV(j10) * fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.eLbhX59K) {
            androidx.compose.ui.graphics.drawscope.XbU7b.oZuW0(xbU7b, jUTIfLNK0, fAXYSYCVY, jEszJ2B0a, 0.0f, null, null, 0, 120, null);
            return;
        }
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a());
        float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
        int iAXYSYCVY = LzHtV.eszJ2B0a.aXYSYCVY();
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
        long jEszJ2B0a2 = lNd998wOG3PNj.eszJ2B0a();
        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
        try {
            lNd998wOG3PNj.dUI84().aXYSYCVY(0.0f, 0.0f, fRjljd6i, fDUI84, iAXYSYCVY);
            androidx.compose.ui.graphics.drawscope.XbU7b.oZuW0(xbU7b, jUTIfLNK0, fAXYSYCVY, jEszJ2B0a, 0.0f, null, null, 0, 120, null);
        } finally {
            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a2);
        }
    }

    public final void oZ7qYn() {
        qLLw0g(true);
        this.rjljd6i.uYRSwDm(Unit.INSTANCE);
    }

    public final Object osx7Pl0E(Continuation continuation) {
        Object objDUI84 = YcaGN.dUI84(new AAnYcst(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void q1ORKN(boolean z10) {
        this.zPJpxWz.setValue(Boolean.valueOf(z10));
    }

    public final void qLLw0g(boolean z10) {
        this.qLLw0g.setValue(Boolean.valueOf(z10));
    }

    public final boolean rjljd6i() {
        return ((Boolean) this.qLLw0g.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (r2.dUI84(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zDWsfFRp(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.material.ripple.GU39Hcg.MY3jR
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material.ripple.GU39Hcg$MY3jR r0 = (androidx.compose.material.ripple.GU39Hcg.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material.ripple.GU39Hcg$MY3jR r0 = new androidx.compose.material.ripple.GU39Hcg$MY3jR
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r7)
            goto L72
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.GU39Hcg r2 = (androidx.compose.material.ripple.GU39Hcg) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L66
        L3f:
            java.lang.Object r2 = r0.L$0
            androidx.compose.material.ripple.GU39Hcg r2 = (androidx.compose.material.ripple.GU39Hcg) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L47:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r6.osx7Pl0E(r0)
            if (r7 != r1) goto L55
            goto L71
        L55:
            r2 = r6
        L56:
            r2.q1ORKN(r5)
            kotlinx.coroutines.H8UuVVi r7 = r2.rjljd6i
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.rjljd6i(r0)
            if (r7 != r1) goto L66
            goto L71
        L66:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = r2.dUI84(r0)
            if (r7 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.GU39Hcg.zDWsfFRp(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean zPJpxWz() {
        return ((Boolean) this.zPJpxWz.getValue()).booleanValue();
    }

    public GU39Hcg(fu36n3.W7Cnq5 w7Cnq5, float f10, boolean z10) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = f10;
        this.eLbhX59K = z10;
        this.osx7Pl0E = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.dUI84 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.oZ7qYn = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
        this.rjljd6i = RkdvoZ.eszJ2B0a(null);
        Boolean bool = Boolean.FALSE;
        this.zPJpxWz = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.qLLw0g = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }
}
