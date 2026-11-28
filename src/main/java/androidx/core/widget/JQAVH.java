package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(PopupWindow popupWindow, int i10) {
            popupWindow.setWindowLayoutType(i10);
        }

        public static void eszJ2B0a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setOverlapAnchor(z10);
        }
    }

    public static void aXYSYCVY(PopupWindow popupWindow, int i10) {
        MY3jR.aXYSYCVY(popupWindow, i10);
    }

    public static void eLbhX59K(PopupWindow popupWindow, View view, int i10, int i11, int i12) {
        popupWindow.showAsDropDown(view, i10, i11, i12);
    }

    public static void eszJ2B0a(PopupWindow popupWindow, boolean z10) {
        MY3jR.eszJ2B0a(popupWindow, z10);
    }
}
