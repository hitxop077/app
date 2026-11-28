package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b {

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
            return XbU7b.eLbhX59K(null, this);
        }
    }

    public static final Object aXYSYCVY(ZTkvew3[] zTkvew3Arr, Continuation continuation) {
        return zTkvew3Arr.length == 0 ? CollectionsKt.emptyList() : new N1vNRFSd(zTkvew3Arr).eLbhX59K(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eLbhX59K(Collection collection, Continuation continuation) {
        MY3jR mY3jR;
        Iterator it2;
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
            it2 = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it2.hasNext()) {
            IDClkQ0 iDClkQ0 = (IDClkQ0) it2.next();
            mY3jR.L$0 = it2;
            mY3jR.label = 1;
            if (iDClkQ0.rrOpSI(mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object eszJ2B0a(Collection collection, Continuation continuation) {
        return collection.isEmpty() ? CollectionsKt.emptyList() : new N1vNRFSd((ZTkvew3[]) collection.toArray(new ZTkvew3[0])).eLbhX59K(continuation);
    }
}
