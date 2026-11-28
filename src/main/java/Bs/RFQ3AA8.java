package Bs;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements N1vNRFSd {
    public final int[] eszJ2B0a;

    public RFQ3AA8(int[] iArr) {
        this.eszJ2B0a = wt.MY3jR.qLLw0g(iArr);
    }

    @Override // Bs.N1vNRFSd
    public int aXYSYCVY() {
        int[] iArr = this.eszJ2B0a;
        return iArr[iArr.length - 1];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            return wt.MY3jR.ivfTYNl(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }
        return false;
    }

    @Override // Bs.N1vNRFSd
    public int[] eszJ2B0a() {
        return wt.MY3jR.qLLw0g(this.eszJ2B0a);
    }

    public int hashCode() {
        return wt.MY3jR.d3penA(this.eszJ2B0a);
    }
}
