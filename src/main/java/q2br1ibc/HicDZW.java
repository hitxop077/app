package q2br1ibc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends Drawable implements Gyx10a {
    public static final Paint lxTJQA;
    public boolean aunfN;
    public SFMiYa bBHqyf;
    public final Paint cOkM2;
    public final Region ca3iT;
    public final RectF dNE3s;
    public final Matrix fdmP9GD;
    public final VI3TfJlk.W7Cnq5[] gmzPK;
    public final RectF gzG2nSGx;
    public final RectF i2VlO;
    public PorterDuffColorFilter kEFka3;
    public final U080F lw3QOa;
    public int nhkrxQ;
    public RFQ3AA8 njNibPNp;
    public final Path pz7TsV;
    public PorterDuffColorFilter qLTwSRg;
    public final kpiek4.MY3jR sRtu3PUY;
    public final VI3TfJlk.W7Cnq5[] vo5p9AUA;
    public final Path vskcqLTQ;
    public boolean xINpNt2d;
    public final Paint xnFvJEz;
    public final U080F.AAnYcst ytgMq;
    public final BitSet zYD7SXW6;
    public final Region zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements SFMiYa.RFQ3AA8 {
        public final /* synthetic */ float eszJ2B0a;

        public AAnYcst(float f10) {
            this.eszJ2B0a = f10;
        }

        @Override // q2br1ibc.SFMiYa.RFQ3AA8
        public LNd998w eszJ2B0a(LNd998w lNd998w) {
            return lNd998w instanceof Bv3FS ? lNd998w : new q2br1ibc.AAnYcst(this.eszJ2B0a, lNd998w);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements U080F.AAnYcst {
        public MY3jR() {
        }

        @Override // q2br1ibc.U080F.AAnYcst
        public void aXYSYCVY(VI3TfJlk vI3TfJlk, Matrix matrix, int i10) {
            HicDZW.this.zYD7SXW6.set(i10 + 4, vI3TfJlk.ivfTYNl());
            HicDZW.this.gmzPK[i10] = vI3TfJlk.osx7Pl0E(matrix);
        }

        @Override // q2br1ibc.U080F.AAnYcst
        public void eszJ2B0a(VI3TfJlk vI3TfJlk, Matrix matrix, int i10) {
            HicDZW.this.zYD7SXW6.set(i10, vI3TfJlk.ivfTYNl());
            HicDZW.this.vo5p9AUA[i10] = vI3TfJlk.osx7Pl0E(matrix);
        }
    }

    static {
        Paint paint = new Paint(1);
        lxTJQA = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public HicDZW() {
        this(new SFMiYa());
    }

    public static int gOqrBax(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    public static HicDZW uTIfLNK0(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(rhrh7l5.MY3jR.eLbhX59K(context, g13xi.RFQ3AA8.colorSurface, HicDZW.class.getSimpleName()));
        }
        HicDZW hicDZW = new HicDZW();
        hicDZW.sVizei(context);
        hicDZW.oqgjooY(colorStateList);
        hicDZW.akPTh9t(f10);
        return hicDZW;
    }

    public final boolean aNB31q() {
        Paint.Style style = this.njNibPNp.bsO5Vo;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    public final boolean ajI4U(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.njNibPNp.zDWsfFRp == null || color2 == (colorForState2 = this.njNibPNp.zDWsfFRp.getColorForState(iArr, (color2 = this.xnFvJEz.getColor())))) {
            z10 = false;
        } else {
            this.xnFvJEz.setColor(colorForState2);
            z10 = true;
        }
        if (this.njNibPNp.ivfTYNl == null || color == (colorForState = this.njNibPNp.ivfTYNl.getColorForState(iArr, (color = this.cOkM2.getColor())))) {
            return z10;
        }
        this.cOkM2.setColor(colorForState);
        return true;
    }

    public void akPTh9t(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.yxejkub != f10) {
            rfq3aa8.yxejkub = f10;
            iQPti();
        }
    }

    public void baBvqf(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.uYRSwDm != f10) {
            rfq3aa8.uYRSwDm = f10;
            iQPti();
        }
    }

    public final RectF bsO5Vo() {
        this.i2VlO.set(n84TFkA9());
        float fZ3luKc = z3luKc();
        this.i2VlO.inset(fZ3luKc, fZ3luKc);
        return this.i2VlO;
    }

    public final void bzHsCEa(Canvas canvas) {
        canvas.translate(nyeBEo(), wtGiK9b());
    }

    public ColorStateList c1pvtY() {
        return this.njNibPNp.zDWsfFRp;
    }

    public ColorStateList ceTXybVl() {
        return this.njNibPNp.dUI84;
    }

    public void cn2fu(float f10, ColorStateList colorStateList) {
        e13FQ6(f10);
        qCP0O(colorStateList);
    }

    public float d3penA() {
        return this.njNibPNp.eszJ2B0a.jAM6dcNA().eszJ2B0a(n84TFkA9());
    }

    public final void dUI84(RectF rectF, Path path) {
        oZ7qYn(rectF, path);
        if (this.njNibPNp.zPJpxWz != 1.0f) {
            this.fdmP9GD.reset();
            Matrix matrix = this.fdmP9GD;
            float f10 = this.njNibPNp.zPJpxWz;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.fdmP9GD);
        }
        path.computeBounds(this.gzG2nSGx, true);
    }

    public void dhljW(int i10, int i11, int i12, int i13) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.rjljd6i == null) {
            rfq3aa8.rjljd6i = new Rect();
        }
        this.njNibPNp.rjljd6i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.xnFvJEz.setColorFilter(this.qLTwSRg);
        int alpha = this.xnFvJEz.getAlpha();
        this.xnFvJEz.setAlpha(gOqrBax(alpha, this.njNibPNp.uTIfLNK0));
        this.cOkM2.setColorFilter(this.kEFka3);
        this.cOkM2.setStrokeWidth(this.njNibPNp.q1ORKN);
        int alpha2 = this.cOkM2.getAlpha();
        this.cOkM2.setAlpha(gOqrBax(alpha2, this.njNibPNp.uTIfLNK0));
        if (this.xINpNt2d) {
            rjljd6i();
            dUI84(n84TFkA9(), this.vskcqLTQ);
            this.xINpNt2d = false;
        }
        yiLiUsMh(canvas);
        if (aNB31q()) {
            yxejkub(canvas);
        }
        if (fIz14cTt()) {
            jAM6dcNA(canvas);
        }
        this.xnFvJEz.setAlpha(alpha);
        this.cOkM2.setAlpha(alpha2);
    }

    public void e13FQ6(float f10) {
        this.njNibPNp.q1ORKN = f10;
        invalidateSelf();
    }

    public float eImdmIyv() {
        return this.njNibPNp.qLLw0g;
    }

    public int eTQUrp() {
        return this.nhkrxQ;
    }

    public float egsKh() {
        return this.njNibPNp.q1ORKN;
    }

    public float f4bPf() {
        return this.njNibPNp.eszJ2B0a.oyaOvpOs().eszJ2B0a(n84TFkA9());
    }

    public final boolean fIz14cTt() {
        Paint.Style style = this.njNibPNp.bsO5Vo;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.cOkM2.getStrokeWidth() > 0.0f;
    }

    public ColorStateList fk0tr() {
        return this.njNibPNp.ivfTYNl;
    }

    public SFMiYa gA0EO() {
        return this.njNibPNp.eszJ2B0a;
    }

    public void gbFHS2(int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.rJCQt16 != i10) {
            rfq3aa8.rJCQt16 = i10;
            m7KrVcu();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.njNibPNp.uTIfLNK0;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.njNibPNp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.njNibPNp.rJCQt16 == 2) {
            return;
        }
        if (hOK23P5()) {
            outline.setRoundRect(getBounds(), d3penA() * this.njNibPNp.qLLw0g);
        } else {
            dUI84(n84TFkA9(), this.vskcqLTQ);
            ojf0p.LNd998w.q1ORKN(outline, this.vskcqLTQ);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.njNibPNp.rjljd6i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.zigsCJW.set(getBounds());
        dUI84(n84TFkA9(), this.vskcqLTQ);
        this.ca3iT.setPath(this.vskcqLTQ, this.zigsCJW);
        this.zigsCJW.op(this.ca3iT, Region.Op.DIFFERENCE);
        return this.zigsCJW;
    }

    public boolean hOK23P5() {
        return this.njNibPNp.eszJ2B0a.n84TFkA9(n84TFkA9());
    }

    public void htsFy(float f10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.qLLw0g != f10) {
            rfq3aa8.qLLw0g = f10;
            this.xINpNt2d = true;
            invalidateSelf();
        }
    }

    public final void iQPti() {
        float fSgXstV = sgXstV();
        this.njNibPNp.jAM6dcNA = (int) Math.ceil(0.75f * fSgXstV);
        this.njNibPNp.rtsRj = (int) Math.ceil(fSgXstV * 0.25f);
        yRhi0ouT();
        m7KrVcu();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.xINpNt2d = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.njNibPNp.dUI84;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.njNibPNp.osx7Pl0E;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.njNibPNp.ivfTYNl;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.njNibPNp.zDWsfFRp;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    public void jAM6dcNA(Canvas canvas) {
        rJCQt16(canvas, this.cOkM2, this.pz7TsV, this.bBHqyf, bsO5Vo());
    }

    public boolean jNLC3lHE() {
        return (hOK23P5() || this.vskcqLTQ.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public int jdF33N() {
        return this.njNibPNp.jAM6dcNA;
    }

    public void kOOHmYh(float f10) {
        setShapeAppearanceModel(this.njNibPNp.eszJ2B0a.sMxPLer(f10));
    }

    public final void m7KrVcu() {
        super.invalidateSelf();
    }

    public float mK94T() {
        return this.njNibPNp.uYRSwDm;
    }

    public void mTWLV(Canvas canvas, Paint paint, Path path, RectF rectF) {
        rJCQt16(canvas, paint, path, this.njNibPNp.eszJ2B0a, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.njNibPNp = new RFQ3AA8(this.njNibPNp);
        return this;
    }

    public float myMyVU() {
        return this.njNibPNp.mTWLV;
    }

    public RectF n84TFkA9() {
        this.dNE3s.set(getBounds());
        return this.dNE3s;
    }

    public int nyeBEo() {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        return (int) (((double) rfq3aa8.rtsRj) * Math.sin(Math.toRadians(rfq3aa8.oyaOvpOs)));
    }

    public void oFBLnx7(int i10) {
        this.sRtu3PUY.zDWsfFRp(i10);
        this.njNibPNp.n84TFkA9 = false;
        m7KrVcu();
    }

    public final void oZ7qYn(RectF rectF, Path path) {
        U080F u080f = this.lw3QOa;
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        u080f.ivfTYNl(rfq3aa8.eszJ2B0a, rfq3aa8.qLLw0g, rectF, this.ytgMq, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.xINpNt2d = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.H8UuVVi.AAnYcst
    public boolean onStateChange(int[] iArr) {
        boolean z10 = ajI4U(iArr) || yRhi0ouT();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    public void oqgjooY(ColorStateList colorStateList) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.zDWsfFRp != colorStateList) {
            rfq3aa8.zDWsfFRp = colorStateList;
            onStateChange(getState());
        }
    }

    public final PorterDuffColorFilter osx7Pl0E(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iQ1ORKN = q1ORKN(color);
        this.nhkrxQ = iQ1ORKN;
        if (iQ1ORKN != color) {
            return new PorterDuffColorFilter(iQ1ORKN, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    public float oyaOvpOs() {
        return this.njNibPNp.eszJ2B0a.q1ORKN().eszJ2B0a(n84TFkA9());
    }

    public void pXVfQS(Paint.Style style) {
        this.njNibPNp.bsO5Vo = style;
        m7KrVcu();
    }

    public int q1ORKN(int i10) {
        float fSgXstV = sgXstV() + mK94T();
        ui02i.MY3jR mY3jR = this.njNibPNp.aXYSYCVY;
        return mY3jR != null ? mY3jR.eLbhX59K(i10, fSgXstV) : i10;
    }

    public void qCP0O(ColorStateList colorStateList) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.ivfTYNl != colorStateList) {
            rfq3aa8.ivfTYNl = colorStateList;
            onStateChange(getState());
        }
    }

    public final PorterDuffColorFilter qLLw0g(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? osx7Pl0E(paint, z10) : zPJpxWz(colorStateList, mode, z10);
    }

    public final void rJCQt16(Canvas canvas, Paint paint, Path path, SFMiYa sFMiYa, RectF rectF) {
        if (!sFMiYa.n84TFkA9(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fEszJ2B0a = sFMiYa.oyaOvpOs().eszJ2B0a(rectF) * this.njNibPNp.qLLw0g;
            canvas.drawRoundRect(rectF, fEszJ2B0a, fEszJ2B0a, paint);
        }
    }

    public final void rjljd6i() {
        SFMiYa sFMiYaEImdmIyv = gA0EO().eImdmIyv(new AAnYcst(-z3luKc()));
        this.bBHqyf = sFMiYaEImdmIyv;
        this.lw3QOa.zDWsfFRp(sFMiYaEImdmIyv, this.njNibPNp.qLLw0g, bsO5Vo(), this.pz7TsV);
    }

    public boolean rrOpSI() {
        ui02i.MY3jR mY3jR = this.njNibPNp.aXYSYCVY;
        return mY3jR != null && mY3jR.ivfTYNl();
    }

    public float rtsRj() {
        return this.njNibPNp.eszJ2B0a.zPJpxWz().eszJ2B0a(n84TFkA9());
    }

    public float sMxPLer() {
        return this.njNibPNp.yxejkub;
    }

    public void sVizei(Context context) {
        this.njNibPNp.aXYSYCVY = new ui02i.MY3jR(context);
        iQPti();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.uTIfLNK0 != i10) {
            rfq3aa8.uTIfLNK0 = i10;
            m7KrVcu();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.njNibPNp.eLbhX59K = colorFilter;
        m7KrVcu();
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        this.njNibPNp.eszJ2B0a = sFMiYa;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.njNibPNp.dUI84 = colorStateList;
        yRhi0ouT();
        m7KrVcu();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8.oZ7qYn != mode) {
            rfq3aa8.oZ7qYn = mode;
            yRhi0ouT();
            m7KrVcu();
        }
    }

    public float sgXstV() {
        return sMxPLer() + myMyVU();
    }

    public void supclA(float f10, int i10) {
        e13FQ6(f10);
        qCP0O(ColorStateList.valueOf(i10));
    }

    public final void uYRSwDm(Canvas canvas) {
        this.zYD7SXW6.cardinality();
        if (this.njNibPNp.rtsRj != 0) {
            canvas.drawPath(this.vskcqLTQ, this.sRtu3PUY.eLbhX59K());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.vo5p9AUA[i10].aXYSYCVY(this.sRtu3PUY, this.njNibPNp.jAM6dcNA, canvas);
            this.gmzPK[i10].aXYSYCVY(this.sRtu3PUY, this.njNibPNp.jAM6dcNA, canvas);
        }
        if (this.aunfN) {
            int iNyeBEo = nyeBEo();
            int iWtGiK9b = wtGiK9b();
            canvas.translate(-iNyeBEo, -iWtGiK9b);
            canvas.drawPath(this.vskcqLTQ, lxTJQA);
            canvas.translate(iNyeBEo, iWtGiK9b);
        }
    }

    public void wZvYQ(LNd998w lNd998w) {
        setShapeAppearanceModel(this.njNibPNp.eszJ2B0a.c1pvtY(lNd998w));
    }

    public int wtGiK9b() {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        return (int) (((double) rfq3aa8.rtsRj) * Math.cos(Math.toRadians(rfq3aa8.oyaOvpOs)));
    }

    public final boolean yRhi0ouT() {
        PorterDuffColorFilter porterDuffColorFilter = this.qLTwSRg;
        PorterDuffColorFilter porterDuffColorFilter2 = this.kEFka3;
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        this.qLTwSRg = qLLw0g(rfq3aa8.dUI84, rfq3aa8.oZ7qYn, this.xnFvJEz, true);
        RFQ3AA8 rfq3aa9 = this.njNibPNp;
        this.kEFka3 = qLLw0g(rfq3aa9.osx7Pl0E, rfq3aa9.oZ7qYn, this.cOkM2, false);
        RFQ3AA8 rfq3aa10 = this.njNibPNp;
        if (rfq3aa10.n84TFkA9) {
            this.sRtu3PUY.zDWsfFRp(rfq3aa10.dUI84.getColorForState(getState(), 0));
        }
        return (wodoxfe.LNd998w.eszJ2B0a(porterDuffColorFilter, this.qLTwSRg) && wodoxfe.LNd998w.eszJ2B0a(porterDuffColorFilter2, this.kEFka3)) ? false : true;
    }

    public final boolean ydGaB1bU() {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        int i10 = rfq3aa8.rJCQt16;
        if (i10 == 1 || rfq3aa8.jAM6dcNA <= 0) {
            return false;
        }
        return i10 == 2 || jNLC3lHE();
    }

    public final void yiLiUsMh(Canvas canvas) {
        if (ydGaB1bU()) {
            canvas.save();
            bzHsCEa(canvas);
            if (!this.aunfN) {
                uYRSwDm(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.gzG2nSGx.width() - getBounds().width());
            int iHeight = (int) (this.gzG2nSGx.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.gzG2nSGx.width()) + (this.njNibPNp.jAM6dcNA * 2) + iWidth, ((int) this.gzG2nSGx.height()) + (this.njNibPNp.jAM6dcNA * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.njNibPNp.jAM6dcNA) - iWidth;
            float f11 = (getBounds().top - this.njNibPNp.jAM6dcNA) - iHeight;
            canvas2.translate(-f10, -f11);
            uYRSwDm(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    public final void yxejkub(Canvas canvas) {
        rJCQt16(canvas, this.xnFvJEz, this.vskcqLTQ, this.njNibPNp.eszJ2B0a, n84TFkA9());
    }

    public final float z3luKc() {
        if (fIz14cTt()) {
            return this.cOkM2.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final PorterDuffColorFilter zPJpxWz(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = q1ORKN(colorForState);
        }
        this.nhkrxQ = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public void zlPyDfl(boolean z10) {
        this.aunfN = z10;
    }

    public HicDZW(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(SFMiYa.ivfTYNl(context, attributeSet, i10, i11).uTIfLNK0());
    }

    public HicDZW(SFMiYa sFMiYa) {
        this(new RFQ3AA8(sFMiYa, null));
    }

    public HicDZW(RFQ3AA8 rfq3aa8) {
        U080F u080f;
        this.vo5p9AUA = new VI3TfJlk.W7Cnq5[4];
        this.gmzPK = new VI3TfJlk.W7Cnq5[4];
        this.zYD7SXW6 = new BitSet(8);
        this.fdmP9GD = new Matrix();
        this.vskcqLTQ = new Path();
        this.pz7TsV = new Path();
        this.dNE3s = new RectF();
        this.i2VlO = new RectF();
        this.zigsCJW = new Region();
        this.ca3iT = new Region();
        Paint paint = new Paint(1);
        this.xnFvJEz = paint;
        Paint paint2 = new Paint(1);
        this.cOkM2 = paint2;
        this.sRtu3PUY = new kpiek4.MY3jR();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            u080f = U080F.qLLw0g();
        } else {
            u080f = new U080F();
        }
        this.lw3QOa = u080f;
        this.gzG2nSGx = new RectF();
        this.aunfN = true;
        this.njNibPNp = rfq3aa8;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        yRhi0ouT();
        ajI4U(getState());
        this.ytgMq = new MY3jR();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends Drawable.ConstantState {
        public ui02i.MY3jR aXYSYCVY;
        public Paint.Style bsO5Vo;
        public ColorStateList dUI84;
        public ColorFilter eLbhX59K;
        public SFMiYa eszJ2B0a;
        public ColorStateList ivfTYNl;
        public int jAM6dcNA;
        public float mTWLV;
        public boolean n84TFkA9;
        public PorterDuff.Mode oZ7qYn;
        public ColorStateList osx7Pl0E;
        public int oyaOvpOs;
        public float q1ORKN;
        public float qLLw0g;
        public int rJCQt16;
        public Rect rjljd6i;
        public int rtsRj;
        public int uTIfLNK0;
        public float uYRSwDm;
        public float yxejkub;
        public ColorStateList zDWsfFRp;
        public float zPJpxWz;

        public RFQ3AA8(SFMiYa sFMiYa, ui02i.MY3jR mY3jR) {
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
            this.dUI84 = null;
            this.oZ7qYn = PorterDuff.Mode.SRC_IN;
            this.rjljd6i = null;
            this.zPJpxWz = 1.0f;
            this.qLLw0g = 1.0f;
            this.uTIfLNK0 = 255;
            this.uYRSwDm = 0.0f;
            this.yxejkub = 0.0f;
            this.mTWLV = 0.0f;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0;
            this.rtsRj = 0;
            this.oyaOvpOs = 0;
            this.n84TFkA9 = false;
            this.bsO5Vo = Paint.Style.FILL_AND_STROKE;
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = mY3jR;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            HicDZW hicDZW = new HicDZW(this);
            hicDZW.xINpNt2d = true;
            return hicDZW;
        }

        public RFQ3AA8(RFQ3AA8 rfq3aa8) {
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
            this.dUI84 = null;
            this.oZ7qYn = PorterDuff.Mode.SRC_IN;
            this.rjljd6i = null;
            this.zPJpxWz = 1.0f;
            this.qLLw0g = 1.0f;
            this.uTIfLNK0 = 255;
            this.uYRSwDm = 0.0f;
            this.yxejkub = 0.0f;
            this.mTWLV = 0.0f;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0;
            this.rtsRj = 0;
            this.oyaOvpOs = 0;
            this.n84TFkA9 = false;
            this.bsO5Vo = Paint.Style.FILL_AND_STROKE;
            this.eszJ2B0a = rfq3aa8.eszJ2B0a;
            this.aXYSYCVY = rfq3aa8.aXYSYCVY;
            this.q1ORKN = rfq3aa8.q1ORKN;
            this.eLbhX59K = rfq3aa8.eLbhX59K;
            this.zDWsfFRp = rfq3aa8.zDWsfFRp;
            this.ivfTYNl = rfq3aa8.ivfTYNl;
            this.oZ7qYn = rfq3aa8.oZ7qYn;
            this.dUI84 = rfq3aa8.dUI84;
            this.uTIfLNK0 = rfq3aa8.uTIfLNK0;
            this.zPJpxWz = rfq3aa8.zPJpxWz;
            this.rtsRj = rfq3aa8.rtsRj;
            this.rJCQt16 = rfq3aa8.rJCQt16;
            this.n84TFkA9 = rfq3aa8.n84TFkA9;
            this.qLLw0g = rfq3aa8.qLLw0g;
            this.uYRSwDm = rfq3aa8.uYRSwDm;
            this.yxejkub = rfq3aa8.yxejkub;
            this.mTWLV = rfq3aa8.mTWLV;
            this.jAM6dcNA = rfq3aa8.jAM6dcNA;
            this.oyaOvpOs = rfq3aa8.oyaOvpOs;
            this.osx7Pl0E = rfq3aa8.osx7Pl0E;
            this.bsO5Vo = rfq3aa8.bsO5Vo;
            if (rfq3aa8.rjljd6i != null) {
                this.rjljd6i = new Rect(rfq3aa8.rjljd6i);
            }
        }
    }
}
