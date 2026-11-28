package coil.fetch;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends GU39Hcg {
    public final boolean aXYSYCVY;
    public final coil.decode.XbU7b eLbhX59K;
    public final Drawable eszJ2B0a;

    public W7Cnq5(Drawable drawable, boolean z10, coil.decode.XbU7b xbU7b) {
        super(null);
        this.eszJ2B0a = drawable;
        this.aXYSYCVY = z10;
        this.eLbhX59K = xbU7b;
    }

    public final Drawable aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K;
    }

    public final coil.decode.XbU7b eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }
}
