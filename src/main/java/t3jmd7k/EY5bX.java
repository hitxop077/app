package t3jmd7k;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX {
    public int aXYSYCVY;
    public int eLbhX59K;
    public byte[] eszJ2B0a;
    public int zDWsfFRp;

    public EY5bX(byte[] bArr, int i10, int i11) {
        rjljd6i(bArr, i10, i11);
    }

    public boolean aXYSYCVY(int i10) {
        int i11 = this.eLbhX59K;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.zDWsfFRp + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.aXYSYCVY) {
                break;
            }
            if (zPJpxWz(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.aXYSYCVY;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    public int dUI84() {
        int iOsx7Pl0E = osx7Pl0E();
        return (iOsx7Pl0E % 2 == 0 ? -1 : 1) * ((iOsx7Pl0E + 1) / 2);
    }

    public boolean eLbhX59K() {
        int i10 = this.eLbhX59K;
        int i11 = this.zDWsfFRp;
        int i12 = 0;
        while (this.eLbhX59K < this.aXYSYCVY && !zDWsfFRp()) {
            i12++;
        }
        boolean z10 = this.eLbhX59K == this.aXYSYCVY;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        return !z10 && aXYSYCVY((i12 * 2) + 1);
    }

    public final void eszJ2B0a() {
        int i10;
        int i11 = this.eLbhX59K;
        MY3jR.osx7Pl0E(i11 >= 0 && (i11 < (i10 = this.aXYSYCVY) || (i11 == i10 && this.zDWsfFRp == 0)));
    }

    public int ivfTYNl(int i10) {
        int i11;
        this.zDWsfFRp += i10;
        int i12 = 0;
        while (true) {
            i11 = this.zDWsfFRp;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.zDWsfFRp = i14;
            byte[] bArr = this.eszJ2B0a;
            int i15 = this.eLbhX59K;
            i12 |= (bArr[i15] & UByte.MAX_VALUE) << i14;
            if (!zPJpxWz(i15 + 1)) {
                i13 = 1;
            }
            this.eLbhX59K = i15 + i13;
        }
        byte[] bArr2 = this.eszJ2B0a;
        int i16 = this.eLbhX59K;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & UByte.MAX_VALUE) >> (8 - i11)));
        if (i11 == 8) {
            this.zDWsfFRp = 0;
            this.eLbhX59K = i16 + (zPJpxWz(i16 + 1) ? 2 : 1);
        }
        eszJ2B0a();
        return i17;
    }

    public int oZ7qYn() {
        return osx7Pl0E();
    }

    public final int osx7Pl0E() {
        int i10 = 0;
        while (!zDWsfFRp()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? ivfTYNl(i10) : 0);
    }

    public void q1ORKN(int i10) {
        int i11 = this.eLbhX59K;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.eLbhX59K = i13;
        int i14 = this.zDWsfFRp + (i10 - (i12 * 8));
        this.zDWsfFRp = i14;
        if (i14 > 7) {
            this.eLbhX59K = i13 + 1;
            this.zDWsfFRp = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.eLbhX59K) {
                eszJ2B0a();
                return;
            } else if (zPJpxWz(i11)) {
                this.eLbhX59K++;
                i11 += 2;
            }
        }
    }

    public void qLLw0g() {
        int i10 = this.zDWsfFRp + 1;
        this.zDWsfFRp = i10;
        if (i10 == 8) {
            this.zDWsfFRp = 0;
            int i11 = this.eLbhX59K;
            this.eLbhX59K = i11 + (zPJpxWz(i11 + 1) ? 2 : 1);
        }
        eszJ2B0a();
    }

    public void rjljd6i(byte[] bArr, int i10, int i11) {
        this.eszJ2B0a = bArr;
        this.eLbhX59K = i10;
        this.aXYSYCVY = i11;
        this.zDWsfFRp = 0;
        eszJ2B0a();
    }

    public boolean zDWsfFRp() {
        boolean z10 = (this.eszJ2B0a[this.eLbhX59K] & (128 >> this.zDWsfFRp)) != 0;
        qLLw0g();
        return z10;
    }

    public final boolean zPJpxWz(int i10) {
        if (2 > i10 || i10 >= this.aXYSYCVY) {
            return false;
        }
        byte[] bArr = this.eszJ2B0a;
        return bArr[i10] == 3 && bArr[i10 + (-2)] == 0 && bArr[i10 - 1] == 0;
    }
}
