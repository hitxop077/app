package com.paytmbank.walletnew;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class UyXz6Ev {
    public static final boolean aXYSYCVY(View view, View view2, n61oxo9k.PGzD6265.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(view2, "<unused var>");
        view.performClick();
        return true;
    }

    public static final void eszJ2B0a(final View view, String str, String str2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (str != null && str.length() != 0) {
            view.setContentDescription(str);
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        androidx.core.view.B7egvu.qCP0O(view, new n61oxo9k.LksRT6.MY3jR(16, str2), str2, new n61oxo9k.PGzD6265() { // from class: com.paytmbank.walletnew.GYgUjW6
            @Override // n61oxo9k.PGzD6265
            public final boolean eszJ2B0a(View view2, n61oxo9k.PGzD6265.MY3jR mY3jR) {
                return UyXz6Ev.aXYSYCVY(view, view2, mY3jR);
            }
        });
    }
}
