package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r {
    public static ImageView.ScaleType aXYSYCVY(int i10) {
        if (i10 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i10 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i10 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i10 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i10 != 5) {
            return i10 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static void dUI84(CheckableImageButton checkableImageButton, int i10) {
        checkableImageButton.setMinimumWidth(i10);
        checkableImageButton.setMinimumHeight(i10);
    }

    public static int[] eLbhX59K(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton) {
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    public static void eszJ2B0a(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
            } else {
                kvnq9ju.MY3jR.yxejkub(drawable, ColorStateList.valueOf(colorStateList.getColorForState(eLbhX59K(textInputLayout, checkableImageButton), colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                kvnq9ju.MY3jR.mTWLV(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static void oZ7qYn(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        osx7Pl0E(checkableImageButton, onLongClickListener);
    }

    public static void osx7Pl0E(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zSVizei = B7egvu.sVizei(checkableImageButton);
        boolean z10 = onLongClickListener != null;
        boolean z11 = zSVizei || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zSVizei);
        checkableImageButton.setPressable(zSVizei);
        checkableImageButton.setLongClickable(z10);
        B7egvu.aB0u11(checkableImageButton, z11 ? 1 : 2);
    }

    public static void rjljd6i(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        osx7Pl0E(checkableImageButton, onLongClickListener);
    }

    public static void zDWsfFRp(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(eLbhX59K(textInputLayout, checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
        kvnq9ju.MY3jR.yxejkub(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void zPJpxWz(CheckableImageButton checkableImageButton, ImageView.ScaleType scaleType) {
        checkableImageButton.setScaleType(scaleType);
    }

    public static void ivfTYNl(CheckableImageButton checkableImageButton) {
    }
}
