package androidx.lifecycle;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class CPitRVD {
    public static final void aXYSYCVY(View view, VaiTyLF vaiTyLF) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(giothpj5.N1vNRFSd.view_tree_view_model_store_owner, vaiTyLF);
    }

    public static final VaiTyLF eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(giothpj5.N1vNRFSd.view_tree_view_model_store_owner);
            VaiTyLF vaiTyLF = tag instanceof VaiTyLF ? (VaiTyLF) tag : null;
            if (vaiTyLF != null) {
                return vaiTyLF;
            }
            Object objEszJ2B0a = t2y2f.AAnYcst.eszJ2B0a(view);
            view = objEszJ2B0a instanceof View ? (View) objEszJ2B0a : null;
        }
        return null;
    }
}
