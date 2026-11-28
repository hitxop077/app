package coil3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements SFMiYa {
    public final boolean aXYSYCVY;
    public final Bitmap eszJ2B0a;

    public MY3jR(Bitmap bitmap, boolean z10) {
        this.eszJ2B0a = bitmap;
        this.aXYSYCVY = z10;
    }

    @Override // coil3.SFMiYa
    public long aXYSYCVY() {
        return coil3.util.AAnYcst.eszJ2B0a(this.eszJ2B0a);
    }

    @Override // coil3.SFMiYa
    public void eLbhX59K(Canvas canvas) {
        canvas.drawBitmap(this.eszJ2B0a, 0.0f, 0.0f, (Paint) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
    }

    @Override // coil3.SFMiYa
    public boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // coil3.SFMiYa
    public int getHeight() {
        return this.eszJ2B0a.getHeight();
    }

    @Override // coil3.SFMiYa
    public int getWidth() {
        return this.eszJ2B0a.getWidth();
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "BitmapImage(bitmap=" + this.eszJ2B0a + ", shareable=" + this.aXYSYCVY + ')';
    }

    public final Bitmap zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
