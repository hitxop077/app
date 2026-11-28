package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class PNhZ1c {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean aXYSYCVY(ViewParent viewParent, View view, float f10, float f11) {
            return viewParent.onNestedPreFling(view, f10, f11);
        }

        public static void dUI84(ViewParent viewParent, View view) {
            viewParent.onStopNestedScroll(view);
        }

        public static void eLbhX59K(ViewParent viewParent, View view, int i10, int i11, int[] iArr) {
            viewParent.onNestedPreScroll(view, i10, i11, iArr);
        }

        public static boolean eszJ2B0a(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
            return viewParent.onNestedFling(view, f10, f11, z10);
        }

        public static void ivfTYNl(ViewParent viewParent, View view, View view2, int i10) {
            viewParent.onNestedScrollAccepted(view, view2, i10);
        }

        public static boolean osx7Pl0E(ViewParent viewParent, View view, View view2, int i10) {
            return viewParent.onStartNestedScroll(view, view2, i10);
        }

        public static void zDWsfFRp(ViewParent viewParent, View view, int i10, int i11, int i12, int i13) {
            viewParent.onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    public static boolean aXYSYCVY(ViewParent viewParent, View view, float f10, float f11) {
        try {
            return MY3jR.aXYSYCVY(viewParent, view, f10, f11);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParent);
            return false;
        }
    }

    public static void dUI84(ViewParent viewParent, View view, int i10) {
        if (viewParent instanceof EY5bX) {
            ((EY5bX) viewParent).onStopNestedScroll(view, i10);
        } else if (i10 == 0) {
            try {
                MY3jR.dUI84(viewParent, view);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParent);
            }
        }
    }

    public static void eLbhX59K(ViewParent viewParent, View view, int i10, int i11, int[] iArr, int i12) {
        if (viewParent instanceof EY5bX) {
            ((EY5bX) viewParent).onNestedPreScroll(view, i10, i11, iArr, i12);
        } else if (i12 == 0) {
            try {
                MY3jR.eLbhX59K(viewParent, view, i10, i11, iArr);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParent);
            }
        }
    }

    public static boolean eszJ2B0a(ViewParent viewParent, View view, float f10, float f11, boolean z10) {
        try {
            return MY3jR.eszJ2B0a(viewParent, view, f10, f11, z10);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParent);
            return false;
        }
    }

    public static void ivfTYNl(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof EY5bX) {
            ((EY5bX) viewParent).onNestedScrollAccepted(view, view2, i10, i11);
        } else if (i11 == 0) {
            try {
                MY3jR.ivfTYNl(viewParent, view, view2, i10);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParent);
            }
        }
    }

    public static boolean osx7Pl0E(ViewParent viewParent, View view, View view2, int i10, int i11) {
        if (viewParent instanceof EY5bX) {
            return ((EY5bX) viewParent).onStartNestedScroll(view, view2, i10, i11);
        }
        if (i11 != 0) {
            return false;
        }
        try {
            return MY3jR.osx7Pl0E(viewParent, view, view2, i10);
        } catch (AbstractMethodError unused) {
            Objects.toString(viewParent);
            return false;
        }
    }

    public static void zDWsfFRp(ViewParent viewParent, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (viewParent instanceof Qq2TyU2J) {
            ((Qq2TyU2J) viewParent).onNestedScroll(view, i10, i11, i12, i13, i14, iArr);
            return;
        }
        iArr[0] = iArr[0] + i12;
        iArr[1] = iArr[1] + i13;
        if (viewParent instanceof EY5bX) {
            ((EY5bX) viewParent).onNestedScroll(view, i10, i11, i12, i13, i14);
        } else if (i14 == 0) {
            try {
                MY3jR.zDWsfFRp(viewParent, view, i10, i11, i12, i13);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParent);
            }
        }
    }
}
