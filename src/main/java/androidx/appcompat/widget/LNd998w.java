package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final View eszJ2B0a;
    public UjGBKKw ivfTYNl;
    public UjGBKKw osx7Pl0E;
    public UjGBKKw zDWsfFRp;
    public int eLbhX59K = -1;
    public final W7Cnq5 aXYSYCVY = W7Cnq5.aXYSYCVY();

    public LNd998w(View view) {
        this.eszJ2B0a = view;
    }

    public void aXYSYCVY() {
        Drawable background = this.eszJ2B0a.getBackground();
        if (background != null) {
            if (qLLw0g() && eszJ2B0a(background)) {
                return;
            }
            UjGBKKw ujGBKKw = this.ivfTYNl;
            if (ujGBKKw != null) {
                W7Cnq5.rjljd6i(background, ujGBKKw, this.eszJ2B0a.getDrawableState());
                return;
            }
            UjGBKKw ujGBKKw2 = this.zDWsfFRp;
            if (ujGBKKw2 != null) {
                W7Cnq5.rjljd6i(background, ujGBKKw2, this.eszJ2B0a.getDrawableState());
            }
        }
    }

    public void dUI84(int i10) {
        this.eLbhX59K = i10;
        W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        oZ7qYn(w7Cnq5 != null ? w7Cnq5.osx7Pl0E(this.eszJ2B0a.getContext(), i10) : null);
        aXYSYCVY();
    }

    public ColorStateList eLbhX59K() {
        UjGBKKw ujGBKKw = this.ivfTYNl;
        if (ujGBKKw != null) {
            return ujGBKKw.eszJ2B0a;
        }
        return null;
    }

    public final boolean eszJ2B0a(Drawable drawable) {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.osx7Pl0E;
        ujGBKKw.eszJ2B0a();
        ColorStateList colorStateListJAM6dcNA = B7egvu.jAM6dcNA(this.eszJ2B0a);
        if (colorStateListJAM6dcNA != null) {
            ujGBKKw.zDWsfFRp = true;
            ujGBKKw.eszJ2B0a = colorStateListJAM6dcNA;
        }
        PorterDuff.Mode modeRtsRj = B7egvu.rtsRj(this.eszJ2B0a);
        if (modeRtsRj != null) {
            ujGBKKw.eLbhX59K = true;
            ujGBKKw.aXYSYCVY = modeRtsRj;
        }
        if (!ujGBKKw.zDWsfFRp && !ujGBKKw.eLbhX59K) {
            return false;
        }
        W7Cnq5.rjljd6i(drawable, ujGBKKw, this.eszJ2B0a.getDrawableState());
        return true;
    }

    public void ivfTYNl(AttributeSet attributeSet, int i10) {
        Context context = this.eszJ2B0a.getContext();
        int[] iArr = phbrmr.JQAVH.ViewBackgroundHelper;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        View view = this.eszJ2B0a;
        B7egvu.ajI4U(view, view.getContext(), iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        try {
            int i11 = phbrmr.JQAVH.ViewBackgroundHelper_android_background;
            if (uvR31TdBsO5Vo.rtsRj(i11)) {
                this.eLbhX59K = uvR31TdBsO5Vo.uYRSwDm(i11, -1);
                ColorStateList colorStateListOsx7Pl0E = this.aXYSYCVY.osx7Pl0E(this.eszJ2B0a.getContext(), this.eLbhX59K);
                if (colorStateListOsx7Pl0E != null) {
                    oZ7qYn(colorStateListOsx7Pl0E);
                }
            }
            int i12 = phbrmr.JQAVH.ViewBackgroundHelper_backgroundTint;
            if (uvR31TdBsO5Vo.rtsRj(i12)) {
                B7egvu.asrpyB(this.eszJ2B0a, uvR31TdBsO5Vo.eLbhX59K(i12));
            }
            int i13 = phbrmr.JQAVH.ViewBackgroundHelper_backgroundTintMode;
            if (uvR31TdBsO5Vo.rtsRj(i13)) {
                B7egvu.k1RnCK1W(this.eszJ2B0a, RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(i13, -1), null));
            }
        } finally {
            uvR31TdBsO5Vo.c1pvtY();
        }
    }

    public void oZ7qYn(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.zDWsfFRp == null) {
                this.zDWsfFRp = new UjGBKKw();
            }
            UjGBKKw ujGBKKw = this.zDWsfFRp;
            ujGBKKw.eszJ2B0a = colorStateList;
            ujGBKKw.zDWsfFRp = true;
        } else {
            this.zDWsfFRp = null;
        }
        aXYSYCVY();
    }

    public void osx7Pl0E(Drawable drawable) {
        this.eLbhX59K = -1;
        oZ7qYn(null);
        aXYSYCVY();
    }

    public final boolean qLLw0g() {
        return this.zDWsfFRp != null;
    }

    public void rjljd6i(ColorStateList colorStateList) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.ivfTYNl;
        ujGBKKw.eszJ2B0a = colorStateList;
        ujGBKKw.zDWsfFRp = true;
        aXYSYCVY();
    }

    public PorterDuff.Mode zDWsfFRp() {
        UjGBKKw ujGBKKw = this.ivfTYNl;
        if (ujGBKKw != null) {
            return ujGBKKw.aXYSYCVY;
        }
        return null;
    }

    public void zPJpxWz(PorterDuff.Mode mode) {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.ivfTYNl;
        ujGBKKw.aXYSYCVY = mode;
        ujGBKKw.eLbhX59K = true;
        aXYSYCVY();
    }
}
