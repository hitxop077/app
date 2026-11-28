package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.PNhZ1c;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements H8UuVVi {
    public final androidx.compose.ui.VVpVRy aXYSYCVY;
    public int eLbhX59K;
    public androidx.compose.animation.core.RkdvoZ eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ Qq2TyU2J $this_performFling;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ VVpVRy this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0342MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Ref.FloatRef $lastValue;
            final /* synthetic */ Qq2TyU2J $this_performFling;
            final /* synthetic */ Ref.FloatRef $velocityLeft;
            final /* synthetic */ VVpVRy this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0342MY3jR(Ref.FloatRef floatRef, Qq2TyU2J qq2TyU2J, Ref.FloatRef floatRef2, VVpVRy vVpVRy) {
                super(1);
                this.$lastValue = floatRef;
                this.$this_performFling = qq2TyU2J;
                this.$velocityLeft = floatRef2;
                this.this$0 = vVpVRy;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.GU39Hcg) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
                float fFloatValue = ((Number) gU39Hcg.ivfTYNl()).floatValue() - this.$lastValue.element;
                float fEszJ2B0a = this.$this_performFling.eszJ2B0a(fFloatValue);
                this.$lastValue.element = ((Number) gU39Hcg.ivfTYNl()).floatValue();
                this.$velocityLeft.element = ((Number) gU39Hcg.osx7Pl0E()).floatValue();
                if (Math.abs(fFloatValue - fEszJ2B0a) > 0.5f) {
                    gU39Hcg.eszJ2B0a();
                }
                VVpVRy vVpVRy = this.this$0;
                vVpVRy.dUI84(vVpVRy.ivfTYNl() + 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, VVpVRy vVpVRy, Qq2TyU2J qq2TyU2J, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$initialVelocity = f10;
            this.this$0 = vVpVRy;
            this.$this_performFling = qq2TyU2J;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f10;
            androidx.compose.animation.core.Lx1jI lx1jI;
            Ref.FloatRef floatRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (Math.abs(this.$initialVelocity) > 1.0f) {
                    Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.element = this.$initialVelocity;
                    Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    androidx.compose.animation.core.Lx1jI lx1jIELbhX59K = androidx.compose.animation.core.Bv3FS.eLbhX59K(0.0f, this.$initialVelocity, 0L, 0L, false, 28, null);
                    try {
                        androidx.compose.animation.core.RkdvoZ rkdvoZZDWsfFRp = this.this$0.zDWsfFRp();
                        C0342MY3jR c0342MY3jR = new C0342MY3jR(floatRef3, this.$this_performFling, floatRef2, this.this$0);
                        this.L$0 = floatRef2;
                        this.L$1 = lx1jIELbhX59K;
                        this.label = 1;
                        lx1jI = lx1jIELbhX59K;
                        try {
                            if (PNhZ1c.oZ7qYn(lx1jI, rkdvoZZDWsfFRp, false, c0342MY3jR, this, 2, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            floatRef = floatRef2;
                            f10 = floatRef.element;
                        } catch (CancellationException unused) {
                            floatRef = floatRef2;
                            floatRef.element = ((Number) lx1jI.jdF33N()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        lx1jI = lx1jIELbhX59K;
                    }
                } else {
                    f10 = this.$initialVelocity;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lx1jI = (androidx.compose.animation.core.Lx1jI) this.L$1;
                floatRef = (Ref.FloatRef) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused3) {
                    floatRef.element = ((Number) lx1jI.jdF33N()).floatValue();
                }
                f10 = floatRef.element;
            }
            return Boxing.boxFloat(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Float> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VVpVRy(androidx.compose.animation.core.RkdvoZ rkdvoZ, androidx.compose.ui.VVpVRy vVpVRy) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = vVpVRy;
    }

    public final void dUI84(int i10) {
        this.eLbhX59K = i10;
    }

    @Override // androidx.compose.foundation.gestures.H8UuVVi
    public Object eszJ2B0a(Qq2TyU2J qq2TyU2J, float f10, Continuation continuation) {
        this.eLbhX59K = 0;
        return kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new MY3jR(f10, this, qq2TyU2J, null), continuation);
    }

    public final int ivfTYNl() {
        return this.eLbhX59K;
    }

    public final void osx7Pl0E(androidx.compose.animation.core.RkdvoZ rkdvoZ) {
        this.eszJ2B0a = rkdvoZ;
    }

    public final androidx.compose.animation.core.RkdvoZ zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ VVpVRy(androidx.compose.animation.core.RkdvoZ rkdvoZ, androidx.compose.ui.VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rkdvoZ, (i10 & 2) != 0 ? I1KGSb0S.ivfTYNl() : vVpVRy);
    }
}
