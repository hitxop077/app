package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function1 {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        public final void eszJ2B0a(Throwable th2) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((Throwable) obj);
            return Unit.INSTANCE;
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
            return O5Z56VT6.aXYSYCVY(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object aXYSYCVY(JmXmcSi jmXmcSi, Function0 function0, Continuation continuation) {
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
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (mY3jR.get$context().get(IDClkQ0.eTQUrp) != jmXmcSi) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                mY3jR.L$0 = jmXmcSi;
                mY3jR.L$1 = function0;
                mY3jR.label = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(mY3jR), 1);
                vI3TfJlk.z3luKc();
                jmXmcSi.aXYSYCVY(new AAnYcst(vI3TfJlk));
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(mY3jR);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) mY3jR.L$1;
                ResultKt.throwOnFailure(obj);
            }
            function0.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }

    public static /* synthetic */ XR9Xco dUI84(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, int i10, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return ivfTYNl(qLaNltKD, coroutineContext, i10, function2);
    }

    public static /* synthetic */ Object eLbhX59K(JmXmcSi jmXmcSi, Function0 function0, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = new Function0() { // from class: kotlinx.coroutines.channels.NUIvmoc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return O5Z56VT6.zDWsfFRp();
                }
            };
        }
        return aXYSYCVY(jmXmcSi, function0, continuation);
    }

    public static final XR9Xco ivfTYNl(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, int i10, Function2 function2) {
        return osx7Pl0E(qLaNltKD, coroutineContext, i10, kotlinx.coroutines.channels.MY3jR.SUSPEND, CWlPQz9u.DEFAULT, null, function2);
    }

    public static /* synthetic */ XR9Xco oZ7qYn(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, CWlPQz9u cWlPQz9u, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            mY3jR = kotlinx.coroutines.channels.MY3jR.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            cWlPQz9u = CWlPQz9u.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            function1 = null;
        }
        Function1 function3 = function1;
        return osx7Pl0E(qLaNltKD, coroutineContext, i10, mY3jR, cWlPQz9u, function3, function2);
    }

    public static final XR9Xco osx7Pl0E(QLaNltKD qLaNltKD, CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR, CWlPQz9u cWlPQz9u, Function1 function1, Function2 function2) {
        AXWzg4r aXWzg4r = new AXWzg4r(RNKsLmd.qLLw0g(qLaNltKD, coroutineContext), JQAVH.aXYSYCVY(i10, mY3jR, null, 4, null));
        if (function1 != null) {
            aXWzg4r.q1ORKN(function1);
        }
        aXWzg4r.wzitIAJ8(cWlPQz9u, aXWzg4r, function2);
        return aXWzg4r;
    }

    public static final Unit zDWsfFRp() {
        return Unit.INSTANCE;
    }
}
