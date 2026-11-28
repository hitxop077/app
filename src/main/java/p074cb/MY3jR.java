package p074cb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends Drawable {
    public Paint aXYSYCVY;
    public int eLbhX59K;
    public Bitmap eszJ2B0a;
    public int zDWsfFRp;

    public MY3jR(Bitmap bitmap) {
        this.eszJ2B0a = bitmap;
        if (bitmap != null) {
            this.eLbhX59K = bitmap.getWidth();
            this.zDWsfFRp = this.eszJ2B0a.getHeight();
        } else {
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0;
        }
        Paint paint = new Paint();
        this.aXYSYCVY = paint;
        paint.setDither(true);
        this.aXYSYCVY.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.eszJ2B0a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.eszJ2B0a, 0.0f, 0.0f, this.aXYSYCVY);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.zDWsfFRp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.eLbhX59K;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.zDWsfFRp;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.eLbhX59K;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.aXYSYCVY.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.aXYSYCVY.setColorFilter(colorFilter);
    }
}
