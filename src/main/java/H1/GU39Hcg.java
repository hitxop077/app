package H1;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static View aXYSYCVY(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static float eLbhX59K(View view) {
        return view.getZ();
    }

    public static String eszJ2B0a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static boolean ivfTYNl(View view) {
        if (!view.isAttachedToWindow() || !view.isShown()) {
            return false;
        }
        while (view != null) {
            if (view.getAlpha() == 0.0f) {
                return false;
            }
            view = aXYSYCVY(view);
        }
        return true;
    }

    public static boolean zDWsfFRp(View view) {
        return eszJ2B0a(view) == null;
    }
}
