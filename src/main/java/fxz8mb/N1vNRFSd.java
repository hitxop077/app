package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements LNd998w {
    public final float njNibPNp;
    public final float vo5p9AUA;

    public N1vNRFSd(float f10, float f11) {
        this.njNibPNp = f10;
        this.vo5p9AUA = f11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Float.compare(this.njNibPNp, n1vNRFSd.njNibPNp) == 0 && Float.compare(this.vo5p9AUA, n1vNRFSd.vo5p9AUA) == 0;
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return (Float.hashCode(this.njNibPNp) * 31) + Float.hashCode(this.vo5p9AUA);
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return "DensityImpl(density=" + this.njNibPNp + ", fontScale=" + this.vo5p9AUA + ')';
    }
}
