package t3jmd7k;

import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd {
    public int aXYSYCVY;
    public int eLbhX59K;
    public byte[] eszJ2B0a;

    public ZKBAd() {
        this.eszJ2B0a = YcaGN.osx7Pl0E;
    }

    public void aNB31q(int i10) {
        MY3jR.eszJ2B0a(i10 >= 0 && i10 <= this.eszJ2B0a.length);
        this.eLbhX59K = i10;
    }

    public int aXYSYCVY() {
        return this.eszJ2B0a.length;
    }

    public int bsO5Vo() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = bArr[i10] & UByte.MAX_VALUE;
        this.aXYSYCVY = i10 + 2;
        return ((bArr[i11] & UByte.MAX_VALUE) << 8) | i12;
    }

    public String c1pvtY() {
        return qLLw0g((char) 0);
    }

    public long ceTXybVl() {
        long jSMxPLer = sMxPLer();
        if (jSMxPLer >= 0) {
            return jSMxPLer;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(jSMxPLer);
        throw new IllegalStateException(sb2.toString());
    }

    public int d3penA() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = (bArr[i10] & UByte.MAX_VALUE) << 8;
        this.aXYSYCVY = i10 + 2;
        return (bArr[i11] & UByte.MAX_VALUE) | i12;
    }

    public char dUI84() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        return (char) ((bArr[i10 + 1] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 8));
    }

    public String eImdmIyv(int i10) {
        if (i10 == 0) {
            return "";
        }
        int i11 = this.aXYSYCVY;
        int i12 = (i11 + i10) - 1;
        String strNyeBEo = YcaGN.nyeBEo(this.eszJ2B0a, i11, (i12 >= this.eLbhX59K || this.eszJ2B0a[i12] != 0) ? i10 : i10 - 1);
        this.aXYSYCVY += i10;
        return strNyeBEo;
    }

    public void eLbhX59K(int i10) {
        if (i10 > aXYSYCVY()) {
            this.eszJ2B0a = Arrays.copyOf(this.eszJ2B0a, i10);
        }
    }

    public String eTQUrp(int i10) {
        return nyeBEo(i10, com.google.common.base.N1vNRFSd.eLbhX59K);
    }

    public int egsKh() {
        int iUYRSwDm = uYRSwDm();
        if (iUYRSwDm >= 0) {
            return iUYRSwDm;
        }
        StringBuilder sb2 = new StringBuilder(29);
        sb2.append("Top bit not zero: ");
        sb2.append(iUYRSwDm);
        throw new IllegalStateException(sb2.toString());
    }

    public int eszJ2B0a() {
        return this.eLbhX59K - this.aXYSYCVY;
    }

    public long f4bPf() {
        int i10;
        int i11;
        long j10 = this.eszJ2B0a[this.aXYSYCVY];
        int i12 = 7;
        while (true) {
            if (i12 >= 0) {
                int i13 = 1 << i12;
                if ((((long) i13) & j10) == 0) {
                    if (i12 < 6) {
                        j10 &= (long) (i13 - 1);
                        i11 = 7 - i12;
                        break;
                    }
                    if (i12 == 7) {
                        i11 = 1;
                        break;
                    }
                } else {
                    i12--;
                }
            }
            i11 = 0;
            break;
        }
        if (i11 == 0) {
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j10);
            throw new NumberFormatException(sb2.toString());
        }
        for (i10 = 1; i10 < i11; i10++) {
            byte b10 = this.eszJ2B0a[this.aXYSYCVY + i10];
            if ((b10 & 192) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j10);
                throw new NumberFormatException(sb3.toString());
            }
            j10 = (j10 << 6) | ((long) (b10 & 63));
        }
        this.aXYSYCVY += i11;
        return j10;
    }

    public void fIz14cTt(int i10) {
        MY3jR.eszJ2B0a(i10 >= 0 && i10 <= this.eLbhX59K);
        this.aXYSYCVY = i10;
    }

    public long fk0tr() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i12 = i10 + 2;
        this.aXYSYCVY = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i13 = i10 + 3;
        this.aXYSYCVY = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        this.aXYSYCVY = i10 + 4;
        return (((long) bArr[i13]) & 255) | j12;
    }

    public int gA0EO() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = (bArr[i10] & UByte.MAX_VALUE) << 8;
        this.aXYSYCVY = i10 + 2;
        int i13 = (bArr[i11] & UByte.MAX_VALUE) | i12;
        this.aXYSYCVY = i10 + 4;
        return i13;
    }

    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    public long jAM6dcNA() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.aXYSYCVY = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.aXYSYCVY = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i14 = i10 + 4;
        this.aXYSYCVY = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i10 + 5;
        this.aXYSYCVY = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i16 = i10 + 6;
        this.aXYSYCVY = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i17 = i10 + 7;
        this.aXYSYCVY = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        this.aXYSYCVY = i10 + 8;
        return ((((long) bArr[i17]) & 255) << 56) | j16;
    }

    public int jdF33N() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        return bArr[i10] & UByte.MAX_VALUE;
    }

    public short mK94T() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = (bArr[i10] & UByte.MAX_VALUE) << 8;
        this.aXYSYCVY = i10 + 2;
        return (short) ((bArr[i11] & UByte.MAX_VALUE) | i12);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    public String mTWLV() {
        int i10;
        if (eszJ2B0a() == 0) {
            return null;
        }
        int i11 = this.aXYSYCVY;
        while (i11 < this.eLbhX59K && !YcaGN.iQPti(this.eszJ2B0a[i11])) {
            i11++;
        }
        int i12 = this.aXYSYCVY;
        if (i11 - i12 >= 3) {
            byte[] bArr = this.eszJ2B0a;
            if (bArr[i12] == -17 && bArr[i12 + 1] == -69 && bArr[i12 + 2] == -65) {
                this.aXYSYCVY = i12 + 3;
            }
        }
        byte[] bArr2 = this.eszJ2B0a;
        int i13 = this.aXYSYCVY;
        String strNyeBEo = YcaGN.nyeBEo(bArr2, i13, i11 - i13);
        this.aXYSYCVY = i11;
        int i14 = this.eLbhX59K;
        if (i11 != i14) {
            byte[] bArr3 = this.eszJ2B0a;
            if (bArr3[i11] == 13) {
                int i15 = i11 + 1;
                this.aXYSYCVY = i15;
                if (i15 != i14) {
                    i10 = this.aXYSYCVY;
                    if (bArr3[i10] == 10) {
                        this.aXYSYCVY = i10 + 1;
                    }
                }
            } else {
                i10 = this.aXYSYCVY;
                if (bArr3[i10] == 10) {
                    this.aXYSYCVY = i10 + 1;
                }
            }
        }
        return strNyeBEo;
    }

    public void myMyVU(int i10) {
        ydGaB1bU(aXYSYCVY() < i10 ? new byte[i10] : this.eszJ2B0a, i10);
    }

    public int n84TFkA9() {
        int iRJCQt16 = rJCQt16();
        if (iRJCQt16 >= 0) {
            return iRJCQt16;
        }
        StringBuilder sb2 = new StringBuilder(29);
        sb2.append("Top bit not zero: ");
        sb2.append(iRJCQt16);
        throw new IllegalStateException(sb2.toString());
    }

    public String nyeBEo(int i10, Charset charset) {
        String str = new String(this.eszJ2B0a, this.aXYSYCVY, i10, charset);
        this.aXYSYCVY += i10;
        return str;
    }

    public int oZ7qYn() {
        return this.eszJ2B0a[this.aXYSYCVY] & UByte.MAX_VALUE;
    }

    public int osx7Pl0E() {
        return this.eLbhX59K;
    }

    public long oyaOvpOs() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        long j10 = ((long) bArr[i10]) & 255;
        int i12 = i10 + 2;
        this.aXYSYCVY = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i13 = i10 + 3;
        this.aXYSYCVY = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        this.aXYSYCVY = i10 + 4;
        return ((((long) bArr[i13]) & 255) << 24) | j12;
    }

    public double q1ORKN() {
        return Double.longBitsToDouble(sMxPLer());
    }

    public String qLLw0g(char c10) {
        if (eszJ2B0a() == 0) {
            return null;
        }
        int i10 = this.aXYSYCVY;
        while (i10 < this.eLbhX59K && this.eszJ2B0a[i10] != c10) {
            i10++;
        }
        byte[] bArr = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        String strNyeBEo = YcaGN.nyeBEo(bArr, i11, i10 - i11);
        this.aXYSYCVY = i10;
        if (i10 < this.eLbhX59K) {
            this.aXYSYCVY = i10 + 1;
        }
        return strNyeBEo;
    }

    public int rJCQt16() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = bArr[i10] & UByte.MAX_VALUE;
        int i13 = i10 + 2;
        this.aXYSYCVY = i13;
        int i14 = ((bArr[i11] & UByte.MAX_VALUE) << 8) | i12;
        int i15 = i10 + 3;
        this.aXYSYCVY = i15;
        int i16 = i14 | ((bArr[i13] & UByte.MAX_VALUE) << 16);
        this.aXYSYCVY = i10 + 4;
        return ((bArr[i15] & UByte.MAX_VALUE) << 24) | i16;
    }

    public void rjljd6i(GMtmhHQ gMtmhHQ, int i10) {
        zPJpxWz(gMtmhHQ.eszJ2B0a, 0, i10);
        gMtmhHQ.mTWLV(0);
    }

    public short rtsRj() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = bArr[i10] & UByte.MAX_VALUE;
        this.aXYSYCVY = i10 + 2;
        return (short) (((bArr[i11] & UByte.MAX_VALUE) << 8) | i12);
    }

    public long sMxPLer() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.aXYSYCVY = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.aXYSYCVY = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.aXYSYCVY = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.aXYSYCVY = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.aXYSYCVY = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.aXYSYCVY = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.aXYSYCVY = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public void sVizei(int i10) {
        fIz14cTt(this.aXYSYCVY + i10);
    }

    public void sgXstV(byte[] bArr) {
        ydGaB1bU(bArr, bArr.length);
    }

    public float uTIfLNK0() {
        return Float.intBitsToFloat(uYRSwDm());
    }

    public int uYRSwDm() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = (bArr[i10] & UByte.MAX_VALUE) << 24;
        int i13 = i10 + 2;
        this.aXYSYCVY = i13;
        int i14 = ((bArr[i11] & UByte.MAX_VALUE) << 16) | i12;
        int i15 = i10 + 3;
        this.aXYSYCVY = i15;
        int i16 = i14 | ((bArr[i13] & UByte.MAX_VALUE) << 8);
        this.aXYSYCVY = i10 + 4;
        return (bArr[i15] & UByte.MAX_VALUE) | i16;
    }

    public int wtGiK9b() {
        return (jdF33N() << 21) | (jdF33N() << 14) | (jdF33N() << 7) | jdF33N();
    }

    public void ydGaB1bU(byte[] bArr, int i10) {
        this.eszJ2B0a = bArr;
        this.eLbhX59K = i10;
        this.aXYSYCVY = 0;
    }

    public int yxejkub() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = ((bArr[i10] & UByte.MAX_VALUE) << 24) >> 8;
        int i13 = i10 + 2;
        this.aXYSYCVY = i13;
        int i14 = ((bArr[i11] & UByte.MAX_VALUE) << 8) | i12;
        this.aXYSYCVY = i10 + 3;
        return (bArr[i13] & UByte.MAX_VALUE) | i14;
    }

    public int z3luKc() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = i10 + 1;
        this.aXYSYCVY = i11;
        int i12 = (bArr[i10] & UByte.MAX_VALUE) << 16;
        int i13 = i10 + 2;
        this.aXYSYCVY = i13;
        int i14 = ((bArr[i11] & UByte.MAX_VALUE) << 8) | i12;
        this.aXYSYCVY = i10 + 3;
        return (bArr[i13] & UByte.MAX_VALUE) | i14;
    }

    public byte[] zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public void zPJpxWz(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.eszJ2B0a, this.aXYSYCVY, bArr, i10, i11);
        this.aXYSYCVY += i11;
    }

    public ZKBAd(int i10) {
        this.eszJ2B0a = new byte[i10];
        this.eLbhX59K = i10;
    }

    public ZKBAd(byte[] bArr) {
        this.eszJ2B0a = bArr;
        this.eLbhX59K = bArr.length;
    }

    public ZKBAd(byte[] bArr, int i10) {
        this.eszJ2B0a = bArr;
        this.eLbhX59K = i10;
    }
}
