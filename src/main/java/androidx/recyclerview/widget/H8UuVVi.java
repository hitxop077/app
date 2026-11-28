package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class H8UuVVi {
    public static int aXYSYCVY(RecyclerView.IMpOqqn iMpOqqn, JmXmcSi jmXmcSi, View view, View view2, RecyclerView.VI3TfJlk vI3TfJlk, boolean z10, boolean z11) {
        if (vI3TfJlk.getChildCount() == 0 || iMpOqqn.aXYSYCVY() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (iMpOqqn.aXYSYCVY() - Math.max(vI3TfJlk.getPosition(view), vI3TfJlk.getPosition(view2))) - 1) : Math.max(0, Math.min(vI3TfJlk.getPosition(view), vI3TfJlk.getPosition(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(jmXmcSi.zDWsfFRp(view2) - jmXmcSi.dUI84(view)) / (Math.abs(vI3TfJlk.getPosition(view) - vI3TfJlk.getPosition(view2)) + 1))) + (jmXmcSi.uYRSwDm() - jmXmcSi.dUI84(view)));
        }
        return iMax;
    }

    public static int eLbhX59K(RecyclerView.IMpOqqn iMpOqqn, JmXmcSi jmXmcSi, View view, View view2, RecyclerView.VI3TfJlk vI3TfJlk, boolean z10) {
        if (vI3TfJlk.getChildCount() == 0 || iMpOqqn.aXYSYCVY() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return iMpOqqn.aXYSYCVY();
        }
        return (int) (((jmXmcSi.zDWsfFRp(view2) - jmXmcSi.dUI84(view)) / (Math.abs(vI3TfJlk.getPosition(view) - vI3TfJlk.getPosition(view2)) + 1)) * iMpOqqn.aXYSYCVY());
    }

    public static int eszJ2B0a(RecyclerView.IMpOqqn iMpOqqn, JmXmcSi jmXmcSi, View view, View view2, RecyclerView.VI3TfJlk vI3TfJlk, boolean z10) {
        if (vI3TfJlk.getChildCount() == 0 || iMpOqqn.aXYSYCVY() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(vI3TfJlk.getPosition(view) - vI3TfJlk.getPosition(view2)) + 1;
        }
        return Math.min(jmXmcSi.yxejkub(), jmXmcSi.zDWsfFRp(view2) - jmXmcSi.dUI84(view));
    }
}
