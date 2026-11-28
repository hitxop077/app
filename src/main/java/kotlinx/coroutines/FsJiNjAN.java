package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class FsJiNjAN {
    public static final String aXYSYCVY(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String eLbhX59K(Continuation continuation) {
        Object objM429constructorimpl;
        if (continuation instanceof p257ib.HicDZW) {
            return ((p257ib.HicDZW) continuation).toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(continuation + '@' + aXYSYCVY(continuation));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            objM429constructorimpl = continuation.getClass().getName() + '@' + aXYSYCVY(continuation);
        }
        return (String) objM429constructorimpl;
    }

    public static final String eszJ2B0a(Object obj) {
        return obj.getClass().getSimpleName();
    }
}
