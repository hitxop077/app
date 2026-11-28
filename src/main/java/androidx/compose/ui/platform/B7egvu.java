package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7egvu implements VX4rr {
    public final Matrix eszJ2B0a = new Matrix();
    public final int[] aXYSYCVY = new int[2];

    @Override // androidx.compose.ui.platform.VX4rr
    public void eszJ2B0a(View view, float[] fArr) {
        this.eszJ2B0a.reset();
        view.transformMatrixToGlobal(this.eszJ2B0a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.aXYSYCVY);
        int[] iArr = this.aXYSYCVY;
        int i10 = iArr[0];
        int i11 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.aXYSYCVY;
        this.eszJ2B0a.postTranslate(iArr2[0] - i10, iArr2[1] - i11);
        androidx.compose.ui.graphics.CWlPQz9u.aXYSYCVY(fArr, this.eszJ2B0a);
    }
}
