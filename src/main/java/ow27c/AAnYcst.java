package ow27c;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.B7egvu;
import com.google.android.material.card.MaterialCardView;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import g13xi.W7Cnq5;
import q2br1ibc.HicDZW;
import q2br1ibc.N1vNRFSd;
import q2br1ibc.SFMiYa;
import q2br1ibc.XbU7b;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public static final Drawable eTQUrp;
    public static final double mK94T = Math.cos(Math.toRadians(45.0d));
    public final TimeInterpolator bsO5Vo;
    public final int c1pvtY;
    public int dUI84;
    public final HicDZW eLbhX59K;
    public final MaterialCardView eszJ2B0a;
    public int ivfTYNl;
    public HicDZW jAM6dcNA;
    public LayerDrawable mTWLV;
    public ValueAnimator n84TFkA9;
    public int oZ7qYn;
    public int osx7Pl0E;
    public boolean oyaOvpOs;
    public ColorStateList q1ORKN;
    public ColorStateList qLLw0g;
    public HicDZW rJCQt16;
    public Drawable rjljd6i;
    public final int sMxPLer;
    public SFMiYa uTIfLNK0;
    public ColorStateList uYRSwDm;
    public Drawable yxejkub;
    public final HicDZW zDWsfFRp;
    public Drawable zPJpxWz;
    public final Rect aXYSYCVY = new Rect();
    public boolean rtsRj = false;
    public float eImdmIyv = 0.0f;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends InsetDrawable {
        public MY3jR(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        eTQUrp = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public AAnYcst(MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.eszJ2B0a = materialCardView;
        HicDZW hicDZW = new HicDZW(materialCardView.getContext(), attributeSet, i10, i11);
        this.eLbhX59K = hicDZW;
        hicDZW.sVizei(materialCardView.getContext());
        hicDZW.oFBLnx7(-12303292);
        SFMiYa.AAnYcst aAnYcstBsO5Vo = hicDZW.gA0EO().bsO5Vo();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, VVpVRy.CardView, i10, Bv3FS.CardView);
        int i12 = VVpVRy.CardView_cardCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            aAnYcstBsO5Vo.yxejkub(typedArrayObtainStyledAttributes.getDimension(i12, 0.0f));
        }
        this.zDWsfFRp = new HicDZW();
        kOOHmYh(aAnYcstBsO5Vo.uTIfLNK0());
        this.bsO5Vo = JQAVH.dUI84(materialCardView.getContext(), RFQ3AA8.motionEasingLinearInterpolator, dkax3h0.MY3jR.eszJ2B0a);
        this.sMxPLer = JQAVH.osx7Pl0E(materialCardView.getContext(), RFQ3AA8.motionDurationShort2, 300);
        this.c1pvtY = JQAVH.osx7Pl0E(materialCardView.getContext(), RFQ3AA8.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, ValueAnimator valueAnimator) {
        aAnYcst.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        aAnYcst.zPJpxWz.setAlpha((int) (255.0f * fFloatValue));
        aAnYcst.eImdmIyv = fFloatValue;
    }

    public void aNB31q(boolean z10) {
        fIz14cTt(z10, false);
    }

    public void aXYSYCVY(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.eImdmIyv : this.eImdmIyv;
        ValueAnimator valueAnimator = this.n84TFkA9;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n84TFkA9 = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.eImdmIyv, f10);
        this.n84TFkA9 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ow27c.MY3jR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                AAnYcst.eszJ2B0a(this.eszJ2B0a, valueAnimator2);
            }
        });
        this.n84TFkA9.setInterpolator(this.bsO5Vo);
        this.n84TFkA9.setDuration((long) ((z10 ? this.sMxPLer : this.c1pvtY) * f11));
        this.n84TFkA9.start();
    }

    public void akPTh9t(int i10) {
        if (i10 == this.oZ7qYn) {
            return;
        }
        this.oZ7qYn = i10;
        qCP0O();
    }

    public void baBvqf() {
        Drawable drawable = this.rjljd6i;
        Drawable drawableOyaOvpOs = pXVfQS() ? oyaOvpOs() : this.zDWsfFRp;
        this.rjljd6i = drawableOyaOvpOs;
        if (drawable != drawableOyaOvpOs) {
            gbFHS2(drawableOyaOvpOs);
        }
    }

    public final float bsO5Vo() {
        if (this.eszJ2B0a.getPreventCornerOverlap() && this.eszJ2B0a.getUseCompatPadding()) {
            return (float) ((1.0d - mK94T) * ((double) this.eszJ2B0a.getCardViewRadius()));
        }
        return 0.0f;
    }

    public void bzHsCEa(float f10) {
        this.eLbhX59K.htsFy(f10);
        HicDZW hicDZW = this.zDWsfFRp;
        if (hicDZW != null) {
            hicDZW.htsFy(f10);
        }
        HicDZW hicDZW2 = this.jAM6dcNA;
        if (hicDZW2 != null) {
            hicDZW2.htsFy(f10);
        }
    }

    public ColorStateList c1pvtY() {
        return this.qLLw0g;
    }

    public void ceTXybVl(TypedArray typedArray) {
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialCardView_strokeColor);
        this.uYRSwDm = colorStateListEszJ2B0a;
        if (colorStateListEszJ2B0a == null) {
            this.uYRSwDm = ColorStateList.valueOf(-1);
        }
        this.oZ7qYn = typedArray.getDimensionPixelSize(VVpVRy.MaterialCardView_strokeWidth, 0);
        boolean z10 = typedArray.getBoolean(VVpVRy.MaterialCardView_android_checkable, false);
        this.oyaOvpOs = z10;
        this.eszJ2B0a.setLongClickable(z10);
        this.q1ORKN = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialCardView_checkedIconTint);
        sVizei(qphrm.RFQ3AA8.ivfTYNl(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialCardView_checkedIcon));
        hOK23P5(typedArray.getDimensionPixelSize(VVpVRy.MaterialCardView_checkedIconSize, 0));
        rrOpSI(typedArray.getDimensionPixelSize(VVpVRy.MaterialCardView_checkedIconMargin, 0));
        this.dUI84 = typedArray.getInteger(VVpVRy.MaterialCardView_checkedIconGravity, 8388661);
        ColorStateList colorStateListEszJ2B0a2 = qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialCardView_rippleColor);
        this.qLLw0g = colorStateListEszJ2B0a2;
        if (colorStateListEszJ2B0a2 == null) {
            this.qLLw0g = ColorStateList.valueOf(rhrh7l5.MY3jR.zDWsfFRp(this.eszJ2B0a, RFQ3AA8.colorControlHighlight));
        }
        sgXstV(qphrm.RFQ3AA8.eszJ2B0a(this.eszJ2B0a.getContext(), typedArray, VVpVRy.MaterialCardView_cardForegroundColor));
        cn2fu();
        oFBLnx7();
        qCP0O();
        this.eszJ2B0a.setBackgroundInternal(jdF33N(this.eLbhX59K));
        Drawable drawableOyaOvpOs = pXVfQS() ? oyaOvpOs() : this.zDWsfFRp;
        this.rjljd6i = drawableOyaOvpOs;
        this.eszJ2B0a.setForeground(jdF33N(drawableOyaOvpOs));
    }

    public final void cn2fu() {
        Drawable drawable;
        if (zmj5nmx.AAnYcst.eszJ2B0a && (drawable = this.yxejkub) != null) {
            ((RippleDrawable) drawable).setColor(this.qLLw0g);
            return;
        }
        HicDZW hicDZW = this.rJCQt16;
        if (hicDZW != null) {
            hicDZW.oqgjooY(this.qLLw0g);
        }
    }

    public void d3penA(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.mTWLV != null) {
            if (this.eszJ2B0a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(osx7Pl0E() * 2.0f);
                iCeil2 = (int) Math.ceil(ivfTYNl() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = egsKh() ? ((i10 - this.ivfTYNl) - this.osx7Pl0E) - iCeil2 : this.ivfTYNl;
            int i15 = z3luKc() ? this.ivfTYNl : ((i11 - this.ivfTYNl) - this.osx7Pl0E) - iCeil;
            int i16 = egsKh() ? this.ivfTYNl : ((i10 - this.ivfTYNl) - this.osx7Pl0E) - iCeil2;
            int i17 = z3luKc() ? ((i11 - this.ivfTYNl) - this.osx7Pl0E) - iCeil : this.ivfTYNl;
            if (B7egvu.mK94T(this.eszJ2B0a) == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.mTWLV.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    public final boolean dUI84() {
        return this.eLbhX59K.hOK23P5();
    }

    public final boolean dhljW() {
        return this.eszJ2B0a.getPreventCornerOverlap() && dUI84() && this.eszJ2B0a.getUseCompatPadding();
    }

    public SFMiYa eImdmIyv() {
        return this.uTIfLNK0;
    }

    public final float eLbhX59K() {
        return Math.max(Math.max(zDWsfFRp(this.uTIfLNK0.rJCQt16(), this.eLbhX59K.d3penA()), zDWsfFRp(this.uTIfLNK0.rtsRj(), this.eLbhX59K.f4bPf())), Math.max(zDWsfFRp(this.uTIfLNK0.qLLw0g(), this.eLbhX59K.oyaOvpOs()), zDWsfFRp(this.uTIfLNK0.rjljd6i(), this.eLbhX59K.rtsRj())));
    }

    public ColorStateList eTQUrp() {
        return this.uYRSwDm;
    }

    public final boolean egsKh() {
        return (this.dUI84 & 8388613) == 8388613;
    }

    public void f4bPf(boolean z10) {
        this.rtsRj = z10;
    }

    public void fIz14cTt(boolean z10, boolean z11) {
        Drawable drawable = this.zPJpxWz;
        if (drawable != null) {
            if (z11) {
                aXYSYCVY(z10);
            } else {
                drawable.setAlpha(z10 ? 255 : 0);
                this.eImdmIyv = z10 ? 1.0f : 0.0f;
            }
        }
    }

    public boolean fk0tr() {
        return this.oyaOvpOs;
    }

    public boolean gA0EO() {
        return this.rtsRj;
    }

    public void gOqrBax(float f10) {
        kOOHmYh(this.uTIfLNK0.sMxPLer(f10));
        this.rjljd6i.invalidateSelf();
        if (dhljW() || htsFy()) {
            zlPyDfl();
        }
        if (dhljW()) {
            supclA();
        }
    }

    public final void gbFHS2(Drawable drawable) {
        if (this.eszJ2B0a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.eszJ2B0a.getForeground()).setDrawable(drawable);
        } else {
            this.eszJ2B0a.setForeground(jdF33N(drawable));
        }
    }

    public void hOK23P5(int i10) {
        this.osx7Pl0E = i10;
    }

    public final boolean htsFy() {
        return this.eszJ2B0a.getPreventCornerOverlap() && !dUI84();
    }

    public final float ivfTYNl() {
        return this.eszJ2B0a.getMaxCardElevation() + (dhljW() ? eLbhX59K() : 0.0f);
    }

    public int jAM6dcNA() {
        return this.osx7Pl0E;
    }

    public void jNLC3lHE(ColorStateList colorStateList) {
        this.qLLw0g = colorStateList;
        cn2fu();
    }

    public final Drawable jdF33N(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.eszJ2B0a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(osx7Pl0E());
            iCeil = (int) Math.ceil(ivfTYNl());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new MY3jR(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    public void kOOHmYh(SFMiYa sFMiYa) {
        this.uTIfLNK0 = sFMiYa;
        this.eLbhX59K.setShapeAppearanceModel(sFMiYa);
        HicDZW hicDZW = this.eLbhX59K;
        hicDZW.zlPyDfl(!hicDZW.hOK23P5());
        HicDZW hicDZW2 = this.zDWsfFRp;
        if (hicDZW2 != null) {
            hicDZW2.setShapeAppearanceModel(sFMiYa);
        }
        HicDZW hicDZW3 = this.jAM6dcNA;
        if (hicDZW3 != null) {
            hicDZW3.setShapeAppearanceModel(sFMiYa);
        }
        HicDZW hicDZW4 = this.rJCQt16;
        if (hicDZW4 != null) {
            hicDZW4.setShapeAppearanceModel(sFMiYa);
        }
    }

    public void m7KrVcu(int i10) {
        this.dUI84 = i10;
        d3penA(this.eszJ2B0a.getMeasuredWidth(), this.eszJ2B0a.getMeasuredHeight());
    }

    public int mK94T() {
        ColorStateList colorStateList = this.uYRSwDm;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public int mTWLV() {
        return this.dUI84;
    }

    public void myMyVU(ColorStateList colorStateList) {
        this.eLbhX59K.oqgjooY(colorStateList);
    }

    public float n84TFkA9() {
        return this.eLbhX59K.d3penA();
    }

    public int nyeBEo() {
        return this.oZ7qYn;
    }

    public void oFBLnx7() {
        this.eLbhX59K.akPTh9t(this.eszJ2B0a.getCardElevation());
    }

    public final Drawable oZ7qYn() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        HicDZW hicDZWZPJpxWz = zPJpxWz();
        this.rJCQt16 = hicDZWZPJpxWz;
        hicDZWZPJpxWz.oqgjooY(this.qLLw0g);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.rJCQt16);
        return stateListDrawable;
    }

    public void oqgjooY(int i10, int i11, int i12, int i13) {
        this.aXYSYCVY.set(i10, i11, i12, i13);
        zlPyDfl();
    }

    public final float osx7Pl0E() {
        return (this.eszJ2B0a.getMaxCardElevation() * 1.5f) + (dhljW() ? eLbhX59K() : 0.0f);
    }

    public final Drawable oyaOvpOs() {
        if (this.yxejkub == null) {
            this.yxejkub = rjljd6i();
        }
        if (this.mTWLV == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.yxejkub, this.zDWsfFRp, this.zPJpxWz});
            this.mTWLV = layerDrawable;
            layerDrawable.setId(2, W7Cnq5.mtrl_card_checked_layer_id);
        }
        return this.mTWLV;
    }

    public final boolean pXVfQS() {
        if (this.eszJ2B0a.isClickable()) {
            return true;
        }
        View view = this.eszJ2B0a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    public HicDZW q1ORKN() {
        return this.eLbhX59K;
    }

    public void qCP0O() {
        this.zDWsfFRp.cn2fu(this.oZ7qYn, this.uYRSwDm);
    }

    public void qLLw0g() {
        Drawable drawable = this.yxejkub;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.yxejkub.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.yxejkub.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    public int rJCQt16() {
        return this.ivfTYNl;
    }

    public final Drawable rjljd6i() {
        if (!zmj5nmx.AAnYcst.eszJ2B0a) {
            return oZ7qYn();
        }
        this.jAM6dcNA = zPJpxWz();
        return new RippleDrawable(this.qLLw0g, null, this.jAM6dcNA);
    }

    public void rrOpSI(int i10) {
        this.ivfTYNl = i10;
    }

    public ColorStateList rtsRj() {
        return this.q1ORKN;
    }

    public float sMxPLer() {
        return this.eLbhX59K.eImdmIyv();
    }

    public void sVizei(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
            this.zPJpxWz = drawableMutate;
            kvnq9ju.MY3jR.yxejkub(drawableMutate, this.q1ORKN);
            aNB31q(this.eszJ2B0a.isChecked());
        } else {
            this.zPJpxWz = eTQUrp;
        }
        LayerDrawable layerDrawable = this.mTWLV;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(W7Cnq5.mtrl_card_checked_layer_id, this.zPJpxWz);
        }
    }

    public void sgXstV(ColorStateList colorStateList) {
        HicDZW hicDZW = this.zDWsfFRp;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hicDZW.oqgjooY(colorStateList);
    }

    public void supclA() {
        if (!gA0EO()) {
            this.eszJ2B0a.setBackgroundInternal(jdF33N(this.eLbhX59K));
        }
        this.eszJ2B0a.setForeground(jdF33N(this.rjljd6i));
    }

    public ColorStateList uTIfLNK0() {
        return this.eLbhX59K.c1pvtY();
    }

    public ColorStateList uYRSwDm() {
        return this.zDWsfFRp.c1pvtY();
    }

    public void wZvYQ(ColorStateList colorStateList) {
        if (this.uYRSwDm == colorStateList) {
            return;
        }
        this.uYRSwDm = colorStateList;
        qCP0O();
    }

    public Rect wtGiK9b() {
        return this.aXYSYCVY;
    }

    public void ydGaB1bU(boolean z10) {
        this.oyaOvpOs = z10;
    }

    public void yiLiUsMh(ColorStateList colorStateList) {
        this.q1ORKN = colorStateList;
        Drawable drawable = this.zPJpxWz;
        if (drawable != null) {
            kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
        }
    }

    public Drawable yxejkub() {
        return this.zPJpxWz;
    }

    public final boolean z3luKc() {
        return (this.dUI84 & 80) == 80;
    }

    public final float zDWsfFRp(N1vNRFSd n1vNRFSd, float f10) {
        if (n1vNRFSd instanceof q2br1ibc.VVpVRy) {
            return (float) ((1.0d - mK94T) * ((double) f10));
        }
        if (n1vNRFSd instanceof XbU7b) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    public final HicDZW zPJpxWz() {
        return new HicDZW(this.uTIfLNK0);
    }

    public void zlPyDfl() {
        int iELbhX59K = (int) (((htsFy() || dhljW()) ? eLbhX59K() : 0.0f) - bsO5Vo());
        MaterialCardView materialCardView = this.eszJ2B0a;
        Rect rect = this.aXYSYCVY;
        materialCardView.zPJpxWz(rect.left + iELbhX59K, rect.top + iELbhX59K, rect.right + iELbhX59K, rect.bottom + iELbhX59K);
    }
}
