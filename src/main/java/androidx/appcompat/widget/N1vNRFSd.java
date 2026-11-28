package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class N1vNRFSd {
    public final CheckedTextView eszJ2B0a;
    public boolean osx7Pl0E;
    public ColorStateList aXYSYCVY = null;
    public PorterDuff.Mode eLbhX59K = null;
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;

    public N1vNRFSd(CheckedTextView checkedTextView) {
        this.eszJ2B0a = checkedTextView;
    }

    public ColorStateList aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public void dUI84(PorterDuff.Mode mode) {
        this.eLbhX59K = mode;
        this.ivfTYNl = true;
        eszJ2B0a();
    }

    public PorterDuff.Mode eLbhX59K() {
        return this.eLbhX59K;
    }

    public void eszJ2B0a() {
        Drawable drawableEszJ2B0a = androidx.core.widget.AAnYcst.eszJ2B0a(this.eszJ2B0a);
        if (drawableEszJ2B0a != null) {
            if (this.zDWsfFRp || this.ivfTYNl) {
                Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawableEszJ2B0a).mutate();
                if (this.zDWsfFRp) {
                    kvnq9ju.MY3jR.yxejkub(drawableMutate, this.aXYSYCVY);
                }
                if (this.ivfTYNl) {
                    kvnq9ju.MY3jR.mTWLV(drawableMutate, this.eLbhX59K);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.eszJ2B0a.getDrawableState());
                }
                this.eszJ2B0a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void ivfTYNl() {
        if (this.osx7Pl0E) {
            this.osx7Pl0E = false;
        } else {
            this.osx7Pl0E = true;
            eszJ2B0a();
        }
    }

    public void osx7Pl0E(ColorStateList colorStateList) {
        this.aXYSYCVY = colorStateList;
        this.zDWsfFRp = true;
        eszJ2B0a();
    }

    public void zDWsfFRp(AttributeSet attributeSet, int i10) {
        int i11;
        int iUYRSwDm;
        int iUYRSwDm2;
        Context context = this.eszJ2B0a.getContext();
        int[] iArr = phbrmr.JQAVH.CheckedTextView;
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, 0);
        CheckedTextView checkedTextView = this.eszJ2B0a;
        B7egvu.ajI4U(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, uvR31TdBsO5Vo.jAM6dcNA(), i10, 0);
        try {
            int i12 = phbrmr.JQAVH.CheckedTextView_checkMarkCompat;
            if (!uvR31TdBsO5Vo.rtsRj(i12) || (iUYRSwDm2 = uvR31TdBsO5Vo.uYRSwDm(i12, 0)) == 0) {
                i11 = phbrmr.JQAVH.CheckedTextView_android_checkMark;
                if (uvR31TdBsO5Vo.rtsRj(i11) && (iUYRSwDm = uvR31TdBsO5Vo.uYRSwDm(i11, 0)) != 0) {
                    CheckedTextView checkedTextView2 = this.eszJ2B0a;
                    checkedTextView2.setCheckMarkDrawable(epklhjf.MY3jR.aXYSYCVY(checkedTextView2.getContext(), iUYRSwDm));
                }
            } else {
                try {
                    CheckedTextView checkedTextView3 = this.eszJ2B0a;
                    checkedTextView3.setCheckMarkDrawable(epklhjf.MY3jR.aXYSYCVY(checkedTextView3.getContext(), iUYRSwDm2));
                } catch (Resources.NotFoundException unused) {
                    i11 = phbrmr.JQAVH.CheckedTextView_android_checkMark;
                    if (uvR31TdBsO5Vo.rtsRj(i11)) {
                        CheckedTextView checkedTextView4 = this.eszJ2B0a;
                        checkedTextView4.setCheckMarkDrawable(epklhjf.MY3jR.aXYSYCVY(checkedTextView4.getContext(), iUYRSwDm));
                    }
                }
            }
            int i13 = phbrmr.JQAVH.CheckedTextView_checkMarkTint;
            if (uvR31TdBsO5Vo.rtsRj(i13)) {
                androidx.core.widget.AAnYcst.aXYSYCVY(this.eszJ2B0a, uvR31TdBsO5Vo.eLbhX59K(i13));
            }
            int i14 = phbrmr.JQAVH.CheckedTextView_checkMarkTintMode;
            if (uvR31TdBsO5Vo.rtsRj(i14)) {
                androidx.core.widget.AAnYcst.eLbhX59K(this.eszJ2B0a, RkdvoZ.ivfTYNl(uvR31TdBsO5Vo.qLLw0g(i14, -1), null));
            }
        } finally {
            uvR31TdBsO5Vo.c1pvtY();
        }
    }
}
