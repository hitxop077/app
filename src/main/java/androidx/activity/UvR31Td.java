package androidx.activity;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td {
    public static final void aXYSYCVY(View view, RNKsLmd onBackPressedDispatcherOwner) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressedDispatcherOwner, "onBackPressedDispatcherOwner");
        view.setTag(I1KGSb0S.view_tree_on_back_pressed_dispatcher_owner, onBackPressedDispatcherOwner);
    }

    public static final RNKsLmd eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(I1KGSb0S.view_tree_on_back_pressed_dispatcher_owner);
            RNKsLmd rNKsLmd = tag instanceof RNKsLmd ? (RNKsLmd) tag : null;
            if (rNKsLmd != null) {
                return rNKsLmd;
            }
            Object objEszJ2B0a = t2y2f.AAnYcst.eszJ2B0a(view);
            view = objEszJ2B0a instanceof View ? (View) objEszJ2B0a : null;
        }
        return null;
    }
}
