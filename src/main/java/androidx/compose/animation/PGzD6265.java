package androidx.compose.animation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 {
    public final androidx.compose.animation.core.EY5bX aXYSYCVY;
    public final float eszJ2B0a;

    public PGzD6265(float f10, androidx.compose.animation.core.EY5bX eY5bX) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = eY5bX;
    }

    public final androidx.compose.animation.core.EY5bX aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) obj;
        return Float.compare(this.eszJ2B0a, pGzD6265.eszJ2B0a) == 0 && Intrinsics.areEqual(this.aXYSYCVY, pGzD6265.aXYSYCVY);
    }

    public final float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Float.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "Fade(alpha=" + this.eszJ2B0a + ", animationSpec=" + this.aXYSYCVY + ')';
    }
}
