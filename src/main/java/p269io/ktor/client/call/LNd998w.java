package p269io.ktor.client.call;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p269io.ktor.utils.io.XbU7b;
import p591tb.Gyx10a;
import p591tb.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {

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
            return LNd998w.eszJ2B0a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eszJ2B0a(AAnYcst aAnYcst, Continuation continuation) {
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
        Object objZPJpxWz = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            p269io.ktor.utils.io.LNd998w lNd998wAXYSYCVY = aAnYcst.ivfTYNl().aXYSYCVY();
            mY3jR.L$0 = aAnYcst;
            mY3jR.label = 1;
            objZPJpxWz = XbU7b.zPJpxWz(lNd998wAXYSYCVY, mY3jR);
            if (objZPJpxWz == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR.L$0;
            ResultKt.throwOnFailure(objZPJpxWz);
        }
        return new N1vNRFSd(aAnYcst.eLbhX59K(), aAnYcst.zDWsfFRp(), aAnYcst.ivfTYNl(), NUIvmoc.eszJ2B0a((Gyx10a) objZPJpxWz));
    }
}
