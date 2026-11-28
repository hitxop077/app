package p764z7;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import d14g6x.Jg4Z0Io9;
import hw7y7j.LNd998w;
import java.security.MessageDigest;
import wtq3v5k.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 implements VVpVRy {
    public LNd998w aXYSYCVY;
    public int eLbhX59K;
    public int ivfTYNl;
    public MY3jR osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    public RFQ3AA8(Context context, int i10, int i11, MY3jR mY3jR) {
        this(com.bumptech.glide.RFQ3AA8.eLbhX59K(context).osx7Pl0E(), i10, i11, mY3jR);
    }

    public final void dUI84(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.zDWsfFRp;
        int i11 = this.ivfTYNl;
        RectF rectF = new RectF(f10 - i10, i11, f10, i11 + i10);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.ivfTYNl;
        int i14 = this.zDWsfFRp;
        RectF rectF2 = new RectF(i13, f11 - i14, i13 + i14, f11);
        int i15 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i15, i15, paint);
        int i16 = this.ivfTYNl;
        int i17 = this.eLbhX59K;
        canvas.drawRect(new RectF(i16, i16, f10 - i17, f11 - i17), paint);
        int i18 = this.ivfTYNl;
        int i19 = this.eLbhX59K;
        canvas.drawRect(new RectF(i18 + i19, i18 + i19, f10, f11), paint);
    }

    public final void eLbhX59K(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        int i11 = this.zDWsfFRp;
        RectF rectF = new RectF(i10, f11 - i11, i10 + i11, f11);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.ivfTYNl;
        canvas.drawRect(new RectF(i13, i13, i13 + this.zDWsfFRp, f11 - this.eLbhX59K), paint);
        int i14 = this.ivfTYNl;
        canvas.drawRect(new RectF(this.eLbhX59K + i14, i14, f10, f11), paint);
    }

    @Override // wtq3v5k.VVpVRy
    public Jg4Z0Io9 eszJ2B0a(Context context, Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        Bitmap bitmap = (Bitmap) jg4Z0Io9.get();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        LNd998w lNd998w = this.aXYSYCVY;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(width, height, config);
        if (bitmapZDWsfFRp == null) {
            bitmapZDWsfFRp = Bitmap.createBitmap(width, height, config);
        }
        Canvas canvas = new Canvas(bitmapZDWsfFRp);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
        uYRSwDm(canvas, paint, width, height);
        return pswdyn.LNd998w.ivfTYNl(bitmapZDWsfFRp, this.aXYSYCVY);
    }

    public final void ivfTYNl(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(this.ivfTYNl, f11 - this.zDWsfFRp, f10, f11);
        int i10 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i10, i10, paint);
        int i11 = this.ivfTYNl;
        canvas.drawRect(new RectF(i11, i11, f10, f11 - this.eLbhX59K), paint);
    }

    public final void mTWLV(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.zDWsfFRp;
        int i11 = this.ivfTYNl;
        RectF rectF = new RectF(f10 - i10, i11, f10, i11 + i10);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.ivfTYNl;
        canvas.drawRect(new RectF(i13, i13, f10 - this.eLbhX59K, f11), paint);
        int i14 = this.eLbhX59K;
        canvas.drawRect(new RectF(f10 - i14, this.ivfTYNl + i14, f10, f11), paint);
    }

    public final void oZ7qYn(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        RectF rectF = new RectF(i10, i10, i10 + this.zDWsfFRp, f11);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.ivfTYNl;
        canvas.drawRect(new RectF(this.eLbhX59K + i12, i12, f10, f11), paint);
    }

    public final void osx7Pl0E(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        int i11 = this.zDWsfFRp;
        RectF rectF = new RectF(i10, i10, i10 + i11, i10 + i11);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.zDWsfFRp;
        RectF rectF2 = new RectF(f10 - i13, f11 - i13, f10, f11);
        int i14 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i14, i14, paint);
        int i15 = this.ivfTYNl;
        canvas.drawRect(new RectF(i15, i15 + this.eLbhX59K, f10 - this.zDWsfFRp, f11), paint);
        int i16 = this.ivfTYNl;
        canvas.drawRect(new RectF(this.zDWsfFRp + i16, i16, f10, f11 - this.eLbhX59K), paint);
    }

    public final void q1ORKN(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        RectF rectF = new RectF(i10, i10, i10 + this.zDWsfFRp, f11);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        RectF rectF2 = new RectF(this.ivfTYNl, f11 - this.zDWsfFRp, f10, f11);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i12, i12, paint);
        int i13 = this.ivfTYNl;
        int i14 = this.eLbhX59K;
        canvas.drawRect(new RectF(i13 + i14, i13, f10, f11 - i14), paint);
    }

    public final void qLLw0g(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(this.ivfTYNl, f11 - this.zDWsfFRp, f10, f11);
        int i10 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i10, i10, paint);
        RectF rectF2 = new RectF(f10 - this.zDWsfFRp, this.ivfTYNl, f10, f11);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i11, i11, paint);
        int i12 = this.ivfTYNl;
        int i13 = this.eLbhX59K;
        canvas.drawRect(new RectF(i12, i12, f10 - i13, f11 - i13), paint);
    }

    public final void rJCQt16(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        RectF rectF = new RectF(i10, i10, f10, i10 + this.zDWsfFRp);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.ivfTYNl;
        canvas.drawRect(new RectF(i12, i12 + this.eLbhX59K, f10, f11), paint);
    }

    public final void rjljd6i(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        RectF rectF = new RectF(i10, i10, f10, i10 + this.zDWsfFRp);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        RectF rectF2 = new RectF(f10 - this.zDWsfFRp, this.ivfTYNl, f10, f11);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i12, i12, paint);
        int i13 = this.ivfTYNl;
        int i14 = this.eLbhX59K;
        canvas.drawRect(new RectF(i13, i13 + i14, f10 - i14, f11), paint);
    }

    public final void uTIfLNK0(Canvas canvas, Paint paint, float f10, float f11) {
        RectF rectF = new RectF(f10 - this.zDWsfFRp, this.ivfTYNl, f10, f11);
        int i10 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i10, i10, paint);
        int i11 = this.ivfTYNl;
        canvas.drawRect(new RectF(i11, i11, f10 - this.eLbhX59K, f11), paint);
    }

    public final void uYRSwDm(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        float f12 = f10 - i10;
        float f13 = f11 - i10;
        switch (this.osx7Pl0E) {
            case ALL:
                int i11 = this.ivfTYNl;
                RectF rectF = new RectF(i11, i11, f12, f13);
                int i12 = this.eLbhX59K;
                canvas.drawRoundRect(rectF, i12, i12, paint);
                break;
            case TOP_LEFT:
                yxejkub(canvas, paint, f12, f13);
                break;
            case TOP_RIGHT:
                mTWLV(canvas, paint, f12, f13);
                break;
            case BOTTOM_LEFT:
                eLbhX59K(canvas, paint, f12, f13);
                break;
            case BOTTOM_RIGHT:
                zDWsfFRp(canvas, paint, f12, f13);
                break;
            case TOP:
                rJCQt16(canvas, paint, f12, f13);
                break;
            case BOTTOM:
                ivfTYNl(canvas, paint, f12, f13);
                break;
            case LEFT:
                oZ7qYn(canvas, paint, f12, f13);
                break;
            case RIGHT:
                uTIfLNK0(canvas, paint, f12, f13);
                break;
            case OTHER_TOP_LEFT:
                qLLw0g(canvas, paint, f12, f13);
                break;
            case OTHER_TOP_RIGHT:
                q1ORKN(canvas, paint, f12, f13);
                break;
            case OTHER_BOTTOM_LEFT:
                rjljd6i(canvas, paint, f12, f13);
                break;
            case OTHER_BOTTOM_RIGHT:
                zPJpxWz(canvas, paint, f12, f13);
                break;
            case DIAGONAL_FROM_TOP_LEFT:
                osx7Pl0E(canvas, paint, f12, f13);
                break;
            case DIAGONAL_FROM_TOP_RIGHT:
                dUI84(canvas, paint, f12, f13);
                break;
            default:
                int i13 = this.ivfTYNl;
                RectF rectF2 = new RectF(i13, i13, f12, f13);
                int i14 = this.eLbhX59K;
                canvas.drawRoundRect(rectF2, i14, i14, paint);
                break;
        }
    }

    public final void yxejkub(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        int i11 = this.zDWsfFRp;
        RectF rectF = new RectF(i10, i10, i10 + i11, i10 + i11);
        int i12 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i12, i12, paint);
        int i13 = this.ivfTYNl;
        int i14 = this.eLbhX59K;
        canvas.drawRect(new RectF(i13, i13 + i14, i13 + i14, f11), paint);
        int i15 = this.ivfTYNl;
        canvas.drawRect(new RectF(this.eLbhX59K + i15, i15, f10, f11), paint);
    }

    public final void zDWsfFRp(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.zDWsfFRp;
        RectF rectF = new RectF(f10 - i10, f11 - i10, f10, f11);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.ivfTYNl;
        canvas.drawRect(new RectF(i12, i12, f10 - this.eLbhX59K, f11), paint);
        int i13 = this.eLbhX59K;
        canvas.drawRect(new RectF(f10 - i13, this.ivfTYNl, f10, f11 - i13), paint);
    }

    public final void zPJpxWz(Canvas canvas, Paint paint, float f10, float f11) {
        int i10 = this.ivfTYNl;
        RectF rectF = new RectF(i10, i10, f10, i10 + this.zDWsfFRp);
        int i11 = this.eLbhX59K;
        canvas.drawRoundRect(rectF, i11, i11, paint);
        int i12 = this.ivfTYNl;
        RectF rectF2 = new RectF(i12, i12, i12 + this.zDWsfFRp, f11);
        int i13 = this.eLbhX59K;
        canvas.drawRoundRect(rectF2, i13, i13, paint);
        int i14 = this.ivfTYNl;
        int i15 = this.eLbhX59K;
        canvas.drawRect(new RectF(i14 + i15, i14 + i15, f10, f11), paint);
    }

    public RFQ3AA8(LNd998w lNd998w, int i10, int i11, MY3jR mY3jR) {
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i10 * 2;
        this.ivfTYNl = i11;
        this.osx7Pl0E = mY3jR;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
    }
}
