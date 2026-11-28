package p287jb;

import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.EfnyevO;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.ZnYtB8l;
import p257ib.AliKj1I;
import p257ib.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final boolean aXYSYCVY(AliKj1I aliKj1I, Throwable th2) {
        return ((th2 instanceof LV4CzgpJ) && ((LV4CzgpJ) th2).coroutine == aliKj1I) ? false : true;
    }

    public static final void eLbhX59K(Function2 function2, Object obj, Continuation continuation) {
        Continuation continuationProbeCoroutineCreated = DebugProbesKt.probeCoroutineCreated(continuation);
        try {
            CoroutineContext context = continuationProbeCoroutineCreated.get$context();
            Object objRjljd6i = UvR31Td.rjljd6i(context, null);
            try {
                DebugProbesKt.probeCoroutineResumed(continuationProbeCoroutineCreated);
                Object objWrapWithContinuationImpl = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, continuationProbeCoroutineCreated) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, continuationProbeCoroutineCreated);
                UvR31Td.osx7Pl0E(context, objRjljd6i);
                if (objWrapWithContinuationImpl != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    continuationProbeCoroutineCreated.resumeWith(Result.m429constructorimpl(objWrapWithContinuationImpl));
                }
            } catch (Throwable th2) {
                UvR31Td.osx7Pl0E(context, objRjljd6i);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            if (th instanceof ZnYtB8l) {
                th = ((ZnYtB8l) th).getCause();
            }
            Result.Companion companion = Result.INSTANCE;
            continuationProbeCoroutineCreated.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(th)));
        }
    }

    public static final Void eszJ2B0a(AliKj1I aliKj1I, ZnYtB8l znYtB8l) throws Throwable {
        aliKj1I.aB0u11(new kotlinx.coroutines.AliKj1I(znYtB8l.getCause(), false, 2, null));
        throw znYtB8l.getCause();
    }

    public static final Object ivfTYNl(AliKj1I aliKj1I, Object obj, Function2 function2) {
        return osx7Pl0E(aliKj1I, false, obj, function2);
    }

    public static final Object osx7Pl0E(AliKj1I aliKj1I, boolean z10, Object obj, Function2 function2) throws Throwable {
        Object aliKj1I2;
        try {
            aliKj1I2 = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.wrapWithContinuationImpl(function2, obj, aliKj1I) : ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2)).invoke(obj, aliKj1I);
        } catch (ZnYtB8l e10) {
            eszJ2B0a(aliKj1I, e10);
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            aliKj1I2 = new kotlinx.coroutines.AliKj1I(th2, false, 2, null);
        }
        if (aliKj1I2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object objSgCXktTD = aliKj1I.sgCXktTD(aliKj1I2);
        if (objSgCXktTD == EfnyevO.aXYSYCVY) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        aliKj1I.g6RGH0();
        if (!(objSgCXktTD instanceof kotlinx.coroutines.AliKj1I)) {
            return EfnyevO.oZ7qYn(objSgCXktTD);
        }
        if (z10 || aXYSYCVY(aliKj1I, ((kotlinx.coroutines.AliKj1I) objSgCXktTD).eszJ2B0a)) {
            throw ((kotlinx.coroutines.AliKj1I) objSgCXktTD).eszJ2B0a;
        }
        if (aliKj1I2 instanceof kotlinx.coroutines.AliKj1I) {
            throw ((kotlinx.coroutines.AliKj1I) aliKj1I2).eszJ2B0a;
        }
        return aliKj1I2;
    }

    public static final Object zDWsfFRp(AliKj1I aliKj1I, Object obj, Function2 function2) {
        return osx7Pl0E(aliKj1I, true, obj, function2);
    }
}
