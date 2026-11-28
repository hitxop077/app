package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.Uax1Qkb;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final Uax1Qkb aXYSYCVY;
    public boolean dUI84;
    public final Function0 eLbhX59K;
    public final kotlinx.coroutines.QLaNltKD eszJ2B0a;
    public androidx.compose.animation.core.EY5bX ivfTYNl;
    public long jAM6dcNA;
    public final androidx.compose.animation.core.MY3jR mTWLV;
    public final FjjWA4N oZ7qYn;
    public androidx.compose.animation.core.EY5bX osx7Pl0E;
    public long q1ORKN;
    public final FjjWA4N qLLw0g;
    public final FjjWA4N rJCQt16;
    public final FjjWA4N rjljd6i;
    public long uTIfLNK0;
    public androidx.compose.ui.graphics.layer.RFQ3AA8 uYRSwDm;
    public final androidx.compose.animation.core.MY3jR yxejkub;
    public androidx.compose.animation.core.EY5bX zDWsfFRp;
    public final FjjWA4N zPJpxWz;
    public static final MY3jR rtsRj = new MY3jR(null);
    public static final int oyaOvpOs = 8;
    public static final long n84TFkA9 = fxz8mb.U080F.eszJ2B0a(IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.mTWLV;
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                this.label = 1;
                if (mY3jR.n84TFkA9(fBoxFloat, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.mTWLV;
                this.label = 1;
                if (mY3jR.bsO5Vo(this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.mTWLV;
                this.label = 1;
                if (mY3jR.bsO5Vo(this) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.graphics.layer.RFQ3AA8 $layer;
        final /* synthetic */ androidx.compose.animation.core.EY5bX $spec;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.graphics.layer.RFQ3AA8 $layer;
            final /* synthetic */ VI3TfJlk this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, VI3TfJlk vI3TfJlk) {
                super(1);
                this.$layer = rfq3aa8;
                this.this$0 = vI3TfJlk;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.MY3jR mY3jR) {
                this.$layer.d3penA(((Number) mY3jR.uYRSwDm()).floatValue());
                this.this$0.eLbhX59K.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.animation.core.EY5bX eY5bX, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$spec = eY5bX;
            this.$layer = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new LNd998w(this.$spec, this.$layer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            LNd998w lNd998w;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.mTWLV;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    androidx.compose.animation.core.EY5bX eY5bX = this.$spec;
                    MY3jR mY3jR2 = new MY3jR(this.$layer, VI3TfJlk.this);
                    this.label = 1;
                    lNd998w = this;
                    try {
                        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, eY5bX, null, mY3jR2, lNd998w, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        VI3TfJlk.this.nyeBEo(false);
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    lNd998w = this;
                    th2 = th;
                    VI3TfJlk.this.nyeBEo(false);
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    lNd998w = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    lNd998w = this;
                    VI3TfJlk.this.nyeBEo(false);
                    throw th2;
                }
            }
            VI3TfJlk.this.eTQUrp(true);
            VI3TfJlk.this.nyeBEo(false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a() {
            return VI3TfJlk.n84TFkA9;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.EY5bX $spec;
        final /* synthetic */ long $totalDelta;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ long $animationTarget;
            final /* synthetic */ VI3TfJlk this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VI3TfJlk vI3TfJlk, long j10) {
                super(1);
                this.this$0 = vI3TfJlk;
                this.$animationTarget = j10;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.MY3jR mY3jR) {
                this.this$0.egsKh(fxz8mb.SFMiYa.uTIfLNK0(((fxz8mb.SFMiYa) mY3jR.uYRSwDm()).rJCQt16(), this.$animationTarget));
                this.this$0.eLbhX59K.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.animation.core.EY5bX eY5bX, long j10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$spec = eY5bX;
            this.$totalDelta = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new N1vNRFSd(this.$spec, this.$totalDelta, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
        
            if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r12, r4, r5, null, r7, r8, 4, null) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r8 = r11
                goto Lb0
            L14:
                r8 = r11
                goto Lbb
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                java.lang.Object r1 = r11.L$0
                androidx.compose.animation.core.EY5bX r1 = (androidx.compose.animation.core.EY5bX) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                goto L6c
            L27:
                kotlin.ResultKt.throwOnFailure(r12)
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.animation.core.MY3jR r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.eLbhX59K(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r12 = r12.rJCQt16()     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 == 0) goto L45
                androidx.compose.animation.core.EY5bX r12 = r11.$spec     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r1 = r12 instanceof androidx.compose.animation.core.CuakH3s9     // Catch: java.util.concurrent.CancellationException -> L14
                if (r1 == 0) goto L3f
                androidx.compose.animation.core.CuakH3s9 r12 = (androidx.compose.animation.core.CuakH3s9) r12     // Catch: java.util.concurrent.CancellationException -> L14
                goto L43
            L3f:
                androidx.compose.animation.core.CuakH3s9 r12 = androidx.compose.foundation.lazy.layout.Gyx10a.eszJ2B0a()     // Catch: java.util.concurrent.CancellationException -> L14
            L43:
                r1 = r12
                goto L48
            L45:
                androidx.compose.animation.core.EY5bX r12 = r11.$spec     // Catch: java.util.concurrent.CancellationException -> L14
                goto L43
            L48:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.animation.core.MY3jR r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.eLbhX59K(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                boolean r12 = r12.rJCQt16()     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 != 0) goto L75
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.animation.core.MY3jR r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.eLbhX59K(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                long r4 = r11.$totalDelta     // Catch: java.util.concurrent.CancellationException -> L14
                fxz8mb.SFMiYa r4 = fxz8mb.SFMiYa.aXYSYCVY(r4)     // Catch: java.util.concurrent.CancellationException -> L14
                r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L14
                r11.label = r3     // Catch: java.util.concurrent.CancellationException -> L14
                java.lang.Object r12 = r12.n84TFkA9(r4, r11)     // Catch: java.util.concurrent.CancellationException -> L14
                if (r12 != r0) goto L6c
                r8 = r11
                goto Laf
            L6c:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                kotlin.jvm.functions.Function0 r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.aXYSYCVY(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r12.invoke()     // Catch: java.util.concurrent.CancellationException -> L14
            L75:
                r5 = r1
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.animation.core.MY3jR r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.eLbhX59K(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                java.lang.Object r12 = r12.uYRSwDm()     // Catch: java.util.concurrent.CancellationException -> L14
                fxz8mb.SFMiYa r12 = (fxz8mb.SFMiYa) r12     // Catch: java.util.concurrent.CancellationException -> L14
                long r3 = r12.rJCQt16()     // Catch: java.util.concurrent.CancellationException -> L14
                long r6 = r11.$totalDelta     // Catch: java.util.concurrent.CancellationException -> L14
                long r3 = fxz8mb.SFMiYa.uTIfLNK0(r3, r6)     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.animation.core.MY3jR r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.eLbhX59K(r12)     // Catch: java.util.concurrent.CancellationException -> L14
                r6 = r3
                fxz8mb.SFMiYa r4 = fxz8mb.SFMiYa.aXYSYCVY(r6)     // Catch: java.util.concurrent.CancellationException -> L14
                r8 = r6
                androidx.compose.foundation.lazy.layout.VI3TfJlk$N1vNRFSd$MY3jR r7 = new androidx.compose.foundation.lazy.layout.VI3TfJlk$N1vNRFSd$MY3jR     // Catch: java.util.concurrent.CancellationException -> L14
                androidx.compose.foundation.lazy.layout.VI3TfJlk r1 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> L14
                r7.<init>(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L14
                r1 = 0
                r11.L$0 = r1     // Catch: java.util.concurrent.CancellationException -> L14
                r11.label = r2     // Catch: java.util.concurrent.CancellationException -> L14
                r6 = 0
                r9 = 4
                r10 = 0
                r8 = r11
                r3 = r12
                java.lang.Object r12 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.util.concurrent.CancellationException -> Lbb
                if (r12 != r0) goto Lb0
            Laf:
                return r0
            Lb0:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> Lbb
                r0 = 0
                androidx.compose.foundation.lazy.layout.VI3TfJlk.oZ7qYn(r12, r0)     // Catch: java.util.concurrent.CancellationException -> Lbb
                androidx.compose.foundation.lazy.layout.VI3TfJlk r12 = androidx.compose.foundation.lazy.layout.VI3TfJlk.this     // Catch: java.util.concurrent.CancellationException -> Lbb
                androidx.compose.foundation.lazy.layout.VI3TfJlk.zPJpxWz(r12, r0)     // Catch: java.util.concurrent.CancellationException -> Lbb
            Lbb:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.VI3TfJlk.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.graphics.layer.RFQ3AA8 $layer;
        final /* synthetic */ boolean $shouldResetValue;
        final /* synthetic */ androidx.compose.animation.core.EY5bX $spec;
        int label;
        final /* synthetic */ VI3TfJlk this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.graphics.layer.RFQ3AA8 $layer;
            final /* synthetic */ VI3TfJlk this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, VI3TfJlk vI3TfJlk) {
                super(1);
                this.$layer = rfq3aa8;
                this.this$0 = vI3TfJlk;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.MY3jR mY3jR) {
                this.$layer.d3penA(((Number) mY3jR.uYRSwDm()).floatValue());
                this.this$0.eLbhX59K.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, VI3TfJlk vI3TfJlk, androidx.compose.animation.core.EY5bX eY5bX, androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$shouldResetValue = z10;
            this.this$0 = vI3TfJlk;
            this.$spec = eY5bX;
            this.$layer = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$shouldResetValue, this.this$0, this.$spec, this.$layer, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        
            if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r4, r5, r6, null, r8, r9, 4, null) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                r9 = r12
                goto L64
            L14:
                r0 = move-exception
                r13 = r0
                r9 = r12
                goto L72
            L18:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L20:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                goto L40
            L24:
                kotlin.ResultKt.throwOnFailure(r13)
                boolean r13 = r12.$shouldResetValue     // Catch: java.lang.Throwable -> L6f
                if (r13 == 0) goto L40
                androidx.compose.foundation.lazy.layout.VI3TfJlk r13 = r12.this$0     // Catch: java.lang.Throwable -> L14
                androidx.compose.animation.core.MY3jR r13 = androidx.compose.foundation.lazy.layout.VI3TfJlk.zDWsfFRp(r13)     // Catch: java.lang.Throwable -> L14
                r1 = 0
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)     // Catch: java.lang.Throwable -> L14
                r12.label = r4     // Catch: java.lang.Throwable -> L14
                java.lang.Object r13 = r13.n84TFkA9(r1, r12)     // Catch: java.lang.Throwable -> L14
                if (r13 != r0) goto L40
                r9 = r12
                goto L63
            L40:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r13 = r12.this$0     // Catch: java.lang.Throwable -> L6f
                androidx.compose.animation.core.MY3jR r4 = androidx.compose.foundation.lazy.layout.VI3TfJlk.zDWsfFRp(r13)     // Catch: java.lang.Throwable -> L6f
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)     // Catch: java.lang.Throwable -> L6f
                androidx.compose.animation.core.EY5bX r6 = r12.$spec     // Catch: java.lang.Throwable -> L6f
                androidx.compose.foundation.lazy.layout.VI3TfJlk$RFQ3AA8$MY3jR r8 = new androidx.compose.foundation.lazy.layout.VI3TfJlk$RFQ3AA8$MY3jR     // Catch: java.lang.Throwable -> L6f
                androidx.compose.ui.graphics.layer.RFQ3AA8 r13 = r12.$layer     // Catch: java.lang.Throwable -> L6f
                androidx.compose.foundation.lazy.layout.VI3TfJlk r1 = r12.this$0     // Catch: java.lang.Throwable -> L6f
                r8.<init>(r13, r1)     // Catch: java.lang.Throwable -> L6f
                r12.label = r3     // Catch: java.lang.Throwable -> L6f
                r7 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r13 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L6c
                if (r13 != r0) goto L64
            L63:
                return r0
            L64:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r13 = r9.this$0
                androidx.compose.foundation.lazy.layout.VI3TfJlk.ivfTYNl(r13, r2)
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            L6c:
                r0 = move-exception
            L6d:
                r13 = r0
                goto L72
            L6f:
                r0 = move-exception
                r9 = r12
                goto L6d
            L72:
                androidx.compose.foundation.lazy.layout.VI3TfJlk r0 = r9.this$0
                androidx.compose.foundation.lazy.layout.VI3TfJlk.ivfTYNl(r0, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.VI3TfJlk.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.yxejkub;
                this.label = 1;
                if (mY3jR.bsO5Vo(this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VI3TfJlk.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = VI3TfJlk.this.yxejkub;
                fxz8mb.SFMiYa sFMiYaAXYSYCVY = fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a());
                this.label = 1;
                if (mY3jR.n84TFkA9(sFMiYaAXYSYCVY, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VI3TfJlk.this.egsKh(fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a());
            VI3TfJlk.this.z3luKc(false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VI3TfJlk(kotlinx.coroutines.QLaNltKD qLaNltKD, Uax1Qkb uax1Qkb, Function0 function0) {
        this.eszJ2B0a = qLaNltKD;
        this.aXYSYCVY = uax1Qkb;
        this.eLbhX59K = function0;
        Boolean bool = Boolean.FALSE;
        this.oZ7qYn = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.rjljd6i = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.zPJpxWz = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.qLLw0g = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        long j10 = n84TFkA9;
        this.q1ORKN = j10;
        fxz8mb.SFMiYa.MY3jR mY3jR = fxz8mb.SFMiYa.aXYSYCVY;
        this.uTIfLNK0 = mY3jR.eszJ2B0a();
        this.uYRSwDm = uax1Qkb != null ? uax1Qkb.eszJ2B0a() : null;
        String str = null;
        this.yxejkub = new androidx.compose.animation.core.MY3jR(fxz8mb.SFMiYa.aXYSYCVY(mY3jR.eszJ2B0a()), androidx.compose.animation.core.FjjWA4N.dUI84(mY3jR), null, str, 12, null);
        this.mTWLV = new androidx.compose.animation.core.MY3jR(Float.valueOf(1.0f), androidx.compose.animation.core.FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), str, null, 12, null);
        this.rJCQt16 = AWBQ0Hz.ivfTYNl(fxz8mb.SFMiYa.aXYSYCVY(mY3jR.eszJ2B0a()), null, 2, null);
        this.jAM6dcNA = j10;
    }

    public final boolean bsO5Vo() {
        return ((Boolean) this.zPJpxWz.getValue()).booleanValue();
    }

    public final boolean c1pvtY() {
        return this.dUI84;
    }

    public final void ceTXybVl(androidx.compose.animation.core.EY5bX eY5bX) {
        this.ivfTYNl = eY5bX;
    }

    public final void d3penA(long j10) {
        this.q1ORKN = j10;
    }

    public final void eImdmIyv() {
        Uax1Qkb uax1Qkb;
        if (sMxPLer()) {
            z3luKc(false);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new W7Cnq5(null), 3, null);
        }
        if (oyaOvpOs()) {
            mK94T(false);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new GU39Hcg(null), 3, null);
        }
        if (bsO5Vo()) {
            nyeBEo(false);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new HicDZW(null), 3, null);
        }
        this.dUI84 = false;
        egsKh(fxz8mb.SFMiYa.aXYSYCVY.eszJ2B0a());
        this.q1ORKN = n84TFkA9;
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.uYRSwDm;
        if (rfq3aa8 != null && (uax1Qkb = this.aXYSYCVY) != null) {
            uax1Qkb.aXYSYCVY(rfq3aa8);
        }
        this.uYRSwDm = null;
        this.zDWsfFRp = null;
        this.osx7Pl0E = null;
        this.ivfTYNl = null;
    }

    public final void eTQUrp(boolean z10) {
        this.qLLw0g.setValue(Boolean.valueOf(z10));
    }

    public final void egsKh(long j10) {
        this.rJCQt16.setValue(fxz8mb.SFMiYa.aXYSYCVY(j10));
    }

    public final void fk0tr(long j10) {
        this.jAM6dcNA = j10;
    }

    public final void gA0EO(long j10) {
        this.uTIfLNK0 = j10;
    }

    public final long jAM6dcNA() {
        return ((fxz8mb.SFMiYa) this.rJCQt16.getValue()).rJCQt16();
    }

    public final void jdF33N(androidx.compose.animation.core.EY5bX eY5bX) {
        this.osx7Pl0E = eY5bX;
    }

    public final void mK94T(boolean z10) {
        this.rjljd6i.setValue(Boolean.valueOf(z10));
    }

    public final androidx.compose.ui.graphics.layer.RFQ3AA8 mTWLV() {
        return this.uYRSwDm;
    }

    public final boolean n84TFkA9() {
        return ((Boolean) this.qLLw0g.getValue()).booleanValue();
    }

    public final void nyeBEo(boolean z10) {
        this.zPJpxWz.setValue(Boolean.valueOf(z10));
    }

    public final boolean oyaOvpOs() {
        return ((Boolean) this.rjljd6i.getValue()).booleanValue();
    }

    public final void q1ORKN() {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.uYRSwDm;
        androidx.compose.animation.core.EY5bX eY5bX = this.osx7Pl0E;
        if (rfq3aa8 == null || bsO5Vo() || eY5bX == null) {
            return;
        }
        nyeBEo(true);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new LNd998w(eY5bX, rfq3aa8, null), 3, null);
    }

    public final void qLLw0g() {
        androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8 = this.uYRSwDm;
        androidx.compose.animation.core.EY5bX eY5bX = this.zDWsfFRp;
        if (oyaOvpOs() || eY5bX == null || rfq3aa8 == null) {
            if (bsO5Vo()) {
                if (rfq3aa8 != null) {
                    rfq3aa8.d3penA(1.0f);
                }
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new AAnYcst(null), 3, null);
                return;
            }
            return;
        }
        mK94T(true);
        boolean zBsO5Vo = bsO5Vo();
        boolean z10 = !zBsO5Vo;
        if (!zBsO5Vo) {
            rfq3aa8.d3penA(0.0f);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new RFQ3AA8(z10, this, eY5bX, rfq3aa8, null), 3, null);
    }

    public final long rJCQt16() {
        return this.jAM6dcNA;
    }

    public final long rtsRj() {
        return this.q1ORKN;
    }

    public final boolean sMxPLer() {
        return ((Boolean) this.oZ7qYn.getValue()).booleanValue();
    }

    public final void uTIfLNK0(long j10, boolean z10) {
        androidx.compose.animation.core.EY5bX eY5bX = this.ivfTYNl;
        if (eY5bX == null) {
            return;
        }
        long jUTIfLNK0 = fxz8mb.SFMiYa.uTIfLNK0(jAM6dcNA(), j10);
        egsKh(jUTIfLNK0);
        z3luKc(true);
        this.dUI84 = z10;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new N1vNRFSd(eY5bX, jUTIfLNK0, null), 3, null);
    }

    public final void uYRSwDm() {
        if (sMxPLer()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new XbU7b(null), 3, null);
        }
    }

    public final void wtGiK9b(androidx.compose.animation.core.EY5bX eY5bX) {
        this.zDWsfFRp = eY5bX;
    }

    public final long yxejkub() {
        return this.uTIfLNK0;
    }

    public final void z3luKc(boolean z10) {
        this.oZ7qYn.setValue(Boolean.valueOf(z10));
    }
}
