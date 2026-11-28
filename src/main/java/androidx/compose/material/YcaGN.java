package androidx.compose.material;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN {
    public float aXYSYCVY;
    public androidx.compose.foundation.interaction.JQAVH dUI84;
    public float eLbhX59K;
    public float eszJ2B0a;
    public final androidx.compose.animation.core.MY3jR ivfTYNl;
    public androidx.compose.foundation.interaction.JQAVH osx7Pl0E;
    public float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YcaGN.this.ivfTYNl(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YcaGN.this.aXYSYCVY(null, this);
        }
    }

    public /* synthetic */ YcaGN(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object aXYSYCVY(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        YcaGN ycaGN;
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
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jqavh = (androidx.compose.foundation.interaction.JQAVH) mY3jR.L$1;
            ycaGN = (YcaGN) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ycaGN.osx7Pl0E = jqavh;
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                ycaGN.osx7Pl0E = jqavh;
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        float fZDWsfFRp = zDWsfFRp(jqavh);
        this.dUI84 = jqavh;
        try {
            if (!fxz8mb.GU39Hcg.uTIfLNK0(((fxz8mb.GU39Hcg) this.ivfTYNl.q1ORKN()).rJCQt16(), fZDWsfFRp)) {
                androidx.compose.animation.core.MY3jR mY3jR2 = this.ivfTYNl;
                androidx.compose.foundation.interaction.JQAVH jqavh2 = this.osx7Pl0E;
                mY3jR.L$0 = this;
                mY3jR.L$1 = jqavh;
                mY3jR.label = 1;
                if (EY5bX.zDWsfFRp(mY3jR2, fZDWsfFRp, jqavh2, jqavh, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ycaGN = this;
            ycaGN.osx7Pl0E = jqavh;
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            ycaGN = this;
            ycaGN.osx7Pl0E = jqavh;
            throw th;
        }
    }

    public final QwG7ExJ eLbhX59K() {
        return this.ivfTYNl.dUI84();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        YcaGN ycaGN;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            float fZDWsfFRp = zDWsfFRp(this.dUI84);
            if (!fxz8mb.GU39Hcg.uTIfLNK0(((fxz8mb.GU39Hcg) this.ivfTYNl.q1ORKN()).rJCQt16(), fZDWsfFRp)) {
                try {
                    androidx.compose.animation.core.MY3jR mY3jR = this.ivfTYNl;
                    fxz8mb.GU39Hcg gU39HcgOZ7qYn = fxz8mb.GU39Hcg.oZ7qYn(fZDWsfFRp);
                    aAnYcst.L$0 = this;
                    aAnYcst.label = 1;
                    if (mY3jR.n84TFkA9(gU39HcgOZ7qYn, aAnYcst) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ycaGN = this;
                    ycaGN.osx7Pl0E = ycaGN.dUI84;
                } catch (Throwable th2) {
                    th = th2;
                    ycaGN = this;
                    ycaGN.osx7Pl0E = ycaGN.dUI84;
                    throw th;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ycaGN = (YcaGN) aAnYcst.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ycaGN.osx7Pl0E = ycaGN.dUI84;
            } catch (Throwable th3) {
                th = th3;
                ycaGN.osx7Pl0E = ycaGN.dUI84;
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object osx7Pl0E(float f10, float f11, float f12, float f13, Continuation continuation) throws Throwable {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        Object objIvfTYNl = ivfTYNl(continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public final float zDWsfFRp(androidx.compose.foundation.interaction.JQAVH jqavh) {
        if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
            return this.aXYSYCVY;
        }
        if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
            return this.eLbhX59K;
        }
        return jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd ? this.zDWsfFRp : this.eszJ2B0a;
    }

    public YcaGN(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        this.ivfTYNl = new androidx.compose.animation.core.MY3jR(fxz8mb.GU39Hcg.oZ7qYn(this.eszJ2B0a), androidx.compose.animation.core.FjjWA4N.ivfTYNl(fxz8mb.GU39Hcg.vo5p9AUA), null, null, 12, null);
    }
}
