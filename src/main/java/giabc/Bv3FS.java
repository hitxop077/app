package giabc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements HicDZW {
    public final boolean aXYSYCVY;
    public final coil3.decode.XbU7b eLbhX59K;
    public final coil3.SFMiYa eszJ2B0a;

    public Bv3FS(coil3.SFMiYa sFMiYa, boolean z10, coil3.decode.XbU7b xbU7b) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = z10;
        this.eLbhX59K = xbU7b;
    }

    public final coil3.SFMiYa aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, bv3FS.eszJ2B0a) && this.aXYSYCVY == bv3FS.aXYSYCVY && this.eLbhX59K == bv3FS.eLbhX59K;
    }

    public final coil3.decode.XbU7b eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "ImageFetchResult(image=" + this.eszJ2B0a + ", isSampled=" + this.aXYSYCVY + ", dataSource=" + this.eLbhX59K + ')';
    }
}
