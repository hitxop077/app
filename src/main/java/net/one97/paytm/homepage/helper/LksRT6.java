package net.one97.paytm.homepage.helper;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 {
    public static WeakReference aXYSYCVY;
    public static WeakReference eLbhX59K;
    public static final LksRT6 eszJ2B0a = new LksRT6();
    public static final int zDWsfFRp = 8;

    public final void aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(new ContextThemeWrapper(context, p229he.Lx1jI.AppThemeNoActionBarHome));
            FrameLayout frameLayout = new FrameLayout(context);
            System.currentTimeMillis();
            aXYSYCVY = new WeakReference(layoutInflaterCloneInContext.inflate(p229he.GU39Hcg.fragment_s_f_home_without_doodle, (ViewGroup) frameLayout, false));
            System.currentTimeMillis();
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.toString();
            }
        }
    }

    public final void eLbhX59K() {
        WeakReference weakReference = aXYSYCVY;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference weakReference2 = eLbhX59K;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        aXYSYCVY = null;
    }

    public final View eszJ2B0a() {
        WeakReference weakReference = aXYSYCVY;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }
}
