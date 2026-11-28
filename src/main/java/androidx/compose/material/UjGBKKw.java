package androidx.compose.material;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw {
    public final Function3 aXYSYCVY;
    public final Object eszJ2B0a;

    public UjGBKKw(Object obj, Function3 function3) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = function3;
    }

    public final Function3 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Object eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UjGBKKw)) {
            return false;
        }
        UjGBKKw ujGBKKw = (UjGBKKw) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ujGBKKw.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ujGBKKw.aXYSYCVY);
    }

    public final Object eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "FadeInFadeOutAnimationItem(key=" + this.eszJ2B0a + ", transition=" + this.aXYSYCVY + ')';
    }
}
