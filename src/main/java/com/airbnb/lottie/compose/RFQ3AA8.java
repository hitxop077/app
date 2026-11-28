package com.airbnb.lottie.compose;

import androidx.compose.animation.core.UjGBKKw;
import androidx.compose.foundation.VX4rr;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.FtRxP0tp;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.F2eIDhA8;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements com.airbnb.lottie.compose.AAnYcst {
    public final QwG7ExJ bBHqyf;
    public final VX4rr cOkM2;
    public final FjjWA4N ca3iT;
    public final FjjWA4N dNE3s;
    public final FjjWA4N fdmP9GD;
    public final FjjWA4N gmzPK;
    public final FjjWA4N i2VlO;
    public final FjjWA4N njNibPNp;
    public final QwG7ExJ pz7TsV;
    public final FjjWA4N vo5p9AUA;
    public final FjjWA4N vskcqLTQ;
    public final FjjWA4N xINpNt2d;
    public final QwG7ExJ xnFvJEz;
    public final FjjWA4N zYD7SXW6;
    public final FjjWA4N zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ int $iterations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10) {
            super(1);
            this.$iterations = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }

        public final Boolean invoke(long j10) {
            return Boolean.valueOf(RFQ3AA8.this.hOK23P5(this.$iterations, j10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            float f10 = 0.0f;
            if (RFQ3AA8.this.jAM6dcNA() != null) {
                if (RFQ3AA8.this.uYRSwDm() < 0.0f) {
                    RFQ3AA8.this.eTQUrp();
                } else {
                    RFQ3AA8.this.eTQUrp();
                    f10 = 1.0f;
                }
            }
            return Float.valueOf(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ HicDZW $cancellationBehavior;
        final /* synthetic */ JQAVH $clipSpec;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ boolean $continueFromPreviousAnimate;
        final /* synthetic */ float $initialProgress;
        final /* synthetic */ int $iteration;
        final /* synthetic */ int $iterations;
        final /* synthetic */ boolean $reverseOnRepeat;
        final /* synthetic */ float $speed;
        final /* synthetic */ boolean $useCompositionFrameRate;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[HicDZW.values().length];
                try {
                    iArr[HicDZW.OnIterationFinish.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HicDZW.Immediately.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.compose.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0826MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ HicDZW $cancellationBehavior;
            final /* synthetic */ int $iteration;
            final /* synthetic */ int $iterations;
            final /* synthetic */ IDClkQ0 $parentJob;
            int label;
            final /* synthetic */ RFQ3AA8 this$0;

            /* JADX INFO: renamed from: com.airbnb.lottie.compose.RFQ3AA8$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0827MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[HicDZW.values().length];
                    try {
                        iArr[HicDZW.OnIterationFinish.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0826MY3jR(HicDZW hicDZW, IDClkQ0 iDClkQ0, int i10, int i11, RFQ3AA8 rfq3aa8, Continuation<? super C0826MY3jR> continuation) {
                super(2, continuation);
                this.$cancellationBehavior = hicDZW;
                this.$parentJob = iDClkQ0;
                this.$iterations = i10;
                this.$iteration = i11;
                this.this$0 = rfq3aa8;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0826MY3jR(this.$cancellationBehavior, this.$parentJob, this.$iterations, this.$iteration, this.this$0, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0026  */
            /* JADX WARN: Code duplicated, block: B:15:0x0034 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:18:0x0040 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:21:0x0049  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003e -> B:19:0x0041). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0049
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                /*
                    r3 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r3.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r4)
                    goto L41
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L17:
                    kotlin.ResultKt.throwOnFailure(r4)
                L1a:
                    com.airbnb.lottie.compose.HicDZW r4 = r3.$cancellationBehavior
                    int[] r1 = com.airbnb.lottie.compose.RFQ3AA8.MY3jR.C0826MY3jR.C0827MY3jR.eszJ2B0a
                    int r4 = r4.ordinal()
                    r4 = r1[r4]
                    if (r4 != r2) goto L34
                    kotlinx.coroutines.IDClkQ0 r4 = r3.$parentJob
                    boolean r4 = r4.isActive()
                    if (r4 == 0) goto L31
                    int r4 = r3.$iterations
                    goto L36
                L31:
                    int r4 = r3.$iteration
                    goto L36
                L34:
                    int r4 = r3.$iterations
                L36:
                    com.airbnb.lottie.compose.RFQ3AA8 r1 = r3.this$0
                    r3.label = r2
                    java.lang.Object r4 = com.airbnb.lottie.compose.RFQ3AA8.q1ORKN(r1, r4, r3)
                    if (r4 != r0) goto L41
                    return r0
                L41:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r4 = r4.booleanValue()
                    if (r4 != 0) goto L1a
                    kotlin.Unit r4 = kotlin.Unit.INSTANCE
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.RFQ3AA8.MY3jR.C0826MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0826MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, int i11, boolean z10, float f10, JQAVH jqavh, com.airbnb.lottie.HicDZW hicDZW, float f11, boolean z11, boolean z12, HicDZW hicDZW2, Continuation<? super MY3jR> continuation) {
            super(1, continuation);
            this.$iteration = i10;
            this.$iterations = i11;
            this.$reverseOnRepeat = z10;
            this.$speed = f10;
            this.$composition = hicDZW;
            this.$initialProgress = f11;
            this.$useCompositionFrameRate = z11;
            this.$continueFromPreviousAnimate = z12;
            this.$cancellationBehavior = hicDZW2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RFQ3AA8.this.new MY3jR(this.$iteration, this.$iterations, this.$reverseOnRepeat, this.$speed, null, this.$composition, this.$initialProgress, this.$useCompositionFrameRate, this.$continueFromPreviousAnimate, this.$cancellationBehavior, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineContext coroutineContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RFQ3AA8.this.jNLC3lHE(this.$iteration);
                    RFQ3AA8.this.kOOHmYh(this.$iterations);
                    RFQ3AA8.this.dhljW(this.$reverseOnRepeat);
                    RFQ3AA8.this.pXVfQS(this.$speed);
                    RFQ3AA8.this.gOqrBax(null);
                    RFQ3AA8.this.bzHsCEa(this.$composition);
                    RFQ3AA8.this.zlPyDfl(this.$initialProgress);
                    RFQ3AA8.this.baBvqf(this.$useCompositionFrameRate);
                    if (!this.$continueFromPreviousAnimate) {
                        RFQ3AA8.this.wZvYQ(Long.MIN_VALUE);
                    }
                    if (this.$composition == null) {
                        RFQ3AA8.this.akPTh9t(false);
                        return Unit.INSTANCE;
                    }
                    if (Float.isInfinite(this.$speed)) {
                        RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                        rfq3aa8.zlPyDfl(rfq3aa8.aNB31q());
                        RFQ3AA8.this.akPTh9t(false);
                        RFQ3AA8.this.jNLC3lHE(this.$iterations);
                        return Unit.INSTANCE;
                    }
                    RFQ3AA8.this.akPTh9t(true);
                    int i11 = AAnYcst.eszJ2B0a[this.$cancellationBehavior.ordinal()];
                    if (i11 == 1) {
                        coroutineContext = F2eIDhA8.njNibPNp;
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        coroutineContext = EmptyCoroutineContext.INSTANCE;
                    }
                    C0826MY3jR c0826MY3jR = new C0826MY3jR(this.$cancellationBehavior, FtzTzIH2.yxejkub(get$context()), this.$iterations, this.$iteration, RFQ3AA8.this, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(coroutineContext, c0826MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                FtzTzIH2.uTIfLNK0(get$context());
                RFQ3AA8.this.akPTh9t(false);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                RFQ3AA8.this.akPTh9t(false);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf((RFQ3AA8.this.bsO5Vo() && RFQ3AA8.this.eImdmIyv() % 2 == 0) ? -RFQ3AA8.this.uYRSwDm() : RFQ3AA8.this.uYRSwDm());
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0828RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ int $iterations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0828RFQ3AA8(int i10) {
            super(1);
            this.$iterations = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }

        public final Boolean invoke(long j10) {
            return Boolean.valueOf(RFQ3AA8.this.hOK23P5(this.$iterations, j10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function1 {
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ int $iteration;
        final /* synthetic */ float $progress;
        final /* synthetic */ boolean $resetLastFrameNanos;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(com.airbnb.lottie.HicDZW hicDZW, float f10, int i10, boolean z10, Continuation<? super W7Cnq5> continuation) {
            super(1, continuation);
            this.$composition = hicDZW;
            this.$progress = f10;
            this.$iteration = i10;
            this.$resetLastFrameNanos = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RFQ3AA8.this.new W7Cnq5(this.$composition, this.$progress, this.$iteration, this.$resetLastFrameNanos, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8.this.bzHsCEa(this.$composition);
            RFQ3AA8.this.zlPyDfl(this.$progress);
            RFQ3AA8.this.jNLC3lHE(this.$iteration);
            RFQ3AA8.this.akPTh9t(false);
            if (this.$resetLastFrameNanos) {
                RFQ3AA8.this.wZvYQ(Long.MIN_VALUE);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        public XbU7b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(RFQ3AA8.this.eImdmIyv() == RFQ3AA8.this.uTIfLNK0() && RFQ3AA8.this.rJCQt16() == RFQ3AA8.this.aNB31q());
        }
    }

    public RFQ3AA8() {
        Boolean bool = Boolean.FALSE;
        this.njNibPNp = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.vo5p9AUA = AWBQ0Hz.ivfTYNl(1, null, 2, null);
        this.gmzPK = AWBQ0Hz.ivfTYNl(1, null, 2, null);
        this.zYD7SXW6 = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.xINpNt2d = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.fdmP9GD = AWBQ0Hz.ivfTYNl(Float.valueOf(1.0f), null, 2, null);
        this.vskcqLTQ = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.pz7TsV = SvaBAkIt.ivfTYNl(new N1vNRFSd());
        this.dNE3s = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.i2VlO = AWBQ0Hz.ivfTYNl(fValueOf, null, 2, null);
        this.zigsCJW = AWBQ0Hz.ivfTYNl(fValueOf, null, 2, null);
        this.ca3iT = AWBQ0Hz.ivfTYNl(Long.MIN_VALUE, null, 2, null);
        this.bBHqyf = SvaBAkIt.ivfTYNl(new LNd998w());
        this.xnFvJEz = SvaBAkIt.ivfTYNl(new XbU7b());
        this.cOkM2 = new VX4rr();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void baBvqf(boolean z10) {
        this.vskcqLTQ.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bzHsCEa(com.airbnb.lottie.HicDZW hicDZW) {
        this.dNE3s.setValue(hicDZW);
    }

    private void oqgjooY(float f10) {
        this.zigsCJW.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pXVfQS(float f10) {
        this.fdmP9GD.setValue(Float.valueOf(f10));
    }

    public final float aNB31q() {
        return ((Number) this.bBHqyf.getValue()).floatValue();
    }

    public final void akPTh9t(boolean z10) {
        this.njNibPNp.setValue(Boolean.valueOf(z10));
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public boolean bsO5Vo() {
        return ((Boolean) this.zYD7SXW6.getValue()).booleanValue();
    }

    public final void dhljW(boolean z10) {
        this.zYD7SXW6.setValue(Boolean.valueOf(z10));
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public int eImdmIyv() {
        return ((Number) this.vo5p9AUA.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public JQAVH eTQUrp() {
        android.support.v4.media.MY3jR.eszJ2B0a(this.xINpNt2d.getValue());
        return null;
    }

    public final float fIz14cTt() {
        return ((Number) this.pz7TsV.getValue()).floatValue();
    }

    public final void gOqrBax(JQAVH jqavh) {
        this.xINpNt2d.setValue(jqavh);
    }

    public final boolean hOK23P5(int i10, long j10) {
        com.airbnb.lottie.HicDZW hicDZWJAM6dcNA = jAM6dcNA();
        if (hicDZWJAM6dcNA == null) {
            return true;
        }
        long jSVizei = sVizei() == Long.MIN_VALUE ? 0L : j10 - sVizei();
        wZvYQ(j10);
        eTQUrp();
        eTQUrp();
        float fZDWsfFRp = ((jSVizei / ((long) 1000000)) / hicDZWJAM6dcNA.zDWsfFRp()) * fIz14cTt();
        float fM7KrVcu = fIz14cTt() < 0.0f ? 0.0f - (m7KrVcu() + fZDWsfFRp) : (m7KrVcu() + fZDWsfFRp) - 1.0f;
        if (fM7KrVcu < 0.0f) {
            zlPyDfl(RangesKt.coerceIn(m7KrVcu(), 0.0f, 1.0f) + fZDWsfFRp);
        } else {
            float f10 = 1.0f - 0.0f;
            int i11 = (int) (fM7KrVcu / f10);
            int i12 = i11 + 1;
            if (eImdmIyv() + i12 > i10) {
                zlPyDfl(aNB31q());
                jNLC3lHE(i10);
                return false;
            }
            jNLC3lHE(eImdmIyv() + i12);
            float f11 = fM7KrVcu - (i11 * f10);
            zlPyDfl(fIz14cTt() < 0.0f ? 1.0f - f11 : 0.0f + f11);
        }
        return true;
    }

    public final void htsFy(float f10) {
        this.i2VlO.setValue(Float.valueOf(f10));
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public com.airbnb.lottie.HicDZW jAM6dcNA() {
        return (com.airbnb.lottie.HicDZW) this.dNE3s.getValue();
    }

    public final void jNLC3lHE(int i10) {
        this.vo5p9AUA.setValue(Integer.valueOf(i10));
    }

    public final void kOOHmYh(int i10) {
        this.gmzPK.setValue(Integer.valueOf(i10));
    }

    public final float m7KrVcu() {
        return ((Number) this.i2VlO.getValue()).floatValue();
    }

    @Override // com.airbnb.lottie.compose.AAnYcst
    public Object mK94T(com.airbnb.lottie.HicDZW hicDZW, float f10, int i10, boolean z10, Continuation continuation) {
        Object objIvfTYNl = VX4rr.ivfTYNl(this.cOkM2, null, new W7Cnq5(hicDZW, f10, i10, z10, null), continuation, 1, null);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    @Override // com.airbnb.lottie.compose.AAnYcst
    public Object oyaOvpOs(com.airbnb.lottie.HicDZW hicDZW, int i10, int i11, boolean z10, float f10, JQAVH jqavh, float f11, boolean z11, HicDZW hicDZW2, boolean z12, boolean z13, Continuation continuation) {
        Object objIvfTYNl = VX4rr.ivfTYNl(this.cOkM2, null, new MY3jR(i10, i11, z10, f10, jqavh, hicDZW, f11, z13, z11, hicDZW2, null), continuation, 1, null);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public float rJCQt16() {
        return ((Number) this.zigsCJW.getValue()).floatValue();
    }

    public boolean rrOpSI() {
        return ((Boolean) this.vskcqLTQ.getValue()).booleanValue();
    }

    public long sVizei() {
        return ((Number) this.ca3iT.getValue()).longValue();
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public int uTIfLNK0() {
        return ((Number) this.gmzPK.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.GU39Hcg
    public float uYRSwDm() {
        return ((Number) this.fdmP9GD.getValue()).floatValue();
    }

    public final void wZvYQ(long j10) {
        this.ca3iT.setValue(Long.valueOf(j10));
    }

    public final Object ydGaB1bU(int i10, Continuation continuation) {
        return i10 == Integer.MAX_VALUE ? UjGBKKw.eszJ2B0a(new AAnYcst(i10), continuation) : FtRxP0tp.eLbhX59K(new C0828RFQ3AA8(i10), continuation);
    }

    public final float yiLiUsMh(float f10, com.airbnb.lottie.HicDZW hicDZW) {
        if (hicDZW == null) {
            return f10;
        }
        return f10 - (f10 % (1 / hicDZW.rjljd6i()));
    }

    public final void zlPyDfl(float f10) {
        htsFy(f10);
        if (rrOpSI()) {
            f10 = yiLiUsMh(f10, jAM6dcNA());
        }
        oqgjooY(f10);
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    public Float getValue() {
        return Float.valueOf(rJCQt16());
    }
}
