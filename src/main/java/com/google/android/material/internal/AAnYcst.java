package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public float aNB31q;
    public float aXYSYCVY;
    public float ajI4U;
    public float akPTh9t;
    public float baBvqf;
    public float bsO5Vo;
    public final TextPaint bzHsCEa;
    public Typeface c1pvtY;
    public boolean ceTXybVl;
    public StaticLayout cn2fu;
    public final Rect dUI84;
    public float dhljW;
    public float e13FQ6;
    public Typeface eImdmIyv;
    public boolean eLbhX59K;
    public Typeface eTQUrp;
    public CharSequence egsKh;
    public final View eszJ2B0a;
    public boolean f4bPf;
    public float fIz14cTt;
    public qphrm.MY3jR gA0EO;
    public final TextPaint gOqrBax;
    public float gbFHS2;
    public int[] hOK23P5;
    public ColorStateList htsFy;
    public float ivfTYNl;
    public float jAM6dcNA;
    public TimeInterpolator jNLC3lHE;
    public qphrm.MY3jR jdF33N;
    public TimeInterpolator kOOHmYh;
    public float m7KrVcu;
    public Typeface mK94T;
    public int mTWLV;
    public Bitmap myMyVU;
    public float n84TFkA9;
    public Typeface nyeBEo;
    public float oFBLnx7;
    public final Rect oZ7qYn;
    public float oqgjooY;
    public int osx7Pl0E;
    public float oyaOvpOs;
    public float pXVfQS;
    public float qCP0O;
    public float rJCQt16;
    public final RectF rjljd6i;
    public int rrOpSI;
    public float rtsRj;
    public Typeface sMxPLer;
    public float sVizei;
    public Paint sgXstV;
    public float supclA;
    public ColorStateList uYRSwDm;
    public float wZvYQ;
    public Typeface wtGiK9b;
    public CharSequence yRhi0ouT;
    public float ydGaB1bU;
    public boolean yiLiUsMh;
    public ColorStateList yxejkub;
    public CharSequence z3luKc;
    public float zDWsfFRp;
    public ColorStateList zlPyDfl;
    public static final boolean ax4dV = false;
    public static final Paint asrpyB = null;
    public int zPJpxWz = 16;
    public int qLLw0g = 16;
    public float q1ORKN = 15.0f;
    public float uTIfLNK0 = 15.0f;
    public TextUtils.TruncateAt fk0tr = TextUtils.TruncateAt.END;
    public boolean d3penA = true;
    public int iQPti = 1;
    public float rCZ0V = 0.0f;
    public float pGHyP = 1.0f;
    public int zgyCN88q = Jg4Z0Io9.uYRSwDm;

    /* JADX INFO: renamed from: com.google.android.material.internal.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0857AAnYcst implements qphrm.MY3jR.InterfaceC2210MY3jR {
        public C0857AAnYcst() {
        }

        @Override // qphrm.MY3jR.InterfaceC2210MY3jR
        public void eszJ2B0a(Typeface typeface) {
            AAnYcst.this.pIeOLUO0(typeface);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements qphrm.MY3jR.InterfaceC2210MY3jR {
        public MY3jR() {
        }

        @Override // qphrm.MY3jR.InterfaceC2210MY3jR
        public void eszJ2B0a(Typeface typeface) {
            AAnYcst.this.qCP0O(typeface);
        }
    }

    public AAnYcst(View view) {
        this.eszJ2B0a = view;
        TextPaint textPaint = new TextPaint(129);
        this.gOqrBax = textPaint;
        this.bzHsCEa = new TextPaint(textPaint);
        this.oZ7qYn = new Rect();
        this.dUI84 = new Rect();
        this.rjljd6i = new RectF();
        this.ivfTYNl = ivfTYNl();
        kOOHmYh(view.getContext().getResources().getConfiguration());
    }

    public static int eszJ2B0a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    public static boolean hOK23P5(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    public static boolean htsFy(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    public static float jNLC3lHE(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return dkax3h0.MY3jR.eszJ2B0a(f10, f11, f12);
    }

    public void aB0u11(boolean z10) {
        this.eLbhX59K = z10;
    }

    public CharSequence aNB31q() {
        return this.z3luKc;
    }

    public final void aXYSYCVY(boolean z10) {
        StaticLayout staticLayout;
        rjljd6i(1.0f, z10);
        CharSequence charSequence = this.egsKh;
        if (charSequence != null && (staticLayout = this.cn2fu) != null) {
            this.yRhi0ouT = TextUtils.ellipsize(charSequence, this.gOqrBax, staticLayout.getWidth(), this.fk0tr);
        }
        CharSequence charSequence2 = this.yRhi0ouT;
        float fWZvYQ = 0.0f;
        if (charSequence2 != null) {
            this.qCP0O = wZvYQ(this.gOqrBax, charSequence2);
        } else {
            this.qCP0O = 0.0f;
        }
        int iAXYSYCVY = androidx.core.view.AXWzg4r.aXYSYCVY(this.qLLw0g, this.ceTXybVl ? 1 : 0);
        int i10 = iAXYSYCVY & 112;
        if (i10 == 48) {
            this.jAM6dcNA = this.oZ7qYn.top;
        } else if (i10 != 80) {
            this.jAM6dcNA = this.oZ7qYn.centerY() - ((this.gOqrBax.descent() - this.gOqrBax.ascent()) / 2.0f);
        } else {
            this.jAM6dcNA = this.oZ7qYn.bottom + this.gOqrBax.ascent();
        }
        int i11 = iAXYSYCVY & 8388615;
        if (i11 == 1) {
            this.oyaOvpOs = this.oZ7qYn.centerX() - (this.qCP0O / 2.0f);
        } else if (i11 != 5) {
            this.oyaOvpOs = this.oZ7qYn.left;
        } else {
            this.oyaOvpOs = this.oZ7qYn.right - this.qCP0O;
        }
        rjljd6i(0.0f, z10);
        StaticLayout staticLayout2 = this.cn2fu;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.cn2fu;
        if (staticLayout3 == null || this.iQPti <= 1) {
            CharSequence charSequence3 = this.egsKh;
            if (charSequence3 != null) {
                fWZvYQ = wZvYQ(this.gOqrBax, charSequence3);
            }
        } else {
            fWZvYQ = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.cn2fu;
        this.mTWLV = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iAXYSYCVY2 = androidx.core.view.AXWzg4r.aXYSYCVY(this.zPJpxWz, this.ceTXybVl ? 1 : 0);
        int i12 = iAXYSYCVY2 & 112;
        if (i12 == 48) {
            this.rJCQt16 = this.dUI84.top;
        } else if (i12 != 80) {
            this.rJCQt16 = this.dUI84.centerY() - (height / 2.0f);
        } else {
            this.rJCQt16 = (this.dUI84.bottom - height) + this.gOqrBax.descent();
        }
        int i13 = iAXYSYCVY2 & 8388615;
        if (i13 == 1) {
            this.rtsRj = this.dUI84.centerX() - (fWZvYQ / 2.0f);
        } else if (i13 != 5) {
            this.rtsRj = this.dUI84.left;
        } else {
            this.rtsRj = this.dUI84.right - fWZvYQ;
        }
        zPJpxWz();
        nZaGFW(this.aXYSYCVY);
    }

    public void ajI4U(int i10) {
        this.osx7Pl0E = i10;
    }

    public void akPTh9t() {
        oqgjooY(false);
    }

    public void asrpyB(int i10) {
        if (this.zPJpxWz != i10) {
            this.zPJpxWz = i10;
            akPTh9t();
        }
    }

    public void ax4dV(ColorStateList colorStateList) {
        if (this.uYRSwDm != colorStateList) {
            this.uYRSwDm = colorStateList;
            akPTh9t();
        }
    }

    public void bJd1xA(TimeInterpolator timeInterpolator) {
        this.kOOHmYh = timeInterpolator;
        akPTh9t();
    }

    public void baBvqf(Rect rect) {
        pXVfQS(rect.left, rect.top, rect.right, rect.bottom);
    }

    public Typeface bsO5Vo() {
        Typeface typeface = this.sMxPLer;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public final boolean bzHsCEa(CharSequence charSequence, boolean z10) {
        return (z10 ? wavr5b6k.U080F.zDWsfFRp : wavr5b6k.U080F.eLbhX59K).eszJ2B0a(charSequence, 0, charSequence.length());
    }

    public final int c1pvtY(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.hOK23P5;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final boolean cNOKsX(Typeface typeface) {
        qphrm.MY3jR mY3jR = this.jdF33N;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
        if (this.nyeBEo == typeface) {
            return false;
        }
        this.nyeBEo = typeface;
        Typeface typefaceAXYSYCVY = qphrm.GU39Hcg.aXYSYCVY(this.eszJ2B0a.getContext().getResources().getConfiguration(), typeface);
        this.eTQUrp = typefaceAXYSYCVY;
        if (typefaceAXYSYCVY == null) {
            typefaceAXYSYCVY = this.nyeBEo;
        }
        this.mK94T = typefaceAXYSYCVY;
        return true;
    }

    public void cSo0B(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.z3luKc, charSequence)) {
            this.z3luKc = charSequence;
            this.egsKh = null;
            zPJpxWz();
            akPTh9t();
        }
    }

    public int ceTXybVl() {
        StaticLayout staticLayout = this.cn2fu;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public void cn2fu(float f10) {
        if (this.uTIfLNK0 != f10) {
            this.uTIfLNK0 = f10;
            akPTh9t();
        }
    }

    public float d3penA() {
        return this.cn2fu.getSpacingAdd();
    }

    public final void dUI84(float f10) {
        float f11;
        rrOpSI(f10);
        if (!this.eLbhX59K) {
            this.n84TFkA9 = jNLC3lHE(this.rtsRj, this.oyaOvpOs, f10, this.jNLC3lHE);
            this.bsO5Vo = jNLC3lHE(this.rJCQt16, this.jAM6dcNA, f10, this.jNLC3lHE);
            nZaGFW(f10);
            f11 = f10;
        } else if (f10 < this.ivfTYNl) {
            this.n84TFkA9 = this.rtsRj;
            this.bsO5Vo = this.rJCQt16;
            nZaGFW(0.0f);
            f11 = 0.0f;
        } else {
            this.n84TFkA9 = this.oyaOvpOs;
            this.bsO5Vo = this.jAM6dcNA - Math.max(0, this.osx7Pl0E);
            nZaGFW(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = dkax3h0.MY3jR.aXYSYCVY;
        oFBLnx7(1.0f - jNLC3lHE(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        zgyCN88q(jNLC3lHE(1.0f, 0.0f, f10, timeInterpolator));
        if (this.yxejkub != this.uYRSwDm) {
            this.gOqrBax.setColor(eszJ2B0a(eImdmIyv(), sMxPLer(), f11));
        } else {
            this.gOqrBax.setColor(sMxPLer());
        }
        int i10 = Build.VERSION.SDK_INT;
        float f12 = this.oFBLnx7;
        float f13 = this.gbFHS2;
        if (f12 != f13) {
            this.gOqrBax.setLetterSpacing(jNLC3lHE(f13, f12, f10, timeInterpolator));
        } else {
            this.gOqrBax.setLetterSpacing(f12);
        }
        this.fIz14cTt = jNLC3lHE(this.dhljW, this.wZvYQ, f10, null);
        this.sVizei = jNLC3lHE(this.pXVfQS, this.akPTh9t, f10, null);
        this.m7KrVcu = jNLC3lHE(this.baBvqf, this.oqgjooY, f10, null);
        int iEszJ2B0a = eszJ2B0a(c1pvtY(this.zlPyDfl), c1pvtY(this.htsFy), f10);
        this.rrOpSI = iEszJ2B0a;
        this.gOqrBax.setShadowLayer(this.fIz14cTt, this.sVizei, this.m7KrVcu, iEszJ2B0a);
        if (this.eLbhX59K) {
            this.gOqrBax.setAlpha((int) (zDWsfFRp(f10) * this.gOqrBax.getAlpha()));
            if (i10 >= 31) {
                TextPaint textPaint = this.gOqrBax;
                textPaint.setShadowLayer(this.fIz14cTt, this.sVizei, this.m7KrVcu, rhrh7l5.MY3jR.eszJ2B0a(this.rrOpSI, textPaint.getAlpha()));
            }
        }
        B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public void dhljW(ColorStateList colorStateList) {
        if (this.yxejkub == colorStateList && this.uYRSwDm == colorStateList) {
            return;
        }
        this.yxejkub = colorStateList;
        this.uYRSwDm = colorStateList;
        akPTh9t();
    }

    public final boolean e13FQ6(Typeface typeface) {
        qphrm.MY3jR mY3jR = this.gA0EO;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
        if (this.eImdmIyv == typeface) {
            return false;
        }
        this.eImdmIyv = typeface;
        Typeface typefaceAXYSYCVY = qphrm.GU39Hcg.aXYSYCVY(this.eszJ2B0a.getContext().getResources().getConfiguration(), typeface);
        this.c1pvtY = typefaceAXYSYCVY;
        if (typefaceAXYSYCVY == null) {
            typefaceAXYSYCVY = this.eImdmIyv;
        }
        this.sMxPLer = typefaceAXYSYCVY;
        return true;
    }

    public final int eImdmIyv() {
        return c1pvtY(this.uYRSwDm);
    }

    public final void eLbhX59K() {
        dUI84(this.aXYSYCVY);
    }

    public float eTQUrp() {
        sVizei(this.bzHsCEa);
        return (-this.bzHsCEa.ascent()) + this.bzHsCEa.descent();
    }

    public int egsKh() {
        return this.zgyCN88q;
    }

    public float f4bPf() {
        return this.cn2fu.getSpacingMultiplier();
    }

    public final void fIz14cTt(TextPaint textPaint) {
        textPaint.setTextSize(this.uTIfLNK0);
        textPaint.setTypeface(this.sMxPLer);
        textPaint.setLetterSpacing(this.oFBLnx7);
    }

    public float fk0tr() {
        return this.aXYSYCVY;
    }

    public Typeface gA0EO() {
        Typeface typeface = this.mK94T;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void gGesuy64(int i10) {
        if (i10 != this.iQPti) {
            this.iQPti = i10;
            zPJpxWz();
            akPTh9t();
        }
    }

    public final boolean gOqrBax() {
        ColorStateList colorStateList = this.yxejkub;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.uYRSwDm;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void gbFHS2(ColorStateList colorStateList) {
        if (this.yxejkub != colorStateList) {
            this.yxejkub = colorStateList;
            akPTh9t();
        }
    }

    public void iQPti(Rect rect) {
        yRhi0ouT(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final float ivfTYNl() {
        float f10 = this.zDWsfFRp;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    public float jAM6dcNA() {
        fIz14cTt(this.bzHsCEa);
        return -this.bzHsCEa.ascent();
    }

    public float jdF33N() {
        return this.q1ORKN;
    }

    public void jwHWK(TimeInterpolator timeInterpolator) {
        this.jNLC3lHE = timeInterpolator;
        akPTh9t();
    }

    public void k1RnCK1W(float f10) {
        if (this.q1ORKN != f10) {
            this.q1ORKN = f10;
            akPTh9t();
        }
    }

    public void kOOHmYh(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.eImdmIyv;
            if (typeface != null) {
                this.c1pvtY = qphrm.GU39Hcg.aXYSYCVY(configuration, typeface);
            }
            Typeface typeface2 = this.nyeBEo;
            if (typeface2 != null) {
                this.eTQUrp = qphrm.GU39Hcg.aXYSYCVY(configuration, typeface2);
            }
            Typeface typeface3 = this.c1pvtY;
            if (typeface3 == null) {
                typeface3 = this.eImdmIyv;
            }
            this.sMxPLer = typeface3;
            Typeface typeface4 = this.eTQUrp;
            if (typeface4 == null) {
                typeface4 = this.nyeBEo;
            }
            this.mK94T = typeface4;
            oqgjooY(true);
        }
    }

    public TextUtils.TruncateAt m7KrVcu() {
        return this.fk0tr;
    }

    public int mK94T() {
        return this.mTWLV;
    }

    public ColorStateList mTWLV() {
        return this.yxejkub;
    }

    public int myMyVU() {
        return this.iQPti;
    }

    public float n84TFkA9() {
        return this.uTIfLNK0;
    }

    public final void nZaGFW(float f10) {
        oZ7qYn(f10);
        boolean z10 = ax4dV && this.ydGaB1bU != 1.0f;
        this.f4bPf = z10;
        if (z10) {
            uYRSwDm();
        }
        B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public int nyeBEo() {
        return this.zPJpxWz;
    }

    public void o2Yc6s8(XR9Xco xR9Xco) {
        if (xR9Xco != null) {
            oqgjooY(true);
        }
    }

    public final void oFBLnx7(float f10) {
        this.e13FQ6 = f10;
        B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public void oG3PNj(float f10) {
        this.pGHyP = f10;
    }

    public final void oZ7qYn(float f10) {
        rjljd6i(f10, false);
    }

    public void oZuW0(TextUtils.TruncateAt truncateAt) {
        this.fk0tr = truncateAt;
        akPTh9t();
    }

    public void oqgjooY(boolean z10) {
        if ((this.eszJ2B0a.getHeight() <= 0 || this.eszJ2B0a.getWidth() <= 0) && !z10) {
            return;
        }
        aXYSYCVY(z10);
        eLbhX59K();
    }

    public final boolean osx7Pl0E(CharSequence charSequence) {
        boolean zYiLiUsMh = yiLiUsMh();
        return this.d3penA ? bzHsCEa(charSequence, zYiLiUsMh) : zYiLiUsMh;
    }

    public final float oyaOvpOs(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.qCP0O / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.ceTXybVl ? rectF.left + this.qCP0O : this.oZ7qYn.right;
        }
        return this.ceTXybVl ? this.oZ7qYn.right : rectF.left + this.qCP0O;
    }

    public void pGHyP(int i10) {
        qphrm.LNd998w lNd998w = new qphrm.LNd998w(this.eszJ2B0a.getContext(), i10);
        if (lNd998w.rjljd6i() != null) {
            this.uYRSwDm = lNd998w.rjljd6i();
        }
        if (lNd998w.zPJpxWz() != 0.0f) {
            this.q1ORKN = lNd998w.zPJpxWz();
        }
        ColorStateList colorStateList = lNd998w.eLbhX59K;
        if (colorStateList != null) {
            this.zlPyDfl = colorStateList;
        }
        this.pXVfQS = lNd998w.oZ7qYn;
        this.baBvqf = lNd998w.rjljd6i;
        this.dhljW = lNd998w.zPJpxWz;
        this.gbFHS2 = lNd998w.q1ORKN;
        qphrm.MY3jR mY3jR = this.jdF33N;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
        this.jdF33N = new qphrm.MY3jR(new C0857AAnYcst(), lNd998w.ivfTYNl());
        lNd998w.oZ7qYn(this.eszJ2B0a.getContext(), this.jdF33N);
        akPTh9t();
    }

    public void pIeOLUO0(Typeface typeface) {
        if (cNOKsX(typeface)) {
            akPTh9t();
        }
    }

    public void pXVfQS(int i10, int i11, int i12, int i13) {
        if (htsFy(this.oZ7qYn, i10, i11, i12, i13)) {
            return;
        }
        this.oZ7qYn.set(i10, i11, i12, i13);
        this.yiLiUsMh = true;
    }

    public final boolean pfHToxF(int[] iArr) {
        this.hOK23P5 = iArr;
        if (!gOqrBax()) {
            return false;
        }
        akPTh9t();
        return true;
    }

    public void pv6OM(int i10) {
        this.zgyCN88q = i10;
    }

    public final boolean pwNLHN6() {
        if (this.iQPti > 1) {
            return (!this.ceTXybVl || this.eLbhX59K) && !this.f4bPf;
        }
        return false;
    }

    public void q1ORKN(Canvas canvas) {
        int iSave = canvas.save();
        if (this.egsKh == null || this.rjljd6i.width() <= 0.0f || this.rjljd6i.height() <= 0.0f) {
            return;
        }
        this.gOqrBax.setTextSize(this.aNB31q);
        float f10 = this.n84TFkA9;
        float f11 = this.bsO5Vo;
        boolean z10 = this.f4bPf && this.myMyVU != null;
        float f12 = this.ydGaB1bU;
        if (f12 != 1.0f && !this.eLbhX59K) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.myMyVU, f10, f11, this.sgXstV);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!pwNLHN6() || (this.eLbhX59K && this.aXYSYCVY <= this.ivfTYNl)) {
            canvas.translate(f10, f11);
            this.cn2fu.draw(canvas);
        } else {
            uTIfLNK0(canvas, this.n84TFkA9 - this.cn2fu.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void qCP0O(Typeface typeface) {
        if (e13FQ6(typeface)) {
            akPTh9t();
        }
    }

    public final StaticLayout qLLw0g(int i10, float f10, boolean z10) {
        StaticLayout staticLayoutEszJ2B0a = null;
        try {
            staticLayoutEszJ2B0a = Jg4Z0Io9.aXYSYCVY(this.z3luKc, this.gOqrBax, (int) f10).zDWsfFRp(this.fk0tr).dUI84(z10).eLbhX59K(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : sgXstV()).osx7Pl0E(false).rjljd6i(i10).oZ7qYn(this.rCZ0V, this.pGHyP).ivfTYNl(this.zgyCN88q).zPJpxWz(null).eszJ2B0a();
        } catch (Jg4Z0Io9.MY3jR e10) {
            e10.getCause().getMessage();
        }
        return (StaticLayout) wodoxfe.HicDZW.dUI84(staticLayoutEszJ2B0a);
    }

    public void r5PETn(boolean z10) {
        this.d3penA = z10;
    }

    public void rCZ0V(float f10) {
        if (this.gbFHS2 != f10) {
            this.gbFHS2 = f10;
            akPTh9t();
        }
    }

    public void rD35B(Typeface typeface) {
        boolean zE13FQ6 = e13FQ6(typeface);
        boolean zCNOKsX = cNOKsX(typeface);
        if (zE13FQ6 || zCNOKsX) {
            akPTh9t();
        }
    }

    public void rE2D9ww(float f10) {
        this.rCZ0V = f10;
    }

    public int rJCQt16() {
        return this.qLLw0g;
    }

    public final void rjljd6i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.z3luKc == null) {
            return;
        }
        float fWidth = this.oZ7qYn.width();
        float fWidth2 = this.dUI84.width();
        if (hOK23P5(f10, 1.0f)) {
            f11 = this.uTIfLNK0;
            f12 = this.oFBLnx7;
            this.ydGaB1bU = 1.0f;
            typeface = this.sMxPLer;
        } else {
            float f13 = this.q1ORKN;
            float f14 = this.gbFHS2;
            Typeface typeface2 = this.mK94T;
            if (hOK23P5(f10, 0.0f)) {
                this.ydGaB1bU = 1.0f;
            } else {
                this.ydGaB1bU = jNLC3lHE(this.q1ORKN, this.uTIfLNK0, f10, this.kOOHmYh) / this.q1ORKN;
            }
            float f15 = this.uTIfLNK0 / this.q1ORKN;
            fWidth = (z10 || this.eLbhX59K || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.aNB31q != f11;
            boolean z13 = this.supclA != f12;
            boolean z14 = this.wtGiK9b != typeface;
            StaticLayout staticLayout = this.cn2fu;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.yiLiUsMh;
            this.aNB31q = f11;
            this.supclA = f12;
            this.wtGiK9b = typeface;
            this.yiLiUsMh = false;
            this.gOqrBax.setLinearText(this.ydGaB1bU != 1.0f);
            z11 = z15;
        }
        if (this.egsKh == null || z11) {
            this.gOqrBax.setTextSize(this.aNB31q);
            this.gOqrBax.setTypeface(this.wtGiK9b);
            this.gOqrBax.setLetterSpacing(this.supclA);
            this.ceTXybVl = osx7Pl0E(this.z3luKc);
            StaticLayout staticLayoutQLLw0g = qLLw0g(pwNLHN6() ? this.iQPti : 1, fWidth, this.ceTXybVl);
            this.cn2fu = staticLayoutQLLw0g;
            this.egsKh = staticLayoutQLLw0g.getText();
        }
    }

    public final void rrOpSI(float f10) {
        if (this.eLbhX59K) {
            this.rjljd6i.set(f10 < this.ivfTYNl ? this.dUI84 : this.oZ7qYn);
            return;
        }
        this.rjljd6i.left = jNLC3lHE(this.dUI84.left, this.oZ7qYn.left, f10, this.jNLC3lHE);
        this.rjljd6i.top = jNLC3lHE(this.rJCQt16, this.jAM6dcNA, f10, this.jNLC3lHE);
        this.rjljd6i.right = jNLC3lHE(this.dUI84.right, this.oZ7qYn.right, f10, this.jNLC3lHE);
        this.rjljd6i.bottom = jNLC3lHE(this.dUI84.bottom, this.oZ7qYn.bottom, f10, this.jNLC3lHE);
    }

    public final float rtsRj(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.qCP0O / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.ceTXybVl ? this.oZ7qYn.left : this.oZ7qYn.right - this.qCP0O;
        }
        return this.ceTXybVl ? this.oZ7qYn.right - this.qCP0O : this.oZ7qYn.left;
    }

    public int sMxPLer() {
        return c1pvtY(this.yxejkub);
    }

    public final void sVizei(TextPaint textPaint) {
        textPaint.setTextSize(this.q1ORKN);
        textPaint.setTypeface(this.mK94T);
        textPaint.setLetterSpacing(this.gbFHS2);
    }

    public void sgCXktTD(float f10) {
        this.zDWsfFRp = f10;
        this.ivfTYNl = ivfTYNl();
    }

    public final Layout.Alignment sgXstV() {
        int iAXYSYCVY = androidx.core.view.AXWzg4r.aXYSYCVY(this.zPJpxWz, this.ceTXybVl ? 1 : 0) & 7;
        if (iAXYSYCVY == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iAXYSYCVY != 5) {
            return this.ceTXybVl ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.ceTXybVl ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    public void supclA(int i10) {
        if (this.qLLw0g != i10) {
            this.qLLw0g = i10;
            akPTh9t();
        }
    }

    public void u4hrVG5i(float f10) {
        float fAXYSYCVY = znp7wap.MY3jR.aXYSYCVY(f10, 0.0f, 1.0f);
        if (fAXYSYCVY != this.aXYSYCVY) {
            this.aXYSYCVY = fAXYSYCVY;
            eLbhX59K();
        }
    }

    public final void uTIfLNK0(Canvas canvas, float f10, float f11) {
        int alpha = this.gOqrBax.getAlpha();
        canvas.translate(f10, f11);
        if (!this.eLbhX59K) {
            this.gOqrBax.setAlpha((int) (this.ajI4U * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.gOqrBax;
                textPaint.setShadowLayer(this.fIz14cTt, this.sVizei, this.m7KrVcu, rhrh7l5.MY3jR.eszJ2B0a(this.rrOpSI, textPaint.getAlpha()));
            }
            this.cn2fu.draw(canvas);
        }
        if (!this.eLbhX59K) {
            this.gOqrBax.setAlpha((int) (this.e13FQ6 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.gOqrBax;
            textPaint2.setShadowLayer(this.fIz14cTt, this.sVizei, this.m7KrVcu, rhrh7l5.MY3jR.eszJ2B0a(this.rrOpSI, textPaint2.getAlpha()));
        }
        int lineBaseline = this.cn2fu.getLineBaseline(0);
        CharSequence charSequence = this.yRhi0ouT;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.gOqrBax);
        if (i10 >= 31) {
            this.gOqrBax.setShadowLayer(this.fIz14cTt, this.sVizei, this.m7KrVcu, this.rrOpSI);
        }
        if (this.eLbhX59K) {
            return;
        }
        String strTrim = this.yRhi0ouT.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.gOqrBax.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.cn2fu.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.gOqrBax);
    }

    public final void uYRSwDm() {
        if (this.myMyVU != null || this.dUI84.isEmpty() || TextUtils.isEmpty(this.egsKh)) {
            return;
        }
        dUI84(0.0f);
        int width = this.cn2fu.getWidth();
        int height = this.cn2fu.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.myMyVU = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.cn2fu.draw(new Canvas(this.myMyVU));
        if (this.sgXstV == null) {
            this.sgXstV = new Paint(3);
        }
    }

    public final float wZvYQ(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public float wtGiK9b() {
        sVizei(this.bzHsCEa);
        return -this.bzHsCEa.ascent();
    }

    public void yRhi0ouT(int i10, int i11, int i12, int i13) {
        if (htsFy(this.dUI84, i10, i11, i12, i13)) {
            return;
        }
        this.dUI84.set(i10, i11, i12, i13);
        this.yiLiUsMh = true;
    }

    public TimeInterpolator ydGaB1bU() {
        return this.jNLC3lHE;
    }

    public final boolean yiLiUsMh() {
        return B7egvu.mK94T(this.eszJ2B0a) == 1;
    }

    public void yxejkub(RectF rectF, int i10, int i11) {
        this.ceTXybVl = osx7Pl0E(this.z3luKc);
        rectF.left = Math.max(rtsRj(i10, i11), this.oZ7qYn.left);
        rectF.top = this.oZ7qYn.top;
        rectF.right = Math.min(oyaOvpOs(rectF, i10, i11), this.oZ7qYn.right);
        rectF.bottom = this.oZ7qYn.top + jAM6dcNA();
    }

    public float z3luKc() {
        return this.ivfTYNl;
    }

    public final float zDWsfFRp(float f10) {
        float f11 = this.ivfTYNl;
        return f10 <= f11 ? dkax3h0.MY3jR.aXYSYCVY(1.0f, 0.0f, this.zDWsfFRp, f11, f10) : dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, f11, 1.0f, f10);
    }

    public final void zPJpxWz() {
        Bitmap bitmap = this.myMyVU;
        if (bitmap != null) {
            bitmap.recycle();
            this.myMyVU = null;
        }
    }

    public final void zgyCN88q(float f10) {
        this.ajI4U = f10;
        B7egvu.zlPyDfl(this.eszJ2B0a);
    }

    public void zlPyDfl(int i10) {
        qphrm.LNd998w lNd998w = new qphrm.LNd998w(this.eszJ2B0a.getContext(), i10);
        if (lNd998w.rjljd6i() != null) {
            this.yxejkub = lNd998w.rjljd6i();
        }
        if (lNd998w.zPJpxWz() != 0.0f) {
            this.uTIfLNK0 = lNd998w.zPJpxWz();
        }
        ColorStateList colorStateList = lNd998w.eLbhX59K;
        if (colorStateList != null) {
            this.htsFy = colorStateList;
        }
        this.akPTh9t = lNd998w.oZ7qYn;
        this.oqgjooY = lNd998w.rjljd6i;
        this.wZvYQ = lNd998w.zPJpxWz;
        this.oFBLnx7 = lNd998w.q1ORKN;
        qphrm.MY3jR mY3jR = this.gA0EO;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
        this.gA0EO = new qphrm.MY3jR(new MY3jR(), lNd998w.ivfTYNl());
        lNd998w.oZ7qYn(this.eszJ2B0a.getContext(), this.gA0EO);
        akPTh9t();
    }
}
