package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.H8UuVVi;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import dkax3h0.GU39Hcg;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;
import p497q7.SFMiYa;
import q2br1ibc.HicDZW;
import qphrm.LNd998w;
import qphrm.RFQ3AA8;
import zmj5nmx.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends HicDZW implements Drawable.Callback, H8UuVVi.AAnYcst {
    public int b1ifR025;
    public ColorStateList c7YX1WU9;
    public PorterDuff.Mode cVvgdo;
    public float cYUiV;
    public boolean cb8NZGY;
    public int[] d2pAT;
    public boolean dJso1;
    public CharSequence dUMDR3;
    public final Path e6J7pX;
    public float egwiL;
    public int fUgw8K;
    public float fhDfH;
    public final Paint.FontMetrics fuOP47Cb;
    public final Paint gCEutX;
    public Drawable gWHlGdCk;
    public ColorStateList hPPIn;
    public float iAc5tE;
    public ColorStateList iKLSkMU1;
    public int iSYsk6K;
    public final PointF j22Ow9vN;
    public GU39Hcg jG3Kcwxd;
    public ColorFilter jLPNJQ;
    public WeakReference jMJwZ;
    public float jac3rpKK;
    public boolean jjhZYMmG;
    public Drawable kTQyJgB;
    public ColorStateList kZTVc;
    public float lMYBjm1Z;
    public int mMP995;
    public ColorStateList mmRtg;
    public final H8UuVVi n9X1Hwmn;
    public int p6iT88D;
    public final Context pJRO5;
    public GU39Hcg pLwVUFgf;
    public float pl7gz;
    public boolean qIFPdAS;
    public int qOG2riO;
    public Drawable qfNLGfG;
    public Drawable rIHX3;
    public boolean rNBr2J6;
    public ColorStateList rVVCuD;
    public final RectF rpQQ1bZ;
    public final Paint t6vEnjR;
    public float tEbMphw;
    public CharSequence tsE7SX;
    public ColorStateList unpHX;
    public boolean utI2b6;
    public TextUtils.TruncateAt uvpAZ;
    public boolean v5dmPkk;
    public float v89owQ;
    public boolean v8p4FNN;
    public ColorStateList vdTItb1;
    public int vuQglJb;
    public ColorStateList vzUOf;
    public float w8CBmK;
    public int wF4dOnYr;
    public PorterDuffColorFilter x1WJE9FH;
    public float x7Pg0Y;
    public boolean xDFeab8G;
    public float xKNXp;
    public int xcLzV;
    public float yTL1Gt;
    public static final int[] sKXAQ1t = {R.attr.state_enabled};
    public static final ShapeDrawable nQhc4EwB = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: com.google.android.material.chip.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0852MY3jR {
        void eszJ2B0a();
    }

    public MY3jR(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.egwiL = -1.0f;
        this.t6vEnjR = new Paint(1);
        this.fuOP47Cb = new Paint.FontMetrics();
        this.rpQQ1bZ = new RectF();
        this.j22Ow9vN = new PointF();
        this.e6J7pX = new Path();
        this.b1ifR025 = 255;
        this.cVvgdo = PorterDuff.Mode.SRC_IN;
        this.jMJwZ = new WeakReference(null);
        sVizei(context);
        this.pJRO5 = context;
        H8UuVVi h8UuVVi = new H8UuVVi(this);
        this.n9X1Hwmn = h8UuVVi;
        this.tsE7SX = "";
        h8UuVVi.dUI84().density = context.getResources().getDisplayMetrics().density;
        this.gCEutX = null;
        int[] iArr = sKXAQ1t;
        setState(iArr);
        uGNMI(iArr);
        this.v8p4FNN = true;
        if (AAnYcst.eszJ2B0a) {
            nQhc4EwB.setTint(-1);
        }
    }

    public static boolean eS7gMnr(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean iH2Sq1o7(LNd998w lNd998w) {
        return (lNd998w == null || lNd998w.rjljd6i() == null || !lNd998w.rjljd6i().isStateful()) ? false : true;
    }

    public static boolean jAMNa31d(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static boolean owktvLvb(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static MY3jR pv6OM(Context context, AttributeSet attributeSet, int i10, int i11) {
        MY3jR mY3jR = new MY3jR(context, attributeSet, i10, i11);
        mY3jR.hykDcAq(attributeSet, i10, i11);
        return mY3jR;
    }

    public Paint.Align aB0u11(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.tsE7SX != null) {
            float fZgyCN88q = this.x7Pg0Y + zgyCN88q() + this.xKNXp;
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                pointF.x = rect.left + fZgyCN88q;
            } else {
                pointF.x = rect.right - fZgyCN88q;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - u4hrVG5i();
        }
        return align;
    }

    public void aJzbOa5L(float f10) {
        if (this.fhDfH != f10) {
            float fZgyCN88q = zgyCN88q();
            this.fhDfH = f10;
            float fZgyCN88q2 = zgyCN88q();
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public void aaT6EaG(float f10) {
        if (this.tEbMphw != f10) {
            this.tEbMphw = f10;
            this.t6vEnjR.setStrokeWidth(f10);
            if (this.dJso1) {
                super.e13FQ6(f10);
            }
            invalidateSelf();
        }
    }

    public void ahxwvx7(TextUtils.TruncateAt truncateAt) {
        this.uvpAZ = truncateAt;
    }

    public final void asrpyB(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (kD6QDVn()) {
            float f10 = this.v89owQ + this.cYUiV;
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.pl7gz;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.pl7gz;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.pl7gz;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    public final void ax4dV(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (kD6QDVn()) {
            float f10 = this.v89owQ + this.cYUiV + this.pl7gz + this.yTL1Gt + this.w8CBmK;
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    public Drawable bJd1xA() {
        return this.rIHX3;
    }

    public void bYzRfh(RectF rectF) {
        k1RnCK1W(getBounds(), rectF);
    }

    public void bbHLTg0(Drawable drawable) {
        Drawable drawableXAepMXB = xAepMXB();
        if (drawableXAepMXB != drawable) {
            float fZgyCN88q = zgyCN88q();
            this.gWHlGdCk = drawable != null ? kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate() : null;
            float fZgyCN88q2 = zgyCN88q();
            m9CVKvQy(drawableXAepMXB);
            if (hLnhOuCL()) {
                rCZ0V(this.gWHlGdCk);
            }
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public final void c8t6q() {
        this.qfNLGfG = new RippleDrawable(AAnYcst.zDWsfFRp(r1Qlf()), this.kTQyJgB, nQhc4EwB);
    }

    public final void cNOKsX(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.tsE7SX != null) {
            float fZgyCN88q = this.x7Pg0Y + zgyCN88q() + this.xKNXp;
            float fPIeOLUO0 = this.v89owQ + pIeOLUO0() + this.w8CBmK;
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                rectF.left = rect.left + fZgyCN88q;
                rectF.right = rect.right - fPIeOLUO0;
            } else {
                rectF.left = rect.left + fPIeOLUO0;
                rectF.right = rect.right - fZgyCN88q;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public void cS1hSU(int i10) {
        aaT6EaG(this.pJRO5.getResources().getDimension(i10));
    }

    public final boolean cSLNcU() {
        return this.qIFPdAS && this.rIHX3 != null && this.v5dmPkk;
    }

    public final void cSo0B(Canvas canvas, Rect rect) {
        if (this.tsE7SX != null) {
            Paint.Align alignAB0u11 = aB0u11(rect, this.j22Ow9vN);
            cNOKsX(rect, this.rpQQ1bZ);
            if (this.n9X1Hwmn.ivfTYNl() != null) {
                this.n9X1Hwmn.dUI84().drawableState = getState();
                this.n9X1Hwmn.uYRSwDm(this.pJRO5);
            }
            this.n9X1Hwmn.dUI84().setTextAlign(alignAB0u11);
            int iSave = 0;
            boolean z10 = Math.round(this.n9X1Hwmn.oZ7qYn(pe41HzYS().toString())) > Math.round(this.rpQQ1bZ.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.rpQQ1bZ);
            }
            CharSequence charSequenceEllipsize = this.tsE7SX;
            if (z10 && this.uvpAZ != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.n9X1Hwmn.dUI84(), this.rpQQ1bZ.width(), this.uvpAZ);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.j22Ow9vN;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.n9X1Hwmn.dUI84());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public void dQccS3(ColorStateList colorStateList) {
        if (this.hPPIn != colorStateList) {
            this.hPPIn = colorStateList;
            if (this.dJso1) {
                qCP0O(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public boolean dSqtT() {
        return this.xDFeab8G;
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iEszJ2B0a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.b1ifR025;
        if (i10 < 255) {
            canvas2 = canvas;
            iEszJ2B0a = wbuavrfk.MY3jR.eszJ2B0a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iEszJ2B0a = 0;
        }
        jwHWK(canvas2, bounds);
        rE2D9ww(canvas2, bounds);
        if (this.dJso1) {
            super.draw(canvas2);
        }
        gGesuy64(canvas2, bounds);
        pfHToxF(canvas2, bounds);
        oG3PNj(canvas2, bounds);
        nZaGFW(canvas2, bounds);
        if (this.v8p4FNN) {
            cSo0B(canvas2, bounds);
        }
        r5PETn(canvas2, bounds);
        o2Yc6s8(canvas2, bounds);
        if (this.b1ifR025 < 255) {
            canvas2.restoreToCount(iEszJ2B0a);
        }
    }

    public final float e0iijGfH() {
        Drawable drawable = this.v5dmPkk ? this.rIHX3 : this.gWHlGdCk;
        float f10 = this.iAc5tE;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    public void e6rmnLZn(float f10) {
        LNd998w lNd998wIqeJCB = iqeJCB();
        if (lNd998wIqeJCB != null) {
            lNd998wIqeJCB.q1ORKN(f10);
            this.n9X1Hwmn.dUI84().setTextSize(f10);
            eszJ2B0a();
        }
    }

    public void eGN7m5(int i10) {
        kYt7w(this.pJRO5.getResources().getDimension(i10));
    }

    public void eeGvX4e(int i10) {
        kwniG(this.pJRO5.getResources().getDimension(i10));
    }

    public float elpzZmY() {
        return this.x7Pg0Y;
    }

    @Override // com.google.android.material.internal.H8UuVVi.AAnYcst
    public void eszJ2B0a() {
        ksKCnVS();
        invalidateSelf();
    }

    public final float fDw2PHn() {
        Drawable drawable = this.v5dmPkk ? this.rIHX3 : this.gWHlGdCk;
        float fCeil = this.iAc5tE;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(ZKBAd.dUI84(this.pJRO5, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    public TextUtils.TruncateAt fJF5ikJ() {
        return this.uvpAZ;
    }

    public void fxjjp3L(int i10) {
        zY0gbzI(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }

    public ColorStateList g6RGH0() {
        return this.iKLSkMU1;
    }

    public final void gGesuy64(Canvas canvas, Rect rect) {
        if (this.tEbMphw <= 0.0f || this.dJso1) {
            return;
        }
        this.t6vEnjR.setColor(this.p6iT88D);
        this.t6vEnjR.setStyle(Paint.Style.STROKE);
        if (!this.dJso1) {
            this.t6vEnjR.setColorFilter(leZeY());
        }
        RectF rectF = this.rpQQ1bZ;
        float f10 = rect.left;
        float f11 = this.tEbMphw;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.egwiL - (this.tEbMphw / 2.0f);
        canvas.drawRoundRect(this.rpQQ1bZ, f12, f12, this.t6vEnjR);
    }

    public void gUh8W(int i10) {
        m8rcW6(epklhjf.MY3jR.aXYSYCVY(this.pJRO5, i10));
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b1ifR025;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.jLPNJQ;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.jac3rpKK;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.x7Pg0Y + zgyCN88q() + this.xKNXp + this.n9X1Hwmn.oZ7qYn(pe41HzYS().toString()) + this.w8CBmK + pIeOLUO0() + this.v89owQ), this.xcLzV);
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.dJso1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.egwiL);
        } else {
            outline.setRoundRect(bounds, this.egwiL);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public float h50zL1N() {
        return this.v89owQ;
    }

    public float hFmLjv() {
        return this.jac3rpKK;
    }

    public final boolean hLnhOuCL() {
        return this.rNBr2J6 && this.gWHlGdCk != null;
    }

    public final void hOufK(ColorStateList colorStateList) {
        if (this.c7YX1WU9 != colorStateList) {
            this.c7YX1WU9 = colorStateList;
            onStateChange(getState());
        }
    }

    public void hdY4U1I(boolean z10) {
        if (this.utI2b6 != z10) {
            this.utI2b6 = z10;
            float fZgyCN88q = zgyCN88q();
            if (!z10 && this.v5dmPkk) {
                this.v5dmPkk = false;
            }
            float fZgyCN88q2 = zgyCN88q();
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public void hk3cm(float f10) {
        if (this.egwiL != f10) {
            this.egwiL = f10;
            setShapeAppearanceModel(gA0EO().sMxPLer(f10));
        }
    }

    public final void hykDcAq(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(this.pJRO5, attributeSet, VVpVRy.Chip, i10, i11, new int[0]);
        this.dJso1 = typedArrayRjljd6i.hasValue(VVpVRy.Chip_shapeAppearance);
        hOufK(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_chipSurfaceColor));
        i8UtiT(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_chipBackgroundColor));
        lLajV96G(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipMinHeight, 0.0f));
        int i12 = VVpVRy.Chip_chipCornerRadius;
        if (typedArrayRjljd6i.hasValue(i12)) {
            hk3cm(typedArrayRjljd6i.getDimension(i12, 0.0f));
        }
        dQccS3(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_chipStrokeColor));
        aaT6EaG(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipStrokeWidth, 0.0f));
        xtQACAHT(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_rippleColor));
        nuVNgEgU(typedArrayRjljd6i.getText(VVpVRy.Chip_android_text));
        LNd998w lNd998wOZ7qYn = RFQ3AA8.oZ7qYn(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_android_textAppearance);
        lNd998wOZ7qYn.q1ORKN(typedArrayRjljd6i.getDimension(VVpVRy.Chip_android_textSize, lNd998wOZ7qYn.zPJpxWz()));
        xh7Miikf(lNd998wOZ7qYn);
        int i13 = typedArrayRjljd6i.getInt(VVpVRy.Chip_android_ellipsize, 0);
        if (i13 == 1) {
            ahxwvx7(TextUtils.TruncateAt.START);
        } else if (i13 == 2) {
            ahxwvx7(TextUtils.TruncateAt.MIDDLE);
        } else if (i13 == 3) {
            ahxwvx7(TextUtils.TruncateAt.END);
        }
        lAA5v0F(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            lAA5v0F(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_chipIconEnabled, false));
        }
        bbHLTg0(RFQ3AA8.ivfTYNl(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_chipIcon));
        int i14 = VVpVRy.Chip_chipIconTint;
        if (typedArrayRjljd6i.hasValue(i14)) {
            zY0gbzI(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, i14));
        }
        mO2eijT(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipIconSize, -1.0f));
        ouycaSm(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            ouycaSm(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_closeIconEnabled, false));
        }
        m8rcW6(RFQ3AA8.ivfTYNl(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_closeIcon));
        o8XBpFs(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_closeIconTint));
        kYt7w(typedArrayRjljd6i.getDimension(VVpVRy.Chip_closeIconSize, 0.0f));
        hdY4U1I(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_android_checkable, false));
        vY04b(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            vY04b(typedArrayRjljd6i.getBoolean(VVpVRy.Chip_checkedIconEnabled, false));
        }
        wsnPLH(RFQ3AA8.ivfTYNl(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_checkedIcon));
        int i15 = VVpVRy.Chip_checkedIconTint;
        if (typedArrayRjljd6i.hasValue(i15)) {
            pRC4y(RFQ3AA8.eszJ2B0a(this.pJRO5, typedArrayRjljd6i, i15));
        }
        rFPiQv6(GU39Hcg.eLbhX59K(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_showMotionSpec));
        mnnFu(GU39Hcg.eLbhX59K(this.pJRO5, typedArrayRjljd6i, VVpVRy.Chip_hideMotionSpec));
        vtWRdB6(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipStartPadding, 0.0f));
        mpAwBV(typedArrayRjljd6i.getDimension(VVpVRy.Chip_iconStartPadding, 0.0f));
        aJzbOa5L(typedArrayRjljd6i.getDimension(VVpVRy.Chip_iconEndPadding, 0.0f));
        nMgzJAb(typedArrayRjljd6i.getDimension(VVpVRy.Chip_textStartPadding, 0.0f));
        yFlnvGrD(typedArrayRjljd6i.getDimension(VVpVRy.Chip_textEndPadding, 0.0f));
        kwniG(typedArrayRjljd6i.getDimension(VVpVRy.Chip_closeIconStartPadding, 0.0f));
        nTsRtF9(typedArrayRjljd6i.getDimension(VVpVRy.Chip_closeIconEndPadding, 0.0f));
        pYrsb(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipEndPadding, 0.0f));
        mtvoSHYx(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Chip_android_maxWidth, IntCompanionObject.MAX_VALUE));
        typedArrayRjljd6i.recycle();
    }

    public void i8UtiT(ColorStateList colorStateList) {
        if (this.unpHX != colorStateList) {
            this.unpHX = colorStateList;
            onStateChange(getState());
        }
    }

    public GU39Hcg iQJlO() {
        return this.jG3Kcwxd;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public LNd998w iqeJCB() {
        return this.n9X1Hwmn.ivfTYNl();
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (owktvLvb(this.c7YX1WU9) || owktvLvb(this.unpHX) || owktvLvb(this.hPPIn)) {
            return true;
        }
        return (this.cb8NZGY && owktvLvb(this.kZTVc)) || iH2Sq1o7(this.n9X1Hwmn.ivfTYNl()) || sgCXktTD() || jAMNa31d(this.gWHlGdCk) || jAMNa31d(this.rIHX3) || owktvLvb(this.vdTItb1);
    }

    public float ixFdeR() {
        return this.cYUiV;
    }

    public void j7Fl83(int i10) {
        xtQACAHT(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }

    public void jG8vLKI(int i10) {
        xh7Miikf(new LNd998w(this.pJRO5, i10));
    }

    public float jQ1un5PA() {
        return this.tEbMphw;
    }

    public void jcL6PiUV(InterfaceC0852MY3jR interfaceC0852MY3jR) {
        this.jMJwZ = new WeakReference(interfaceC0852MY3jR);
    }

    public final void jwHWK(Canvas canvas, Rect rect) {
        if (this.dJso1) {
            return;
        }
        this.t6vEnjR.setColor(this.fUgw8K);
        this.t6vEnjR.setStyle(Paint.Style.FILL);
        this.rpQQ1bZ.set(rect);
        canvas.drawRoundRect(this.rpQQ1bZ, pwNLHN6(), pwNLHN6(), this.t6vEnjR);
    }

    public final void k1RnCK1W(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (kD6QDVn()) {
            float f10 = this.v89owQ + this.cYUiV + this.pl7gz + this.yTL1Gt + this.w8CBmK;
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public float k3b39g5() {
        return this.lMYBjm1Z;
    }

    public Drawable k85yoboL() {
        Drawable drawable = this.kTQyJgB;
        if (drawable != null) {
            return kvnq9ju.MY3jR.rJCQt16(drawable);
        }
        return null;
    }

    public final boolean kD6QDVn() {
        return this.xDFeab8G && this.kTQyJgB != null;
    }

    public void kHUok5hr(int i10) {
        mO2eijT(this.pJRO5.getResources().getDimension(i10));
    }

    public void kYt7w(float f10) {
        if (this.pl7gz != f10) {
            this.pl7gz = f10;
            invalidateSelf();
            if (kD6QDVn()) {
                ksKCnVS();
            }
        }
    }

    public void ksKCnVS() {
        InterfaceC0852MY3jR interfaceC0852MY3jR = (InterfaceC0852MY3jR) this.jMJwZ.get();
        if (interfaceC0852MY3jR != null) {
            interfaceC0852MY3jR.eszJ2B0a();
        }
    }

    public float kuaYnerb() {
        return this.fhDfH;
    }

    public void kwniG(float f10) {
        if (this.yTL1Gt != f10) {
            this.yTL1Gt = f10;
            invalidateSelf();
            if (kD6QDVn()) {
                ksKCnVS();
            }
        }
    }

    public void lAA5v0F(boolean z10) {
        if (this.rNBr2J6 != z10) {
            boolean zHLnhOuCL = hLnhOuCL();
            this.rNBr2J6 = z10;
            boolean zHLnhOuCL2 = hLnhOuCL();
            if (zHLnhOuCL != zHLnhOuCL2) {
                if (zHLnhOuCL2) {
                    rCZ0V(this.gWHlGdCk);
                } else {
                    m9CVKvQy(this.gWHlGdCk);
                }
                invalidateSelf();
                ksKCnVS();
            }
        }
    }

    public void lJEvO(CharSequence charSequence) {
        if (this.dUMDR3 != charSequence) {
            this.dUMDR3 = wavr5b6k.MY3jR.eLbhX59K().oZ7qYn(charSequence);
            invalidateSelf();
        }
    }

    public void lLajV96G(float f10) {
        if (this.jac3rpKK != f10) {
            this.jac3rpKK = f10;
            invalidateSelf();
            ksKCnVS();
        }
    }

    public void lRish(int i10) {
        lLajV96G(this.pJRO5.getResources().getDimension(i10));
    }

    public final ColorFilter leZeY() {
        ColorFilter colorFilter = this.jLPNJQ;
        return colorFilter != null ? colorFilter : this.x1WJE9FH;
    }

    public void lfkSI(int i10) {
        rFPiQv6(GU39Hcg.zDWsfFRp(this.pJRO5, i10));
    }

    public void m8rcW6(Drawable drawable) {
        Drawable drawableK85yoboL = k85yoboL();
        if (drawableK85yoboL != drawable) {
            float fPIeOLUO0 = pIeOLUO0();
            this.kTQyJgB = drawable != null ? kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate() : null;
            if (AAnYcst.eszJ2B0a) {
                c8t6q();
            }
            float fPIeOLUO1 = pIeOLUO0();
            m9CVKvQy(drawableK85yoboL);
            if (kD6QDVn()) {
                rCZ0V(this.kTQyJgB);
            }
            invalidateSelf();
            if (fPIeOLUO0 != fPIeOLUO1) {
                ksKCnVS();
            }
        }
    }

    public final void m9CVKvQy(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void mO2eijT(float f10) {
        if (this.iAc5tE != f10) {
            float fZgyCN88q = zgyCN88q();
            this.iAc5tE = f10;
            float fZgyCN88q2 = zgyCN88q();
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public void mbqfW(int i10) {
        mnnFu(GU39Hcg.zDWsfFRp(this.pJRO5, i10));
    }

    public void mdZSo(int i10) {
        wsnPLH(epklhjf.MY3jR.aXYSYCVY(this.pJRO5, i10));
    }

    public void mnnFu(GU39Hcg gU39Hcg) {
        this.pLwVUFgf = gU39Hcg;
    }

    public void mpAwBV(float f10) {
        if (this.lMYBjm1Z != f10) {
            float fZgyCN88q = zgyCN88q();
            this.lMYBjm1Z = f10;
            float fZgyCN88q2 = zgyCN88q();
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public void mtvoSHYx(int i10) {
        this.xcLzV = i10;
    }

    public void n40GqHTQ(int i10) {
        pRC4y(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }

    public float nCkWf() {
        return this.yTL1Gt;
    }

    public void nMgzJAb(float f10) {
        if (this.xKNXp != f10) {
            this.xKNXp = f10;
            invalidateSelf();
            ksKCnVS();
        }
    }

    public void nTsRtF9(float f10) {
        if (this.cYUiV != f10) {
            this.cYUiV = f10;
            invalidateSelf();
            if (kD6QDVn()) {
                ksKCnVS();
            }
        }
    }

    public final void nZaGFW(Canvas canvas, Rect rect) {
        if (cSLNcU()) {
            pGHyP(rect, this.rpQQ1bZ);
            RectF rectF = this.rpQQ1bZ;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.rIHX3.setBounds(0, 0, (int) this.rpQQ1bZ.width(), (int) this.rpQQ1bZ.height());
            this.rIHX3.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    public void nuVNgEgU(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.tsE7SX, charSequence)) {
            return;
        }
        this.tsE7SX = charSequence;
        this.n9X1Hwmn.uTIfLNK0(true);
        invalidateSelf();
        ksKCnVS();
    }

    public final void o2Yc6s8(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.gCEutX;
        if (paint != null) {
            paint.setColor(xg1i86h.LNd998w.mTWLV(SFMiYa.QR_KEY_BLACK, 127));
            canvas.drawRect(rect, this.gCEutX);
            if (hLnhOuCL() || cSLNcU()) {
                pGHyP(rect, this.rpQQ1bZ);
                canvas.drawRect(this.rpQQ1bZ, this.gCEutX);
            }
            if (this.tsE7SX != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.gCEutX);
            } else {
                canvas2 = canvas;
            }
            if (kD6QDVn()) {
                asrpyB(rect, this.rpQQ1bZ);
                canvas2.drawRect(this.rpQQ1bZ, this.gCEutX);
            }
            this.gCEutX.setColor(xg1i86h.LNd998w.mTWLV(-65536, 127));
            ax4dV(rect, this.rpQQ1bZ);
            canvas2.drawRect(this.rpQQ1bZ, this.gCEutX);
            this.gCEutX.setColor(xg1i86h.LNd998w.mTWLV(-16711936, 127));
            k1RnCK1W(rect, this.rpQQ1bZ);
            canvas2.drawRect(this.rpQQ1bZ, this.gCEutX);
        }
    }

    public void o8XBpFs(ColorStateList colorStateList) {
        if (this.iKLSkMU1 != colorStateList) {
            this.iKLSkMU1 = colorStateList;
            if (kD6QDVn()) {
                kvnq9ju.MY3jR.yxejkub(this.kTQyJgB, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void oG3PNj(Canvas canvas, Rect rect) {
        if (hLnhOuCL()) {
            pGHyP(rect, this.rpQQ1bZ);
            RectF rectF = this.rpQQ1bZ;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.gWHlGdCk.setBounds(0, 0, (int) this.rpQQ1bZ.width(), (int) this.rpQQ1bZ.height());
            this.gWHlGdCk.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    public ColorStateList oZuW0() {
        return this.rVVCuD;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (hLnhOuCL()) {
            zOnLayoutDirectionChanged |= kvnq9ju.MY3jR.uTIfLNK0(this.gWHlGdCk, i10);
        }
        if (cSLNcU()) {
            zOnLayoutDirectionChanged |= kvnq9ju.MY3jR.uTIfLNK0(this.rIHX3, i10);
        }
        if (kD6QDVn()) {
            zOnLayoutDirectionChanged |= kvnq9ju.MY3jR.uTIfLNK0(this.kTQyJgB, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (hLnhOuCL()) {
            zOnLevelChange |= this.gWHlGdCk.setLevel(i10);
        }
        if (cSLNcU()) {
            zOnLevelChange |= this.rIHX3.setLevel(i10);
        }
        if (kD6QDVn()) {
            zOnLevelChange |= this.kTQyJgB.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable, com.google.android.material.internal.H8UuVVi.AAnYcst
    public boolean onStateChange(int[] iArr) {
        if (this.dJso1) {
            super.onStateChange(iArr);
        }
        return vBYu1(iArr, wzitIAJ8());
    }

    public void ouycaSm(boolean z10) {
        if (this.xDFeab8G != z10) {
            boolean zKD6QDVn = kD6QDVn();
            this.xDFeab8G = z10;
            boolean zKD6QDVn2 = kD6QDVn();
            if (zKD6QDVn != zKD6QDVn2) {
                if (zKD6QDVn2) {
                    rCZ0V(this.kTQyJgB);
                } else {
                    m9CVKvQy(this.kTQyJgB);
                }
                invalidateSelf();
                ksKCnVS();
            }
        }
    }

    public void p5ixf7A(int i10) {
        hk3cm(this.pJRO5.getResources().getDimension(i10));
    }

    public boolean pCNha() {
        return this.utI2b6;
    }

    public final void pGHyP(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (hLnhOuCL() || cSLNcU()) {
            float f10 = this.x7Pg0Y + this.lMYBjm1Z;
            float fE0iijGfH = e0iijGfH();
            if (kvnq9ju.MY3jR.osx7Pl0E(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fE0iijGfH;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fE0iijGfH;
            }
            float fFDw2PHn = fDw2PHn();
            float fExactCenterY = rect.exactCenterY() - (fFDw2PHn / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fFDw2PHn;
        }
    }

    public float pIeOLUO0() {
        if (kD6QDVn()) {
            return this.yTL1Gt + this.pl7gz + this.cYUiV;
        }
        return 0.0f;
    }

    public boolean pOWyalWZ() {
        return this.v8p4FNN;
    }

    public void pRC4y(ColorStateList colorStateList) {
        if (this.rVVCuD != colorStateList) {
            this.rVVCuD = colorStateList;
            if (sgCXktTD()) {
                kvnq9ju.MY3jR.yxejkub(this.rIHX3, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void pYrsb(float f10) {
        if (this.v89owQ != f10) {
            this.v89owQ = f10;
            invalidateSelf();
            ksKCnVS();
        }
    }

    public CharSequence pe41HzYS() {
        return this.tsE7SX;
    }

    public final void pfHToxF(Canvas canvas, Rect rect) {
        this.t6vEnjR.setColor(this.wF4dOnYr);
        this.t6vEnjR.setStyle(Paint.Style.FILL);
        this.rpQQ1bZ.set(rect);
        if (!this.dJso1) {
            canvas.drawRoundRect(this.rpQQ1bZ, pwNLHN6(), pwNLHN6(), this.t6vEnjR);
        } else {
            oZ7qYn(new RectF(rect), this.e6J7pX);
            super.mTWLV(canvas, this.t6vEnjR, this.e6J7pX, n84TFkA9());
        }
    }

    public CharSequence pjLCAo() {
        return this.dUMDR3;
    }

    public float pwNLHN6() {
        return this.dJso1 ? d3penA() : this.egwiL;
    }

    public void q621agW(int i10) {
        hdY4U1I(this.pJRO5.getResources().getBoolean(i10));
    }

    public boolean qTUhfZ() {
        return this.cb8NZGY;
    }

    public ColorStateList r1Qlf() {
        return this.vzUOf;
    }

    public final void r5PETn(Canvas canvas, Rect rect) {
        if (kD6QDVn()) {
            asrpyB(rect, this.rpQQ1bZ);
            RectF rectF = this.rpQQ1bZ;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.kTQyJgB.setBounds(0, 0, (int) this.rpQQ1bZ.width(), (int) this.rpQQ1bZ.height());
            if (AAnYcst.eszJ2B0a) {
                this.qfNLGfG.setBounds(this.kTQyJgB.getBounds());
                this.qfNLGfG.jumpToCurrentState();
                this.qfNLGfG.draw(canvas);
            } else {
                this.kTQyJgB.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    public final void rCZ0V(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        kvnq9ju.MY3jR.uTIfLNK0(drawable, kvnq9ju.MY3jR.osx7Pl0E(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.kTQyJgB) {
            if (drawable.isStateful()) {
                drawable.setState(wzitIAJ8());
            }
            kvnq9ju.MY3jR.yxejkub(drawable, this.iKLSkMU1);
            return;
        }
        Drawable drawable2 = this.gWHlGdCk;
        if (drawable == drawable2 && this.jjhZYMmG) {
            kvnq9ju.MY3jR.yxejkub(drawable2, this.mmRtg);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public ColorStateList rD35B() {
        return this.unpHX;
    }

    public final void rE2D9ww(Canvas canvas, Rect rect) {
        if (this.dJso1) {
            return;
        }
        this.t6vEnjR.setColor(this.vuQglJb);
        this.t6vEnjR.setStyle(Paint.Style.FILL);
        this.t6vEnjR.setColorFilter(leZeY());
        this.rpQQ1bZ.set(rect);
        canvas.drawRoundRect(this.rpQQ1bZ, pwNLHN6(), pwNLHN6(), this.t6vEnjR);
    }

    public void rFPiQv6(GU39Hcg gU39Hcg) {
        this.jG3Kcwxd = gU39Hcg;
    }

    public void rGuJugJ(int i10) {
        dQccS3(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }

    public void rJZoEBN(int i10) {
        nTsRtF9(this.pJRO5.getResources().getDimension(i10));
    }

    public void rOicYIrx(int i10) {
        vtWRdB6(this.pJRO5.getResources().getDimension(i10));
    }

    public void rjEcYLh(boolean z10) {
        if (this.cb8NZGY != z10) {
            this.cb8NZGY = z10;
            sjlceay();
            onStateChange(getState());
        }
    }

    public void roOlr(int i10) {
        yFlnvGrD(this.pJRO5.getResources().getDimension(i10));
    }

    public ColorStateList rxiMtKDl() {
        return this.hPPIn;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.b1ifR025 != i10) {
            this.b1ifR025 = i10;
            invalidateSelf();
        }
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.jLPNJQ != colorFilter) {
            this.jLPNJQ = colorFilter;
            invalidateSelf();
        }
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.vdTItb1 != colorStateList) {
            this.vdTItb1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.cVvgdo != mode) {
            this.cVvgdo = mode;
            this.x1WJE9FH = ojf0p.LNd998w.yxejkub(this, this.vdTItb1, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (hLnhOuCL()) {
            visible |= this.gWHlGdCk.setVisible(z10, z11);
        }
        if (cSLNcU()) {
            visible |= this.rIHX3.setVisible(z10, z11);
        }
        if (kD6QDVn()) {
            visible |= this.kTQyJgB.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final boolean sgCXktTD() {
        return this.qIFPdAS && this.rIHX3 != null && this.utI2b6;
    }

    public final void sjlceay() {
        this.kZTVc = this.cb8NZGY ? AAnYcst.zDWsfFRp(this.vzUOf) : null;
    }

    public ColorStateList sxIF4R1() {
        return this.mmRtg;
    }

    public void t6NhO2(int i10) {
        pYrsb(this.pJRO5.getResources().getDimension(i10));
    }

    public float tF6en9aP() {
        return this.xKNXp;
    }

    public boolean tLvuDX9() {
        return jAMNa31d(this.kTQyJgB);
    }

    public float tV9jQB5() {
        return this.iAc5tE;
    }

    public final float u4hrVG5i() {
        this.n9X1Hwmn.dUI84().getFontMetrics(this.fuOP47Cb);
        Paint.FontMetrics fontMetrics = this.fuOP47Cb;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    public boolean uGNMI(int[] iArr) {
        if (Arrays.equals(this.d2pAT, iArr)) {
            return false;
        }
        this.d2pAT = iArr;
        if (kD6QDVn()) {
            return vBYu1(getState(), iArr);
        }
        return false;
    }

    public void ueK9oLv(int i10) {
        vY04b(this.pJRO5.getResources().getBoolean(i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final boolean vBYu1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.c7YX1WU9;
        int iQ1ORKN = q1ORKN(colorStateList != null ? colorStateList.getColorForState(iArr, this.fUgw8K) : 0);
        boolean state = true;
        if (this.fUgw8K != iQ1ORKN) {
            this.fUgw8K = iQ1ORKN;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.unpHX;
        int iQ1ORKN2 = q1ORKN(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.vuQglJb) : 0);
        if (this.vuQglJb != iQ1ORKN2) {
            this.vuQglJb = iQ1ORKN2;
            zOnStateChange = true;
        }
        int iRjljd6i = rhrh7l5.MY3jR.rjljd6i(iQ1ORKN, iQ1ORKN2);
        if ((this.iSYsk6K != iRjljd6i) | (c1pvtY() == null)) {
            this.iSYsk6K = iRjljd6i;
            oqgjooY(ColorStateList.valueOf(iRjljd6i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.hPPIn;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.p6iT88D) : 0;
        if (this.p6iT88D != colorForState) {
            this.p6iT88D = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.kZTVc == null || !AAnYcst.ivfTYNl(iArr)) ? 0 : this.kZTVc.getColorForState(iArr, this.wF4dOnYr);
        if (this.wF4dOnYr != colorForState2) {
            this.wF4dOnYr = colorForState2;
            if (this.cb8NZGY) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.n9X1Hwmn.ivfTYNl() == null || this.n9X1Hwmn.ivfTYNl().rjljd6i() == null) ? 0 : this.n9X1Hwmn.ivfTYNl().rjljd6i().getColorForState(iArr, this.mMP995);
        if (this.mMP995 != colorForState3) {
            this.mMP995 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = eS7gMnr(getState(), R.attr.state_checked) && this.utI2b6;
        if (this.v5dmPkk == z11 || this.rIHX3 == null) {
            z10 = false;
        } else {
            float fZgyCN88q = zgyCN88q();
            this.v5dmPkk = z11;
            if (fZgyCN88q != zgyCN88q()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.vdTItb1;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.qOG2riO) : 0;
        if (this.qOG2riO != colorForState4) {
            this.qOG2riO = colorForState4;
            this.x1WJE9FH = ojf0p.LNd998w.yxejkub(this, this.vdTItb1, this.cVvgdo);
        } else {
            state = zOnStateChange;
        }
        if (jAMNa31d(this.gWHlGdCk)) {
            state |= this.gWHlGdCk.setState(iArr);
        }
        if (jAMNa31d(this.rIHX3)) {
            state |= this.rIHX3.setState(iArr);
        }
        if (jAMNa31d(this.kTQyJgB)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.kTQyJgB.setState(iArr3);
        }
        if (AAnYcst.eszJ2B0a && jAMNa31d(this.qfNLGfG)) {
            state |= this.qfNLGfG.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            ksKCnVS();
        }
        return state;
    }

    public void vY04b(boolean z10) {
        if (this.qIFPdAS != z10) {
            boolean zCSLNcU = cSLNcU();
            this.qIFPdAS = z10;
            boolean zCSLNcU2 = cSLNcU();
            if (zCSLNcU != zCSLNcU2) {
                if (zCSLNcU2) {
                    rCZ0V(this.rIHX3);
                } else {
                    m9CVKvQy(this.rIHX3);
                }
                invalidateSelf();
                ksKCnVS();
            }
        }
    }

    public void vZ7b2(int i10) {
        i8UtiT(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }

    public void vtWRdB6(float f10) {
        if (this.x7Pg0Y != f10) {
            this.x7Pg0Y = f10;
            invalidateSelf();
            ksKCnVS();
        }
    }

    public void wbdsoq(int i10) {
        nMgzJAb(this.pJRO5.getResources().getDimension(i10));
    }

    public void wsnPLH(Drawable drawable) {
        if (this.rIHX3 != drawable) {
            float fZgyCN88q = zgyCN88q();
            this.rIHX3 = drawable;
            float fZgyCN88q2 = zgyCN88q();
            m9CVKvQy(this.rIHX3);
            rCZ0V(this.rIHX3);
            invalidateSelf();
            if (fZgyCN88q != fZgyCN88q2) {
                ksKCnVS();
            }
        }
    }

    public int[] wzitIAJ8() {
        return this.d2pAT;
    }

    public Drawable xAepMXB() {
        Drawable drawable = this.gWHlGdCk;
        if (drawable != null) {
            return kvnq9ju.MY3jR.rJCQt16(drawable);
        }
        return null;
    }

    public void xaBTL6e(int i10) {
        lAA5v0F(this.pJRO5.getResources().getBoolean(i10));
    }

    public void xh7Miikf(LNd998w lNd998w) {
        this.n9X1Hwmn.qLLw0g(lNd998w, this.pJRO5);
    }

    public GU39Hcg xtDvlagA() {
        return this.pLwVUFgf;
    }

    public void xtQACAHT(ColorStateList colorStateList) {
        if (this.vzUOf != colorStateList) {
            this.vzUOf = colorStateList;
            sjlceay();
            onStateChange(getState());
        }
    }

    public void yFlnvGrD(float f10) {
        if (this.w8CBmK != f10) {
            this.w8CBmK = f10;
            invalidateSelf();
            ksKCnVS();
        }
    }

    public float yRR2N() {
        return this.w8CBmK;
    }

    public float yeAakhkZ() {
        return this.pl7gz;
    }

    public void ygu2r(int i10) {
        aJzbOa5L(this.pJRO5.getResources().getDimension(i10));
    }

    public void ytuWpJ(int i10) {
        mpAwBV(this.pJRO5.getResources().getDimension(i10));
    }

    public void ywA25jds(boolean z10) {
        this.v8p4FNN = z10;
    }

    public void zY0gbzI(ColorStateList colorStateList) {
        this.jjhZYMmG = true;
        if (this.mmRtg != colorStateList) {
            this.mmRtg = colorStateList;
            if (hLnhOuCL()) {
                kvnq9ju.MY3jR.yxejkub(this.gWHlGdCk, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float zgyCN88q() {
        if (hLnhOuCL() || cSLNcU()) {
            return this.lMYBjm1Z + e0iijGfH() + this.fhDfH;
        }
        return 0.0f;
    }

    public void znIff(int i10) {
        bbHLTg0(epklhjf.MY3jR.aXYSYCVY(this.pJRO5, i10));
    }

    public void zqwV0(int i10) {
        o8XBpFs(epklhjf.MY3jR.eszJ2B0a(this.pJRO5, i10));
    }
}
