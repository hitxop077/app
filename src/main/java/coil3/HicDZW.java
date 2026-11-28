package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements SFMiYa {
    public final boolean aXYSYCVY;
    public final Drawable eszJ2B0a;

    public HicDZW(Drawable drawable, boolean z10) {
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = z10;
    }

    @Override // coil3.SFMiYa
    public long aXYSYCVY() {
        return RangesKt.coerceAtLeast(((long) coil3.util.ZKBAd.osx7Pl0E(this.eszJ2B0a)) * 4 * ((long) coil3.util.ZKBAd.aXYSYCVY(this.eszJ2B0a)), 0L);
    }

    @Override // coil3.SFMiYa
    public void eLbhX59K(Canvas canvas) {
        this.eszJ2B0a.draw(canvas);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, hicDZW.eszJ2B0a) && this.aXYSYCVY == hicDZW.aXYSYCVY;
    }

    @Override // coil3.SFMiYa
    public boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // coil3.SFMiYa
    public int getHeight() {
        return coil3.util.ZKBAd.aXYSYCVY(this.eszJ2B0a);
    }

    @Override // coil3.SFMiYa
    public int getWidth() {
        return coil3.util.ZKBAd.osx7Pl0E(this.eszJ2B0a);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "DrawableImage(drawable=" + this.eszJ2B0a + ", shareable=" + this.aXYSYCVY + ')';
    }

    public final Drawable zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
