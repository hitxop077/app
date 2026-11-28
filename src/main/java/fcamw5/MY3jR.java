package fcamw5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.H8UuVVi;
import com.google.android.material.internal.IMpOqqn;
import easypay.manager.Constants;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import q2br1ibc.GU39Hcg;
import q2br1ibc.HicDZW;
import q2br1ibc.Lx1jI;
import q2br1ibc.W7Cnq5;
import qphrm.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends HicDZW implements H8UuVVi.AAnYcst {
    public static final int dUMDR3 = Bv3FS.Widget_MaterialComponents_Tooltip;
    public static final int utI2b6 = RFQ3AA8.tooltipStyle;
    public CharSequence c7YX1WU9;
    public final H8UuVVi egwiL;
    public int gWHlGdCk;
    public final View.OnLayoutChangeListener hPPIn;
    public int iAc5tE;
    public float iKLSkMU1;
    public final Paint.FontMetrics jac3rpKK;
    public int jjhZYMmG;
    public float kTQyJgB;
    public boolean mmRtg;
    public float pl7gz;
    public final float qfNLGfG;
    public int rNBr2J6;
    public final Rect tEbMphw;
    public int tsE7SX;
    public final Context unpHX;
    public int vzUOf;
    public float xDFeab8G;

    /* JADX INFO: renamed from: fcamw5.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class ViewOnLayoutChangeListenerC1368MY3jR implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC1368MY3jR() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            MY3jR.this.oG3PNj(view);
        }
    }

    public MY3jR(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.jac3rpKK = new Paint.FontMetrics();
        H8UuVVi h8UuVVi = new H8UuVVi(this);
        this.egwiL = h8UuVVi;
        this.hPPIn = new ViewOnLayoutChangeListenerC1368MY3jR();
        this.tEbMphw = new Rect();
        this.xDFeab8G = 1.0f;
        this.kTQyJgB = 1.0f;
        this.qfNLGfG = 0.5f;
        this.iKLSkMU1 = 0.5f;
        this.pl7gz = 1.0f;
        this.unpHX = context;
        h8UuVVi.dUI84().density = context.getResources().getDisplayMetrics().density;
        h8UuVVi.dUI84().setTextAlign(Paint.Align.CENTER);
    }

    private void aB0u11(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(this.unpHX, attributeSet, VVpVRy.Tooltip, i10, i11, new int[0]);
        this.iAc5tE = this.unpHX.getResources().getDimensionPixelSize(N1vNRFSd.mtrl_tooltip_arrowSize);
        boolean z10 = typedArrayRjljd6i.getBoolean(VVpVRy.Tooltip_showMarker, true);
        this.mmRtg = z10;
        if (z10) {
            setShapeAppearanceModel(gA0EO().bsO5Vo().rtsRj(k1RnCK1W()).uTIfLNK0());
        } else {
            this.iAc5tE = 0;
        }
        nZaGFW(typedArrayRjljd6i.getText(VVpVRy.Tooltip_android_text));
        LNd998w lNd998wOZ7qYn = qphrm.RFQ3AA8.oZ7qYn(this.unpHX, typedArrayRjljd6i, VVpVRy.Tooltip_android_textAppearance);
        if (lNd998wOZ7qYn != null) {
            int i12 = VVpVRy.Tooltip_android_textColor;
            if (typedArrayRjljd6i.hasValue(i12)) {
                lNd998wOZ7qYn.qLLw0g(qphrm.RFQ3AA8.eszJ2B0a(this.unpHX, typedArrayRjljd6i, i12));
            }
        }
        rE2D9ww(lNd998wOZ7qYn);
        oqgjooY(ColorStateList.valueOf(typedArrayRjljd6i.getColor(VVpVRy.Tooltip_backgroundTint, rhrh7l5.MY3jR.rjljd6i(xg1i86h.LNd998w.mTWLV(rhrh7l5.MY3jR.eLbhX59K(this.unpHX, R.attr.colorBackground, MY3jR.class.getCanonicalName()), 229), xg1i86h.LNd998w.mTWLV(rhrh7l5.MY3jR.eLbhX59K(this.unpHX, RFQ3AA8.colorOnBackground, MY3jR.class.getCanonicalName()), Constants.ACTION_REMOVE_NB_LAYOUT)))));
        qCP0O(ColorStateList.valueOf(rhrh7l5.MY3jR.eLbhX59K(this.unpHX, RFQ3AA8.colorSurface, MY3jR.class.getCanonicalName())));
        this.vzUOf = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Tooltip_android_padding, 0);
        this.tsE7SX = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Tooltip_android_minWidth, 0);
        this.rNBr2J6 = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Tooltip_android_minHeight, 0);
        this.gWHlGdCk = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Tooltip_android_layout_margin, 0);
        typedArrayRjljd6i.recycle();
    }

    public static MY3jR asrpyB(Context context, AttributeSet attributeSet, int i10, int i11) {
        MY3jR mY3jR = new MY3jR(context, attributeSet, i10, i11);
        mY3jR.aB0u11(attributeSet, i10, i11);
        return mY3jR;
    }

    private float zgyCN88q() {
        this.egwiL.dUI84().getFontMetrics(this.jac3rpKK);
        Paint.FontMetrics fontMetrics = this.jac3rpKK;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    public final float ax4dV(Rect rect) {
        return rect.centerY() - zgyCN88q();
    }

    public final void cNOKsX(Canvas canvas) {
        if (this.c7YX1WU9 == null) {
            return;
        }
        Rect bounds = getBounds();
        int iAx4dV = (int) ax4dV(bounds);
        if (this.egwiL.ivfTYNl() != null) {
            this.egwiL.dUI84().drawableState = getState();
            this.egwiL.uYRSwDm(this.unpHX);
            this.egwiL.dUI84().setAlpha((int) (this.pl7gz * 255.0f));
        }
        CharSequence charSequence = this.c7YX1WU9;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iAx4dV, this.egwiL.dUI84());
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fPGHyP = pGHyP();
        float f10 = (float) (-((((double) this.iAc5tE) * Math.sqrt(2.0d)) - ((double) this.iAc5tE)));
        canvas.scale(this.xDFeab8G, this.kTQyJgB, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.iKLSkMU1));
        canvas.translate(fPGHyP, f10);
        super.draw(canvas);
        cNOKsX(canvas);
        canvas.restore();
    }

    @Override // com.google.android.material.internal.H8UuVVi.AAnYcst
    public void eszJ2B0a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.egwiL.dUI84().getTextSize(), this.rNBr2J6);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.vzUOf * 2) + u4hrVG5i(), this.tsE7SX);
    }

    public final W7Cnq5 k1RnCK1W() {
        float f10 = -pGHyP();
        float fWidth = ((float) (((double) getBounds().width()) - (((double) this.iAc5tE) * Math.sqrt(2.0d)))) / 2.0f;
        return new Lx1jI(new GU39Hcg(this.iAc5tE), Math.min(Math.max(f10, -fWidth), fWidth));
    }

    public void nZaGFW(CharSequence charSequence) {
        if (TextUtils.equals(this.c7YX1WU9, charSequence)) {
            return;
        }
        this.c7YX1WU9 = charSequence;
        this.egwiL.uTIfLNK0(true);
        invalidateSelf();
    }

    public final void oG3PNj(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.jjhZYMmG = iArr[0];
        view.getWindowVisibleDisplayFrame(this.tEbMphw);
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.mmRtg) {
            setShapeAppearanceModel(gA0EO().bsO5Vo().rtsRj(k1RnCK1W()).uTIfLNK0());
        }
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable, com.google.android.material.internal.H8UuVVi.AAnYcst
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final float pGHyP() {
        int i10;
        if (((this.tEbMphw.right - getBounds().right) - this.jjhZYMmG) - this.gWHlGdCk < 0) {
            i10 = ((this.tEbMphw.right - getBounds().right) - this.jjhZYMmG) - this.gWHlGdCk;
        } else {
            if (((this.tEbMphw.left - getBounds().left) - this.jjhZYMmG) + this.gWHlGdCk <= 0) {
                return 0.0f;
            }
            i10 = ((this.tEbMphw.left - getBounds().left) - this.jjhZYMmG) + this.gWHlGdCk;
        }
        return i10;
    }

    public void pIeOLUO0(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.hPPIn);
    }

    public void pv6OM(float f10) {
        this.iKLSkMU1 = 1.2f;
        this.xDFeab8G = f10;
        this.kTQyJgB = f10;
        this.pl7gz = dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, 0.19f, 1.0f, f10);
        invalidateSelf();
    }

    public void rE2D9ww(LNd998w lNd998w) {
        this.egwiL.qLLw0g(lNd998w, this.unpHX);
    }

    public void sgCXktTD(View view) {
        if (view == null) {
            return;
        }
        oG3PNj(view);
        view.addOnLayoutChangeListener(this.hPPIn);
    }

    public final float u4hrVG5i() {
        CharSequence charSequence = this.c7YX1WU9;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.egwiL.oZ7qYn(charSequence.toString());
    }
}
