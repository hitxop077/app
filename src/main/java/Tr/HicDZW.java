package Tr;

import java.math.BigInteger;
import kotlin.UByte;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW {
    public int aXYSYCVY = 0;
    public final byte[] eszJ2B0a;

    public HicDZW(byte[] bArr) {
        this.eszJ2B0a = bArr;
    }

    public BigInteger aXYSYCVY() {
        int iDUI84 = dUI84();
        int i10 = this.aXYSYCVY;
        int i11 = i10 + iDUI84;
        byte[] bArr = this.eszJ2B0a;
        if (i11 > bArr.length) {
            throw new IllegalArgumentException("not enough data for big num");
        }
        int i12 = iDUI84 + i10;
        this.aXYSYCVY = i12;
        return new BigInteger(1, wt.MY3jR.c1pvtY(bArr, i10, i12));
    }

    public int dUI84() {
        int i10 = this.aXYSYCVY;
        byte[] bArr = this.eszJ2B0a;
        if (i10 > bArr.length - 4) {
            throw new IllegalArgumentException("4 bytes for U32 exceeds buffer.");
        }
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

    public byte[] eLbhX59K() {
        int iDUI84 = dUI84();
        if (iDUI84 == 0) {
            return new byte[0];
        }
        int i10 = this.aXYSYCVY;
        byte[] bArr = this.eszJ2B0a;
        if (i10 > bArr.length - iDUI84) {
            throw new IllegalArgumentException("not enough data for block");
        }
        int i11 = iDUI84 + i10;
        this.aXYSYCVY = i11;
        return wt.MY3jR.c1pvtY(bArr, i10, i11);
    }

    public boolean eszJ2B0a() {
        return this.aXYSYCVY < this.eszJ2B0a.length;
    }

    public byte[] ivfTYNl(int i10) {
        int i11;
        int iDUI84 = dUI84();
        if (iDUI84 == 0) {
            return new byte[0];
        }
        int i12 = this.aXYSYCVY;
        byte[] bArr = this.eszJ2B0a;
        if (i12 > bArr.length - iDUI84) {
            throw new IllegalArgumentException("not enough data for block");
        }
        if (iDUI84 % i10 != 0) {
            throw new IllegalArgumentException("missing padding");
        }
        int i13 = i12 + iDUI84;
        this.aXYSYCVY = i13;
        if (iDUI84 > 0 && (i11 = bArr[i13 - 1] & UByte.MAX_VALUE) > 0 && i11 < i10) {
            i13 -= i11;
            int i14 = 1;
            int i15 = i13;
            while (i14 <= i11) {
                if (i14 != (this.eszJ2B0a[i15] & UByte.MAX_VALUE)) {
                    throw new IllegalArgumentException("incorrect padding");
                }
                i14++;
                i15++;
            }
        }
        return wt.MY3jR.c1pvtY(this.eszJ2B0a, i12, i13);
    }

    public void oZ7qYn() {
        int iDUI84 = dUI84();
        int i10 = this.aXYSYCVY;
        if (i10 > this.eszJ2B0a.length - iDUI84) {
            throw new IllegalArgumentException("not enough data for block");
        }
        this.aXYSYCVY = i10 + iDUI84;
    }

    public String osx7Pl0E() {
        return AXWzg4r.aXYSYCVY(eLbhX59K());
    }

    public byte[] zDWsfFRp() {
        return ivfTYNl(8);
    }

    public HicDZW(byte[] bArr, byte[] bArr2) {
        this.eszJ2B0a = bArr2;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                throw new IllegalArgumentException("magic-number incorrect");
            }
        }
        this.aXYSYCVY += bArr.length;
    }
}
