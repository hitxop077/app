package net.one97.paytm.passbook.consolidatedtags.domain.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public AAnYcst(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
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

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "SpendBarSegment(position=" + this.eszJ2B0a + ", percent=" + this.aXYSYCVY + ")";
    }
}
