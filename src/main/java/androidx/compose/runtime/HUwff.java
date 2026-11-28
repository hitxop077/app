package androidx.compose.runtime;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUwff implements D4KLUvX {
    public final D4KLUvX njNibPNp;
    public final Db8eU7XV vo5p9AUA = new Db8eU7XV();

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
            return HUwff.this.qLLw0g(null, this);
        }
    }

    public HUwff(D4KLUvX d4KLUvX) {
        this.njNibPNp = d4KLUvX;
    }

    public final void aXYSYCVY() {
        this.vo5p9AUA.zDWsfFRp();
    }

    public final void eLbhX59K() {
        this.vo5p9AUA.osx7Pl0E();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return D4KLUvX.MY3jR.eszJ2B0a(this, obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return D4KLUvX.MY3jR.aXYSYCVY(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return D4KLUvX.MY3jR.eLbhX59K(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return D4KLUvX.MY3jR.zDWsfFRp(this, coroutineContext);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.runtime.D4KLUvX
    public Object qLLw0g(Function1 function1, Continuation continuation) {
        MY3jR mY3jR;
        HUwff hUwff;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Db8eU7XV db8eU7XV = this.vo5p9AUA;
            mY3jR.L$0 = this;
            mY3jR.L$1 = function1;
            mY3jR.label = 1;
            if (db8eU7XV.eLbhX59K(mY3jR) != coroutine_suspended) {
                hUwff = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        function1 = (Function1) mY3jR.L$1;
        hUwff = (HUwff) mY3jR.L$0;
        ResultKt.throwOnFailure(obj);
        D4KLUvX d4KLUvX = hUwff.njNibPNp;
        mY3jR.L$0 = null;
        mY3jR.L$1 = null;
        mY3jR.label = 2;
        Object objQLLw0g = d4KLUvX.qLLw0g(function1, mY3jR);
        return objQLLw0g == coroutine_suspended ? coroutine_suspended : objQLLw0g;
    }
}
