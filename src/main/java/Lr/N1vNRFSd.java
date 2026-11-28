package Lr;

import java.lang.reflect.Array;
import kotlin.UByte;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements RFQ3AA8 {
    public long[][] aXYSYCVY;
    public byte[] eszJ2B0a;

    @Override // Lr.RFQ3AA8
    public void aXYSYCVY(byte[] bArr) {
        long[] jArr = this.aXYSYCVY[bArr[15] & UByte.MAX_VALUE];
        long j10 = jArr[0];
        long j11 = jArr[1];
        for (int i10 = 14; i10 >= 0; i10--) {
            long[] jArr2 = this.aXYSYCVY[bArr[i10] & UByte.MAX_VALUE];
            long j12 = j11 << 56;
            j11 = ((j11 >>> 8) | (j10 << 56)) ^ jArr2[1];
            j10 = (((((j10 >>> 8) ^ jArr2[0]) ^ j12) ^ (j12 >>> 1)) ^ (j12 >>> 2)) ^ (j12 >>> 7);
        }
        SFMiYa.oyaOvpOs(j10, bArr, 0);
        SFMiYa.oyaOvpOs(j11, bArr, 8);
    }

    @Override // Lr.RFQ3AA8
    public void eszJ2B0a(byte[] bArr) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 2);
        } else if (LNd998w.eszJ2B0a(this.eszJ2B0a, bArr) != 0) {
            return;
        }
        byte[] bArr2 = new byte[16];
        this.eszJ2B0a = bArr2;
        LNd998w.ivfTYNl(bArr, bArr2);
        LNd998w.eLbhX59K(this.eszJ2B0a, this.aXYSYCVY[1]);
        long[] jArr = this.aXYSYCVY[1];
        LNd998w.qLLw0g(jArr, jArr);
        for (int i10 = 2; i10 < 256; i10 += 2) {
            long[][] jArr2 = this.aXYSYCVY;
            LNd998w.dUI84(jArr2[i10 >> 1], jArr2[i10]);
            long[][] jArr3 = this.aXYSYCVY;
            LNd998w.rtsRj(jArr3[i10], jArr3[1], jArr3[i10 + 1]);
        }
    }
}
