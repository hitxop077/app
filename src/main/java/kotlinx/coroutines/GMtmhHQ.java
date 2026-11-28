package kotlinx.coroutines;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class GMtmhHQ {
    public static final Object aXYSYCVY(Object obj) {
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj);
        return thM432exceptionOrNullimpl == null ? obj : new AliKj1I(thM432exceptionOrNullimpl, false, 2, null);
    }

    public static final Object eLbhX59K(Object obj, SFMiYa sFMiYa) {
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj);
        return thM432exceptionOrNullimpl == null ? obj : new AliKj1I(thM432exceptionOrNullimpl, false, 2, null);
    }

    public static final Object eszJ2B0a(Object obj, Continuation continuation) {
        if (!(obj instanceof AliKj1I)) {
            return Result.m429constructorimpl(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m429constructorimpl(ResultKt.createFailure(((AliKj1I) obj).eszJ2B0a));
    }
}
