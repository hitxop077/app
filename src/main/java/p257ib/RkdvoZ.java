package p257ib;

import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RkdvoZ {
    public static final Kuh1mAB7 aXYSYCVY(Function1 function1, Object obj, Kuh1mAB7 kuh1mAB7) {
        try {
            function1.invoke(obj);
            return kuh1mAB7;
        } catch (Throwable th2) {
            if (kuh1mAB7 != null && kuh1mAB7.getCause() != th2) {
                ExceptionsKt.addSuppressed(kuh1mAB7, th2);
                return kuh1mAB7;
            }
            return new Kuh1mAB7("Exception in undelivered element handler for " + obj, th2);
        }
    }

    public static /* synthetic */ Kuh1mAB7 eLbhX59K(Function1 function1, Object obj, Kuh1mAB7 kuh1mAB7, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            kuh1mAB7 = null;
        }
        return aXYSYCVY(function1, obj, kuh1mAB7);
    }

    public static final void eszJ2B0a(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        Kuh1mAB7 kuh1mAB7AXYSYCVY = aXYSYCVY(function1, obj, null);
        if (kuh1mAB7AXYSYCVY != null) {
            UvR31Td.eszJ2B0a(coroutineContext, kuh1mAB7AXYSYCVY);
        }
    }
}
