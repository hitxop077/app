package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR implements HicDZW, RFQ3AA8 {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1515MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1515MY3jR(Continuation<? super C1515MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.HicDZW
    public final Object collect(JQAVH jqavh, Continuation continuation) throws Throwable {
        C1515MY3jR c1515MY3jR;
        Throwable th2;
        kotlinx.coroutines.flow.internal.XR9Xco xR9Xco;
        if (continuation instanceof C1515MY3jR) {
            c1515MY3jR = (C1515MY3jR) continuation;
            int i10 = c1515MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1515MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1515MY3jR = new C1515MY3jR(continuation);
            }
        } else {
            c1515MY3jR = new C1515MY3jR(continuation);
        }
        Object obj = c1515MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1515MY3jR.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xR9Xco = (kotlinx.coroutines.flow.internal.XR9Xco) c1515MY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                xR9Xco.releaseIntercepted();
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th2 = th3;
                xR9Xco.releaseIntercepted();
                throw th2;
            }
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.flow.internal.XR9Xco xR9Xco2 = new kotlinx.coroutines.flow.internal.XR9Xco(jqavh, c1515MY3jR.getContext());
        try {
            c1515MY3jR.L$0 = xR9Xco2;
            c1515MY3jR.label = 1;
            if (osx7Pl0E(xR9Xco2, c1515MY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            xR9Xco = xR9Xco2;
            xR9Xco.releaseIntercepted();
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th2 = th4;
            xR9Xco = xR9Xco2;
            xR9Xco.releaseIntercepted();
            throw th2;
        }
    }

    public abstract Object osx7Pl0E(JQAVH jqavh, Continuation continuation);
}
