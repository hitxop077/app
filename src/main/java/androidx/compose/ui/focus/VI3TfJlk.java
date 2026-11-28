package androidx.compose.ui.focus;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface VI3TfJlk extends VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    static /* synthetic */ boolean eLbhX59K(VI3TfJlk vI3TfJlk, KeyEvent keyEvent, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i10 & 2) != 0) {
            function0 = MY3jR.INSTANCE;
        }
        return vI3TfJlk.qLLw0g(keyEvent, function0);
    }

    AfGFIA aXYSYCVY();

    boolean dUI84(boolean z10, boolean z11, boolean z12, int i10);

    Boolean eszJ2B0a(int i10, fu36n3.HicDZW hicDZW, Function1 function1);

    androidx.compose.ui.JQAVH ivfTYNl();

    void mTWLV();

    void oZ7qYn(W7Cnq5 w7Cnq5);

    ItX6BnZf q1ORKN();

    boolean qLLw0g(KeyEvent keyEvent, Function0 function0);

    boolean rJCQt16(cx9d3.RFQ3AA8 rfq3aa8);

    void uTIfLNK0(JmXmcSi jmXmcSi);

    fu36n3.HicDZW uYRSwDm();

    boolean yxejkub(N1vNRFSd n1vNRFSd, fu36n3.HicDZW hicDZW);

    boolean zDWsfFRp(KeyEvent keyEvent);

    void zPJpxWz(FocusTargetNode focusTargetNode);
}
