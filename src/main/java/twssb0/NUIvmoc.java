package twssb0;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc {
    public final int aXYSYCVY;
    public final int[] dUI84;
    public final long[] eLbhX59K;
    public final U080F eszJ2B0a;
    public final int ivfTYNl;
    public final long oZ7qYn;
    public final long[] osx7Pl0E;
    public final int[] zDWsfFRp;

    public NUIvmoc(U080F u080f, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        t3jmd7k.MY3jR.eszJ2B0a(iArr.length == jArr2.length);
        t3jmd7k.MY3jR.eszJ2B0a(jArr.length == jArr2.length);
        t3jmd7k.MY3jR.eszJ2B0a(iArr2.length == jArr2.length);
        this.eszJ2B0a = u080f;
        this.eLbhX59K = jArr;
        this.zDWsfFRp = iArr;
        this.ivfTYNl = i10;
        this.osx7Pl0E = jArr2;
        this.dUI84 = iArr2;
        this.oZ7qYn = j10;
        this.aXYSYCVY = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int aXYSYCVY(long j10) {
        for (int iIvfTYNl = YcaGN.ivfTYNl(this.osx7Pl0E, j10, true, false); iIvfTYNl < this.osx7Pl0E.length; iIvfTYNl++) {
            if ((this.dUI84[iIvfTYNl] & 1) != 0) {
                return iIvfTYNl;
            }
        }
        return -1;
    }

    public int eszJ2B0a(long j10) {
        for (int iRjljd6i = YcaGN.rjljd6i(this.osx7Pl0E, j10, true, false); iRjljd6i >= 0; iRjljd6i--) {
            if ((this.dUI84[iRjljd6i] & 1) != 0) {
                return iRjljd6i;
            }
        }
        return -1;
    }
}
