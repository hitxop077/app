package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.ZKBAd;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import q2br1ibc.Gyx10a;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;
import zmj5nmx.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public SFMiYa aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final MaterialButton eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int oyaOvpOs;
    public ColorStateList q1ORKN;
    public ColorStateList qLLw0g;
    public boolean rJCQt16;
    public PorterDuff.Mode rjljd6i;
    public LayerDrawable rtsRj;
    public Drawable uTIfLNK0;
    public int zDWsfFRp;
    public ColorStateList zPJpxWz;
    public static final boolean n84TFkA9 = true;
    public static final boolean bsO5Vo = false;
    public boolean uYRSwDm = false;
    public boolean yxejkub = false;
    public boolean mTWLV = false;
    public boolean jAM6dcNA = true;

    public MY3jR(MaterialButton materialButton, SFMiYa sFMiYa) {
        this.eszJ2B0a = materialButton;
        this.aXYSYCVY = sFMiYa;
    }

    public int aXYSYCVY() {
        return this.dUI84;
    }

    public void bsO5Vo(int i10) {
        if (this.mTWLV && this.dUI84 == i10) {
            return;
        }
        this.dUI84 = i10;
        this.mTWLV = true;
        mK94T(this.aXYSYCVY.sMxPLer(i10));
    }

    public void c1pvtY(int i10) {
        z3luKc(i10, this.osx7Pl0E);
    }

    public final void ceTXybVl(SFMiYa sFMiYa) {
        if (bsO5Vo && !this.yxejkub) {
            int iGA0EO = B7egvu.gA0EO(this.eszJ2B0a);
            int paddingTop = this.eszJ2B0a.getPaddingTop();
            int iJdF33N = B7egvu.jdF33N(this.eszJ2B0a);
            int paddingBottom = this.eszJ2B0a.getPaddingBottom();
            egsKh();
            B7egvu.gGesuy64(this.eszJ2B0a, iGA0EO, paddingTop, iJdF33N, paddingBottom);
            return;
        }
        if (osx7Pl0E() != null) {
            osx7Pl0E().setShapeAppearanceModel(sFMiYa);
        }
        if (uYRSwDm() != null) {
            uYRSwDm().setShapeAppearanceModel(sFMiYa);
        }
        if (ivfTYNl() != null) {
            ivfTYNl().setShapeAppearanceModel(sFMiYa);
        }
    }

    public final void d3penA() {
        HicDZW hicDZWOsx7Pl0E = osx7Pl0E();
        HicDZW hicDZWUYRSwDm = uYRSwDm();
        if (hicDZWOsx7Pl0E != null) {
            hicDZWOsx7Pl0E.cn2fu(this.oZ7qYn, this.qLLw0g);
            if (hicDZWUYRSwDm != null) {
                hicDZWUYRSwDm.supclA(this.oZ7qYn, this.uYRSwDm ? rhrh7l5.MY3jR.zDWsfFRp(this.eszJ2B0a, RFQ3AA8.colorSurface) : 0);
            }
        }
    }

    public final HicDZW dUI84(boolean z10) {
        LayerDrawable layerDrawable = this.rtsRj;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return n84TFkA9 ? (HicDZW) ((LayerDrawable) ((InsetDrawable) this.rtsRj.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (HicDZW) this.rtsRj.getDrawable(!z10 ? 1 : 0);
    }

    public void eImdmIyv(ColorStateList colorStateList) {
        if (this.q1ORKN != colorStateList) {
            this.q1ORKN = colorStateList;
            boolean z10 = n84TFkA9;
            if (z10 && (this.eszJ2B0a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.eszJ2B0a.getBackground()).setColor(AAnYcst.zDWsfFRp(colorStateList));
            } else {
                if (z10 || !(this.eszJ2B0a.getBackground() instanceof zmj5nmx.MY3jR)) {
                    return;
                }
                ((zmj5nmx.MY3jR) this.eszJ2B0a.getBackground()).setTintList(AAnYcst.zDWsfFRp(colorStateList));
            }
        }
    }

    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public void eTQUrp(boolean z10) {
        this.uYRSwDm = z10;
        d3penA();
    }

    public final void egsKh() {
        this.eszJ2B0a.setInternalBackground(eszJ2B0a());
        HicDZW hicDZWOsx7Pl0E = osx7Pl0E();
        if (hicDZWOsx7Pl0E != null) {
            hicDZWOsx7Pl0E.akPTh9t(this.oyaOvpOs);
            hicDZWOsx7Pl0E.setState(this.eszJ2B0a.getDrawableState());
        }
    }

    public final Drawable eszJ2B0a() {
        HicDZW hicDZW = new HicDZW(this.aXYSYCVY);
        hicDZW.sVizei(this.eszJ2B0a.getContext());
        kvnq9ju.MY3jR.yxejkub(hicDZW, this.zPJpxWz);
        PorterDuff.Mode mode = this.rjljd6i;
        if (mode != null) {
            kvnq9ju.MY3jR.mTWLV(hicDZW, mode);
        }
        hicDZW.cn2fu(this.oZ7qYn, this.qLLw0g);
        HicDZW hicDZW2 = new HicDZW(this.aXYSYCVY);
        hicDZW2.setTint(0);
        hicDZW2.supclA(this.oZ7qYn, this.uYRSwDm ? rhrh7l5.MY3jR.zDWsfFRp(this.eszJ2B0a, RFQ3AA8.colorSurface) : 0);
        if (n84TFkA9) {
            HicDZW hicDZW3 = new HicDZW(this.aXYSYCVY);
            this.uTIfLNK0 = hicDZW3;
            kvnq9ju.MY3jR.uYRSwDm(hicDZW3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(AAnYcst.zDWsfFRp(this.q1ORKN), f4bPf(new LayerDrawable(new Drawable[]{hicDZW2, hicDZW})), this.uTIfLNK0);
            this.rtsRj = rippleDrawable;
            return rippleDrawable;
        }
        zmj5nmx.MY3jR mY3jR = new zmj5nmx.MY3jR(this.aXYSYCVY);
        this.uTIfLNK0 = mY3jR;
        kvnq9ju.MY3jR.yxejkub(mY3jR, AAnYcst.zDWsfFRp(this.q1ORKN));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{hicDZW2, hicDZW, this.uTIfLNK0});
        this.rtsRj = layerDrawable;
        return f4bPf(layerDrawable);
    }

    public final InsetDrawable f4bPf(Drawable drawable) {
        return new InsetDrawable(drawable, this.eLbhX59K, this.ivfTYNl, this.zDWsfFRp, this.osx7Pl0E);
    }

    public void fk0tr(boolean z10) {
        this.jAM6dcNA = z10;
    }

    public void gA0EO(PorterDuff.Mode mode) {
        if (this.rjljd6i != mode) {
            this.rjljd6i = mode;
            if (osx7Pl0E() == null || this.rjljd6i == null) {
                return;
            }
            kvnq9ju.MY3jR.mTWLV(osx7Pl0E(), this.rjljd6i);
        }
    }

    public Gyx10a ivfTYNl() {
        LayerDrawable layerDrawable = this.rtsRj;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.rtsRj.getNumberOfLayers() > 2 ? (Gyx10a) this.rtsRj.getDrawable(2) : (Gyx10a) this.rtsRj.getDrawable(1);
    }

    public void jAM6dcNA(TypedArray typedArray) {
        this.eLbhX59K = typedArray.getDimensionPixelOffset(VVpVRy.MaterialButton_android_insetLeft, 0);
        this.zDWsfFRp = typedArray.getDimensionPixelOffset(VVpVRy.MaterialButton_android_insetRight, 0);
        this.ivfTYNl = typedArray.getDimensionPixelOffset(VVpVRy.MaterialButton_android_insetTop, 0);
        this.osx7Pl0E = typedArray.getDimensionPixelOffset(VVpVRy.MaterialButton_android_insetBottom, 0);
        int i10 = VVpVRy.MaterialButton_cornerRadius;
        if (typedArray.hasValue(i10)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i10, -1);
            this.dUI84 = dimensionPixelSize;
            mK94T(this.aXYSYCVY.sMxPLer(dimensionPixelSize));
            this.mTWLV = true;
        }
        this.oZ7qYn = typedArray.getDimensionPixelSize(VVpVRy.MaterialButton_strokeWidth, 0);
        this.rjljd6i = ZKBAd.mTWLV(typedArray.getInt(VVpVRy.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.zPJpxWz = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialButton_backgroundTint);
        this.qLLw0g = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialButton_strokeColor);
        this.q1ORKN = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialButton_rippleColor);
        this.rJCQt16 = typedArray.getBoolean(VVpVRy.MaterialButton_android_checkable, false);
        this.oyaOvpOs = typedArray.getDimensionPixelSize(VVpVRy.MaterialButton_elevation, 0);
        this.jAM6dcNA = typedArray.getBoolean(VVpVRy.MaterialButton_toggleCheckedStateOnClick, true);
        int iGA0EO = B7egvu.gA0EO(this.eszJ2B0a);
        int paddingTop = this.eszJ2B0a.getPaddingTop();
        int iJdF33N = B7egvu.jdF33N(this.eszJ2B0a);
        int paddingBottom = this.eszJ2B0a.getPaddingBottom();
        if (typedArray.hasValue(VVpVRy.MaterialButton_android_background)) {
            oyaOvpOs();
        } else {
            egsKh();
        }
        B7egvu.gGesuy64(this.eszJ2B0a, iGA0EO + this.eLbhX59K, paddingTop + this.ivfTYNl, iJdF33N + this.zDWsfFRp, paddingBottom + this.osx7Pl0E);
    }

    public void jdF33N(ColorStateList colorStateList) {
        if (this.zPJpxWz != colorStateList) {
            this.zPJpxWz = colorStateList;
            if (osx7Pl0E() != null) {
                kvnq9ju.MY3jR.yxejkub(osx7Pl0E(), this.zPJpxWz);
            }
        }
    }

    public void mK94T(SFMiYa sFMiYa) {
        this.aXYSYCVY = sFMiYa;
        ceTXybVl(sFMiYa);
    }

    public boolean mTWLV() {
        return this.rJCQt16;
    }

    public void n84TFkA9(boolean z10) {
        this.rJCQt16 = z10;
    }

    public void nyeBEo(ColorStateList colorStateList) {
        if (this.qLLw0g != colorStateList) {
            this.qLLw0g = colorStateList;
            d3penA();
        }
    }

    public ColorStateList oZ7qYn() {
        return this.q1ORKN;
    }

    public HicDZW osx7Pl0E() {
        return dUI84(false);
    }

    public void oyaOvpOs() {
        this.yxejkub = true;
        this.eszJ2B0a.setSupportBackgroundTintList(this.zPJpxWz);
        this.eszJ2B0a.setSupportBackgroundTintMode(this.rjljd6i);
    }

    public ColorStateList q1ORKN() {
        return this.zPJpxWz;
    }

    public int qLLw0g() {
        return this.oZ7qYn;
    }

    public boolean rJCQt16() {
        return this.jAM6dcNA;
    }

    public SFMiYa rjljd6i() {
        return this.aXYSYCVY;
    }

    public void rtsRj(int i10) {
        if (osx7Pl0E() != null) {
            osx7Pl0E().setTint(i10);
        }
    }

    public void sMxPLer(int i10) {
        z3luKc(this.ivfTYNl, i10);
    }

    public PorterDuff.Mode uTIfLNK0() {
        return this.rjljd6i;
    }

    public final HicDZW uYRSwDm() {
        return dUI84(true);
    }

    public void wtGiK9b(int i10) {
        if (this.oZ7qYn != i10) {
            this.oZ7qYn = i10;
            d3penA();
        }
    }

    public boolean yxejkub() {
        return this.yxejkub;
    }

    public final void z3luKc(int i10, int i11) {
        int iGA0EO = B7egvu.gA0EO(this.eszJ2B0a);
        int paddingTop = this.eszJ2B0a.getPaddingTop();
        int iJdF33N = B7egvu.jdF33N(this.eszJ2B0a);
        int paddingBottom = this.eszJ2B0a.getPaddingBottom();
        int i12 = this.ivfTYNl;
        int i13 = this.osx7Pl0E;
        this.osx7Pl0E = i11;
        this.ivfTYNl = i10;
        if (!this.yxejkub) {
            egsKh();
        }
        B7egvu.gGesuy64(this.eszJ2B0a, iGA0EO, (paddingTop + i10) - i12, iJdF33N, (paddingBottom + i11) - i13);
    }

    public int zDWsfFRp() {
        return this.ivfTYNl;
    }

    public ColorStateList zPJpxWz() {
        return this.qLLw0g;
    }
}
