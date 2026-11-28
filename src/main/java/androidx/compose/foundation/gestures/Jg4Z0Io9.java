package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ZQB7k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 extends Gyx10a {
    public XR9Xco c7YX1WU9;
    public Function3 egwiL;
    public Function3 hPPIn;
    public boolean jac3rpKK;
    public boolean tEbMphw;
    public AliKj1I unpHX;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $startedPosition;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$startedPosition = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = Jg4Z0Io9.this.new AAnYcst(this.$startedPosition, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function3 function3 = Jg4Z0Io9.this.egwiL;
                fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(this.$startedPosition);
                this.label = 1;
                if (function3.invoke(qLaNltKD, w7Cnq5ZDWsfFRp, this) == coroutine_suspended) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ Jg4Z0Io9 this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Jg4Z0Io9$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0334MY3jR extends Lambda implements Function1 {
            final /* synthetic */ NUIvmoc $$this$drag;
            final /* synthetic */ Jg4Z0Io9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0334MY3jR(NUIvmoc nUIvmoc, Jg4Z0Io9 jg4Z0Io9) {
                super(1);
                this.$$this$drag = nUIvmoc;
                this.this$0 = jg4Z0Io9;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U080F.AAnYcst) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(U080F.AAnYcst aAnYcst) {
                this.$$this$drag.eszJ2B0a(JmXmcSi.rjljd6i(this.this$0.l7N8t(aAnYcst.eszJ2B0a()), this.this$0.unpHX));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super Function1<? super U080F.AAnYcst, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, Jg4Z0Io9 jg4Z0Io9, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$forEachDelta = function2;
            this.this$0 = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$forEachDelta, this.this$0, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NUIvmoc nUIvmoc, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(nUIvmoc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc nUIvmoc = (NUIvmoc) this.L$0;
                Function2<Function1<? super U080F.AAnYcst, Unit>, Continuation<? super Unit>, Object> function2 = this.$forEachDelta;
                C0334MY3jR c0334MY3jR = new C0334MY3jR(nUIvmoc, this.this$0);
                this.label = 1;
                if (function2.invoke(c0334MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $velocity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$velocity = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = Jg4Z0Io9.this.new RFQ3AA8(this.$velocity, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function3 function3 = Jg4Z0Io9.this.hPPIn;
                Float fBoxFloat = Boxing.boxFloat(JmXmcSi.zPJpxWz(Jg4Z0Io9.this.sgsBv(this.$velocity), Jg4Z0Io9.this.unpHX));
                this.label = 1;
                if (function3.invoke(qLaNltKD, fBoxFloat, this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Jg4Z0Io9(XR9Xco xR9Xco, Function1 function1, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11, Function3 function3, Function3 function4, boolean z12) {
        super(function1, z10, vVpVRy, aliKj1I);
        this.c7YX1WU9 = xR9Xco;
        this.unpHX = aliKj1I;
        this.jac3rpKK = z11;
        this.egwiL = function3;
        this.hPPIn = function4;
        this.tEbMphw = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long l7N8t(long j10) {
        return fu36n3.W7Cnq5.rtsRj(j10, this.tEbMphw ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long sgsBv(long j10) {
        return fxz8mb.LksRT6.uTIfLNK0(j10, this.tEbMphw ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public boolean m9CVKvQy() {
        return this.jac3rpKK;
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void pOWyalWZ(long j10) {
        if (!aaT6EaG() || Intrinsics.areEqual(this.hPPIn, JmXmcSi.aXYSYCVY)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new RFQ3AA8(j10, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public void rjEcYLh(long j10) {
        if (!aaT6EaG() || Intrinsics.areEqual(this.egwiL, JmXmcSi.eszJ2B0a)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new AAnYcst(j10, null), 3, null);
    }

    @Override // androidx.compose.foundation.gestures.Gyx10a
    public Object roOlr(Function2 function2, Continuation continuation) {
        Object objAXYSYCVY = this.c7YX1WU9.aXYSYCVY(ZQB7k.UserInput, new MY3jR(function2, this, null), continuation);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public final void um2Aw(XR9Xco xR9Xco, Function1 function1, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11, Function3 function3, Function3 function4, boolean z12) {
        boolean z13;
        boolean z14 = true;
        if (Intrinsics.areEqual(this.c7YX1WU9, xR9Xco)) {
            z13 = false;
        } else {
            this.c7YX1WU9 = xR9Xco;
            z13 = true;
        }
        if (this.unpHX != aliKj1I) {
            this.unpHX = aliKj1I;
            z13 = true;
        }
        if (this.tEbMphw != z12) {
            this.tEbMphw = z12;
        } else {
            z14 = z13;
        }
        this.egwiL = function3;
        this.hPPIn = function4;
        this.jac3rpKK = z11;
        c8t6q(function1, z10, vVpVRy, aliKj1I, z14);
    }
}
