package p257ib;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import pbfszw.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ZKBAd {
    public static final String aXYSYCVY;
    public static final String eLbhX59K;
    public static final StackTraceElement eszJ2B0a = new MY3jR().eszJ2B0a();

    static {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
            objM429constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        aXYSYCVY = (String) objM429constructorimpl;
        try {
            objM429constructorimpl2 = Result.m429constructorimpl(ZKBAd.class.getCanonicalName());
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m432exceptionOrNullimpl(objM429constructorimpl2) != null) {
            objM429constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        eLbhX59K = (String) objM429constructorimpl2;
    }

    public static final Throwable eszJ2B0a(Throwable th2) {
        return th2;
    }
}
