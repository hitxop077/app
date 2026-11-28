package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AXWzg4r {
    public static final Function1 eszJ2B0a = new Function1() { // from class: kotlinx.coroutines.flow.NUIvmoc
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AXWzg4r.zDWsfFRp(obj);
        }
    };
    public static final Function2 aXYSYCVY = new Function2() { // from class: kotlinx.coroutines.flow.O5Z56VT6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(AXWzg4r.eLbhX59K(obj, obj2));
        }
    };

    public static final HicDZW dUI84(HicDZW hicDZW, Function1 function1, Function2 function2) {
        if (hicDZW instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) hicDZW;
            if (w7Cnq5.vo5p9AUA == function1 && w7Cnq5.gmzPK == function2) {
                return hicDZW;
            }
        }
        return new W7Cnq5(hicDZW, function1, function2);
    }

    public static final boolean eLbhX59K(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    public static final HicDZW ivfTYNl(HicDZW hicDZW) {
        return hicDZW instanceof CWlPQz9u ? hicDZW : dUI84(hicDZW, eszJ2B0a, aXYSYCVY);
    }

    public static final HicDZW osx7Pl0E(HicDZW hicDZW, Function2 function2) {
        Function1 function1 = eszJ2B0a;
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        return dUI84(hicDZW, function1, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function2, 2));
    }

    public static final Object zDWsfFRp(Object obj) {
        return obj;
    }
}
