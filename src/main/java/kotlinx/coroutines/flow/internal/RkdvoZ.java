package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RkdvoZ {
    public static final void aXYSYCVY(final XR9Xco xR9Xco, CoroutineContext coroutineContext) {
        if (((Number) coroutineContext.fold(0, new Function2() { // from class: kotlinx.coroutines.flow.internal.LksRT6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(RkdvoZ.eLbhX59K(xR9Xco, ((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue() == xR9Xco.collectContextSize) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + xR9Xco.collectContext + ",\n\t\tbut emission happened in " + coroutineContext + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final int eLbhX59K(XR9Xco xR9Xco, int i10, CoroutineContext.Element element) {
        CoroutineContext.Key<?> key = element.getKey();
        CoroutineContext.Element element2 = xR9Xco.collectContext.get(key);
        if (key != IDClkQ0.eTQUrp) {
            if (element != element2) {
                return Integer.MIN_VALUE;
            }
            return i10 + 1;
        }
        IDClkQ0 iDClkQ0 = (IDClkQ0) element2;
        Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        IDClkQ0 iDClkQ0ZDWsfFRp = zDWsfFRp((IDClkQ0) element, iDClkQ0);
        if (iDClkQ0ZDWsfFRp == iDClkQ0) {
            return iDClkQ0 == null ? i10 : i10 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + iDClkQ0ZDWsfFRp + ", expected child of " + iDClkQ0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final IDClkQ0 zDWsfFRp(IDClkQ0 iDClkQ0, IDClkQ0 iDClkQ1) {
        while (iDClkQ0 != null) {
            if (iDClkQ0 == iDClkQ1 || !(iDClkQ0 instanceof p257ib.AliKj1I)) {
                return iDClkQ0;
            }
            iDClkQ0 = ((p257ib.AliKj1I) iDClkQ0).e13FQ6();
        }
        return null;
    }
}
