package p095d1;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final byte[] eszJ2B0a;

    public RFQ3AA8(byte[] bArr) {
        this.eszJ2B0a = bArr;
    }

    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public int eszJ2B0a() {
        return ((this.eszJ2B0a.length - this.aXYSYCVY) * 8) - this.eLbhX59K;
    }

    public int zDWsfFRp(int i10) {
        if (i10 <= 0 || i10 > 32 || i10 > eszJ2B0a()) {
            throw new IllegalArgumentException(String.valueOf(i10));
        }
        int i11 = this.eLbhX59K;
        int i12 = 0;
        if (i11 > 0) {
            int i13 = 8 - i11;
            int i14 = i10 < i13 ? i10 : i13;
            int i15 = i13 - i14;
            byte[] bArr = this.eszJ2B0a;
            int i16 = this.aXYSYCVY;
            int i17 = (((255 >> (8 - i14)) << i15) & bArr[i16]) >> i15;
            i10 -= i14;
            int i18 = i11 + i14;
            this.eLbhX59K = i18;
            if (i18 == 8) {
                this.eLbhX59K = 0;
                this.aXYSYCVY = i16 + 1;
            }
            i12 = i17;
        }
        if (i10 > 0) {
            while (i10 >= 8) {
                int i19 = i12 << 8;
                byte[] bArr2 = this.eszJ2B0a;
                int i20 = this.aXYSYCVY;
                i12 = (bArr2[i20] & UByte.MAX_VALUE) | i19;
                this.aXYSYCVY = i20 + 1;
                i10 -= 8;
            }
            if (i10 > 0) {
                int i21 = 8 - i10;
                int i22 = ((((255 >> i21) << i21) & this.eszJ2B0a[this.aXYSYCVY]) >> i21) | (i12 << i10);
                this.eLbhX59K += i10;
                return i22;
            }
        }
        return i12;
    }
}
