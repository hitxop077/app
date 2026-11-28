package androidx.compose.ui.draw;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new DrawBehindElement(function1));
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new DrawWithCacheElement(function1));
    }

    public static final N1vNRFSd eszJ2B0a(Function1 function1) {
        return new XbU7b(new W7Cnq5(), function1);
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new DrawWithContentElement(function1));
    }
}
