package androidx.compose.foundation.gestures;

import androidx.compose.foundation.VX4rr;
import androidx.compose.foundation.ZQB7k;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa implements UvR31Td {
    public final Qq2TyU2J aXYSYCVY = new AAnYcst();
    public final VX4rr eLbhX59K = new VX4rr();
    public final Function1 eszJ2B0a;
    public final FjjWA4N ivfTYNl;
    public final FjjWA4N osx7Pl0E;
    public final FjjWA4N zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Qq2TyU2J {
        public AAnYcst() {
        }

        @Override // androidx.compose.foundation.gestures.Qq2TyU2J
        public float eszJ2B0a(float f10) {
            if (Float.isNaN(f10)) {
                return 0.0f;
            }
            float fFloatValue = ((Number) SFMiYa.this.q1ORKN().invoke(Float.valueOf(f10))).floatValue();
            SFMiYa.this.ivfTYNl.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            SFMiYa.this.osx7Pl0E.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Qq2TyU2J, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ ZQB7k $scrollPriority;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0341MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2<Qq2TyU2J, Continuation<? super Unit>, Object> $block;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SFMiYa this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0341MY3jR(SFMiYa sFMiYa, Function2<? super Qq2TyU2J, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0341MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = sFMiYa;
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0341MY3jR c0341MY3jR = new C0341MY3jR(this.this$0, this.$block, continuation);
                c0341MY3jR.L$0 = obj;
                return c0341MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
                return ((C0341MY3jR) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) this.L$0;
                        this.this$0.zDWsfFRp.setValue(Boxing.boxBoolean(true));
                        Function2<Qq2TyU2J, Continuation<? super Unit>, Object> function2 = this.$block;
                        this.label = 1;
                        if (function2.invoke(qq2TyU2J, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.this$0.zDWsfFRp.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    this.this$0.zDWsfFRp.setValue(Boxing.boxBoolean(false));
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(ZQB7k zQB7k, Function2<? super Qq2TyU2J, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$scrollPriority = zQB7k;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFMiYa.this.new MY3jR(this.$scrollPriority, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VX4rr vX4rr = SFMiYa.this.eLbhX59K;
                Qq2TyU2J qq2TyU2J = SFMiYa.this.aXYSYCVY;
                ZQB7k zQB7k = this.$scrollPriority;
                C0341MY3jR c0341MY3jR = new C0341MY3jR(SFMiYa.this, this.$block, null);
                this.label = 1;
                if (vX4rr.osx7Pl0E(qq2TyU2J, zQB7k, c0341MY3jR, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFMiYa(Function1 function1) {
        this.eszJ2B0a = function1;
        Boolean bool = Boolean.FALSE;
        this.zDWsfFRp = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.osx7Pl0E = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public float eLbhX59K(float f10) {
        return ((Number) this.eszJ2B0a.invoke(Float.valueOf(f10))).floatValue();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public boolean eszJ2B0a() {
        return ((Boolean) this.zDWsfFRp.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.UvR31Td
    public Object osx7Pl0E(ZQB7k zQB7k, Function2 function2, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new MY3jR(zQB7k, function2, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Function1 q1ORKN() {
        return this.eszJ2B0a;
    }
}
