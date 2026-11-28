package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RNKsLmd {
    public static final String dUI84(CoroutineContext coroutineContext) {
        return null;
    }

    public static final CoroutineContext ivfTYNl(Ref.ObjectRef objectRef, boolean z10, CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    public static final boolean oZ7qYn(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new Function2() { // from class: kotlinx.coroutines.EY5bX
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(RNKsLmd.rjljd6i(((Boolean) obj).booleanValue(), (CoroutineContext.Element) obj2));
            }
        })).booleanValue();
    }

    public static final CoroutineContext osx7Pl0E(CoroutineContext coroutineContext, CoroutineContext.Element element) {
        return coroutineContext.plus(element);
    }

    public static final S9Hj6Bxi q1ORKN(CoroutineStackFrame coroutineStackFrame) {
        while (!(coroutineStackFrame instanceof DrXCNOo9) && (coroutineStackFrame = coroutineStackFrame.getCallerFrame()) != null) {
            if (coroutineStackFrame instanceof S9Hj6Bxi) {
                return (S9Hj6Bxi) coroutineStackFrame;
            }
        }
        return null;
    }

    public static final CoroutineContext qLLw0g(QLaNltKD qLaNltKD, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextZDWsfFRp = zDWsfFRp(qLaNltKD.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextZDWsfFRp == Q5YIo.eszJ2B0a() || coroutineContextZDWsfFRp.get(ContinuationInterceptor.INSTANCE) != null) ? coroutineContextZDWsfFRp : coroutineContextZDWsfFRp.plus(Q5YIo.eszJ2B0a());
    }

    public static final boolean rjljd6i(boolean z10, CoroutineContext.Element element) {
        return z10;
    }

    public static final S9Hj6Bxi uTIfLNK0(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        if (!(continuation instanceof CoroutineStackFrame) || coroutineContext.get(KeEzd6Yp.njNibPNp) == null) {
            return null;
        }
        S9Hj6Bxi s9Hj6BxiQ1ORKN = q1ORKN((CoroutineStackFrame) continuation);
        if (s9Hj6BxiQ1ORKN != null) {
            s9Hj6BxiQ1ORKN.e0iijGfH(coroutineContext, obj);
        }
        return s9Hj6BxiQ1ORKN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public static final CoroutineContext zDWsfFRp(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z10) {
        boolean zOZ7qYn = oZ7qYn(coroutineContext);
        boolean zOZ7qYn2 = oZ7qYn(coroutineContext2);
        if (!zOZ7qYn && !zOZ7qYn2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RNKsLmd.ivfTYNl(objectRef, z10, (CoroutineContext) obj, (CoroutineContext.Element) obj2);
            }
        });
        if (zOZ7qYn2) {
            objectRef.element = ((CoroutineContext) objectRef.element).fold(emptyCoroutineContext, new Function2() { // from class: kotlinx.coroutines.AfGFIA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RNKsLmd.osx7Pl0E((CoroutineContext) obj, (CoroutineContext.Element) obj2);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) objectRef.element);
    }

    public static final CoroutineContext zPJpxWz(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        return !oZ7qYn(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : zDWsfFRp(coroutineContext, coroutineContext2, false);
    }
}
