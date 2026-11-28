package androidx.compose.ui.viewinterop;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.focus.SFMiYa;
import androidx.compose.ui.focus.VI3TfJlk;
import androidx.compose.ui.node.Lx1jI;
import fu36n3.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final View dUI84(JQAVH.RFQ3AA8 rfq3aa8) {
        View viewHOK23P5 = Lx1jI.uTIfLNK0(rfq3aa8.wtGiK9b()).hOK23P5();
        if (viewHOK23P5 != null) {
            return viewHOK23P5;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }

    public static final JQAVH ivfTYNl(JQAVH jqavh) {
        return SFMiYa.eszJ2B0a(SFMiYa.eszJ2B0a(jqavh.ivfTYNl(FocusGroupPropertiesElement.zDWsfFRp)).ivfTYNl(FocusTargetPropertiesElement.zDWsfFRp));
    }

    public static final Rect osx7Pl0E(VI3TfJlk vI3TfJlk, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        HicDZW hicDZWUYRSwDm = vI3TfJlk.uYRSwDm();
        if (hicDZWUYRSwDm == null) {
            return null;
        }
        return new Rect((((int) hicDZWUYRSwDm.rjljd6i()) + iArr[0]) - iArr2[0], (((int) hicDZWUYRSwDm.q1ORKN()) + iArr[1]) - iArr2[1], (((int) hicDZWUYRSwDm.zPJpxWz()) + iArr[0]) - iArr2[0], (((int) hicDZWUYRSwDm.ivfTYNl()) + iArr[1]) - iArr2[1]);
    }

    public static final boolean zDWsfFRp(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }
}
