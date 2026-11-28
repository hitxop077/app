package p461p1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public AAnYcst(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        return this.eszJ2B0a ^ this.aXYSYCVY;
    }

    public final String toString() {
        return this.eszJ2B0a + "(" + this.aXYSYCVY + ')';
    }
}
