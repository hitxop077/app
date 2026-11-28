package coil3.decode;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final boolean aXYSYCVY;
    public final coil3.SFMiYa eszJ2B0a;

    public W7Cnq5(coil3.SFMiYa sFMiYa, boolean z10) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
    }

    public final coil3.SFMiYa eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "DecodeResult(image=" + this.eszJ2B0a + ", isSampled=" + this.aXYSYCVY + ')';
    }
}
