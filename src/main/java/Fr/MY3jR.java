package Fr;

import Or.FtRxP0tp;
import Or.TPlO3;
import java.math.BigInteger;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements org.bouncycastle.crypto.MY3jR {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public org.bouncycastle.crypto.MY3jR eszJ2B0a;
    public BigInteger ivfTYNl;
    public int zDWsfFRp = 0;
    public static final BigInteger osx7Pl0E = BigInteger.valueOf(16);
    public static final BigInteger dUI84 = BigInteger.valueOf(6);
    public static byte[] oZ7qYn = {14, 3, 5, 8, 9, 4, 2, 15, 0, 13, 11, 6, 7, 10, 12, 1};
    public static byte[] rjljd6i = {8, 15, 6, 1, 5, 2, 11, 12, 3, 4, 13, 10, 14, 9, 0, 7};

    public MY3jR(org.bouncycastle.crypto.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    private byte[] aXYSYCVY(byte[] bArr, int i10, int i11) throws PGzD6265 {
        byte[] bArrProcessBlock = this.eszJ2B0a.processBlock(bArr, i10, i11);
        int i12 = (this.eLbhX59K + 13) / 16;
        BigInteger bigInteger = new BigInteger(1, bArrProcessBlock);
        BigInteger bigInteger2 = osx7Pl0E;
        BigInteger bigIntegerMod = bigInteger.mod(bigInteger2);
        BigInteger bigInteger3 = dUI84;
        if (!bigIntegerMod.equals(bigInteger3)) {
            if (!this.ivfTYNl.subtract(bigInteger).mod(bigInteger2).equals(bigInteger3)) {
                throw new PGzD6265("resulting integer iS or (modulus - iS) is not congruent to 6 mod 16");
            }
            bigInteger = this.ivfTYNl.subtract(bigInteger);
        }
        byte[] bArrEszJ2B0a = eszJ2B0a(bigInteger);
        if ((bArrEszJ2B0a[bArrEszJ2B0a.length - 1] & 15) != 6) {
            throw new PGzD6265("invalid forcing byte in block");
        }
        bArrEszJ2B0a[bArrEszJ2B0a.length - 1] = (byte) (((bArrEszJ2B0a[bArrEszJ2B0a.length - 1] & UByte.MAX_VALUE) >>> 4) | (rjljd6i[(bArrEszJ2B0a[bArrEszJ2B0a.length - 2] & UByte.MAX_VALUE) >> 4] << 4));
        byte[] bArr2 = oZ7qYn;
        byte b10 = bArrEszJ2B0a[1];
        byte b11 = (byte) (bArr2[b10 & 15] | (bArr2[(b10 & UByte.MAX_VALUE) >>> 4] << 4));
        bArrEszJ2B0a[0] = b11;
        int i13 = 1;
        int i14 = 0;
        boolean z10 = false;
        for (int length = bArrEszJ2B0a.length - 1; length >= bArrEszJ2B0a.length - (i12 * 2); length -= 2) {
            byte[] bArr3 = oZ7qYn;
            byte b12 = bArrEszJ2B0a[length];
            int i15 = bArr3[b12 & 15] | (bArr3[(b12 & UByte.MAX_VALUE) >>> 4] << 4);
            int i16 = length - 1;
            byte b13 = bArrEszJ2B0a[i16];
            if (((b13 ^ i15) & 255) != 0) {
                if (z10) {
                    throw new PGzD6265("invalid tsums in block");
                }
                i13 = (b13 ^ i15) & 255;
                z10 = true;
                i14 = i16;
            }
        }
        bArrEszJ2B0a[i14] = 0;
        int length2 = (bArrEszJ2B0a.length - i14) / 2;
        byte[] bArr4 = new byte[length2];
        for (int i17 = 0; i17 < length2; i17++) {
            bArr4[i17] = bArrEszJ2B0a[(i17 * 2) + i14 + 1];
        }
        this.zDWsfFRp = i13 - 1;
        return bArr4;
    }

    private byte[] eLbhX59K(byte[] bArr, int i10, int i11) {
        int i12 = this.eLbhX59K;
        int i13 = (i12 + 7) / 8;
        byte[] bArr2 = new byte[i13];
        int i14 = 1;
        int i15 = this.zDWsfFRp + 1;
        int i16 = (i12 + 13) / 16;
        int i17 = 0;
        while (i17 < i16) {
            if (i17 > i16 - i11) {
                int i18 = i16 - i17;
                System.arraycopy(bArr, (i10 + i11) - i18, bArr2, i13 - i16, i18);
            } else {
                System.arraycopy(bArr, i10, bArr2, i13 - (i17 + i11), i11);
            }
            i17 += i11;
        }
        for (int i19 = i13 - (i16 * 2); i19 != i13; i19 += 2) {
            byte b10 = bArr2[(i13 - i16) + (i19 / 2)];
            byte[] bArr3 = oZ7qYn;
            bArr2[i19] = (byte) (bArr3[b10 & 15] | (bArr3[(b10 & UByte.MAX_VALUE) >>> 4] << 4));
            bArr2[i19 + 1] = b10;
        }
        int i20 = i13 - (i11 * 2);
        bArr2[i20] = (byte) (bArr2[i20] ^ i15);
        int i21 = i13 - 1;
        bArr2[i21] = (byte) ((bArr2[i21] << 4) | 6);
        int i22 = 8 - ((this.eLbhX59K - 1) % 8);
        if (i22 != 8) {
            byte b11 = (byte) (bArr2[0] & (255 >>> i22));
            bArr2[0] = b11;
            bArr2[0] = (byte) ((128 >>> i22) | b11);
            i14 = 0;
        } else {
            bArr2[0] = 0;
            bArr2[1] = (byte) (bArr2[1] | ByteCompanionObject.MIN_VALUE);
        }
        return this.eszJ2B0a.processBlock(bArr2, i14, i13 - i14);
    }

    public static byte[] eszJ2B0a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        int inputBlockSize = this.eszJ2B0a.getInputBlockSize();
        return this.aXYSYCVY ? (inputBlockSize + 1) / 2 : inputBlockSize;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        int outputBlockSize = this.eszJ2B0a.getOutputBlockSize();
        return this.aXYSYCVY ? outputBlockSize : (outputBlockSize + 1) / 2;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, JQAVH jqavh) {
        FtRxP0tp ftRxP0tp = jqavh instanceof TPlO3 ? (FtRxP0tp) ((TPlO3) jqavh).eszJ2B0a() : (FtRxP0tp) jqavh;
        this.eszJ2B0a.init(z10, jqavh);
        BigInteger bigIntegerZDWsfFRp = ftRxP0tp.zDWsfFRp();
        this.ivfTYNl = bigIntegerZDWsfFRp;
        this.eLbhX59K = bigIntegerZDWsfFRp.bitLength();
        this.aXYSYCVY = z10;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        return this.aXYSYCVY ? eLbhX59K(bArr, i10, i11) : aXYSYCVY(bArr, i10, i11);
    }
}
