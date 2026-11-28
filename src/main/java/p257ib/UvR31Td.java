package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Xad7syi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class UvR31Td {
    public static final EY5bX eszJ2B0a = new EY5bX("NO_THREAD_ELEMENTS");
    public static final Function2 aXYSYCVY = new Function2() { // from class: ib.I1KGSb0S
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return UvR31Td.zDWsfFRp(obj, (CoroutineContext.Element) obj2);
        }
    };
    public static final Function2 eLbhX59K = new Function2() { // from class: ib.UjGBKKw
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return UvR31Td.ivfTYNl((Xad7syi) obj, (CoroutineContext.Element) obj2);
        }
    };
    public static final Function2 zDWsfFRp = new Function2() { // from class: ib.QChIE25g
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return UvR31Td.oZ7qYn((FsJiNjAN) obj, (CoroutineContext.Element) obj2);
        }
    };

    public static final Object dUI84(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, aXYSYCVY);
        Intrinsics.checkNotNull(objFold);
        return objFold;
    }

    public static final Xad7syi ivfTYNl(Xad7syi xad7syi, CoroutineContext.Element element) {
        if (xad7syi != null) {
            return xad7syi;
        }
        if (element instanceof Xad7syi) {
            return (Xad7syi) element;
        }
        return null;
    }

    public static final FsJiNjAN oZ7qYn(FsJiNjAN fsJiNjAN, CoroutineContext.Element element) {
        if (element instanceof Xad7syi) {
            Xad7syi xad7syi = (Xad7syi) element;
            fsJiNjAN.eszJ2B0a(xad7syi, xad7syi.gOqrBax(fsJiNjAN.eszJ2B0a));
        }
        return fsJiNjAN;
    }

    public static final void osx7Pl0E(CoroutineContext coroutineContext, Object obj) {
        if (obj == eszJ2B0a) {
            return;
        }
        if (obj instanceof FsJiNjAN) {
            ((FsJiNjAN) obj).aXYSYCVY(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, eLbhX59K);
        Intrinsics.checkNotNull(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((Xad7syi) objFold).uTIfLNK0(coroutineContext, obj);
    }

    public static final Object rjljd6i(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = dUI84(coroutineContext);
        }
        if (obj == 0) {
            return eszJ2B0a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.fold(new FsJiNjAN(coroutineContext, ((Number) obj).intValue()), zDWsfFRp);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((Xad7syi) obj).gOqrBax(coroutineContext);
    }

    public static final Object zDWsfFRp(Object obj, CoroutineContext.Element element) {
        if (!(element instanceof Xad7syi)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
    }
}
