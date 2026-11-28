package androidx.lifecycle;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ROakya {
    public static final void aXYSYCVY(View view, RkdvoZ rkdvoZ) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(xbn7b.MY3jR.view_tree_lifecycle_owner, rkdvoZ);
    }

    public static final RkdvoZ eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(xbn7b.MY3jR.view_tree_lifecycle_owner);
            RkdvoZ rkdvoZ = tag instanceof RkdvoZ ? (RkdvoZ) tag : null;
            if (rkdvoZ != null) {
                return rkdvoZ;
            }
            Object objEszJ2B0a = t2y2f.AAnYcst.eszJ2B0a(view);
            view = objEszJ2B0a instanceof View ? (View) objEszJ2B0a : null;
        }
        return null;
    }
}
