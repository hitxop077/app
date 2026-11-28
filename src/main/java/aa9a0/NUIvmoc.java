package aa9a0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements HicDZW {
    public final XbU7b aXYSYCVY;
    public final boolean dUI84;
    public final coil3.decode.XbU7b eLbhX59K;
    public final coil3.SFMiYa eszJ2B0a;
    public final String ivfTYNl;
    public final boolean osx7Pl0E;
    public final b0p387t.LNd998w.AAnYcst zDWsfFRp;

    public NUIvmoc(coil3.SFMiYa sFMiYa, XbU7b xbU7b, coil3.decode.XbU7b xbU7b2, b0p387t.LNd998w.AAnYcst aAnYcst, String str, boolean z10, boolean z11) {
        this.eszJ2B0a = sFMiYa;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = xbU7b2;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = str;
        this.osx7Pl0E = z10;
        this.dUI84 = z11;
    }

    public final boolean aXYSYCVY() {
        return this.dUI84;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, nUIvmoc.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, nUIvmoc.aXYSYCVY) && this.eLbhX59K == nUIvmoc.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, nUIvmoc.ivfTYNl) && this.osx7Pl0E == nUIvmoc.osx7Pl0E && this.dUI84 == nUIvmoc.dUI84;
    }

    public final coil3.decode.XbU7b eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // aa9a0.HicDZW
    public XbU7b getRequest() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        b0p387t.LNd998w.AAnYcst aAnYcst = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (aAnYcst == null ? 0 : aAnYcst.hashCode())) * 31;
        String str = this.ivfTYNl;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.osx7Pl0E)) * 31) + Boolean.hashCode(this.dUI84);
    }

    @Override // aa9a0.HicDZW
    public coil3.SFMiYa sgXstV() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "SuccessResult(image=" + this.eszJ2B0a + ", request=" + this.aXYSYCVY + ", dataSource=" + this.eLbhX59K + ", memoryCacheKey=" + this.zDWsfFRp + ", diskCacheKey=" + this.ivfTYNl + ", isSampled=" + this.osx7Pl0E + ", isPlaceholderCached=" + this.dUI84 + ')';
    }
}
