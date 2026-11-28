package j7p73;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 extends j7p73.XbU7b {
    public static final PorterDuff.Mode zigsCJW = PorterDuff.Mode.SRC_IN;
    public final Matrix dNE3s;
    public boolean fdmP9GD;
    public PorterDuffColorFilter gmzPK;
    public final Rect i2VlO;
    public final float[] pz7TsV;
    public GU39Hcg vo5p9AUA;
    public Drawable.ConstantState vskcqLTQ;
    public boolean xINpNt2d;
    public ColorFilter zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends XbU7b {
        public AAnYcst() {
        }

        private void osx7Pl0E(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.aXYSYCVY = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.eszJ2B0a = xg1i86h.W7Cnq5.zDWsfFRp(string2);
            }
            this.eLbhX59K = Lx1jI.dUI84(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // j7p73.W7Cnq5.XbU7b
        public boolean eLbhX59K() {
            return true;
        }

        public void ivfTYNl(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (Lx1jI.zPJpxWz(xmlPullParser, "pathData")) {
                TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, j7p73.MY3jR.zDWsfFRp);
                osx7Pl0E(typedArrayQLLw0g, xmlPullParser);
                typedArrayQLLw0g.recycle();
            }
        }

        public AAnYcst(AAnYcst aAnYcst) {
            super(aAnYcst);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class GU39Hcg extends Drawable.ConstantState {
        public C1470W7Cnq5 aXYSYCVY;
        public ColorStateList dUI84;
        public ColorStateList eLbhX59K;
        public int eszJ2B0a;
        public boolean ivfTYNl;
        public PorterDuff.Mode oZ7qYn;
        public Bitmap osx7Pl0E;
        public Paint q1ORKN;
        public boolean qLLw0g;
        public int rjljd6i;
        public PorterDuff.Mode zDWsfFRp;
        public boolean zPJpxWz;

        public GU39Hcg(GU39Hcg gU39Hcg) {
            this.eLbhX59K = null;
            this.zDWsfFRp = W7Cnq5.zigsCJW;
            if (gU39Hcg != null) {
                this.eszJ2B0a = gU39Hcg.eszJ2B0a;
                C1470W7Cnq5 c1470W7Cnq5 = new C1470W7Cnq5(gU39Hcg.aXYSYCVY);
                this.aXYSYCVY = c1470W7Cnq5;
                if (gU39Hcg.aXYSYCVY.ivfTYNl != null) {
                    c1470W7Cnq5.ivfTYNl = new Paint(gU39Hcg.aXYSYCVY.ivfTYNl);
                }
                if (gU39Hcg.aXYSYCVY.zDWsfFRp != null) {
                    this.aXYSYCVY.zDWsfFRp = new Paint(gU39Hcg.aXYSYCVY.zDWsfFRp);
                }
                this.eLbhX59K = gU39Hcg.eLbhX59K;
                this.zDWsfFRp = gU39Hcg.zDWsfFRp;
                this.ivfTYNl = gU39Hcg.ivfTYNl;
            }
        }

        public boolean aXYSYCVY() {
            return !this.qLLw0g && this.dUI84 == this.eLbhX59K && this.oZ7qYn == this.zDWsfFRp && this.zPJpxWz == this.ivfTYNl && this.rjljd6i == this.aXYSYCVY.getRootAlpha();
        }

        public boolean dUI84() {
            return this.aXYSYCVY.osx7Pl0E();
        }

        public void eLbhX59K(int i10, int i11) {
            if (this.osx7Pl0E == null || !eszJ2B0a(i10, i11)) {
                this.osx7Pl0E = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.qLLw0g = true;
            }
        }

        public boolean eszJ2B0a(int i10, int i11) {
            return i10 == this.osx7Pl0E.getWidth() && i11 == this.osx7Pl0E.getHeight();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.eszJ2B0a;
        }

        public Paint ivfTYNl(ColorFilter colorFilter) {
            if (!osx7Pl0E() && colorFilter == null) {
                return null;
            }
            if (this.q1ORKN == null) {
                Paint paint = new Paint();
                this.q1ORKN = paint;
                paint.setFilterBitmap(true);
            }
            this.q1ORKN.setAlpha(this.aXYSYCVY.getRootAlpha());
            this.q1ORKN.setColorFilter(colorFilter);
            return this.q1ORKN;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new W7Cnq5(this);
        }

        public boolean oZ7qYn(int[] iArr) {
            boolean zDUI84 = this.aXYSYCVY.dUI84(iArr);
            this.qLLw0g |= zDUI84;
            return zDUI84;
        }

        public boolean osx7Pl0E() {
            return this.aXYSYCVY.getRootAlpha() < 255;
        }

        public void rjljd6i() {
            this.dUI84 = this.eLbhX59K;
            this.oZ7qYn = this.zDWsfFRp;
            this.rjljd6i = this.aXYSYCVY.getRootAlpha();
            this.zPJpxWz = this.ivfTYNl;
            this.qLLw0g = false;
        }

        public void zDWsfFRp(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.osx7Pl0E, (Rect) null, rect, ivfTYNl(colorFilter));
        }

        public void zPJpxWz(int i10, int i11) {
            this.osx7Pl0E.eraseColor(0);
            this.aXYSYCVY.aXYSYCVY(new Canvas(this.osx7Pl0E), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new W7Cnq5(this);
        }

        public GU39Hcg() {
            this.eLbhX59K = null;
            this.zDWsfFRp = W7Cnq5.zigsCJW;
            this.aXYSYCVY = new C1470W7Cnq5();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class N1vNRFSd {
        public N1vNRFSd() {
        }

        public boolean aXYSYCVY(int[] iArr) {
            return false;
        }

        public boolean eszJ2B0a() {
            return false;
        }
    }

    public W7Cnq5() {
        this.fdmP9GD = true;
        this.pz7TsV = new float[9];
        this.dNE3s = new Matrix();
        this.i2VlO = new Rect();
        this.vo5p9AUA = new GU39Hcg();
    }

    public static W7Cnq5 aXYSYCVY(Resources resources, int i10, Resources.Theme theme) {
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        w7Cnq5.njNibPNp = z6zhp7pd.GU39Hcg.ivfTYNl(resources, i10, theme);
        w7Cnq5.vskcqLTQ = new HicDZW(w7Cnq5.njNibPNp.getConstantState());
        return w7Cnq5;
    }

    public static int eszJ2B0a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    public static PorterDuff.Mode osx7Pl0E(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.njNibPNp;
        if (drawable == null) {
            return false;
        }
        kvnq9ju.MY3jR.aXYSYCVY(drawable);
        return false;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public void dUI84(boolean z10) {
        this.fdmP9GD = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.i2VlO);
        if (this.i2VlO.width() <= 0 || this.i2VlO.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.zYD7SXW6;
        if (colorFilter == null) {
            colorFilter = this.gmzPK;
        }
        canvas.getMatrix(this.dNE3s);
        this.dNE3s.getValues(this.pz7TsV);
        float fAbs = Math.abs(this.pz7TsV[0]);
        float fAbs2 = Math.abs(this.pz7TsV[4]);
        float fAbs3 = Math.abs(this.pz7TsV[1]);
        float fAbs4 = Math.abs(this.pz7TsV[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.i2VlO.width() * fAbs);
        int iHeight = (int) (this.i2VlO.height() * fAbs2);
        int iMin = Math.min(EmiUtil.EMI_PLAN_REQUEST_CODE, iWidth);
        int iMin2 = Math.min(EmiUtil.EMI_PLAN_REQUEST_CODE, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.i2VlO;
        canvas.translate(rect.left, rect.top);
        if (ivfTYNl()) {
            canvas.translate(this.i2VlO.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.i2VlO.offsetTo(0, 0);
        this.vo5p9AUA.eLbhX59K(iMin, iMin2);
        if (!this.fdmP9GD) {
            this.vo5p9AUA.zPJpxWz(iMin, iMin2);
        } else if (!this.vo5p9AUA.aXYSYCVY()) {
            this.vo5p9AUA.zPJpxWz(iMin, iMin2);
            this.vo5p9AUA.rjljd6i();
        }
        this.vo5p9AUA.zDWsfFRp(canvas, colorFilter, this.i2VlO);
        canvas.restoreToCount(iSave);
    }

    public Object eLbhX59K(String str) {
        return this.vo5p9AUA.aXYSYCVY.mTWLV.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.zDWsfFRp(drawable) : this.vo5p9AUA.aXYSYCVY.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.vo5p9AUA.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.ivfTYNl(drawable) : this.zYD7SXW6;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.njNibPNp != null) {
            return new HicDZW(this.njNibPNp.getConstantState());
        }
        this.vo5p9AUA.eszJ2B0a = getChangingConfigurations();
        return this.vo5p9AUA;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.vo5p9AUA.aXYSYCVY.zPJpxWz;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.vo5p9AUA.aXYSYCVY.rjljd6i;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? kvnq9ju.MY3jR.oZ7qYn(drawable) : this.vo5p9AUA.ivfTYNl;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        if (gU39Hcg == null) {
            return false;
        }
        if (gU39Hcg.dUI84()) {
            return true;
        }
        ColorStateList colorStateList = this.vo5p9AUA.eLbhX59K;
        return colorStateList != null && colorStateList.isStateful();
    }

    public final boolean ivfTYNl() {
        return isAutoMirrored() && kvnq9ju.MY3jR.osx7Pl0E(this) == 1;
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.xINpNt2d && super.mutate() == this) {
            this.vo5p9AUA = new GU39Hcg(this.vo5p9AUA);
            this.xINpNt2d = true;
        }
        return this;
    }

    public final void oZ7qYn(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        C1470W7Cnq5 c1470W7Cnq5 = gU39Hcg.aXYSYCVY;
        gU39Hcg.zDWsfFRp = osx7Pl0E(Lx1jI.dUI84(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListELbhX59K = Lx1jI.eLbhX59K(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListELbhX59K != null) {
            gU39Hcg.eLbhX59K = colorStateListELbhX59K;
        }
        gU39Hcg.ivfTYNl = Lx1jI.eszJ2B0a(typedArray, xmlPullParser, "autoMirrored", 5, gU39Hcg.ivfTYNl);
        c1470W7Cnq5.qLLw0g = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "viewportWidth", 7, c1470W7Cnq5.qLLw0g);
        float fOsx7Pl0E = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "viewportHeight", 8, c1470W7Cnq5.q1ORKN);
        c1470W7Cnq5.q1ORKN = fOsx7Pl0E;
        if (c1470W7Cnq5.qLLw0g <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fOsx7Pl0E <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c1470W7Cnq5.rjljd6i = typedArray.getDimension(3, c1470W7Cnq5.rjljd6i);
        float dimension = typedArray.getDimension(2, c1470W7Cnq5.zPJpxWz);
        c1470W7Cnq5.zPJpxWz = dimension;
        if (c1470W7Cnq5.rjljd6i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        c1470W7Cnq5.setAlpha(Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "alpha", 4, c1470W7Cnq5.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            c1470W7Cnq5.uYRSwDm = string;
            c1470W7Cnq5.mTWLV.put(string, c1470W7Cnq5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        ColorStateList colorStateList = gU39Hcg.eLbhX59K;
        if (colorStateList == null || (mode = gU39Hcg.zDWsfFRp) == null) {
            z10 = false;
        } else {
            this.gmzPK = rjljd6i(this.gmzPK, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!gU39Hcg.dUI84() || !gU39Hcg.oZ7qYn(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    public PorterDuffColorFilter rjljd6i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.vo5p9AUA.aXYSYCVY.getRootAlpha() != i10) {
            this.vo5p9AUA.aXYSYCVY.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.zPJpxWz(drawable, z10);
        } else {
            this.vo5p9AUA.ivfTYNl = z10;
        }
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // j7p73.XbU7b, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.uYRSwDm(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
            return;
        }
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        if (gU39Hcg.eLbhX59K != colorStateList) {
            gU39Hcg.eLbhX59K = colorStateList;
            this.gmzPK = rjljd6i(this.gmzPK, colorStateList, gU39Hcg.zDWsfFRp);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.mTWLV(drawable, mode);
            return;
        }
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        if (gU39Hcg.zDWsfFRp != mode) {
            gU39Hcg.zDWsfFRp = mode;
            this.gmzPK = rjljd6i(this.gmzPK, gU39Hcg.eLbhX59K, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.njNibPNp;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public final void zDWsfFRp(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        C1470W7Cnq5 c1470W7Cnq5 = gU39Hcg.aXYSYCVY;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c1470W7Cnq5.oZ7qYn);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                LNd998w lNd998w = (LNd998w) arrayDeque.peek();
                if ("path".equals(name)) {
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                    rfq3aa8.dUI84(resources, attributeSet, theme, xmlPullParser);
                    lNd998w.aXYSYCVY.add(rfq3aa8);
                    if (rfq3aa8.getPathName() != null) {
                        c1470W7Cnq5.mTWLV.put(rfq3aa8.getPathName(), rfq3aa8);
                    }
                    gU39Hcg.eszJ2B0a = rfq3aa8.zDWsfFRp | gU39Hcg.eszJ2B0a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    AAnYcst aAnYcst = new AAnYcst();
                    aAnYcst.ivfTYNl(resources, attributeSet, theme, xmlPullParser);
                    lNd998w.aXYSYCVY.add(aAnYcst);
                    if (aAnYcst.getPathName() != null) {
                        c1470W7Cnq5.mTWLV.put(aAnYcst.getPathName(), aAnYcst);
                    }
                    gU39Hcg.eszJ2B0a = aAnYcst.zDWsfFRp | gU39Hcg.eszJ2B0a;
                } else if ("group".equals(name)) {
                    LNd998w lNd998w2 = new LNd998w();
                    lNd998w2.eLbhX59K(resources, attributeSet, theme, xmlPullParser);
                    lNd998w.aXYSYCVY.add(lNd998w2);
                    arrayDeque.push(lNd998w2);
                    if (lNd998w2.getGroupName() != null) {
                        c1470W7Cnq5.mTWLV.put(lNd998w2.getGroupName(), lNd998w2);
                    }
                    gU39Hcg.eszJ2B0a = lNd998w2.qLLw0g | gU39Hcg.eszJ2B0a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class HicDZW extends Drawable.ConstantState {
        public final Drawable.ConstantState eszJ2B0a;

        public HicDZW(Drawable.ConstantState constantState) {
            this.eszJ2B0a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.eszJ2B0a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.eszJ2B0a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            w7Cnq5.njNibPNp = (VectorDrawable) this.eszJ2B0a.newDrawable();
            return w7Cnq5;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            w7Cnq5.njNibPNp = (VectorDrawable) this.eszJ2B0a.newDrawable(resources);
            return w7Cnq5;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            w7Cnq5.njNibPNp = (VectorDrawable) this.eszJ2B0a.newDrawable(resources, theme);
            return w7Cnq5;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.zYD7SXW6 = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class XbU7b extends N1vNRFSd {
        public String aXYSYCVY;
        public int eLbhX59K;
        public xg1i86h.W7Cnq5.AAnYcst[] eszJ2B0a;
        public int zDWsfFRp;

        public XbU7b() {
            super();
            this.eszJ2B0a = null;
            this.eLbhX59K = 0;
        }

        public boolean eLbhX59K() {
            return false;
        }

        public xg1i86h.W7Cnq5.AAnYcst[] getPathData() {
            return this.eszJ2B0a;
        }

        public String getPathName() {
            return this.aXYSYCVY;
        }

        public void setPathData(xg1i86h.W7Cnq5.AAnYcst[] aAnYcstArr) {
            if (xg1i86h.W7Cnq5.aXYSYCVY(this.eszJ2B0a, aAnYcstArr)) {
                xg1i86h.W7Cnq5.qLLw0g(this.eszJ2B0a, aAnYcstArr);
            } else {
                this.eszJ2B0a = xg1i86h.W7Cnq5.osx7Pl0E(aAnYcstArr);
            }
        }

        public void zDWsfFRp(Path path) {
            path.reset();
            xg1i86h.W7Cnq5.AAnYcst[] aAnYcstArr = this.eszJ2B0a;
            if (aAnYcstArr != null) {
                xg1i86h.W7Cnq5.AAnYcst.oZ7qYn(aAnYcstArr, path);
            }
        }

        public XbU7b(XbU7b xbU7b) {
            super();
            this.eszJ2B0a = null;
            this.eLbhX59K = 0;
            this.aXYSYCVY = xbU7b.aXYSYCVY;
            this.zDWsfFRp = xbU7b.zDWsfFRp;
            this.eszJ2B0a = xg1i86h.W7Cnq5.osx7Pl0E(xbU7b.eszJ2B0a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.njNibPNp;
        if (drawable != null) {
            kvnq9ju.MY3jR.dUI84(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        GU39Hcg gU39Hcg = this.vo5p9AUA;
        gU39Hcg.aXYSYCVY = new C1470W7Cnq5();
        TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, j7p73.MY3jR.eszJ2B0a);
        oZ7qYn(typedArrayQLLw0g, xmlPullParser, theme);
        typedArrayQLLw0g.recycle();
        gU39Hcg.eszJ2B0a = getChangingConfigurations();
        gU39Hcg.qLLw0g = true;
        zDWsfFRp(resources, xmlPullParser, attributeSet, theme);
        this.gmzPK = rjljd6i(this.gmzPK, gU39Hcg.eLbhX59K, gU39Hcg.zDWsfFRp);
    }

    public W7Cnq5(GU39Hcg gU39Hcg) {
        this.fdmP9GD = true;
        this.pz7TsV = new float[9];
        this.dNE3s = new Matrix();
        this.i2VlO = new Rect();
        this.vo5p9AUA = gU39Hcg;
        this.gmzPK = rjljd6i(this.gmzPK, gU39Hcg.eLbhX59K, gU39Hcg.zDWsfFRp);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends XbU7b {
        public float dUI84;
        public int[] ivfTYNl;
        public float mTWLV;
        public z6zhp7pd.LNd998w oZ7qYn;
        public z6zhp7pd.LNd998w osx7Pl0E;
        public float q1ORKN;
        public float qLLw0g;
        public float rjljd6i;
        public float uTIfLNK0;
        public Paint.Cap uYRSwDm;
        public Paint.Join yxejkub;
        public float zPJpxWz;

        public RFQ3AA8() {
            this.dUI84 = 0.0f;
            this.rjljd6i = 1.0f;
            this.zPJpxWz = 1.0f;
            this.qLLw0g = 0.0f;
            this.q1ORKN = 1.0f;
            this.uTIfLNK0 = 0.0f;
            this.uYRSwDm = Paint.Cap.BUTT;
            this.yxejkub = Paint.Join.MITER;
            this.mTWLV = 4.0f;
        }

        @Override // j7p73.W7Cnq5.N1vNRFSd
        public boolean aXYSYCVY(int[] iArr) {
            return this.osx7Pl0E.zPJpxWz(iArr) | this.oZ7qYn.zPJpxWz(iArr);
        }

        public void dUI84(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, j7p73.MY3jR.eLbhX59K);
            oZ7qYn(typedArrayQLLw0g, xmlPullParser, theme);
            typedArrayQLLw0g.recycle();
        }

        @Override // j7p73.W7Cnq5.N1vNRFSd
        public boolean eszJ2B0a() {
            return this.oZ7qYn.rjljd6i() || this.osx7Pl0E.rjljd6i();
        }

        public float getFillAlpha() {
            return this.zPJpxWz;
        }

        public int getFillColor() {
            return this.oZ7qYn.ivfTYNl();
        }

        public float getStrokeAlpha() {
            return this.rjljd6i;
        }

        public int getStrokeColor() {
            return this.osx7Pl0E.ivfTYNl();
        }

        public float getStrokeWidth() {
            return this.dUI84;
        }

        public float getTrimPathEnd() {
            return this.q1ORKN;
        }

        public float getTrimPathOffset() {
            return this.uTIfLNK0;
        }

        public float getTrimPathStart() {
            return this.qLLw0g;
        }

        public final Paint.Cap ivfTYNl(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        public final void oZ7qYn(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.ivfTYNl = null;
            if (Lx1jI.zPJpxWz(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.aXYSYCVY = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.eszJ2B0a = xg1i86h.W7Cnq5.zDWsfFRp(string2);
                }
                this.oZ7qYn = Lx1jI.ivfTYNl(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.zPJpxWz = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "fillAlpha", 12, this.zPJpxWz);
                this.uYRSwDm = ivfTYNl(Lx1jI.dUI84(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.uYRSwDm);
                this.yxejkub = osx7Pl0E(Lx1jI.dUI84(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.yxejkub);
                this.mTWLV = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.mTWLV);
                this.osx7Pl0E = Lx1jI.ivfTYNl(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.rjljd6i = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "strokeAlpha", 11, this.rjljd6i);
                this.dUI84 = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "strokeWidth", 4, this.dUI84);
                this.q1ORKN = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "trimPathEnd", 6, this.q1ORKN);
                this.uTIfLNK0 = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "trimPathOffset", 7, this.uTIfLNK0);
                this.qLLw0g = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "trimPathStart", 5, this.qLLw0g);
                this.eLbhX59K = Lx1jI.dUI84(typedArray, xmlPullParser, "fillType", 13, this.eLbhX59K);
            }
        }

        public final Paint.Join osx7Pl0E(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        public void setFillAlpha(float f10) {
            this.zPJpxWz = f10;
        }

        public void setFillColor(int i10) {
            this.oZ7qYn.qLLw0g(i10);
        }

        public void setStrokeAlpha(float f10) {
            this.rjljd6i = f10;
        }

        public void setStrokeColor(int i10) {
            this.osx7Pl0E.qLLw0g(i10);
        }

        public void setStrokeWidth(float f10) {
            this.dUI84 = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.q1ORKN = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.uTIfLNK0 = f10;
        }

        public void setTrimPathStart(float f10) {
            this.qLLw0g = f10;
        }

        public RFQ3AA8(RFQ3AA8 rfq3aa8) {
            super(rfq3aa8);
            this.dUI84 = 0.0f;
            this.rjljd6i = 1.0f;
            this.zPJpxWz = 1.0f;
            this.qLLw0g = 0.0f;
            this.q1ORKN = 1.0f;
            this.uTIfLNK0 = 0.0f;
            this.uYRSwDm = Paint.Cap.BUTT;
            this.yxejkub = Paint.Join.MITER;
            this.mTWLV = 4.0f;
            this.ivfTYNl = rfq3aa8.ivfTYNl;
            this.osx7Pl0E = rfq3aa8.osx7Pl0E;
            this.dUI84 = rfq3aa8.dUI84;
            this.rjljd6i = rfq3aa8.rjljd6i;
            this.oZ7qYn = rfq3aa8.oZ7qYn;
            this.eLbhX59K = rfq3aa8.eLbhX59K;
            this.zPJpxWz = rfq3aa8.zPJpxWz;
            this.qLLw0g = rfq3aa8.qLLw0g;
            this.q1ORKN = rfq3aa8.q1ORKN;
            this.uTIfLNK0 = rfq3aa8.uTIfLNK0;
            this.uYRSwDm = rfq3aa8.uYRSwDm;
            this.yxejkub = rfq3aa8.yxejkub;
            this.mTWLV = rfq3aa8.mTWLV;
        }
    }

    /* JADX INFO: renamed from: j7p73.W7Cnq5$W7Cnq5, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C1470W7Cnq5 {
        public static final Matrix rJCQt16 = new Matrix();
        public final Path aXYSYCVY;
        public int dUI84;
        public final Matrix eLbhX59K;
        public final Path eszJ2B0a;
        public Paint ivfTYNl;
        public final androidx.collection.MY3jR mTWLV;
        public final LNd998w oZ7qYn;
        public PathMeasure osx7Pl0E;
        public float q1ORKN;
        public float qLLw0g;
        public float rjljd6i;
        public int uTIfLNK0;
        public String uYRSwDm;
        public Boolean yxejkub;
        public Paint zDWsfFRp;
        public float zPJpxWz;

        public C1470W7Cnq5() {
            this.eLbhX59K = new Matrix();
            this.rjljd6i = 0.0f;
            this.zPJpxWz = 0.0f;
            this.qLLw0g = 0.0f;
            this.q1ORKN = 0.0f;
            this.uTIfLNK0 = 255;
            this.uYRSwDm = null;
            this.yxejkub = null;
            this.mTWLV = new androidx.collection.MY3jR();
            this.oZ7qYn = new LNd998w();
            this.eszJ2B0a = new Path();
            this.aXYSYCVY = new Path();
        }

        public static float eszJ2B0a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        public void aXYSYCVY(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            eLbhX59K(this.oZ7qYn, rJCQt16, canvas, i10, i11, colorFilter);
        }

        public boolean dUI84(int[] iArr) {
            return this.oZ7qYn.aXYSYCVY(iArr);
        }

        public final void eLbhX59K(LNd998w lNd998w, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            LNd998w lNd998w2 = lNd998w;
            lNd998w2.eszJ2B0a.set(matrix);
            lNd998w2.eszJ2B0a.preConcat(lNd998w2.zPJpxWz);
            canvas.save();
            int i12 = 0;
            while (i12 < lNd998w2.aXYSYCVY.size()) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) lNd998w2.aXYSYCVY.get(i12);
                if (n1vNRFSd instanceof LNd998w) {
                    eLbhX59K((LNd998w) n1vNRFSd, lNd998w2.eszJ2B0a, canvas, i10, i11, colorFilter);
                } else if (n1vNRFSd instanceof XbU7b) {
                    zDWsfFRp(lNd998w2, (XbU7b) n1vNRFSd, canvas, i10, i11, colorFilter);
                }
                i12++;
                lNd998w2 = lNd998w;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.uTIfLNK0;
        }

        public final float ivfTYNl(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fEszJ2B0a = eszJ2B0a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fEszJ2B0a) / fMax;
            }
            return 0.0f;
        }

        public boolean osx7Pl0E() {
            if (this.yxejkub == null) {
                this.yxejkub = Boolean.valueOf(this.oZ7qYn.eszJ2B0a());
            }
            return this.yxejkub.booleanValue();
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.uTIfLNK0 = i10;
        }

        public final void zDWsfFRp(LNd998w lNd998w, XbU7b xbU7b, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.qLLw0g;
            float f11 = i11 / this.q1ORKN;
            float fMin = Math.min(f10, f11);
            Matrix matrix = lNd998w.eszJ2B0a;
            this.eLbhX59K.set(matrix);
            this.eLbhX59K.postScale(f10, f11);
            float fIvfTYNl = ivfTYNl(matrix);
            if (fIvfTYNl == 0.0f) {
                return;
            }
            xbU7b.zDWsfFRp(this.eszJ2B0a);
            Path path = this.eszJ2B0a;
            this.aXYSYCVY.reset();
            if (xbU7b.eLbhX59K()) {
                this.aXYSYCVY.setFillType(xbU7b.eLbhX59K == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.aXYSYCVY.addPath(path, this.eLbhX59K);
                canvas.clipPath(this.aXYSYCVY);
                return;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) xbU7b;
            float f12 = rfq3aa8.qLLw0g;
            if (f12 != 0.0f || rfq3aa8.q1ORKN != 1.0f) {
                float f13 = rfq3aa8.uTIfLNK0;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (rfq3aa8.q1ORKN + f13) % 1.0f;
                if (this.osx7Pl0E == null) {
                    this.osx7Pl0E = new PathMeasure();
                }
                this.osx7Pl0E.setPath(this.eszJ2B0a, false);
                float length = this.osx7Pl0E.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.osx7Pl0E.getSegment(f16, length, path, true);
                    this.osx7Pl0E.getSegment(0.0f, f17, path, true);
                } else {
                    this.osx7Pl0E.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.aXYSYCVY.addPath(path, this.eLbhX59K);
            if (rfq3aa8.oZ7qYn.q1ORKN()) {
                z6zhp7pd.LNd998w lNd998w2 = rfq3aa8.oZ7qYn;
                if (this.ivfTYNl == null) {
                    Paint paint = new Paint(1);
                    this.ivfTYNl = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.ivfTYNl;
                if (lNd998w2.oZ7qYn()) {
                    Shader shaderOsx7Pl0E = lNd998w2.osx7Pl0E();
                    shaderOsx7Pl0E.setLocalMatrix(this.eLbhX59K);
                    paint2.setShader(shaderOsx7Pl0E);
                    paint2.setAlpha(Math.round(rfq3aa8.zPJpxWz * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(W7Cnq5.eszJ2B0a(lNd998w2.ivfTYNl(), rfq3aa8.zPJpxWz));
                }
                paint2.setColorFilter(colorFilter);
                this.aXYSYCVY.setFillType(rfq3aa8.eLbhX59K == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.aXYSYCVY, paint2);
            }
            if (rfq3aa8.osx7Pl0E.q1ORKN()) {
                z6zhp7pd.LNd998w lNd998w3 = rfq3aa8.osx7Pl0E;
                if (this.zDWsfFRp == null) {
                    Paint paint3 = new Paint(1);
                    this.zDWsfFRp = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.zDWsfFRp;
                Paint.Join join = rfq3aa8.yxejkub;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = rfq3aa8.uYRSwDm;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(rfq3aa8.mTWLV);
                if (lNd998w3.oZ7qYn()) {
                    Shader shaderOsx7Pl0E2 = lNd998w3.osx7Pl0E();
                    shaderOsx7Pl0E2.setLocalMatrix(this.eLbhX59K);
                    paint4.setShader(shaderOsx7Pl0E2);
                    paint4.setAlpha(Math.round(rfq3aa8.rjljd6i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(W7Cnq5.eszJ2B0a(lNd998w3.ivfTYNl(), rfq3aa8.rjljd6i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(rfq3aa8.dUI84 * fMin * fIvfTYNl);
                canvas.drawPath(this.aXYSYCVY, paint4);
            }
        }

        public C1470W7Cnq5(C1470W7Cnq5 c1470W7Cnq5) {
            this.eLbhX59K = new Matrix();
            this.rjljd6i = 0.0f;
            this.zPJpxWz = 0.0f;
            this.qLLw0g = 0.0f;
            this.q1ORKN = 0.0f;
            this.uTIfLNK0 = 255;
            this.uYRSwDm = null;
            this.yxejkub = null;
            androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
            this.mTWLV = mY3jR;
            this.oZ7qYn = new LNd998w(c1470W7Cnq5.oZ7qYn, mY3jR);
            this.eszJ2B0a = new Path(c1470W7Cnq5.eszJ2B0a);
            this.aXYSYCVY = new Path(c1470W7Cnq5.aXYSYCVY);
            this.rjljd6i = c1470W7Cnq5.rjljd6i;
            this.zPJpxWz = c1470W7Cnq5.zPJpxWz;
            this.qLLw0g = c1470W7Cnq5.qLLw0g;
            this.q1ORKN = c1470W7Cnq5.q1ORKN;
            this.dUI84 = c1470W7Cnq5.dUI84;
            this.uTIfLNK0 = c1470W7Cnq5.uTIfLNK0;
            this.uYRSwDm = c1470W7Cnq5.uYRSwDm;
            String str = c1470W7Cnq5.uYRSwDm;
            if (str != null) {
                mY3jR.put(str, this);
            }
            this.yxejkub = c1470W7Cnq5.yxejkub;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w extends N1vNRFSd {
        public final ArrayList aXYSYCVY;
        public float dUI84;
        public float eLbhX59K;
        public final Matrix eszJ2B0a;
        public float ivfTYNl;
        public float oZ7qYn;
        public float osx7Pl0E;
        public int[] q1ORKN;
        public int qLLw0g;
        public float rjljd6i;
        public String uTIfLNK0;
        public float zDWsfFRp;
        public final Matrix zPJpxWz;

        public LNd998w(LNd998w lNd998w, androidx.collection.MY3jR mY3jR) {
            XbU7b aAnYcst;
            super();
            this.eszJ2B0a = new Matrix();
            this.aXYSYCVY = new ArrayList();
            this.eLbhX59K = 0.0f;
            this.zDWsfFRp = 0.0f;
            this.ivfTYNl = 0.0f;
            this.osx7Pl0E = 1.0f;
            this.dUI84 = 1.0f;
            this.oZ7qYn = 0.0f;
            this.rjljd6i = 0.0f;
            Matrix matrix = new Matrix();
            this.zPJpxWz = matrix;
            this.uTIfLNK0 = null;
            this.eLbhX59K = lNd998w.eLbhX59K;
            this.zDWsfFRp = lNd998w.zDWsfFRp;
            this.ivfTYNl = lNd998w.ivfTYNl;
            this.osx7Pl0E = lNd998w.osx7Pl0E;
            this.dUI84 = lNd998w.dUI84;
            this.oZ7qYn = lNd998w.oZ7qYn;
            this.rjljd6i = lNd998w.rjljd6i;
            this.q1ORKN = lNd998w.q1ORKN;
            String str = lNd998w.uTIfLNK0;
            this.uTIfLNK0 = str;
            this.qLLw0g = lNd998w.qLLw0g;
            if (str != null) {
                mY3jR.put(str, this);
            }
            matrix.set(lNd998w.zPJpxWz);
            ArrayList arrayList = lNd998w.aXYSYCVY;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof LNd998w) {
                    this.aXYSYCVY.add(new LNd998w((LNd998w) obj, mY3jR));
                } else {
                    if (obj instanceof RFQ3AA8) {
                        aAnYcst = new RFQ3AA8((RFQ3AA8) obj);
                    } else {
                        if (!(obj instanceof AAnYcst)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        aAnYcst = new AAnYcst((AAnYcst) obj);
                    }
                    this.aXYSYCVY.add(aAnYcst);
                    Object obj2 = aAnYcst.aXYSYCVY;
                    if (obj2 != null) {
                        mY3jR.put(obj2, aAnYcst);
                    }
                }
            }
        }

        @Override // j7p73.W7Cnq5.N1vNRFSd
        public boolean aXYSYCVY(int[] iArr) {
            boolean zAXYSYCVY = false;
            for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
                zAXYSYCVY |= ((N1vNRFSd) this.aXYSYCVY.get(i10)).aXYSYCVY(iArr);
            }
            return zAXYSYCVY;
        }

        public void eLbhX59K(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, j7p73.MY3jR.aXYSYCVY);
            ivfTYNl(typedArrayQLLw0g, xmlPullParser);
            typedArrayQLLw0g.recycle();
        }

        @Override // j7p73.W7Cnq5.N1vNRFSd
        public boolean eszJ2B0a() {
            for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
                if (((N1vNRFSd) this.aXYSYCVY.get(i10)).eszJ2B0a()) {
                    return true;
                }
            }
            return false;
        }

        public String getGroupName() {
            return this.uTIfLNK0;
        }

        public Matrix getLocalMatrix() {
            return this.zPJpxWz;
        }

        public float getPivotX() {
            return this.zDWsfFRp;
        }

        public float getPivotY() {
            return this.ivfTYNl;
        }

        public float getRotation() {
            return this.eLbhX59K;
        }

        public float getScaleX() {
            return this.osx7Pl0E;
        }

        public float getScaleY() {
            return this.dUI84;
        }

        public float getTranslateX() {
            return this.oZ7qYn;
        }

        public float getTranslateY() {
            return this.rjljd6i;
        }

        public final void ivfTYNl(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.q1ORKN = null;
            this.eLbhX59K = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "rotation", 5, this.eLbhX59K);
            this.zDWsfFRp = typedArray.getFloat(1, this.zDWsfFRp);
            this.ivfTYNl = typedArray.getFloat(2, this.ivfTYNl);
            this.osx7Pl0E = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "scaleX", 3, this.osx7Pl0E);
            this.dUI84 = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "scaleY", 4, this.dUI84);
            this.oZ7qYn = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "translateX", 6, this.oZ7qYn);
            this.rjljd6i = Lx1jI.osx7Pl0E(typedArray, xmlPullParser, "translateY", 7, this.rjljd6i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.uTIfLNK0 = string;
            }
            zDWsfFRp();
        }

        public void setPivotX(float f10) {
            if (f10 != this.zDWsfFRp) {
                this.zDWsfFRp = f10;
                zDWsfFRp();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.ivfTYNl) {
                this.ivfTYNl = f10;
                zDWsfFRp();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.eLbhX59K) {
                this.eLbhX59K = f10;
                zDWsfFRp();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.osx7Pl0E) {
                this.osx7Pl0E = f10;
                zDWsfFRp();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.dUI84) {
                this.dUI84 = f10;
                zDWsfFRp();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.oZ7qYn) {
                this.oZ7qYn = f10;
                zDWsfFRp();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.rjljd6i) {
                this.rjljd6i = f10;
                zDWsfFRp();
            }
        }

        public final void zDWsfFRp() {
            this.zPJpxWz.reset();
            this.zPJpxWz.postTranslate(-this.zDWsfFRp, -this.ivfTYNl);
            this.zPJpxWz.postScale(this.osx7Pl0E, this.dUI84);
            this.zPJpxWz.postRotate(this.eLbhX59K, 0.0f, 0.0f);
            this.zPJpxWz.postTranslate(this.oZ7qYn + this.zDWsfFRp, this.rjljd6i + this.ivfTYNl);
        }

        public LNd998w() {
            super();
            this.eszJ2B0a = new Matrix();
            this.aXYSYCVY = new ArrayList();
            this.eLbhX59K = 0.0f;
            this.zDWsfFRp = 0.0f;
            this.ivfTYNl = 0.0f;
            this.osx7Pl0E = 1.0f;
            this.dUI84 = 1.0f;
            this.oZ7qYn = 0.0f;
            this.rjljd6i = 0.0f;
            this.zPJpxWz = new Matrix();
            this.uTIfLNK0 = null;
        }
    }
}
