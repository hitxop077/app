package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends FsJiNjAN.AAnYcst {
    public final androidx.camera.core.LNd998w aXYSYCVY;
    public final Kuh1mAB7 eszJ2B0a;

    public W7Cnq5(Kuh1mAB7 kuh1mAB7, androidx.camera.core.LNd998w lNd998w) {
        if (kuh1mAB7 == null) {
            throw new NullPointerException("Null processingRequest");
        }
        this.eszJ2B0a = kuh1mAB7;
        if (lNd998w == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.aXYSYCVY = lNd998w;
    }

    @Override // l0cqwz.FsJiNjAN.AAnYcst
    public Kuh1mAB7 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FsJiNjAN.AAnYcst) {
            FsJiNjAN.AAnYcst aAnYcst = (FsJiNjAN.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.aXYSYCVY()) && this.aXYSYCVY.equals(aAnYcst.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.FsJiNjAN.AAnYcst
    public androidx.camera.core.LNd998w eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "InputPacket{processingRequest=" + this.eszJ2B0a + ", imageProxy=" + this.aXYSYCVY + "}";
    }
}
