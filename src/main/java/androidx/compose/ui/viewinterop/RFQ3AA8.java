package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.layout.XR9Xco;
import androidx.compose.ui.node.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.input.nestedscroll.MY3jR {
    }

    public static final float dUI84(int i10) {
        return i10 * (-1);
    }

    public static final float oZ7qYn(float f10) {
        return f10 * (-1.0f);
    }

    public static final void osx7Pl0E(View view, EY5bX eY5bX) {
        long jIvfTYNl = XR9Xco.ivfTYNl(eY5bX.sMxPLer());
        int iRound = Math.round(fu36n3.W7Cnq5.uTIfLNK0(jIvfTYNl));
        int iRound2 = Math.round(fu36n3.W7Cnq5.uYRSwDm(jIvfTYNl));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    public static final int rjljd6i(int i10) {
        return i10 == 0 ? androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.aXYSYCVY() : androidx.compose.ui.input.nestedscroll.XbU7b.eszJ2B0a.eszJ2B0a();
    }
}
