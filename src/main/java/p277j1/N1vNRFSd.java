package p277j1;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final CharSequence eszJ2B0a;
    public final byte[] zDWsfFRp;

    public N1vNRFSd(CharSequence charSequence, int i10, int i11) {
        this.eszJ2B0a = charSequence;
        this.eLbhX59K = i10;
        this.aXYSYCVY = i11;
        byte[] bArr = new byte[i10 * i11];
        this.zDWsfFRp = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public final void aXYSYCVY(int i10) {
        dUI84(this.aXYSYCVY - 3, 0, i10, 1);
        dUI84(this.aXYSYCVY - 2, 0, i10, 2);
        dUI84(this.aXYSYCVY - 1, 0, i10, 3);
        dUI84(0, this.eLbhX59K - 4, i10, 4);
        dUI84(0, this.eLbhX59K - 3, i10, 5);
        dUI84(0, this.eLbhX59K - 2, i10, 6);
        dUI84(0, this.eLbhX59K - 1, i10, 7);
        dUI84(1, this.eLbhX59K - 1, i10, 8);
    }

    public final void dUI84(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.aXYSYCVY;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.eLbhX59K;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        rjljd6i(i11, i10, (this.eszJ2B0a.charAt(i12) & (1 << (8 - i13))) != 0);
    }

    public final void eLbhX59K(int i10) {
        dUI84(this.aXYSYCVY - 3, 0, i10, 1);
        dUI84(this.aXYSYCVY - 2, 0, i10, 2);
        dUI84(this.aXYSYCVY - 1, 0, i10, 3);
        dUI84(0, this.eLbhX59K - 2, i10, 4);
        dUI84(0, this.eLbhX59K - 1, i10, 5);
        dUI84(1, this.eLbhX59K - 1, i10, 6);
        dUI84(2, this.eLbhX59K - 1, i10, 7);
        dUI84(3, this.eLbhX59K - 1, i10, 8);
    }

    public final void eszJ2B0a(int i10) {
        dUI84(this.aXYSYCVY - 1, 0, i10, 1);
        dUI84(this.aXYSYCVY - 1, 1, i10, 2);
        dUI84(this.aXYSYCVY - 1, 2, i10, 3);
        dUI84(0, this.eLbhX59K - 2, i10, 4);
        dUI84(0, this.eLbhX59K - 1, i10, 5);
        dUI84(1, this.eLbhX59K - 1, i10, 6);
        dUI84(2, this.eLbhX59K - 1, i10, 7);
        dUI84(3, this.eLbhX59K - 1, i10, 8);
    }

    public final boolean ivfTYNl(int i10, int i11) {
        return this.zDWsfFRp[(i11 * this.eLbhX59K) + i10] == 1;
    }

    public final void oZ7qYn() {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 4;
        while (true) {
            if (i14 == this.aXYSYCVY && i12 == 0) {
                eszJ2B0a(i13);
                i13++;
            }
            if (i14 == this.aXYSYCVY - 2 && i12 == 0 && this.eLbhX59K % 4 != 0) {
                aXYSYCVY(i13);
                i13++;
            }
            if (i14 == this.aXYSYCVY - 2 && i12 == 0 && this.eLbhX59K % 8 == 4) {
                eLbhX59K(i13);
                i13++;
            }
            if (i14 == this.aXYSYCVY + 4 && i12 == 2 && this.eLbhX59K % 8 == 0) {
                zDWsfFRp(i13);
                i13++;
            }
            while (true) {
                if (i14 < this.aXYSYCVY && i12 >= 0 && !osx7Pl0E(i12, i14)) {
                    zPJpxWz(i14, i12, i13);
                    i13++;
                }
                int i15 = i14 - 2;
                int i16 = i12 + 2;
                if (i15 < 0 || i16 >= this.eLbhX59K) {
                    break;
                }
                i14 = i15;
                i12 = i16;
            }
            int i17 = i14 - 1;
            int i18 = i12 + 5;
            while (true) {
                if (i17 >= 0 && i18 < this.eLbhX59K && !osx7Pl0E(i18, i17)) {
                    zPJpxWz(i17, i18, i13);
                    i13++;
                }
                int i19 = i17 + 2;
                int i20 = i18 - 2;
                i10 = this.aXYSYCVY;
                if (i19 >= i10 || i20 < 0) {
                    break;
                }
                i17 = i19;
                i18 = i20;
            }
            i14 = i17 + 5;
            i12 = i18 - 1;
            if (i14 >= i10 && i12 >= (i11 = this.eLbhX59K)) {
                break;
            }
        }
        if (osx7Pl0E(i11 - 1, i10 - 1)) {
            return;
        }
        rjljd6i(this.eLbhX59K - 1, this.aXYSYCVY - 1, true);
        rjljd6i(this.eLbhX59K - 2, this.aXYSYCVY - 2, true);
    }

    public final boolean osx7Pl0E(int i10, int i11) {
        return this.zDWsfFRp[(i11 * this.eLbhX59K) + i10] >= 0;
    }

    public final void rjljd6i(int i10, int i11, boolean z10) {
        this.zDWsfFRp[(i11 * this.eLbhX59K) + i10] = z10 ? (byte) 1 : (byte) 0;
    }

    public final void zDWsfFRp(int i10) {
        dUI84(this.aXYSYCVY - 1, 0, i10, 1);
        dUI84(this.aXYSYCVY - 1, this.eLbhX59K - 1, i10, 2);
        dUI84(0, this.eLbhX59K - 3, i10, 3);
        dUI84(0, this.eLbhX59K - 2, i10, 4);
        dUI84(0, this.eLbhX59K - 1, i10, 5);
        dUI84(1, this.eLbhX59K - 3, i10, 6);
        dUI84(1, this.eLbhX59K - 2, i10, 7);
        dUI84(1, this.eLbhX59K - 1, i10, 8);
    }

    public final void zPJpxWz(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        dUI84(i13, i14, i12, 1);
        int i15 = i11 - 1;
        dUI84(i13, i15, i12, 2);
        int i16 = i10 - 1;
        dUI84(i16, i14, i12, 3);
        dUI84(i16, i15, i12, 4);
        dUI84(i16, i11, i12, 5);
        dUI84(i10, i14, i12, 6);
        dUI84(i10, i15, i12, 7);
        dUI84(i10, i11, i12, 8);
    }
}
