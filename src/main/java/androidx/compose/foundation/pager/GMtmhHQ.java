package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.CWlPQz9u;
import androidx.compose.foundation.gestures.Qq2TyU2J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements androidx.compose.foundation.gestures.H8UuVVi {
    public final AliKj1I aXYSYCVY;
    public final CWlPQz9u eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Qq2TyU2J $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Qq2TyU2J qq2TyU2J) {
            super(1);
            this.$scope = qq2TyU2J;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f10) {
            GMtmhHQ.this.zDWsfFRp().cn2fu(this.$scope, MathKt.roundToInt(GMtmhHQ.this.zDWsfFRp().egsKh() != 0 ? f10 / GMtmhHQ.this.zDWsfFRp().egsKh() : 0.0f) + GMtmhHQ.this.zDWsfFRp().bsO5Vo());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GMtmhHQ.this.eszJ2B0a(null, 0.0f, this);
        }
    }

    public GMtmhHQ(CWlPQz9u cWlPQz9u, AliKj1I aliKj1I) {
        this.eszJ2B0a = cWlPQz9u;
        this.aXYSYCVY = aliKj1I;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.H8UuVVi
    public Object eszJ2B0a(Qq2TyU2J qq2TyU2J, float f10, Continuation continuation) {
        MY3jR mY3jR;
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
        Object objAXYSYCVY = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            CWlPQz9u cWlPQz9u = this.eszJ2B0a;
            AAnYcst aAnYcst = new AAnYcst(qq2TyU2J);
            mY3jR.label = 1;
            objAXYSYCVY = cWlPQz9u.aXYSYCVY(qq2TyU2J, f10, aAnYcst, mY3jR);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        return Boxing.boxFloat(((Number) objAXYSYCVY).floatValue());
    }

    public final AliKj1I zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
