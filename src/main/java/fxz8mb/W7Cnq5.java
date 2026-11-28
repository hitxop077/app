package fxz8mb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements LNd998w {
    public final zjdtht.MY3jR gmzPK;
    public final float njNibPNp;
    public final float vo5p9AUA;

    public W7Cnq5(float f10, float f11, zjdtht.MY3jR mY3jR) {
        this.njNibPNp = f10;
        this.vo5p9AUA = f11;
        this.gmzPK = mY3jR;
    }

    @Override // fxz8mb.Bv3FS
    public float aNB31q(long j10) {
        if (H8UuVVi.dUI84(Jg4Z0Io9.dUI84(j10), H8UuVVi.aXYSYCVY.aXYSYCVY())) {
            return GU39Hcg.qLLw0g(this.gmzPK.aXYSYCVY(Jg4Z0Io9.oZ7qYn(j10)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // fxz8mb.Bv3FS
    public long elpzZmY(float f10) {
        return XR9Xco.oZ7qYn(this.gmzPK.eszJ2B0a(f10));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Float.compare(this.njNibPNp, w7Cnq5.njNibPNp) == 0 && Float.compare(this.vo5p9AUA, w7Cnq5.vo5p9AUA) == 0 && Intrinsics.areEqual(this.gmzPK, w7Cnq5.gmzPK);
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return (((Float.hashCode(this.njNibPNp) * 31) + Float.hashCode(this.vo5p9AUA)) * 31) + this.gmzPK.hashCode();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "DensityWithConverter(density=" + this.njNibPNp + ", fontScale=" + this.vo5p9AUA + ", converter=" + this.gmzPK + ')';
    }
}
