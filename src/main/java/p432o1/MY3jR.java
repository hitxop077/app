package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends NUIvmoc {
    public static final char[] zDWsfFRp = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] ivfTYNl = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    public static final char[] osx7Pl0E = {'A', 'B', 'C', 'D'};
    public final StringBuilder eszJ2B0a = new StringBuilder(20);
    public int[] aXYSYCVY = new int[80];
    public int eLbhX59K = 0;

    public static boolean dUI84(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p432o1.NUIvmoc
    public VI3TfJlk aXYSYCVY(int i10, p095d1.MY3jR mY3jR, Map map) throws Bv3FS {
        int i11;
        Arrays.fill(this.aXYSYCVY, 0);
        zPJpxWz(mY3jR);
        int iRjljd6i = rjljd6i();
        this.eszJ2B0a.setLength(0);
        int i12 = iRjljd6i;
        while (true) {
            int iQLLw0g = qLLw0g(i12);
            if (iQLLw0g == -1) {
                throw Bv3FS.getNotFoundInstance();
            }
            this.eszJ2B0a.append((char) iQLLw0g);
            i11 = i12 + 8;
            if ((this.eszJ2B0a.length() > 1 && dUI84(osx7Pl0E, zDWsfFRp[iQLLw0g])) || i11 >= this.eLbhX59K) {
                break;
            }
            i12 = i11;
        }
        int i13 = i12 + 7;
        int i14 = this.aXYSYCVY[i13];
        int i15 = 0;
        for (int i16 = -8; i16 < -1; i16++) {
            i15 += this.aXYSYCVY[i11 + i16];
        }
        if (i11 < this.eLbhX59K && i14 < i15 / 2) {
            throw Bv3FS.getNotFoundInstance();
        }
        q1ORKN(iRjljd6i);
        for (int i17 = 0; i17 < this.eszJ2B0a.length(); i17++) {
            StringBuilder sb2 = this.eszJ2B0a;
            sb2.setCharAt(i17, zDWsfFRp[sb2.charAt(i17)]);
        }
        char cCharAt = this.eszJ2B0a.charAt(0);
        char[] cArr = osx7Pl0E;
        if (!dUI84(cArr, cCharAt)) {
            throw Bv3FS.getNotFoundInstance();
        }
        StringBuilder sb3 = this.eszJ2B0a;
        if (!dUI84(cArr, sb3.charAt(sb3.length() - 1))) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (this.eszJ2B0a.length() <= 3) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (map == null || !map.containsKey(N1vNRFSd.RETURN_CODABAR_START_END)) {
            StringBuilder sb4 = this.eszJ2B0a;
            sb4.deleteCharAt(sb4.length() - 1);
            this.eszJ2B0a.deleteCharAt(0);
        }
        int i18 = 0;
        for (int i19 = 0; i19 < iRjljd6i; i19++) {
            i18 += this.aXYSYCVY[i19];
        }
        float f10 = i18;
        while (iRjljd6i < i13) {
            i18 += this.aXYSYCVY[iRjljd6i];
            iRjljd6i++;
        }
        float f11 = i10;
        return new VI3TfJlk(this.eszJ2B0a.toString(), null, new NUIvmoc[]{new NUIvmoc(f10, f11), new NUIvmoc(i18, f11)}, com.google.zxing.MY3jR.CODABAR);
    }

    public final void oZ7qYn(int i10) {
        int[] iArr = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.eLbhX59K = i12;
        if (i12 >= iArr.length) {
            int[] iArr2 = new int[i12 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.aXYSYCVY = iArr2;
        }
    }

    public final void q1ORKN(int i10) throws Bv3FS {
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.eszJ2B0a.length() - 1;
        int i11 = i10;
        int i12 = 0;
        while (true) {
            int i13 = ivfTYNl[this.eszJ2B0a.charAt(i12)];
            for (int i14 = 6; i14 >= 0; i14--) {
                int i15 = (i14 & 1) + ((i13 & 1) << 1);
                iArr[i15] = iArr[i15] + this.aXYSYCVY[i11 + i14];
                iArr2[i15] = iArr2[i15] + 1;
                i13 >>= 1;
            }
            if (i12 >= length) {
                break;
            }
            i11 += 8;
            i12++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i16 = 0; i16 < 2; i16++) {
            fArr2[i16] = 0.0f;
            int i17 = i16 + 2;
            float f10 = iArr[i16] / iArr2[i16];
            int i18 = iArr[i17];
            int i19 = iArr2[i17];
            float f11 = (f10 + (i18 / i19)) / 2.0f;
            fArr2[i17] = f11;
            fArr[i16] = f11;
            fArr[i17] = ((i18 * 2.0f) + 1.5f) / i19;
        }
        int i20 = i10;
        int i21 = 0;
        loop3: while (true) {
            int i22 = ivfTYNl[this.eszJ2B0a.charAt(i21)];
            for (int i23 = 6; i23 >= 0; i23--) {
                int i24 = (i23 & 1) + ((i22 & 1) << 1);
                float f12 = this.aXYSYCVY[i20 + i23];
                if (f12 < fArr2[i24] || f12 > fArr[i24]) {
                    break loop3;
                }
                i22 >>= 1;
            }
            if (i21 >= length) {
                return;
            }
            i20 += 8;
            i21++;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final int qLLw0g(int i10) {
        int i11 = i10 + 7;
        if (i11 >= this.eLbhX59K) {
            return -1;
        }
        int[] iArr = this.aXYSYCVY;
        int i12 = IntCompanionObject.MAX_VALUE;
        int i13 = 0;
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        for (int i16 = i10; i16 < i11; i16 += 2) {
            int i17 = iArr[i16];
            if (i17 < i14) {
                i14 = i17;
            }
            if (i17 > i15) {
                i15 = i17;
            }
        }
        int i18 = (i14 + i15) / 2;
        int i19 = 0;
        for (int i20 = i10 + 1; i20 < i11; i20 += 2) {
            int i21 = iArr[i20];
            if (i21 < i12) {
                i12 = i21;
            }
            if (i21 > i19) {
                i19 = i21;
            }
        }
        int i22 = (i12 + i19) / 2;
        int i23 = 128;
        int i24 = 0;
        for (int i25 = 0; i25 < 7; i25++) {
            i23 >>= 1;
            if (iArr[i10 + i25] > ((i25 & 1) == 0 ? i18 : i22)) {
                i24 |= i23;
            }
        }
        while (true) {
            int[] iArr2 = ivfTYNl;
            if (i13 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i13] == i24) {
                return i13;
            }
            i13++;
        }
    }

    public final int rjljd6i() throws Bv3FS {
        for (int i10 = 1; i10 < this.eLbhX59K; i10 += 2) {
            int iQLLw0g = qLLw0g(i10);
            if (iQLLw0g != -1 && dUI84(osx7Pl0E, zDWsfFRp[iQLLw0g])) {
                int i11 = 0;
                for (int i12 = i10; i12 < i10 + 7; i12++) {
                    i11 += this.aXYSYCVY[i12];
                }
                if (i10 == 1 || this.aXYSYCVY[i10 - 1] >= i11 / 2) {
                    return i10;
                }
            }
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final void zPJpxWz(p095d1.MY3jR mY3jR) throws Bv3FS {
        int i10 = 0;
        this.eLbhX59K = 0;
        int iUTIfLNK0 = mY3jR.uTIfLNK0(0);
        int iUYRSwDm = mY3jR.uYRSwDm();
        if (iUTIfLNK0 >= iUYRSwDm) {
            throw Bv3FS.getNotFoundInstance();
        }
        boolean z10 = true;
        while (iUTIfLNK0 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(iUTIfLNK0) != z10) {
                i10++;
            } else {
                oZ7qYn(i10);
                z10 = !z10;
                i10 = 1;
            }
            iUTIfLNK0++;
        }
        oZ7qYn(i10);
    }
}
