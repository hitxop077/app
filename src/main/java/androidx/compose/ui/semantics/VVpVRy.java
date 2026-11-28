package androidx.compose.ui.semantics;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public static AtomicInteger eszJ2B0a = new AtomicInteger(0);

    public static final int aXYSYCVY() {
        return eszJ2B0a.addAndGet(1);
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, boolean z10, Function1 function1) {
        return jqavh.ivfTYNl(new AppendedSemanticsElement(z10, function1));
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function1 function1) {
        return jqavh.ivfTYNl(new ClearAndSetSemanticsElement(function1));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return eLbhX59K(jqavh, z10, function1);
    }
}
