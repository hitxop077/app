package u0o4ehiy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final boolean eLbhX59K;
    public final int eszJ2B0a;

    public AAnYcst(int i10, int i11, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
    }

    public final int hashCode() {
        return Integer.valueOf(this.eszJ2B0a).hashCode();
    }
}
