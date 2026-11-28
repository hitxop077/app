package zp09c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends KpPYc30 {
    public final int dUI84;
    public final int oZ7qYn;
    public final int osx7Pl0E;

    public LNd998w(int i10, int i11, int i12) {
        this.osx7Pl0E = i10;
        this.dUI84 = i11;
        this.oZ7qYn = i12;
    }

    @Override // zp09c.KpPYc30
    public int aXYSYCVY() {
        return this.oZ7qYn;
    }

    @Override // zp09c.KpPYc30
    public int eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof KpPYc30) {
            KpPYc30 kpPYc30 = (KpPYc30) obj;
            if (this.osx7Pl0E == kpPYc30.eLbhX59K() && this.dUI84 == kpPYc30.zDWsfFRp() && this.oZ7qYn == kpPYc30.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.osx7Pl0E ^ 1000003) * 1000003) ^ this.dUI84) * 1000003) ^ this.oZ7qYn;
    }

    public String toString() {
        return "VideoEncoderDataSpace{standard=" + this.osx7Pl0E + ", transfer=" + this.dUI84 + ", range=" + this.oZ7qYn + "}";
    }

    @Override // zp09c.KpPYc30
    public int zDWsfFRp() {
        return this.dUI84;
    }
}
