package tgsjv;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends LNd998w {
    public final seuo101j.XbU7b aXYSYCVY;
    public final seuo101j.XbU7b eszJ2B0a;

    public MY3jR(seuo101j.XbU7b xbU7b, seuo101j.XbU7b xbU7b2) {
        if (xbU7b == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.eszJ2B0a = xbU7b;
        if (xbU7b2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.aXYSYCVY = xbU7b2;
    }

    @Override // tgsjv.LNd998w
    public seuo101j.XbU7b aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (this.eszJ2B0a.equals(lNd998w.eszJ2B0a()) && this.aXYSYCVY.equals(lNd998w.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // tgsjv.LNd998w
    public seuo101j.XbU7b eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.eszJ2B0a + ", secondaryOutConfig=" + this.aXYSYCVY + "}";
    }
}
