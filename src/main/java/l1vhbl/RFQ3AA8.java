package l1vhbl;

import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements XR9Xco {
    public final int[] aXYSYCVY;
    public final long[] eLbhX59K;
    public final int eszJ2B0a;
    public final long[] ivfTYNl;
    public final long osx7Pl0E;
    public final long[] zDWsfFRp;

    public RFQ3AA8(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.aXYSYCVY = iArr;
        this.eLbhX59K = jArr;
        this.zDWsfFRp = jArr2;
        this.ivfTYNl = jArr3;
        int length = iArr.length;
        this.eszJ2B0a = length;
        if (length > 0) {
            this.osx7Pl0E = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.osx7Pl0E = 0L;
        }
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        int iEszJ2B0a = eszJ2B0a(j10);
        H8UuVVi h8UuVVi = new H8UuVVi(this.ivfTYNl[iEszJ2B0a], this.eLbhX59K[iEszJ2B0a]);
        if (h8UuVVi.eszJ2B0a >= j10 || iEszJ2B0a == this.eszJ2B0a - 1) {
            return new XR9Xco.MY3jR(h8UuVVi);
        }
        int i10 = iEszJ2B0a + 1;
        return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(this.ivfTYNl[i10], this.eLbhX59K[i10]));
    }

    public int eszJ2B0a(long j10) {
        return YcaGN.rjljd6i(this.ivfTYNl, j10, true, true);
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.osx7Pl0E;
    }

    public String toString() {
        int i10 = this.eszJ2B0a;
        String string = Arrays.toString(this.aXYSYCVY);
        String string2 = Arrays.toString(this.eLbhX59K);
        String string3 = Arrays.toString(this.ivfTYNl);
        String string4 = Arrays.toString(this.zDWsfFRp);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 71 + String.valueOf(string2).length() + String.valueOf(string3).length() + String.valueOf(string4).length());
        sb2.append("ChunkIndex(length=");
        sb2.append(i10);
        sb2.append(", sizes=");
        sb2.append(string);
        sb2.append(", offsets=");
        sb2.append(string2);
        sb2.append(", timeUs=");
        sb2.append(string3);
        sb2.append(", durationsUs=");
        sb2.append(string4);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
