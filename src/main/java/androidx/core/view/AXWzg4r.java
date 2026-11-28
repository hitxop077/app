package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AXWzg4r {
    public static int aXYSYCVY(int i10, int i11) {
        return Gravity.getAbsoluteGravity(i10, i11);
    }

    public static void eszJ2B0a(int i10, int i11, int i12, Rect rect, Rect rect2, int i13) {
        Gravity.apply(i10, i11, i12, rect, rect2, i13);
    }
}
