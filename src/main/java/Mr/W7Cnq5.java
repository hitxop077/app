package Mr;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements MY3jR {
    public long[][] eszJ2B0a;

    @Override // Mr.MY3jR
    public void aXYSYCVY(long[] jArr) {
        long[] jArr2 = new long[4];
        RFQ3AA8.aXYSYCVY(this.eszJ2B0a[((int) (jArr[3] >>> 56)) & 255], jArr2);
        for (int i10 = 30; i10 >= 0; i10--) {
            RFQ3AA8.ivfTYNl(jArr2, jArr2);
            RFQ3AA8.eszJ2B0a(this.eszJ2B0a[((int) (jArr[i10 >>> 3] >>> ((i10 & 7) << 3))) & 255], jArr2, jArr2);
        }
        RFQ3AA8.aXYSYCVY(jArr2, jArr);
    }

    @Override // Mr.MY3jR
    public void eszJ2B0a(long[] jArr) {
        long[][] jArr2 = this.eszJ2B0a;
        if (jArr2 == null) {
            this.eszJ2B0a = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 4);
        } else if (RFQ3AA8.eLbhX59K(jArr, jArr2[1])) {
            return;
        }
        RFQ3AA8.aXYSYCVY(jArr, this.eszJ2B0a[1]);
        for (int i10 = 2; i10 < 256; i10 += 2) {
            long[][] jArr3 = this.eszJ2B0a;
            RFQ3AA8.zDWsfFRp(jArr3[i10 >> 1], jArr3[i10]);
            long[][] jArr4 = this.eszJ2B0a;
            RFQ3AA8.eszJ2B0a(jArr4[i10], jArr4[1], jArr4[i10 + 1]);
        }
    }
}
