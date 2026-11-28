package p639ut;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import java.lang.reflect.Array;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends W7Cnq5 {
    public int[][] eLbhX59K;
    public int zDWsfFRp;

    public MY3jR(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i10 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.aXYSYCVY = i10;
        this.eszJ2B0a = iArr.length;
        this.zDWsfFRp = iArr2.length;
        int i11 = i10 & 31;
        int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
        for (int i13 = 0; i13 < this.eszJ2B0a; i13++) {
            int[] iArr3 = iArr[i13];
            int i14 = this.zDWsfFRp - 1;
            iArr3[i14] = iArr3[i14] & i12;
        }
        this.eLbhX59K = iArr;
    }

    public byte[] eLbhX59K() {
        int i10 = (this.aXYSYCVY + 7) >>> 3;
        int i11 = this.eszJ2B0a;
        int i12 = 8;
        byte[] bArr = new byte[(i10 * i11) + 8];
        XbU7b.eszJ2B0a(i11, bArr, 0);
        XbU7b.eszJ2B0a(this.aXYSYCVY, bArr, 4);
        int i13 = this.aXYSYCVY;
        int i14 = i13 >>> 5;
        int i15 = i13 & 31;
        for (int i16 = 0; i16 < this.eszJ2B0a; i16++) {
            int i17 = 0;
            while (i17 < i14) {
                XbU7b.eszJ2B0a(this.eLbhX59K[i16][i17], bArr, i12);
                i17++;
                i12 += 4;
            }
            int i18 = 0;
            while (i18 < i15) {
                bArr[i12] = (byte) ((this.eLbhX59K[i16][i14] >>> i18) & 255);
                i18 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        if (this.eszJ2B0a != mY3jR.eszJ2B0a || this.aXYSYCVY != mY3jR.aXYSYCVY || this.zDWsfFRp != mY3jR.zDWsfFRp) {
            return false;
        }
        for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
            if (!LNd998w.aXYSYCVY(this.eLbhX59K[i10], mY3jR.eLbhX59K[i10])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iD3penA = (((this.eszJ2B0a * 31) + this.aXYSYCVY) * 31) + this.zDWsfFRp;
        for (int i10 = 0; i10 < this.eszJ2B0a; i10++) {
            iD3penA = (iD3penA * 31) + wt.MY3jR.d3penA(this.eLbhX59K[i10]);
        }
        return iD3penA;
    }

    public String toString() {
        int i10 = this.aXYSYCVY & 31;
        int i11 = this.zDWsfFRp;
        if (i10 != 0) {
            i11--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.eszJ2B0a; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.eLbhX59K[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i16 = this.eLbhX59K[i12][this.zDWsfFRp - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public MY3jR(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR.eszJ2B0a();
        this.eszJ2B0a = mY3jR.aXYSYCVY();
        this.zDWsfFRp = mY3jR.zDWsfFRp;
        this.eLbhX59K = new int[mY3jR.eLbhX59K.length][];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.eLbhX59K;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = LNd998w.eszJ2B0a(mY3jR.eLbhX59K[i10]);
            i10++;
        }
    }

    public MY3jR(byte[] bArr) {
        int length = bArr.length;
        String str = tqdchUKWAvwgVj.TlT;
        if (length < 9) {
            throw new ArithmeticException(str);
        }
        this.eszJ2B0a = XbU7b.ivfTYNl(bArr, 0);
        int iIvfTYNl = XbU7b.ivfTYNl(bArr, 4);
        this.aXYSYCVY = iIvfTYNl;
        int i10 = this.eszJ2B0a;
        int i11 = ((iIvfTYNl + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (iIvfTYNl + 31) >>> 5;
                this.zDWsfFRp = i13;
                this.eLbhX59K = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, i13);
                int i14 = this.aXYSYCVY;
                int i15 = i14 >> 5;
                int i16 = i14 & 31;
                for (int i17 = 0; i17 < this.eszJ2B0a; i17++) {
                    int i18 = 0;
                    while (i18 < i15) {
                        this.eLbhX59K[i17][i18] = XbU7b.ivfTYNl(bArr, i12);
                        i18++;
                        i12 += 4;
                    }
                    int i19 = 0;
                    while (i19 < i16) {
                        int[] iArr = this.eLbhX59K[i17];
                        iArr[i15] = ((bArr[i12] & UByte.MAX_VALUE) << i19) ^ iArr[i15];
                        i19 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException(str);
    }
}
