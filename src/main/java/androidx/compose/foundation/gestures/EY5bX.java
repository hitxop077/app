package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.PNhZ1c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $animationSpec;
        final /* synthetic */ Ref.FloatRef $previousValue;
        final /* synthetic */ float $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ Qq2TyU2J $$this$scroll;
            final /* synthetic */ Ref.FloatRef $previousValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.FloatRef floatRef, Qq2TyU2J qq2TyU2J) {
                super(2);
                this.$previousValue = floatRef;
                this.$$this$scroll = qq2TyU2J;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10, float f11) {
                Ref.FloatRef floatRef = this.$previousValue;
                float f12 = floatRef.element;
                floatRef.element = f12 + this.$$this$scroll.eszJ2B0a(f10 - f12);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, androidx.compose.animation.core.HicDZW hicDZW, Ref.FloatRef floatRef, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$value = f10;
            this.$animationSpec = hicDZW;
            this.$previousValue = floatRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$value, this.$animationSpec, this.$previousValue, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = (Qq2TyU2J) this.L$0;
                float f10 = this.$value;
                androidx.compose.animation.core.HicDZW hicDZW = this.$animationSpec;
                MY3jR mY3jR = new MY3jR(this.$previousValue, qq2TyU2J);
                this.label = 1;
                if (PNhZ1c.ivfTYNl(0.0f, f10, 0.0f, hicDZW, mY3jR, this, 4, null) == coroutine_suspended) {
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.FloatRef $consumed;
        final /* synthetic */ float $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Ref.FloatRef floatRef, float f10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$consumed = floatRef;
            this.$value = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$consumed, this.$value, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) this.L$0;
            this.$consumed.element = qq2TyU2J.eszJ2B0a(this.$value);
            return Unit.INSTANCE;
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
            return EY5bX.eszJ2B0a(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EY5bX.eLbhX59K(null, 0.0f, this);
        }
    }

    public static /* synthetic */ Object aXYSYCVY(UvR31Td uvR31Td, float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            hicDZW = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        }
        return eszJ2B0a(uvR31Td, f10, hicDZW, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object eLbhX59K(UvR31Td uvR31Td, float f10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Ref.FloatRef floatRef;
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
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object obj = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            LNd998w lNd998w = new LNd998w(floatRef2, f10, null);
            rfq3aa9.L$0 = floatRef2;
            rfq3aa9.label = 1;
            if (UvR31Td.zDWsfFRp(uvR31Td, null, lNd998w, rfq3aa9, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) rfq3aa9.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(floatRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object eszJ2B0a(UvR31Td uvR31Td, float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation continuation) {
        MY3jR mY3jR;
        Ref.FloatRef floatRef;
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
        MY3jR mY3jR2 = mY3jR;
        Object obj = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            AAnYcst aAnYcst = new AAnYcst(f10, hicDZW, floatRef2, null);
            mY3jR2.L$0 = floatRef2;
            mY3jR2.label = 1;
            if (UvR31Td.zDWsfFRp(uvR31Td, null, aAnYcst, mY3jR2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) mY3jR2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxFloat(floatRef.element);
    }
}
