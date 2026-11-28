package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI {
    public UjGBKKw aXYSYCVY;
    public UjGBKKw eLbhX59K;
    public final ImageView eszJ2B0a;
    public int ivfTYNl = 0;
    public UjGBKKw zDWsfFRp;

    public Lx1jI(ImageView imageView) {
        this.eszJ2B0a = imageView;
    }

    public void aXYSYCVY() {
        if (this.eszJ2B0a.getDrawable() != null) {
            this.eszJ2B0a.getDrawable().setLevel(this.ivfTYNl);
        }
    }

    public void dUI84(AttributeSet attributeSet, int i10) {
        int iUYRSwDm;
        Context context = this.eszJ2B0a.getContext();
        int[] iArr = phbrmr.JQAVH.AppCompatImageView;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        ImageView imageView = this.eszJ2B0a;
        B7egvu.ajI4U(imageView, imageView.getContext(), iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        try {
            Drawable drawable = this.eszJ2B0a.getDrawable();
            if (drawable == null && (iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = epklhjf.MY3jR.aXYSYCVY(this.eszJ2B0a.getContext(), iUYRSwDm)) != null) {
                this.eszJ2B0a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                RkdvoZ.aXYSYCVY(drawable);
            }
            int i11 = phbrmr.JQAVH.AppCompatImageView_tint;
            if (uvR31TdBsO5Vo.rtsRj(i11)) {
                androidx.core.widget.W7Cnq5.eLbhX59K(this.eszJ2B0a, uvR31TdBsO5Vo.eLbhX59K(i11));
            }
            int i12 = phbrmr.JQAVH.AppCompatImageView_tintMode;
            if (uvR31TdBsO5Vo.rtsRj(i12)) {
                androidx.core.widget.W7Cnq5.zDWsfFRp(this.eszJ2B0a, RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(i12, -1), null));
            }
        } finally {
            uvR31TdBsO5Vo.c1pvtY();
        }
    }

    public void eLbhX59K() {
        Drawable drawable = this.eszJ2B0a.getDrawable();
        if (drawable != null) {
            RkdvoZ.aXYSYCVY(drawable);
        }
        if (drawable != null) {
            if (q1ORKN() && eszJ2B0a(drawable)) {
                return;
            }
            UjGBKKw ujGBKKw = this.eLbhX59K;
            if (ujGBKKw != null) {
                W7Cnq5.rjljd6i(drawable, ujGBKKw, this.eszJ2B0a.getDrawableState());
                return;
            }
            UjGBKKw ujGBKKw2 = this.aXYSYCVY;
            if (ujGBKKw2 != null) {
                W7Cnq5.rjljd6i(drawable, ujGBKKw2, this.eszJ2B0a.getDrawableState());
            }
        }
    }

    public final boolean eszJ2B0a(Drawable drawable) {
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.zDWsfFRp;
        ujGBKKw.eszJ2B0a();
        ColorStateList colorStateListEszJ2B0a = androidx.core.widget.W7Cnq5.eszJ2B0a(this.eszJ2B0a);
        if (colorStateListEszJ2B0a != null) {
            ujGBKKw.zDWsfFRp = true;
            ujGBKKw.eszJ2B0a = colorStateListEszJ2B0a;
        }
        PorterDuff.Mode modeAXYSYCVY = androidx.core.widget.W7Cnq5.aXYSYCVY(this.eszJ2B0a);
        if (modeAXYSYCVY != null) {
            ujGBKKw.eLbhX59K = true;
            ujGBKKw.aXYSYCVY = modeAXYSYCVY;
        }
        if (!ujGBKKw.zDWsfFRp && !ujGBKKw.eLbhX59K) {
            return false;
        }
        W7Cnq5.rjljd6i(drawable, ujGBKKw, this.eszJ2B0a.getDrawableState());
        return true;
    }

    public PorterDuff.Mode ivfTYNl() {
        UjGBKKw ujGBKKw = this.eLbhX59K;
        if (ujGBKKw != null) {
            return ujGBKKw.aXYSYCVY;
        }
        return null;
    }

    public void oZ7qYn(Drawable drawable) {
        this.ivfTYNl = drawable.getLevel();
    }

    public boolean osx7Pl0E() {
        return !(this.eszJ2B0a.getBackground() instanceof RippleDrawable);
    }

    public final boolean q1ORKN() {
        return this.aXYSYCVY != null;
    }

    public void qLLw0g(PorterDuff.Mode mode) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.eLbhX59K;
        ujGBKKw.aXYSYCVY = mode;
        ujGBKKw.eLbhX59K = true;
        eLbhX59K();
    }

    public void rjljd6i(int i10) {
        if (i10 != 0) {
            Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(this.eszJ2B0a.getContext(), i10);
            if (drawableAXYSYCVY != null) {
                RkdvoZ.aXYSYCVY(drawableAXYSYCVY);
            }
            this.eszJ2B0a.setImageDrawable(drawableAXYSYCVY);
        } else {
            this.eszJ2B0a.setImageDrawable(null);
        }
        eLbhX59K();
    }

    public ColorStateList zDWsfFRp() {
        UjGBKKw ujGBKKw = this.eLbhX59K;
        if (ujGBKKw != null) {
            return ujGBKKw.eszJ2B0a;
        }
        return null;
    }

    public void zPJpxWz(ColorStateList colorStateList) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new UjGBKKw();
        }
        UjGBKKw ujGBKKw = this.eLbhX59K;
        ujGBKKw.eszJ2B0a = colorStateList;
        ujGBKKw.zDWsfFRp = true;
        eLbhX59K();
    }
}
