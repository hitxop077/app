package dyzrs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends SFMiYa.MY3jR {
    public final int aXYSYCVY;
    public final Bv3FS eszJ2B0a;

    public N1vNRFSd(Bv3FS bv3FS, int i10) {
        if (bv3FS == null) {
            throw new NullPointerException("Null quality");
        }
        this.eszJ2B0a = bv3FS;
        this.aXYSYCVY = i10;
    }

    @Override // dyzrs.SFMiYa.MY3jR
    public Bv3FS aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SFMiYa.MY3jR) {
            SFMiYa.MY3jR mY3jR = (SFMiYa.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.aXYSYCVY()) && this.aXYSYCVY == mY3jR.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // dyzrs.SFMiYa.MY3jR
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY;
    }

    public String toString() {
        return "QualityRatio{quality=" + this.eszJ2B0a + ", aspectRatio=" + this.aXYSYCVY + "}";
    }
}
