package androidx.compose.ui.focus;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final boolean aXYSYCVY(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !view.hasFocus()) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return view.requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
        return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    public static final Integer eLbhX59K(int i10) {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.aXYSYCVY;
        if (N1vNRFSd.q1ORKN(i10, mY3jR.oZ7qYn())) {
            return 33;
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.eszJ2B0a())) {
            return 130;
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.zDWsfFRp())) {
            return 17;
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.dUI84())) {
            return 66;
        }
        if (N1vNRFSd.q1ORKN(i10, mY3jR.ivfTYNl())) {
            return 2;
        }
        return N1vNRFSd.q1ORKN(i10, mY3jR.osx7Pl0E()) ? 1 : null;
    }

    public static final fu36n3.HicDZW eszJ2B0a(View view) {
        int[] iArrEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a();
        view.getLocationInWindow(iArrEszJ2B0a);
        int i10 = iArrEszJ2B0a[0];
        return new fu36n3.HicDZW(i10, iArrEszJ2B0a[1], i10 + view.getWidth(), iArrEszJ2B0a[1] + view.getHeight());
    }

    public static final fxz8mb.AXWzg4r ivfTYNl(int i10) {
        if (i10 == 0) {
            return fxz8mb.AXWzg4r.Ltr;
        }
        if (i10 != 1) {
            return null;
        }
        return fxz8mb.AXWzg4r.Rtl;
    }

    public static final N1vNRFSd zDWsfFRp(int i10) {
        if (i10 == 1) {
            return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.osx7Pl0E());
        }
        if (i10 == 2) {
            return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.ivfTYNl());
        }
        if (i10 == 17) {
            return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.zDWsfFRp());
        }
        if (i10 == 33) {
            return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.oZ7qYn());
        }
        if (i10 == 66) {
            return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.dUI84());
        }
        if (i10 != 130) {
            return null;
        }
        return N1vNRFSd.rjljd6i(N1vNRFSd.aXYSYCVY.eszJ2B0a());
    }
}
