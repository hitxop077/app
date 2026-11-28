package twssb0;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int[] aXYSYCVY;
        public final int eLbhX59K;
        public final long[] eszJ2B0a;
        public final int[] ivfTYNl;
        public final long osx7Pl0E;
        public final long[] zDWsfFRp;

        public AAnYcst(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
            this.eszJ2B0a = jArr;
            this.aXYSYCVY = iArr;
            this.eLbhX59K = i10;
            this.zDWsfFRp = jArr2;
            this.ivfTYNl = iArr2;
            this.osx7Pl0E = j10;
        }
    }

    public static AAnYcst eszJ2B0a(int i10, long[] jArr, int[] iArr, long j10) {
        int i11 = 8192 / i10;
        int iQ1ORKN = 0;
        for (int i12 : iArr) {
            iQ1ORKN += YcaGN.q1ORKN(i12, i11);
        }
        long[] jArr2 = new long[iQ1ORKN];
        int[] iArr2 = new int[iQ1ORKN];
        long[] jArr3 = new long[iQ1ORKN];
        int[] iArr3 = new int[iQ1ORKN];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            long j11 = jArr[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr2[i14] = j11;
                int i17 = i10 * iMin;
                iArr2[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr3[i14] = ((long) i13) * j10;
                iArr3[i14] = 1;
                j11 += (long) iArr2[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new AAnYcst(jArr2, iArr2, iMax, jArr3, iArr3, j10 * ((long) i13));
    }
}
