package net.one97.paytm.recharge.common.utils;

import android.R;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class DrXCNOo9 {
    public Bitmap aNB31q;
    public boolean aXYSYCVY;
    public float ajI4U;
    public int[] akPTh9t;
    public float asrpyB;
    public int ax4dV;
    public final TextPaint baBvqf;
    public float bsO5Vo;
    public float bzHsCEa;
    public Typeface c1pvtY;
    public int cNOKsX;
    public CharSequence ceTXybVl;
    public float cn2fu;
    public CharSequence d3penA;
    public final TextPaint dhljW;
    public float e13FQ6;
    public Typeface eImdmIyv;
    public float eLbhX59K;
    public float eTQUrp;
    public Typeface egsKh;
    public final View eszJ2B0a;
    public CharSequence f4bPf;
    public Paint fIz14cTt;
    public Typeface fk0tr;
    public float gA0EO;
    public float gOqrBax;
    public float gbFHS2;
    public Paint hOK23P5;
    public final TextPaint htsFy;
    public int iQPti;
    public final Rect ivfTYNl;
    public float jAM6dcNA;
    public float jNLC3lHE;
    public float jdF33N;
    public float k1RnCK1W;
    public float kOOHmYh;
    public float m7KrVcu;
    public float mK94T;
    public ColorStateList mTWLV;
    public CharSequence myMyVU;
    public float n84TFkA9;
    public float nyeBEo;
    public TimeInterpolator oFBLnx7;
    public boolean oqgjooY;
    public final RectF osx7Pl0E;
    public float oyaOvpOs;
    public float pGHyP;
    public float pIeOLUO0;
    public final TextPaint pXVfQS;
    public int qCP0O;
    public float rCZ0V;
    public float rJCQt16;
    public Bitmap rrOpSI;
    public float rtsRj;
    public Typeface sMxPLer;
    public float sVizei;
    public boolean sgXstV;
    public float supclA;
    public ColorStateList uTIfLNK0;
    public ColorStateList uYRSwDm;
    public float wZvYQ;
    public float wtGiK9b;
    public float yRhi0ouT;
    public boolean ydGaB1bU;
    public float yiLiUsMh;
    public ColorStateList yxejkub;
    public Typeface z3luKc;
    public final Rect zDWsfFRp;
    public float zgyCN88q;
    public TimeInterpolator zlPyDfl;
    public static final boolean u4hrVG5i = false;
    public static final Paint aB0u11 = null;
    public int dUI84 = 16;
    public int oZ7qYn = 16;
    public float rjljd6i = 15.0f;
    public float zPJpxWz = 15.0f;
    public float qLLw0g = 15.0f;
    public float q1ORKN = 15.0f;

    public DrXCNOo9(View view) {
        this.eszJ2B0a = view;
        TextPaint textPaint = new TextPaint(129);
        this.htsFy = textPaint;
        this.dhljW = new TextPaint(textPaint);
        TextPaint textPaint2 = new TextPaint(129);
        this.pXVfQS = textPaint2;
        this.baBvqf = new TextPaint(textPaint2);
        this.ivfTYNl = new Rect();
        this.zDWsfFRp = new Rect();
        this.osx7Pl0E = new RectF();
    }

    public static boolean eImdmIyv(float f10, float f11) {
        return Math.abs(f10 - f11) < 0.001f;
    }

    public static float eTQUrp(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return AAnYcst.eszJ2B0a(f10, f11, f12);
    }

    public static int eszJ2B0a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb((int) ((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), (int) ((Color.red(i10) * f11) + (Color.red(i11) * f10)), (int) ((Color.green(i10) * f11) + (Color.green(i11) * f10)), (int) ((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    public static boolean gA0EO(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    public void aNB31q(int i10) {
        androidx.appcompat.widget.UvR31Td uvR31TdOyaOvpOs = androidx.appcompat.widget.UvR31Td.oyaOvpOs(this.eszJ2B0a.getContext(), i10, phbrmr.JQAVH.TextAppearance);
        int i11 = phbrmr.JQAVH.TextAppearance_android_textColor;
        if (uvR31TdOyaOvpOs.rtsRj(i11)) {
            this.yxejkub = uvR31TdOyaOvpOs.eLbhX59K(i11);
        }
        int i12 = phbrmr.JQAVH.TextAppearance_android_textSize;
        if (uvR31TdOyaOvpOs.rtsRj(i12)) {
            this.qLLw0g = uvR31TdOyaOvpOs.osx7Pl0E(i12, (int) this.qLLw0g);
        }
        this.cNOKsX = uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_shadowColor, 0);
        this.k1RnCK1W = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDx, 0.0f);
        this.pIeOLUO0 = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDy, 0.0f);
        this.asrpyB = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowRadius, 0.0f);
        uvR31TdOyaOvpOs.c1pvtY();
        this.z3luKc = wtGiK9b(i10);
        jdF33N();
    }

    public final void aXYSYCVY() {
        float f10 = this.jNLC3lHE;
        float f11 = this.wZvYQ;
        boolean zIsEmpty = TextUtils.isEmpty(this.f4bPf);
        dUI84(this.zPJpxWz);
        osx7Pl0E(this.q1ORKN);
        CharSequence charSequence = this.d3penA;
        float fMeasureText = charSequence != null ? this.htsFy.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        CharSequence charSequence2 = this.myMyVU;
        float fMeasureText2 = charSequence2 != null ? this.pXVfQS.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iAXYSYCVY = androidx.core.view.AXWzg4r.aXYSYCVY(this.oZ7qYn, this.sgXstV ? 1 : 0);
        float fDescent = this.htsFy.descent() - this.htsFy.ascent();
        this.htsFy.descent();
        float fDescent2 = this.pXVfQS.descent() - this.pXVfQS.ascent();
        this.pXVfQS.descent();
        if (zIsEmpty) {
            int i10 = iAXYSYCVY & 112;
            if (i10 == 48) {
                this.jAM6dcNA = this.ivfTYNl.top - this.htsFy.ascent();
            } else if (i10 != 80) {
                this.jAM6dcNA = this.ivfTYNl.centerY() + (((this.htsFy.descent() - this.htsFy.ascent()) / 2.0f) - this.htsFy.descent());
            } else {
                this.jAM6dcNA = this.ivfTYNl.bottom;
            }
        } else {
            float fHeight = (this.ivfTYNl.height() - (fDescent2 + fDescent)) / 3.0f;
            this.jAM6dcNA = (this.ivfTYNl.top + fHeight) - this.htsFy.ascent();
            this.eTQUrp = ((this.ivfTYNl.top + (fHeight * 2.0f)) + fDescent) - this.pXVfQS.ascent();
        }
        int i11 = iAXYSYCVY & 8388615;
        if (i11 == 1) {
            this.oyaOvpOs = this.ivfTYNl.centerX() - (fMeasureText / 2.0f);
            this.wtGiK9b = this.ivfTYNl.centerX() - (fMeasureText2 / 2.0f);
        } else if (i11 != 5) {
            int i12 = this.ivfTYNl.left;
            this.oyaOvpOs = i12;
            this.wtGiK9b = i12;
        } else {
            int i13 = this.ivfTYNl.right;
            this.oyaOvpOs = i13 - fMeasureText;
            this.wtGiK9b = i13 - fMeasureText2;
        }
        dUI84(this.rjljd6i);
        osx7Pl0E(this.qLLw0g);
        CharSequence charSequence3 = this.d3penA;
        float fMeasureText3 = charSequence3 != null ? this.htsFy.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        CharSequence charSequence4 = this.myMyVU;
        float fMeasureText4 = charSequence4 != null ? this.pXVfQS.measureText(charSequence4, 0, charSequence4.length()) : 0.0f;
        float fDescent3 = ((this.htsFy.descent() - this.htsFy.ascent()) / 2.0f) - this.htsFy.descent();
        float fDescent4 = this.pXVfQS.descent() - this.pXVfQS.ascent();
        this.pXVfQS.descent();
        int iAXYSYCVY2 = androidx.core.view.AXWzg4r.aXYSYCVY(this.dUI84, this.sgXstV ? 1 : 0);
        if (zIsEmpty) {
            int i14 = iAXYSYCVY2 & 112;
            if (i14 == 48) {
                this.rJCQt16 = this.zDWsfFRp.top - this.htsFy.ascent();
            } else if (i14 != 80) {
                this.rJCQt16 = this.zDWsfFRp.centerY() + (((this.htsFy.descent() - this.htsFy.ascent()) / 2.0f) - this.htsFy.descent());
            } else {
                this.rJCQt16 = this.zDWsfFRp.bottom;
            }
        } else {
            int i15 = iAXYSYCVY2 & 112;
            if (i15 == 48) {
                float fAscent = this.zDWsfFRp.top - this.htsFy.ascent();
                this.rJCQt16 = fAscent;
                this.mK94T = fAscent + fDescent4 + fDescent3;
            } else if (i15 != 80) {
                float fCenterY = this.zDWsfFRp.centerY() + fDescent3;
                this.rJCQt16 = fCenterY;
                this.mK94T = fCenterY + fDescent4 + fDescent3;
            } else {
                int i16 = this.zDWsfFRp.bottom;
                this.rJCQt16 = (i16 - fDescent4) - fDescent3;
                this.mK94T = i16;
            }
        }
        int i17 = iAXYSYCVY2 & 8388615;
        if (i17 == 1) {
            this.rtsRj = this.zDWsfFRp.centerX() - (fMeasureText3 / 2.0f);
            this.nyeBEo = this.zDWsfFRp.centerX() - (fMeasureText4 / 2.0f);
        } else if (i17 != 5) {
            int i18 = this.zDWsfFRp.left;
            this.rtsRj = i18;
            this.nyeBEo = i18;
        } else {
            int i19 = this.zDWsfFRp.right;
            this.rtsRj = i19 - fMeasureText3;
            this.nyeBEo = i19 - fMeasureText4;
        }
        oZ7qYn();
        jNLC3lHE(f10);
        bzHsCEa(f11);
    }

    public void akPTh9t(TimeInterpolator timeInterpolator) {
        this.oFBLnx7 = timeInterpolator;
        jdF33N();
    }

    public CharSequence bsO5Vo() {
        return this.f4bPf;
    }

    public final void bzHsCEa(float f10) {
        osx7Pl0E(f10);
        boolean z10 = u4hrVG5i && this.kOOHmYh != 1.0f;
        this.ydGaB1bU = z10;
        if (z10) {
            zPJpxWz();
        }
        androidx.core.view.B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public final void c1pvtY(float f10) {
        this.osx7Pl0E.left = eTQUrp(this.zDWsfFRp.left, this.ivfTYNl.left, f10, this.zlPyDfl);
        this.osx7Pl0E.top = eTQUrp(this.rJCQt16, this.jAM6dcNA, f10, this.zlPyDfl);
        this.osx7Pl0E.right = eTQUrp(this.zDWsfFRp.right, this.ivfTYNl.right, f10, this.zlPyDfl);
        this.osx7Pl0E.bottom = eTQUrp(this.zDWsfFRp.bottom, this.ivfTYNl.bottom, f10, this.zlPyDfl);
    }

    public void ceTXybVl(Typeface typeface) {
        if (this.fk0tr != typeface) {
            this.fk0tr = typeface;
            jdF33N();
        }
    }

    public void d3penA(int i10) {
        if (this.oZ7qYn != i10) {
            this.oZ7qYn = i10;
            jdF33N();
        }
    }

    public final void dUI84(float f10) {
        boolean z10;
        float f11;
        boolean z11;
        if (this.ceTXybVl == null) {
            return;
        }
        float fWidth = this.ivfTYNl.width();
        float fWidth2 = this.zDWsfFRp.width();
        if (eImdmIyv(f10, this.zPJpxWz)) {
            f11 = this.zPJpxWz;
            this.bzHsCEa = 1.0f;
            Typeface typeface = this.eImdmIyv;
            Typeface typeface2 = this.sMxPLer;
            if (typeface != typeface2) {
                this.eImdmIyv = typeface2;
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            float f12 = this.rjljd6i;
            Typeface typeface3 = this.eImdmIyv;
            Typeface typeface4 = this.c1pvtY;
            if (typeface3 != typeface4) {
                this.eImdmIyv = typeface4;
                z10 = true;
            } else {
                z10 = false;
            }
            if (eImdmIyv(f10, f12)) {
                this.bzHsCEa = 1.0f;
            } else {
                this.bzHsCEa = f10 / this.rjljd6i;
            }
            float f13 = this.zPJpxWz / this.rjljd6i;
            fWidth = fWidth2 * f13 > fWidth ? Math.min(fWidth / f13, fWidth2) : fWidth2;
            f11 = f12;
            z11 = z10;
        }
        if (fWidth > 0.0f) {
            z11 = this.jNLC3lHE != f11 || this.oqgjooY || z11;
            this.jNLC3lHE = f11;
            this.oqgjooY = false;
        }
        if (this.d3penA == null || z11) {
            this.htsFy.setTextSize(this.jNLC3lHE);
            this.htsFy.setTypeface(this.eImdmIyv);
            this.htsFy.setLinearText(this.bzHsCEa != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.ceTXybVl, this.htsFy, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.d3penA)) {
                return;
            }
            this.d3penA = charSequenceEllipsize;
            this.sgXstV = zDWsfFRp(charSequenceEllipsize);
        }
    }

    public final void eLbhX59K() {
        ivfTYNl(this.eLbhX59K);
    }

    public void egsKh(ColorStateList colorStateList) {
        if (this.mTWLV != colorStateList) {
            this.mTWLV = colorStateList;
            jdF33N();
        }
    }

    public void f4bPf(int i10) {
        androidx.appcompat.widget.UvR31Td uvR31TdOyaOvpOs = androidx.appcompat.widget.UvR31Td.oyaOvpOs(this.eszJ2B0a.getContext(), i10, phbrmr.JQAVH.TextAppearance);
        int i11 = phbrmr.JQAVH.TextAppearance_android_textColor;
        if (uvR31TdOyaOvpOs.rtsRj(i11)) {
            this.uYRSwDm = uvR31TdOyaOvpOs.eLbhX59K(i11);
        }
        int i12 = phbrmr.JQAVH.TextAppearance_android_textSize;
        if (uvR31TdOyaOvpOs.rtsRj(i12)) {
            this.zPJpxWz = uvR31TdOyaOvpOs.osx7Pl0E(i12, (int) this.zPJpxWz);
        }
        this.qCP0O = uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_shadowColor, 0);
        this.supclA = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDx, 0.0f);
        this.cn2fu = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDy, 0.0f);
        this.gbFHS2 = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowRadius, 0.0f);
        uvR31TdOyaOvpOs.c1pvtY();
        this.sMxPLer = wtGiK9b(i10);
        jdF33N();
    }

    public void fIz14cTt(ColorStateList colorStateList) {
        if (this.yxejkub != colorStateList) {
            this.yxejkub = colorStateList;
            jdF33N();
        }
    }

    public void fk0tr(int i10, int i11, int i12, int i13) {
        if (gA0EO(this.ivfTYNl, i10, i11, i12, i13)) {
            return;
        }
        this.ivfTYNl.set(i10, i11, i12, i13);
        this.oqgjooY = true;
        nyeBEo();
    }

    public void gOqrBax(float f10) {
        float fAXYSYCVY = znp7wap.MY3jR.aXYSYCVY(f10, 0.0f, 1.0f);
        if (fAXYSYCVY != this.eLbhX59K) {
            this.eLbhX59K = fAXYSYCVY;
            eLbhX59K();
        }
    }

    public void hOK23P5(ColorStateList colorStateList) {
        if (this.uTIfLNK0 != colorStateList) {
            this.uTIfLNK0 = colorStateList;
            jdF33N();
        }
    }

    public final void ivfTYNl(float f10) {
        c1pvtY(f10);
        this.n84TFkA9 = eTQUrp(this.rtsRj, this.oyaOvpOs, f10, this.zlPyDfl);
        this.bsO5Vo = eTQUrp(this.rJCQt16, this.jAM6dcNA, f10, this.zlPyDfl);
        this.jdF33N = eTQUrp(this.nyeBEo, this.wtGiK9b, f10, this.zlPyDfl);
        this.gA0EO = eTQUrp(this.mK94T, this.eTQUrp, f10, this.zlPyDfl);
        jNLC3lHE(eTQUrp(this.rjljd6i, this.zPJpxWz, f10, this.oFBLnx7));
        bzHsCEa(eTQUrp(this.qLLw0g, this.q1ORKN, f10, this.oFBLnx7));
        if (this.uYRSwDm != this.uTIfLNK0) {
            this.htsFy.setColor(eszJ2B0a(jAM6dcNA(), mTWLV(), f10));
        } else {
            this.htsFy.setColor(mTWLV());
        }
        this.htsFy.setShadowLayer(eTQUrp(this.e13FQ6, this.gbFHS2, f10, null), eTQUrp(this.ajI4U, this.supclA, f10, null), eTQUrp(this.yRhi0ouT, this.cn2fu, f10, null), eszJ2B0a(this.iQPti, this.qCP0O, f10));
        if (this.mTWLV != this.yxejkub) {
            this.pXVfQS.setColor(eszJ2B0a(rJCQt16(), yxejkub(), f10));
        } else {
            this.pXVfQS.setColor(yxejkub());
        }
        this.pXVfQS.setShadowLayer(eTQUrp(this.asrpyB, this.rCZ0V, f10, null), eTQUrp(this.k1RnCK1W, this.pGHyP, f10, null), eTQUrp(this.pIeOLUO0, this.zgyCN88q, f10, null), eszJ2B0a(this.cNOKsX, this.ax4dV, f10));
        androidx.core.view.B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public final int jAM6dcNA() {
        int[] iArr = this.akPTh9t;
        return iArr != null ? this.uTIfLNK0.getColorForState(iArr, 0) : this.uTIfLNK0.getDefaultColor();
    }

    public final void jNLC3lHE(float f10) {
        dUI84(f10);
        boolean z10 = u4hrVG5i && this.bzHsCEa != 1.0f;
        this.ydGaB1bU = z10;
        if (z10) {
            qLLw0g();
        }
        androidx.core.view.B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public void jdF33N() {
        if (this.eszJ2B0a.getHeight() <= 0 || this.eszJ2B0a.getWidth() <= 0) {
            return;
        }
        aXYSYCVY();
        eLbhX59K();
    }

    public final boolean kOOHmYh(int[] iArr) {
        this.akPTh9t = iArr;
        if (!mK94T()) {
            return false;
        }
        jdF33N();
        return true;
    }

    public void m7KrVcu(int i10) {
        if (this.dUI84 != i10) {
            this.dUI84 = i10;
            jdF33N();
        }
    }

    public final boolean mK94T() {
        ColorStateList colorStateList = this.uYRSwDm;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.uTIfLNK0;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public int mTWLV() {
        int[] iArr = this.akPTh9t;
        return iArr != null ? this.uYRSwDm.getColorForState(iArr, 0) : this.uYRSwDm.getDefaultColor();
    }

    public void myMyVU(ColorStateList colorStateList) {
        if (this.uYRSwDm != colorStateList) {
            this.uYRSwDm = colorStateList;
            jdF33N();
        }
    }

    public Typeface n84TFkA9() {
        Typeface typeface = this.c1pvtY;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void nyeBEo() {
        this.aXYSYCVY = this.ivfTYNl.width() > 0 && this.ivfTYNl.height() > 0 && this.zDWsfFRp.width() > 0 && this.zDWsfFRp.height() > 0;
    }

    public final void oZ7qYn() {
        Bitmap bitmap = this.aNB31q;
        if (bitmap != null) {
            bitmap.recycle();
            this.aNB31q = null;
        }
        Bitmap bitmap2 = this.rrOpSI;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.rrOpSI = null;
        }
    }

    public void oqgjooY(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.ceTXybVl)) {
            this.ceTXybVl = charSequence;
            this.d3penA = null;
            oZ7qYn();
            jdF33N();
        }
    }

    public final void osx7Pl0E(float f10) {
        boolean z10;
        float f11;
        boolean z11;
        if (this.f4bPf == null) {
            return;
        }
        float fWidth = this.ivfTYNl.width();
        float fWidth2 = this.zDWsfFRp.width();
        if (eImdmIyv(f10, this.q1ORKN)) {
            f11 = this.q1ORKN;
            this.kOOHmYh = 1.0f;
            Typeface typeface = this.egsKh;
            Typeface typeface2 = this.fk0tr;
            if (typeface != typeface2) {
                this.egsKh = typeface2;
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            float f12 = this.qLLw0g;
            Typeface typeface3 = this.egsKh;
            Typeface typeface4 = this.z3luKc;
            if (typeface3 != typeface4) {
                this.egsKh = typeface4;
                z10 = true;
            } else {
                z10 = false;
            }
            if (eImdmIyv(f10, f12)) {
                this.kOOHmYh = 1.0f;
            } else {
                this.kOOHmYh = f10 / this.qLLw0g;
            }
            float f13 = this.q1ORKN / this.qLLw0g;
            fWidth = fWidth2 * f13 > fWidth ? Math.min(fWidth / f13, fWidth2) : fWidth2;
            f11 = f12;
            z11 = z10;
        }
        if (fWidth > 0.0f) {
            z11 = this.wZvYQ != f11 || this.oqgjooY || z11;
            this.wZvYQ = f11;
            this.oqgjooY = false;
        }
        if (this.myMyVU == null || z11) {
            this.pXVfQS.setTextSize(this.wZvYQ);
            this.pXVfQS.setTypeface(this.egsKh);
            this.pXVfQS.setLinearText(this.kOOHmYh != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.f4bPf, this.pXVfQS, fWidth, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, this.myMyVU)) {
                return;
            }
            this.myMyVU = charSequenceEllipsize;
            this.sgXstV = zDWsfFRp(charSequenceEllipsize);
        }
    }

    public int oyaOvpOs() {
        return this.dUI84;
    }

    public Typeface q1ORKN() {
        Typeface typeface = this.fk0tr;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public final void qLLw0g() {
        if (this.aNB31q != null || this.zDWsfFRp.isEmpty() || TextUtils.isEmpty(this.d3penA)) {
            return;
        }
        ivfTYNl(0.0f);
        this.sVizei = this.htsFy.ascent();
        this.m7KrVcu = this.htsFy.descent();
        TextPaint textPaint = this.htsFy;
        CharSequence charSequence = this.d3penA;
        int iRound = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
        int iRound2 = Math.round(this.m7KrVcu - this.sVizei);
        if (iRound <= 0 || iRound2 <= 0) {
            return;
        }
        this.aNB31q = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.aNB31q);
        CharSequence charSequence2 = this.d3penA;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, iRound2 - this.htsFy.descent(), this.htsFy);
        if (this.fIz14cTt == null) {
            this.fIz14cTt = new Paint(3);
        }
    }

    public final int rJCQt16() {
        int[] iArr = this.akPTh9t;
        return iArr != null ? this.yxejkub.getColorForState(iArr, 0) : this.yxejkub.getDefaultColor();
    }

    public void rjljd6i(Canvas canvas) {
        Canvas canvas2;
        float fAscent;
        float fAscent2;
        int iSave = canvas.save();
        if (this.d3penA == null || !this.aXYSYCVY) {
            canvas2 = canvas;
        } else {
            float f10 = this.n84TFkA9;
            float f11 = this.bsO5Vo;
            float f12 = this.jdF33N;
            float f13 = this.gA0EO;
            boolean z10 = this.ydGaB1bU && this.aNB31q != null;
            if (z10) {
                fAscent = this.sVizei * this.bzHsCEa;
                fAscent2 = this.yiLiUsMh * this.kOOHmYh;
            } else {
                fAscent = this.pXVfQS.ascent() * this.kOOHmYh;
                this.pXVfQS.descent();
                fAscent2 = this.pXVfQS.ascent() * this.kOOHmYh;
                this.pXVfQS.descent();
            }
            if (z10) {
                f11 += fAscent;
                f13 += fAscent2;
            }
            float f14 = f13;
            int iSave2 = canvas.save();
            if (TextUtils.isEmpty(this.f4bPf)) {
                canvas2 = canvas;
            } else {
                float f15 = this.kOOHmYh;
                if (f15 != 1.0f) {
                    canvas.scale(f15, f15, f12, f14);
                }
                if (z10) {
                    canvas.drawBitmap(this.rrOpSI, f12, f14, this.hOK23P5);
                    canvas2 = canvas;
                } else {
                    CharSequence charSequence = this.myMyVU;
                    canvas2 = canvas;
                    canvas2.drawText(charSequence, 0, charSequence.length(), f12, f14, this.pXVfQS);
                }
                canvas2.restoreToCount(iSave2);
            }
            float f16 = this.bzHsCEa;
            if (f16 != 1.0f) {
                canvas2.scale(f16, f16, f10, f11);
            }
            if (z10) {
                canvas2.drawBitmap(this.aNB31q, f10, f11, this.fIz14cTt);
            } else {
                CharSequence charSequence2 = this.d3penA;
                Canvas canvas3 = canvas2;
                canvas3.drawText(charSequence2, 0, charSequence2.length(), f10, f11, this.htsFy);
                canvas2 = canvas3;
            }
        }
        canvas2.restoreToCount(iSave);
    }

    public void rrOpSI(int i10) {
        androidx.appcompat.widget.UvR31Td uvR31TdOyaOvpOs = androidx.appcompat.widget.UvR31Td.oyaOvpOs(this.eszJ2B0a.getContext(), i10, phbrmr.JQAVH.TextAppearance);
        int i11 = phbrmr.JQAVH.TextAppearance_android_textColor;
        if (uvR31TdOyaOvpOs.rtsRj(i11)) {
            this.uTIfLNK0 = uvR31TdOyaOvpOs.eLbhX59K(i11);
        }
        int i12 = phbrmr.JQAVH.TextAppearance_android_textSize;
        if (uvR31TdOyaOvpOs.rtsRj(i12)) {
            this.rjljd6i = uvR31TdOyaOvpOs.osx7Pl0E(i12, (int) this.rjljd6i);
        }
        this.iQPti = uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_shadowColor, 0);
        this.ajI4U = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDx, 0.0f);
        this.yRhi0ouT = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDy, 0.0f);
        this.e13FQ6 = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowRadius, 0.0f);
        uvR31TdOyaOvpOs.c1pvtY();
        this.c1pvtY = wtGiK9b(i10);
        jdF33N();
    }

    public Typeface rtsRj() {
        Typeface typeface = this.z3luKc;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public CharSequence sMxPLer() {
        return this.ceTXybVl;
    }

    public void sVizei(Typeface typeface) {
        if (this.z3luKc != typeface) {
            this.z3luKc = typeface;
            jdF33N();
        }
    }

    public void sgXstV(Typeface typeface) {
        if (this.sMxPLer != typeface) {
            this.sMxPLer = typeface;
            jdF33N();
        }
    }

    public int uTIfLNK0() {
        return this.oZ7qYn;
    }

    public Typeface uYRSwDm() {
        Typeface typeface = this.sMxPLer;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void wZvYQ(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f4bPf)) {
            this.f4bPf = charSequence;
            this.myMyVU = null;
            oZ7qYn();
            jdF33N();
        }
    }

    public final Typeface wtGiK9b(int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.getContext().obtainStyledAttributes(i10, new int[]{R.attr.fontFamily});
        try {
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                return Typeface.create(string, 0);
            }
            return null;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void ydGaB1bU(int i10, int i11, int i12, int i13) {
        if (gA0EO(this.zDWsfFRp, i10, i11, i12, i13)) {
            return;
        }
        this.zDWsfFRp.set(i10, i11, i12, i13);
        this.oqgjooY = true;
        nyeBEo();
    }

    public void yiLiUsMh(Typeface typeface) {
        if (this.c1pvtY != typeface) {
            this.c1pvtY = typeface;
            jdF33N();
        }
    }

    public int yxejkub() {
        int[] iArr = this.akPTh9t;
        return iArr != null ? this.mTWLV.getColorForState(iArr, 0) : this.mTWLV.getDefaultColor();
    }

    public void z3luKc(int i10) {
        androidx.appcompat.widget.UvR31Td uvR31TdOyaOvpOs = androidx.appcompat.widget.UvR31Td.oyaOvpOs(this.eszJ2B0a.getContext(), i10, phbrmr.JQAVH.TextAppearance);
        int i11 = phbrmr.JQAVH.TextAppearance_android_textColor;
        if (uvR31TdOyaOvpOs.rtsRj(i11)) {
            this.mTWLV = uvR31TdOyaOvpOs.eLbhX59K(i11);
        }
        int i12 = phbrmr.JQAVH.TextAppearance_android_textSize;
        if (uvR31TdOyaOvpOs.rtsRj(i12)) {
            this.q1ORKN = uvR31TdOyaOvpOs.osx7Pl0E(i12, (int) this.q1ORKN);
        }
        this.ax4dV = uvR31TdOyaOvpOs.qLLw0g(phbrmr.JQAVH.TextAppearance_android_shadowColor, 0);
        this.pGHyP = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDx, 0.0f);
        this.zgyCN88q = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowDy, 0.0f);
        this.rCZ0V = uvR31TdOyaOvpOs.rjljd6i(phbrmr.JQAVH.TextAppearance_android_shadowRadius, 0.0f);
        uvR31TdOyaOvpOs.c1pvtY();
        this.fk0tr = wtGiK9b(i10);
        jdF33N();
    }

    public final boolean zDWsfFRp(CharSequence charSequence) {
        return (androidx.core.view.B7egvu.mK94T(this.eszJ2B0a) == 1 ? wavr5b6k.U080F.zDWsfFRp : wavr5b6k.U080F.eLbhX59K).eszJ2B0a(charSequence, 0, charSequence.length());
    }

    public final void zPJpxWz() {
        if (this.rrOpSI != null || this.zDWsfFRp.isEmpty() || TextUtils.isEmpty(this.myMyVU)) {
            return;
        }
        ivfTYNl(0.0f);
        this.yiLiUsMh = this.pXVfQS.ascent();
        this.gOqrBax = this.pXVfQS.descent();
        TextPaint textPaint = this.pXVfQS;
        CharSequence charSequence = this.myMyVU;
        int iRound = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
        int iRound2 = Math.round(this.gOqrBax - this.yiLiUsMh);
        if (iRound <= 0 || iRound2 <= 0) {
            return;
        }
        this.rrOpSI = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(this.rrOpSI);
        CharSequence charSequence2 = this.myMyVU;
        canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, iRound2 - this.pXVfQS.descent(), this.pXVfQS);
        if (this.hOK23P5 == null) {
            this.hOK23P5 = new Paint(3);
        }
    }
}
