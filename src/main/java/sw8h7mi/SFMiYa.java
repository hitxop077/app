package sw8h7mi;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static final void aXYSYCVY(View view, JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(MY3jR.view_tree_saved_state_registry_owner, jqavh);
    }

    public static final JQAVH eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(MY3jR.view_tree_saved_state_registry_owner);
            JQAVH jqavh = tag instanceof JQAVH ? (JQAVH) tag : null;
            if (jqavh != null) {
                return jqavh;
            }
            Object objEszJ2B0a = t2y2f.AAnYcst.eszJ2B0a(view);
            view = objEszJ2B0a instanceof View ? (View) objEszJ2B0a : null;
        }
        return null;
    }
}
