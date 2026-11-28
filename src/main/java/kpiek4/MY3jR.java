package kpiek4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p497q7.SFMiYa;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final Paint aXYSYCVY;
    public final Path dUI84;
    public final Paint eLbhX59K;
    public final Paint eszJ2B0a;
    public int ivfTYNl;
    public final Paint oZ7qYn;
    public int osx7Pl0E;
    public int zDWsfFRp;
    public static final int[] rjljd6i = new int[3];
    public static final float[] zPJpxWz = {0.0f, 0.5f, 1.0f};
    public static final int[] qLLw0g = new int[4];
    public static final float[] q1ORKN = {0.0f, 0.0f, 0.5f, 1.0f};

    public MY3jR() {
        this(SFMiYa.QR_KEY_BLACK);
    }

    public void aXYSYCVY(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = rjljd6i;
        iArr[0] = this.osx7Pl0E;
        iArr[1] = this.ivfTYNl;
        iArr[2] = this.zDWsfFRp;
        Paint paint = this.eLbhX59K;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, zPJpxWz, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.eLbhX59K);
        canvas.restore();
    }

    public Paint eLbhX59K() {
        return this.eszJ2B0a;
    }

    public void eszJ2B0a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.dUI84;
        if (z10) {
            int[] iArr = qLLw0g;
            iArr[0] = 0;
            iArr[1] = this.osx7Pl0E;
            iArr[2] = this.ivfTYNl;
            iArr[3] = this.zDWsfFRp;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = qLLw0g;
            iArr2[0] = 0;
            iArr2[1] = this.zDWsfFRp;
            iArr2[2] = this.ivfTYNl;
            iArr2[3] = this.osx7Pl0E;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = q1ORKN;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.aXYSYCVY.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, qLLw0g, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.oZ7qYn);
        }
        canvas.drawArc(rectF, f12, f11, true, this.aXYSYCVY);
        canvas.restore();
    }

    public void zDWsfFRp(int i10) {
        this.zDWsfFRp = LNd998w.mTWLV(i10, 68);
        this.ivfTYNl = LNd998w.mTWLV(i10, 20);
        this.osx7Pl0E = LNd998w.mTWLV(i10, 0);
        this.eszJ2B0a.setColor(this.zDWsfFRp);
    }

    public MY3jR(int i10) {
        this.dUI84 = new Path();
        Paint paint = new Paint();
        this.oZ7qYn = paint;
        this.eszJ2B0a = new Paint();
        zDWsfFRp(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.aXYSYCVY = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.eLbhX59K = new Paint(paint2);
    }
}
