package p765z8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final boolean aXYSYCVY;
    public final long eszJ2B0a;

    public AAnYcst(long j10, boolean z10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Long.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "CustomTimer(millisUntilFinished=" + this.eszJ2B0a + ", isFinished=" + this.aXYSYCVY + ")";
    }
}
