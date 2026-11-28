package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa extends Bv3FS {
    public PorterDuff.Mode dUI84;
    public Drawable ivfTYNl;
    public boolean oZ7qYn;
    public ColorStateList osx7Pl0E;
    public boolean rjljd6i;
    public final SeekBar zDWsfFRp;

    public SFMiYa(SeekBar seekBar) {
        super(seekBar);
        this.osx7Pl0E = null;
        this.dUI84 = null;
        this.oZ7qYn = false;
        this.rjljd6i = false;
        this.zDWsfFRp = seekBar;
    }

    public void dUI84(Canvas canvas) {
        if (this.ivfTYNl != null) {
            int max = this.zDWsfFRp.getMax();
            if (max > 1) {
                int intrinsicWidth = this.ivfTYNl.getIntrinsicWidth();
                int intrinsicHeight = this.ivfTYNl.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.ivfTYNl.setBounds(-i10, -i11, i10, i11);
                float width = ((this.zDWsfFRp.getWidth() - this.zDWsfFRp.getPaddingLeft()) - this.zDWsfFRp.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.zDWsfFRp.getPaddingLeft(), this.zDWsfFRp.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.ivfTYNl.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // androidx.appcompat.widget.Bv3FS
    public void eLbhX59K(AttributeSet attributeSet, int i10) {
        super.eLbhX59K(attributeSet, i10);
        Context context = this.zDWsfFRp.getContext();
        int[] iArr = phbrmr.JQAVH.AppCompatSeekBar;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        SeekBar seekBar = this.zDWsfFRp;
        B7egvu.ajI4U(seekBar, seekBar.getContext(), iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        Drawable drawableOZ7qYn = uvR31TdBsO5Vo.oZ7qYn(phbrmr.JQAVH.AppCompatSeekBar_android_thumb);
        if (drawableOZ7qYn != null) {
            this.zDWsfFRp.setThumb(drawableOZ7qYn);
        }
        zPJpxWz(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.AppCompatSeekBar_tickMark));
        int i11 = phbrmr.JQAVH.AppCompatSeekBar_tickMarkTintMode;
        if (uvR31TdBsO5Vo.rtsRj(i11)) {
            this.dUI84 = RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(i11, -1), this.dUI84);
            this.rjljd6i = true;
        }
        int i12 = phbrmr.JQAVH.AppCompatSeekBar_tickMarkTint;
        if (uvR31TdBsO5Vo.rtsRj(i12)) {
            this.osx7Pl0E = uvR31TdBsO5Vo.eLbhX59K(i12);
            this.oZ7qYn = true;
        }
        uvR31TdBsO5Vo.c1pvtY();
        osx7Pl0E();
    }

    public void oZ7qYn() {
        Drawable drawable = this.ivfTYNl;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.zDWsfFRp.getDrawableState())) {
            this.zDWsfFRp.invalidateDrawable(drawable);
        }
    }

    public final void osx7Pl0E() {
        Drawable drawable = this.ivfTYNl;
        if (drawable != null) {
            if (this.oZ7qYn || this.rjljd6i) {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
                this.ivfTYNl = drawableJAM6dcNA;
                if (this.oZ7qYn) {
                    kvnq9ju.MY3jR.yxejkub(drawableJAM6dcNA, this.osx7Pl0E);
                }
                if (this.rjljd6i) {
                    kvnq9ju.MY3jR.mTWLV(this.ivfTYNl, this.dUI84);
                }
                if (this.ivfTYNl.isStateful()) {
                    this.ivfTYNl.setState(this.zDWsfFRp.getDrawableState());
                }
            }
        }
    }

    public void rjljd6i() {
        Drawable drawable = this.ivfTYNl;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void zPJpxWz(Drawable drawable) {
        Drawable drawable2 = this.ivfTYNl;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.ivfTYNl = drawable;
        if (drawable != null) {
            drawable.setCallback(this.zDWsfFRp);
            kvnq9ju.MY3jR.uTIfLNK0(drawable, this.zDWsfFRp.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.zDWsfFRp.getDrawableState());
            }
            osx7Pl0E();
        }
        this.zDWsfFRp.invalidate();
    }
}
