package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements UvR31Td {
    public final Object aXYSYCVY;
    public final Context eszJ2B0a;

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
            return AAnYcst.this.aXYSYCVY(null, this);
        }
    }

    public AAnYcst(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.text.font.UvR31Td
    public Object aXYSYCVY(U080F u080f, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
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
        Object objZDWsfFRp = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            if (u080f instanceof androidx.compose.ui.text.font.MY3jR) {
                androidx.compose.ui.text.font.MY3jR mY3jR2 = (androidx.compose.ui.text.font.MY3jR) u080f;
                androidx.compose.ui.text.font.MY3jR.InterfaceC0543MY3jR interfaceC0543MY3jRZDWsfFRp = mY3jR2.zDWsfFRp();
                Context context = this.eszJ2B0a;
                mY3jR.label = 1;
                Object objAXYSYCVY = interfaceC0543MY3jRZDWsfFRp.aXYSYCVY(context, mY3jR2, mY3jR);
                if (objAXYSYCVY != coroutine_suspended) {
                    return objAXYSYCVY;
                }
            } else {
                if (!(u080f instanceof Kuh1mAB7)) {
                    throw new IllegalArgumentException("Unknown font type: " + u080f);
                }
                Context context2 = this.eszJ2B0a;
                mY3jR.L$0 = this;
                mY3jR.L$1 = u080f;
                mY3jR.label = 2;
                objZDWsfFRp = RFQ3AA8.zDWsfFRp((Kuh1mAB7) u080f, context2, mY3jR);
                if (objZDWsfFRp != coroutine_suspended) {
                    aAnYcst = this;
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            return objZDWsfFRp;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u080f = (U080F) mY3jR.L$1;
        aAnYcst = (AAnYcst) mY3jR.L$0;
        ResultKt.throwOnFailure(objZDWsfFRp);
        return FsJiNjAN.eLbhX59K((Typeface) objZDWsfFRp, ((Kuh1mAB7) u080f).ivfTYNl(), aAnYcst.eszJ2B0a);
    }

    @Override // androidx.compose.ui.text.font.UvR31Td
    public Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.ui.text.font.UvR31Td
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Typeface eLbhX59K(U080F u080f) {
        Object objM429constructorimpl;
        Typeface typefaceELbhX59K;
        if (u080f instanceof androidx.compose.ui.text.font.MY3jR) {
            androidx.compose.ui.text.font.MY3jR mY3jR = (androidx.compose.ui.text.font.MY3jR) u080f;
            return mY3jR.zDWsfFRp().eszJ2B0a(this.eszJ2B0a, mY3jR);
        }
        if (!(u080f instanceof Kuh1mAB7)) {
            return null;
        }
        int iEszJ2B0a = u080f.eszJ2B0a();
        LksRT6.MY3jR mY3jR2 = LksRT6.eszJ2B0a;
        if (LksRT6.ivfTYNl(iEszJ2B0a, mY3jR2.aXYSYCVY())) {
            typefaceELbhX59K = RFQ3AA8.eLbhX59K((Kuh1mAB7) u080f, this.eszJ2B0a);
        } else {
            if (!LksRT6.ivfTYNl(iEszJ2B0a, mY3jR2.eLbhX59K())) {
                if (LksRT6.ivfTYNl(iEszJ2B0a, mY3jR2.eszJ2B0a())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) LksRT6.dUI84(u080f.eszJ2B0a())));
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(RFQ3AA8.eLbhX59K((Kuh1mAB7) u080f, this.eszJ2B0a));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            typefaceELbhX59K = (Typeface) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }
        return FsJiNjAN.eLbhX59K(typefaceELbhX59K, ((Kuh1mAB7) u080f).ivfTYNl(), this.eszJ2B0a);
    }
}
