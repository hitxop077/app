package zmj5nmx;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static final boolean eszJ2B0a = true;
    public static final int[] aXYSYCVY = {R.attr.state_pressed};
    public static final int[] eLbhX59K = {R.attr.state_hovered, R.attr.state_focused};
    public static final int[] zDWsfFRp = {R.attr.state_focused};
    public static final int[] ivfTYNl = {R.attr.state_hovered};
    public static final int[] osx7Pl0E = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] dUI84 = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};
    public static final int[] oZ7qYn = {R.attr.state_selected, R.attr.state_focused};
    public static final int[] rjljd6i = {R.attr.state_selected, R.attr.state_hovered};
    public static final int[] zPJpxWz = {R.attr.state_selected};
    public static final int[] qLLw0g = {R.attr.state_enabled, R.attr.state_pressed};
    public static final String q1ORKN = AAnYcst.class.getSimpleName();

    public static int aXYSYCVY(int i10) {
        return LNd998w.mTWLV(i10, Math.min(Color.alpha(i10) * 2, 255));
    }

    public static int eLbhX59K(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return eszJ2B0a ? aXYSYCVY(colorForState) : colorForState;
    }

    public static ColorStateList eszJ2B0a(ColorStateList colorStateList) {
        if (eszJ2B0a) {
            int[] iArr = zDWsfFRp;
            return new ColorStateList(new int[][]{zPJpxWz, iArr, StateSet.NOTHING}, new int[]{eLbhX59K(colorStateList, osx7Pl0E), eLbhX59K(colorStateList, iArr), eLbhX59K(colorStateList, aXYSYCVY)});
        }
        int[] iArr2 = osx7Pl0E;
        int[] iArr3 = dUI84;
        int[] iArr4 = oZ7qYn;
        int[] iArr5 = rjljd6i;
        int[] iArr6 = aXYSYCVY;
        int[] iArr7 = eLbhX59K;
        int[] iArr8 = zDWsfFRp;
        int[] iArr9 = ivfTYNl;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, zPJpxWz, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{eLbhX59K(colorStateList, iArr2), eLbhX59K(colorStateList, iArr3), eLbhX59K(colorStateList, iArr4), eLbhX59K(colorStateList, iArr5), 0, eLbhX59K(colorStateList, iArr6), eLbhX59K(colorStateList, iArr7), eLbhX59K(colorStateList, iArr8), eLbhX59K(colorStateList, iArr9), 0});
    }

    public static boolean ivfTYNl(int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }

    public static ColorStateList zDWsfFRp(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(qLLw0g, 0));
        }
        return colorStateList;
    }
}
