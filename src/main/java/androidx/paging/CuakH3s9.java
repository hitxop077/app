package androidx.paging;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CuakH3s9 implements Q5YIo, kotlinx.coroutines.QLaNltKD, kotlinx.coroutines.channels.H8UuVVi {
    public final kotlinx.coroutines.channels.H8UuVVi njNibPNp;
    public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ kotlinx.coroutines.SFMiYa $cont;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            super(1);
            this.$cont = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.$cont;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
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
            return CuakH3s9.this.qLTwSRg(null, this);
        }
    }

    public CuakH3s9(kotlinx.coroutines.QLaNltKD scope, kotlinx.coroutines.channels.H8UuVVi channel) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.njNibPNp = channel;
        this.vo5p9AUA = scope;
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public boolean c1pvtY(Throwable th2) {
        return this.njNibPNp.c1pvtY(th2);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object eLbhX59K(Object obj) {
        return this.njNibPNp.eLbhX59K(obj);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.vo5p9AUA.getCoroutineContext();
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object nyeBEo(Object obj, Continuation continuation) {
        return this.njNibPNp.nyeBEo(obj, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.paging.Q5YIo
    public Object qLTwSRg(Function0 function0, Continuation continuation) {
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
                CoroutineContext.Element element = getCoroutineContext().get(IDClkQ0.eTQUrp);
                if (element == null) {
                    throw new IllegalStateException("Internal error, context should have a job.");
                }
                IDClkQ0 iDClkQ0 = (IDClkQ0) element;
                mY3jR.L$0 = function0;
                mY3jR.L$1 = iDClkQ0;
                mY3jR.label = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(mY3jR), 1);
                vI3TfJlk.z3luKc();
                iDClkQ0.q1ORKN(new AAnYcst(vI3TfJlk));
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
                function0 = (Function0) mY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            function0.invoke();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }
}
