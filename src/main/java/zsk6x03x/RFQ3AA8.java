package zsk6x03x;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import q2br1ibc.SFMiYa;
import q2br1ibc.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 extends Drawable {
    public final Paint aXYSYCVY;
    public ColorStateList mTWLV;
    public float oZ7qYn;
    public int q1ORKN;
    public int qLLw0g;
    public int rjljd6i;
    public int uTIfLNK0;
    public SFMiYa yxejkub;
    public int zPJpxWz;
    public final U080F eszJ2B0a = U080F.qLLw0g();
    public final Path eLbhX59K = new Path();
    public final Rect zDWsfFRp = new Rect();
    public final RectF ivfTYNl = new RectF();
    public final RectF osx7Pl0E = new RectF();
    public final AAnYcst dUI84 = new AAnYcst();
    public boolean uYRSwDm = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Drawable.ConstantState {
        public AAnYcst() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return RFQ3AA8.this;
        }
    }

    public RFQ3AA8(SFMiYa sFMiYa) {
        this.yxejkub = sFMiYa;
        Paint paint = new Paint(1);
        this.aXYSYCVY = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public RectF aXYSYCVY() {
        this.osx7Pl0E.set(getBounds());
        return this.osx7Pl0E;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.uYRSwDm) {
            this.aXYSYCVY.setShader(eszJ2B0a());
            this.uYRSwDm = false;
        }
        float strokeWidth = this.aXYSYCVY.getStrokeWidth() / 2.0f;
        copyBounds(this.zDWsfFRp);
        this.ivfTYNl.set(this.zDWsfFRp);
        float fMin = Math.min(this.yxejkub.jAM6dcNA().eszJ2B0a(aXYSYCVY()), this.ivfTYNl.width() / 2.0f);
        if (this.yxejkub.n84TFkA9(aXYSYCVY())) {
            this.ivfTYNl.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.ivfTYNl, fMin, fMin, this.aXYSYCVY);
        }
    }

    public void eLbhX59K(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.uTIfLNK0 = colorStateList.getColorForState(getState(), this.uTIfLNK0);
        }
        this.mTWLV = colorStateList;
        this.uYRSwDm = true;
        invalidateSelf();
    }

    public final Shader eszJ2B0a() {
        Rect rect = this.zDWsfFRp;
        copyBounds(rect);
        float fHeight = this.oZ7qYn / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{xg1i86h.LNd998w.qLLw0g(this.rjljd6i, this.uTIfLNK0), xg1i86h.LNd998w.qLLw0g(this.zPJpxWz, this.uTIfLNK0), xg1i86h.LNd998w.qLLw0g(xg1i86h.LNd998w.mTWLV(this.zPJpxWz, 0), this.uTIfLNK0), xg1i86h.LNd998w.qLLw0g(xg1i86h.LNd998w.mTWLV(this.q1ORKN, 0), this.uTIfLNK0), xg1i86h.LNd998w.qLLw0g(this.q1ORKN, this.uTIfLNK0), xg1i86h.LNd998w.qLLw0g(this.qLLw0g, this.uTIfLNK0)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.dUI84;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.oZ7qYn > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.yxejkub.n84TFkA9(aXYSYCVY())) {
            outline.setRoundRect(getBounds(), this.yxejkub.jAM6dcNA().eszJ2B0a(aXYSYCVY()));
        } else {
            copyBounds(this.zDWsfFRp);
            this.ivfTYNl.set(this.zDWsfFRp);
            this.eszJ2B0a.zDWsfFRp(this.yxejkub, 1.0f, this.ivfTYNl, this.eLbhX59K);
            ojf0p.LNd998w.q1ORKN(outline, this.eLbhX59K);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.yxejkub.n84TFkA9(aXYSYCVY())) {
            return true;
        }
        int iRound = Math.round(this.oZ7qYn);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.mTWLV;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    public void ivfTYNl(int i10, int i11, int i12, int i13) {
        this.rjljd6i = i10;
        this.zPJpxWz = i11;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.uYRSwDm = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.mTWLV;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.uTIfLNK0)) != this.uTIfLNK0) {
            this.uYRSwDm = true;
            this.uTIfLNK0 = colorForState;
        }
        if (this.uYRSwDm) {
            invalidateSelf();
        }
        return this.uYRSwDm;
    }

    public void osx7Pl0E(SFMiYa sFMiYa) {
        this.yxejkub = sFMiYa;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.aXYSYCVY.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.aXYSYCVY.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void zDWsfFRp(float f10) {
        if (this.oZ7qYn != f10) {
            this.oZ7qYn = f10;
            this.aXYSYCVY.setStrokeWidth(f10 * 1.3333f);
            this.uYRSwDm = true;
            invalidateSelf();
        }
    }
}
