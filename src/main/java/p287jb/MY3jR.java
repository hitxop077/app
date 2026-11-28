package p287jb;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ZnYtB8l;
import p257ib.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static final void aXYSYCVY(Continuation continuation, Continuation continuation2) throws Throwable {
        try {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(continuation);
            Result.Companion companion = Result.INSTANCE;
            JQAVH.aXYSYCVY(continuationIntercepted, Result.m429constructorimpl(Unit.INSTANCE));
        } catch (Throwable th2) {
            eszJ2B0a(continuation2, th2);
        }
    }

    public static final void eLbhX59K(Function1 function1, Continuation continuation) throws Throwable {
        try {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted(function1, continuation));
            Result.Companion companion = Result.INSTANCE;
            JQAVH.aXYSYCVY(continuationIntercepted, Result.m429constructorimpl(Unit.INSTANCE));
        } catch (Throwable th2) {
            eszJ2B0a(continuation, th2);
        }
    }

    public static final void eszJ2B0a(Continuation continuation, Throwable th2) throws Throwable {
        if (th2 instanceof ZnYtB8l) {
            th2 = ((ZnYtB8l) th2).getCause();
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th2)));
        throw th2;
    }

    public static final void zDWsfFRp(Function2 function2, Object obj, Continuation continuation) {
        try {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(IntrinsicsKt.createCoroutineUnintercepted(function2, obj, continuation));
            Result.Companion companion = Result.INSTANCE;
            JQAVH.aXYSYCVY(continuationIntercepted, Result.m429constructorimpl(Unit.INSTANCE));
        } catch (Throwable th2) {
            eszJ2B0a(continuation, th2);
        }
    }
}
