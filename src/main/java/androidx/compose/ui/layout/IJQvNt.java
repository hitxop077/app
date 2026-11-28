package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.JmDWKvbs;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IJQvNt {
    public static final Function1 eszJ2B0a = MY3jR.INSTANCE;
    public static final long aXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JmDWKvbs) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JmDWKvbs jmDWKvbs) {
        }
    }

    public static final CuakH3s9.MY3jR aXYSYCVY(androidx.compose.ui.node.PNhZ1c pNhZ1c) {
        return new B7egvu(pNhZ1c);
    }

    public static final CuakH3s9.MY3jR eszJ2B0a(androidx.compose.ui.node.QLaNltKD qLaNltKD) {
        return new EY5bX(qLaNltKD);
    }
}
