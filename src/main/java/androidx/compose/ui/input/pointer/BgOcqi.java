package androidx.compose.ui.input.pointer;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi {
    public static final U080F eszJ2B0a = new U080F(CollectionsKt.emptyList());

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, Object obj, Object obj2, Function2 function2) {
        return jqavh.ivfTYNl(new SuspendPointerInputElement(obj, obj2, null, function2, 4, null));
    }

    public static final Kuh1mAB7 eszJ2B0a(Function2 function2) {
        return new ECK8f(null, null, null, function2);
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, Object[] objArr, Function2 function2) {
        return jqavh.ivfTYNl(new SuspendPointerInputElement(null, null, objArr, function2, 3, null));
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, Object obj, Function2 function2) {
        return jqavh.ivfTYNl(new SuspendPointerInputElement(obj, null, null, function2, 6, null));
    }
}
