package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.ui.graphics.EcP69;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l implements VX4rr {
    public final int[] aXYSYCVY;
    public final float[] eszJ2B0a;

    public /* synthetic */ ZnYtB8l(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    public final void aXYSYCVY(float[] fArr, Matrix matrix) {
        androidx.compose.ui.graphics.CWlPQz9u.aXYSYCVY(this.eszJ2B0a, matrix);
        QChIE25g.rjljd6i(fArr, this.eszJ2B0a);
    }

    public final void eLbhX59K(float[] fArr, float f10, float f11) {
        QChIE25g.zPJpxWz(fArr, f10, f11, this.eszJ2B0a);
    }

    @Override // androidx.compose.ui.platform.VX4rr
    public void eszJ2B0a(View view, float[] fArr) {
        EcP69.oZ7qYn(fArr);
        zDWsfFRp(view, fArr);
    }

    public final void zDWsfFRp(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            zDWsfFRp((View) parent, fArr);
            eLbhX59K(fArr, -view.getScrollX(), -view.getScrollY());
            eLbhX59K(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = this.aXYSYCVY;
            view.getLocationInWindow(iArr);
            eLbhX59K(fArr, -view.getScrollX(), -view.getScrollY());
            eLbhX59K(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        aXYSYCVY(fArr, matrix);
    }

    public ZnYtB8l(float[] fArr) {
        this.eszJ2B0a = fArr;
        this.aXYSYCVY = new int[2];
    }
}
