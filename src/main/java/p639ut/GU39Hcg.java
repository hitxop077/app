package p639ut;

import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg {
    public int[] eszJ2B0a;

    public GU39Hcg(byte[] bArr) {
        if (bArr.length <= 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        int iIvfTYNl = XbU7b.ivfTYNl(bArr, 0);
        int iEszJ2B0a = N1vNRFSd.eszJ2B0a(iIvfTYNl - 1);
        if (bArr.length != (iIvfTYNl * iEszJ2B0a) + 4) {
            throw new IllegalArgumentException("invalid encoding");
        }
        this.eszJ2B0a = new int[iIvfTYNl];
        for (int i10 = 0; i10 < iIvfTYNl; i10++) {
            this.eszJ2B0a[i10] = XbU7b.osx7Pl0E(bArr, (i10 * iEszJ2B0a) + 4, iEszJ2B0a);
        }
        if (!aXYSYCVY(this.eszJ2B0a)) {
            throw new IllegalArgumentException("invalid encoding");
        }
    }

    public final boolean aXYSYCVY(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 : iArr) {
            if (i10 < 0 || i10 >= length || zArr[i10]) {
                return false;
            }
            zArr[i10] = true;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GU39Hcg) {
            return LNd998w.aXYSYCVY(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a);
        }
        return false;
    }

    public byte[] eszJ2B0a() {
        int length = this.eszJ2B0a.length;
        int iEszJ2B0a = N1vNRFSd.eszJ2B0a(length - 1);
        byte[] bArr = new byte[(length * iEszJ2B0a) + 4];
        XbU7b.eszJ2B0a(length, bArr, 0);
        for (int i10 = 0; i10 < length; i10++) {
            XbU7b.aXYSYCVY(this.eszJ2B0a[i10], bArr, (i10 * iEszJ2B0a) + 4, iEszJ2B0a);
        }
        return bArr;
    }

    public int hashCode() {
        return MY3jR.d3penA(this.eszJ2B0a);
    }

    public String toString() {
        String str = "[" + this.eszJ2B0a[0];
        for (int i10 = 1; i10 < this.eszJ2B0a.length; i10++) {
            str = str + ", " + this.eszJ2B0a[i10];
        }
        return str + "]";
    }
}
