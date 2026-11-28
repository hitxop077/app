package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class RNKsLmd implements org.bouncycastle.crypto.N1vNRFSd {
    public boolean eLbhX59K;
    public int eszJ2B0a = 12;
    public long[] aXYSYCVY = null;

    private int dUI84(byte[] bArr, int i10, byte[] bArr2, int i11) {
        long jIvfTYNl = ivfTYNl(bArr, i10) + this.aXYSYCVY[0];
        long jIvfTYNl2 = ivfTYNl(bArr, i10 + 8) + this.aXYSYCVY[1];
        for (int i12 = 1; i12 <= this.eszJ2B0a; i12++) {
            int i13 = i12 * 2;
            jIvfTYNl = oZ7qYn(jIvfTYNl ^ jIvfTYNl2, jIvfTYNl2) + this.aXYSYCVY[i13];
            jIvfTYNl2 = oZ7qYn(jIvfTYNl2 ^ jIvfTYNl, jIvfTYNl) + this.aXYSYCVY[i13 + 1];
        }
        qLLw0g(jIvfTYNl, bArr2, i11);
        qLLw0g(jIvfTYNl2, bArr2, i11 + 8);
        return 16;
    }

    private int osx7Pl0E(byte[] bArr, int i10, byte[] bArr2, int i11) {
        long jIvfTYNl = ivfTYNl(bArr, i10);
        long jIvfTYNl2 = ivfTYNl(bArr, i10 + 8);
        for (int i12 = this.eszJ2B0a; i12 >= 1; i12--) {
            int i13 = i12 * 2;
            jIvfTYNl2 = rjljd6i(jIvfTYNl2 - this.aXYSYCVY[i13 + 1], jIvfTYNl) ^ jIvfTYNl;
            jIvfTYNl = rjljd6i(jIvfTYNl - this.aXYSYCVY[i13], jIvfTYNl2) ^ jIvfTYNl2;
        }
        qLLw0g(jIvfTYNl - this.aXYSYCVY[0], bArr2, i11);
        qLLw0g(jIvfTYNl2 - this.aXYSYCVY[1], bArr2, i11 + 8);
        return 16;
    }

    private void zPJpxWz(byte[] bArr) {
        long[] jArr;
        int length = (bArr.length + 7) / 8;
        long[] jArr2 = new long[length];
        for (int i10 = 0; i10 != bArr.length; i10++) {
            int i11 = i10 / 8;
            jArr2[i11] = jArr2[i11] + (((long) (bArr[i10] & UByte.MAX_VALUE)) << ((i10 % 8) * 8));
        }
        long[] jArr3 = new long[(this.eszJ2B0a + 1) * 2];
        this.aXYSYCVY = jArr3;
        jArr3[0] = -5196783011329398165L;
        int i12 = 1;
        while (true) {
            jArr = this.aXYSYCVY;
            if (i12 >= jArr.length) {
                break;
            }
            jArr[i12] = jArr[i12 - 1] - 7046029254386353131L;
            i12++;
        }
        int length2 = length > jArr.length ? length * 3 : jArr.length * 3;
        long jOZ7qYn = 0;
        long jOZ7qYn2 = 0;
        int length3 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length2; i14++) {
            long[] jArr4 = this.aXYSYCVY;
            jOZ7qYn = oZ7qYn(jArr4[length3] + jOZ7qYn + jOZ7qYn2, 3L);
            jArr4[length3] = jOZ7qYn;
            jOZ7qYn2 = oZ7qYn(jArr2[i13] + jOZ7qYn + jOZ7qYn2, jOZ7qYn2 + jOZ7qYn);
            jArr2[i13] = jOZ7qYn2;
            length3 = (length3 + 1) % this.aXYSYCVY.length;
            i13 = (i13 + 1) % length;
        }
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        return this.eLbhX59K ? dUI84(bArr, i10, bArr2, i11) : osx7Pl0E(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return "RC5-64";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (!(jqavh instanceof Or.D4KLUvX)) {
            throw new IllegalArgumentException("invalid parameter passed to RC564 init - " + jqavh.getClass().getName());
        }
        Or.D4KLUvX d4KLUvX = (Or.D4KLUvX) jqavh;
        this.eLbhX59K = z10;
        this.eszJ2B0a = d4KLUvX.aXYSYCVY();
        byte[] bArrEszJ2B0a = d4KLUvX.eszJ2B0a();
        zPJpxWz(bArrEszJ2B0a);
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(getAlgorithmName(), bArrEszJ2B0a.length * 8, jqavh, TPlO3.eszJ2B0a(z10)));
    }

    public final long ivfTYNl(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = 7; i11 >= 0; i11--) {
            j10 = (j10 << 8) + ((long) (bArr[i11 + i10] & UByte.MAX_VALUE));
        }
        return j10;
    }

    public final long oZ7qYn(long j10, long j11) {
        long j12 = j11 & 63;
        return (j10 >>> ((int) (64 - j12))) | (j10 << ((int) j12));
    }

    public final void qLLw0g(long j10, byte[] bArr, int i10) {
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i11 + i10] = (byte) j10;
            j10 >>>= 8;
        }
    }

    public final long rjljd6i(long j10, long j11) {
        long j12 = j11 & 63;
        return (j10 << ((int) (64 - j12))) | (j10 >>> ((int) j12));
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
    }
}
