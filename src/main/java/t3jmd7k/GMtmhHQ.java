package t3jmd7k;

import java.nio.charset.Charset;
import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ {
    public int aXYSYCVY;
    public int eLbhX59K;
    public byte[] eszJ2B0a;
    public int zDWsfFRp;

    public GMtmhHQ() {
        this.eszJ2B0a = YcaGN.osx7Pl0E;
    }

    public int aXYSYCVY() {
        return ((this.zDWsfFRp - this.aXYSYCVY) * 8) - this.eLbhX59K;
    }

    public boolean dUI84() {
        boolean z10 = (this.eszJ2B0a[this.aXYSYCVY] & (128 >> this.eLbhX59K)) != 0;
        rJCQt16();
        return z10;
    }

    public void eLbhX59K() {
        if (this.eLbhX59K == 0) {
            return;
        }
        this.eLbhX59K = 0;
        this.aXYSYCVY++;
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        int i10;
        int i11 = this.aXYSYCVY;
        MY3jR.osx7Pl0E(i11 >= 0 && (i11 < (i10 = this.zDWsfFRp) || (i11 == i10 && this.eLbhX59K == 0)));
    }

    public int ivfTYNl() {
        return (this.aXYSYCVY * 8) + this.eLbhX59K;
    }

    public void jAM6dcNA(int i10) {
        int i11 = i10 / 8;
        int i12 = this.aXYSYCVY + i11;
        this.aXYSYCVY = i12;
        int i13 = this.eLbhX59K + (i10 - (i11 * 8));
        this.eLbhX59K = i13;
        if (i13 > 7) {
            this.aXYSYCVY = i12 + 1;
            this.eLbhX59K = i13 - 8;
        }
        eszJ2B0a();
    }

    public void mTWLV(int i10) {
        int i11 = i10 / 8;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i10 - (i11 * 8);
        eszJ2B0a();
    }

    public int oZ7qYn(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.eLbhX59K += i10;
        int i12 = 0;
        while (true) {
            i11 = this.eLbhX59K;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.eLbhX59K = i13;
            byte[] bArr = this.eszJ2B0a;
            int i14 = this.aXYSYCVY;
            this.aXYSYCVY = i14 + 1;
            i12 |= (bArr[i14] & UByte.MAX_VALUE) << i13;
        }
        byte[] bArr2 = this.eszJ2B0a;
        int i15 = this.aXYSYCVY;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & UByte.MAX_VALUE) >> (8 - i11)));
        if (i11 == 8) {
            this.eLbhX59K = 0;
            this.aXYSYCVY = i15 + 1;
        }
        eszJ2B0a();
        return i16;
    }

    public void osx7Pl0E(int i10, int i11) {
        if (i11 < 32) {
            i10 &= (1 << i11) - 1;
        }
        int iMin = Math.min(8 - this.eLbhX59K, i11);
        int i12 = this.eLbhX59K;
        int i13 = (8 - i12) - iMin;
        int i14 = (PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK >> i12) | ((1 << i13) - 1);
        byte[] bArr = this.eszJ2B0a;
        int i15 = this.aXYSYCVY;
        byte b10 = (byte) (i14 & bArr[i15]);
        bArr[i15] = b10;
        int i16 = i11 - iMin;
        bArr[i15] = (byte) (b10 | ((i10 >>> i16) << i13));
        int i17 = i15 + 1;
        while (i16 > 8) {
            this.eszJ2B0a[i17] = (byte) (i10 >>> (i16 - 8));
            i16 -= 8;
            i17++;
        }
        int i18 = 8 - i16;
        byte[] bArr2 = this.eszJ2B0a;
        byte b11 = (byte) (bArr2[i17] & ((1 << i18) - 1));
        bArr2[i17] = b11;
        bArr2[i17] = (byte) (((i10 & ((1 << i16) - 1)) << i18) | b11);
        jAM6dcNA(i11);
        eszJ2B0a();
    }

    public String q1ORKN(int i10, Charset charset) {
        byte[] bArr = new byte[i10];
        qLLw0g(bArr, 0, i10);
        return new String(bArr, charset);
    }

    public void qLLw0g(byte[] bArr, int i10, int i11) {
        MY3jR.osx7Pl0E(this.eLbhX59K == 0);
        System.arraycopy(this.eszJ2B0a, this.aXYSYCVY, bArr, i10, i11);
        this.aXYSYCVY += i11;
        eszJ2B0a();
    }

    public void rJCQt16() {
        int i10 = this.eLbhX59K + 1;
        this.eLbhX59K = i10;
        if (i10 == 8) {
            this.eLbhX59K = 0;
            this.aXYSYCVY++;
        }
        eszJ2B0a();
    }

    public void rjljd6i(byte[] bArr, int i10, int i11) {
        int i12 = (i11 >> 3) + i10;
        while (i10 < i12) {
            byte[] bArr2 = this.eszJ2B0a;
            int i13 = this.aXYSYCVY;
            int i14 = i13 + 1;
            this.aXYSYCVY = i14;
            byte b10 = bArr2[i13];
            int i15 = this.eLbhX59K;
            byte b11 = (byte) (b10 << i15);
            bArr[i10] = b11;
            bArr[i10] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
            i10++;
        }
        int i16 = i11 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i12] & (255 >> i16));
        bArr[i12] = b12;
        int i17 = this.eLbhX59K;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.eszJ2B0a;
            int i18 = this.aXYSYCVY;
            this.aXYSYCVY = i18 + 1;
            bArr[i12] = (byte) (b12 | ((bArr3[i18] & UByte.MAX_VALUE) << i17));
            this.eLbhX59K = i17 - 8;
        }
        int i19 = this.eLbhX59K + i16;
        this.eLbhX59K = i19;
        byte[] bArr4 = this.eszJ2B0a;
        int i20 = this.aXYSYCVY;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i12]);
        if (i19 == 8) {
            this.eLbhX59K = 0;
            this.aXYSYCVY = i20 + 1;
        }
        eszJ2B0a();
    }

    public void rtsRj(int i10) {
        MY3jR.osx7Pl0E(this.eLbhX59K == 0);
        this.aXYSYCVY += i10;
        eszJ2B0a();
    }

    public void uTIfLNK0(ZKBAd zKBAd) {
        yxejkub(zKBAd.zDWsfFRp(), zKBAd.osx7Pl0E());
        mTWLV(zKBAd.ivfTYNl() * 8);
    }

    public void uYRSwDm(byte[] bArr) {
        yxejkub(bArr, bArr.length);
    }

    public void yxejkub(byte[] bArr, int i10) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = 0;
        this.eLbhX59K = 0;
        this.zDWsfFRp = i10;
    }

    public int zDWsfFRp() {
        MY3jR.osx7Pl0E(this.eLbhX59K == 0);
        return this.aXYSYCVY;
    }

    public long zPJpxWz(int i10) {
        return i10 <= 32 ? YcaGN.bJd1xA(oZ7qYn(i10)) : YcaGN.cSo0B(oZ7qYn(i10 - 32), oZ7qYn(32));
    }

    public GMtmhHQ(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public GMtmhHQ(byte[] bArr, int i10) {
        this.eszJ2B0a = bArr;
        this.zDWsfFRp = i10;
    }
}
