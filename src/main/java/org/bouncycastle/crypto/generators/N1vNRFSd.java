package org.bouncycastle.crypto.generators;

import Z1.RXa.UMYqOM;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd {
    public int aXYSYCVY;
    public boolean dUI84;
    public int eLbhX59K;
    public LksRT6 eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public SecureRandom osx7Pl0E;
    public int zDWsfFRp;
    public static final BigInteger rjljd6i = BigInteger.valueOf(0);
    public static final BigInteger zPJpxWz = BigInteger.valueOf(1);
    public static final BigInteger qLLw0g = BigInteger.valueOf(2);

    public N1vNRFSd() {
        this(Tr.MY3jR.eLbhX59K());
    }

    public static BigInteger aXYSYCVY(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        return eszJ2B0a(bigInteger, bigInteger2, secureRandom);
    }

    public static int dUI84(int i10) {
        if (i10 > 1024) {
            return 256;
        }
        return Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
    }

    public static BigInteger eLbhX59K(LksRT6 lksRT6, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr, int i10) {
        BigInteger bigIntegerDivide = bigInteger.subtract(zPJpxWz).divide(bigInteger2);
        byte[] bArrAXYSYCVY = xt.XbU7b.aXYSYCVY("6767656E");
        int length = bArr.length + bArrAXYSYCVY.length;
        byte[] bArr2 = new byte[length + 3];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(bArrAXYSYCVY, 0, bArr2, bArr.length, bArrAXYSYCVY.length);
        bArr2[length] = (byte) i10;
        byte[] bArr3 = new byte[lksRT6.getDigestSize()];
        for (int i11 = 1; i11 < 65536; i11++) {
            zPJpxWz(bArr2);
            rjljd6i(lksRT6, bArr2, bArr3, 0);
            BigInteger bigIntegerModPow = new BigInteger(1, bArr3).modPow(bigIntegerDivide, bigInteger);
            if (bigIntegerModPow.compareTo(qLLw0g) >= 0) {
                return bigIntegerModPow;
            }
        }
        return null;
    }

    public static BigInteger eszJ2B0a(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerModPow;
        BigInteger bigIntegerDivide = bigInteger.subtract(zPJpxWz).divide(bigInteger2);
        BigInteger bigIntegerSubtract = bigInteger.subtract(qLLw0g);
        do {
            bigIntegerModPow = wt.AAnYcst.osx7Pl0E(qLLw0g, bigIntegerSubtract, secureRandom).modPow(bigIntegerDivide, bigInteger);
        } while (bigIntegerModPow.bitLength() <= 1);
        return bigIntegerModPow;
    }

    public static int oZ7qYn(int i10) {
        if (i10 <= 1024) {
            return 40;
        }
        return (((i10 - 1) / RedirectTrail.MAX_SERIALIZED_LEN) * 8) + 48;
    }

    public static void rjljd6i(LksRT6 lksRT6, byte[] bArr, byte[] bArr2, int i10) {
        lksRT6.update(bArr, 0, bArr.length);
        lksRT6.doFinal(bArr2, i10);
    }

    public static void zPJpxWz(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b10 = (byte) ((bArr[length] + 1) & 255);
            bArr[length] = b10;
            if (b10 != 0) {
                return;
            }
        }
    }

    public final Or.Gyx10a ivfTYNl() {
        int i10 = 20;
        byte[] bArr = new byte[20];
        byte[] bArr2 = new byte[20];
        byte[] bArr3 = new byte[20];
        byte[] bArr4 = new byte[20];
        int i11 = this.aXYSYCVY;
        int i12 = (i11 - 1) / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
        int i13 = i11 / 8;
        byte[] bArr5 = new byte[i13];
        if (!(this.eszJ2B0a instanceof Er.LksRT6)) {
            throw new IllegalStateException("can only use SHA-1 for generating FIPS 186-2 parameters");
        }
        while (true) {
            this.osx7Pl0E.nextBytes(bArr);
            rjljd6i(this.eszJ2B0a, bArr, bArr2, 0);
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            zPJpxWz(bArr3);
            rjljd6i(this.eszJ2B0a, bArr3, bArr3, 0);
            for (int i14 = 0; i14 != i10; i14++) {
                bArr4[i14] = (byte) (bArr2[i14] ^ bArr3[i14]);
            }
            bArr4[0] = (byte) (bArr4[0] | ByteCompanionObject.MIN_VALUE);
            bArr4[19] = (byte) (bArr4[19] | 1);
            BigInteger bigInteger = new BigInteger(1, bArr4);
            if (uTIfLNK0(bigInteger)) {
                byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArr);
                zPJpxWz(bArrOZ7qYn);
                int i15 = 0;
                while (i15 < 4096) {
                    for (int i16 = 1; i16 <= i12; i16++) {
                        zPJpxWz(bArrOZ7qYn);
                        rjljd6i(this.eszJ2B0a, bArrOZ7qYn, bArr5, i13 - (i16 * 20));
                    }
                    int i17 = i13 - (i12 * 20);
                    zPJpxWz(bArrOZ7qYn);
                    rjljd6i(this.eszJ2B0a, bArrOZ7qYn, bArr2, 0);
                    System.arraycopy(bArr2, 20 - i17, bArr5, 0, i17);
                    bArr5[0] = (byte) (bArr5[0] | ByteCompanionObject.MIN_VALUE);
                    BigInteger bigInteger2 = new BigInteger(1, bArr5);
                    BigInteger bigIntegerSubtract = bigInteger2.subtract(bigInteger2.mod(bigInteger.shiftLeft(1)).subtract(zPJpxWz));
                    if (bigIntegerSubtract.bitLength() == this.aXYSYCVY && uTIfLNK0(bigIntegerSubtract)) {
                        return new Or.Gyx10a(bigIntegerSubtract, bigInteger, eszJ2B0a(bigIntegerSubtract, bigInteger, this.osx7Pl0E), new Or.AXWzg4r(bArr, i15));
                    }
                    i15++;
                    i10 = 20;
                }
            }
        }
    }

    public final Or.Gyx10a osx7Pl0E() {
        BigInteger bit;
        int i10;
        BigInteger bigIntegerSubtract;
        BigInteger bigIntegerELbhX59K;
        LksRT6 lksRT6 = this.eszJ2B0a;
        int digestSize = lksRT6.getDigestSize() * 8;
        byte[] bArr = new byte[this.eLbhX59K / 8];
        int i11 = this.aXYSYCVY;
        int i12 = (i11 - 1) / digestSize;
        int i13 = (i11 - 1) % digestSize;
        int i14 = i11 / 8;
        byte[] bArr2 = new byte[i14];
        int digestSize2 = lksRT6.getDigestSize();
        byte[] bArr3 = new byte[digestSize2];
        loop0: while (true) {
            this.osx7Pl0E.nextBytes(bArr);
            int i15 = 0;
            rjljd6i(lksRT6, bArr, bArr3, 0);
            bit = new BigInteger(1, bArr3).mod(zPJpxWz.shiftLeft(this.eLbhX59K - 1)).setBit(0).setBit(this.eLbhX59K - 1);
            if (uTIfLNK0(bit)) {
                byte[] bArrOZ7qYn = wt.MY3jR.oZ7qYn(bArr);
                int i16 = this.aXYSYCVY * 4;
                i10 = 0;
                while (i10 < i16) {
                    for (int i17 = 1; i17 <= i12; i17++) {
                        zPJpxWz(bArrOZ7qYn);
                        rjljd6i(lksRT6, bArrOZ7qYn, bArr2, i14 - (i17 * digestSize2));
                    }
                    int i18 = i14 - (i12 * digestSize2);
                    zPJpxWz(bArrOZ7qYn);
                    rjljd6i(lksRT6, bArrOZ7qYn, bArr3, i15);
                    System.arraycopy(bArr3, digestSize2 - i18, bArr2, i15, i18);
                    bArr2[i15] = (byte) (bArr2[i15] | ByteCompanionObject.MIN_VALUE);
                    BigInteger bigInteger = new BigInteger(1, bArr2);
                    bigIntegerSubtract = bigInteger.subtract(bigInteger.mod(bit.shiftLeft(1)).subtract(zPJpxWz));
                    if (bigIntegerSubtract.bitLength() == this.aXYSYCVY && uTIfLNK0(bigIntegerSubtract)) {
                        break loop0;
                    }
                    i10++;
                    i15 = 0;
                }
            }
        }
        int i19 = this.oZ7qYn;
        return (i19 < 0 || (bigIntegerELbhX59K = eLbhX59K(lksRT6, bigIntegerSubtract, bit, bArr, i19)) == null) ? new Or.Gyx10a(bigIntegerSubtract, bit, aXYSYCVY(bigIntegerSubtract, bit, this.osx7Pl0E), new Or.AXWzg4r(bArr, i10)) : new Or.Gyx10a(bigIntegerSubtract, bit, bigIntegerELbhX59K, new Or.AXWzg4r(bArr, i10, this.oZ7qYn));
    }

    public void qLLw0g(int i10, int i11, SecureRandom secureRandom) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = dUI84(i10);
        this.zDWsfFRp = i11;
        this.ivfTYNl = Math.max(oZ7qYn(this.aXYSYCVY), (i11 + 1) / 2);
        this.osx7Pl0E = secureRandom;
        this.dUI84 = false;
        this.oZ7qYn = -1;
    }

    public final boolean uTIfLNK0(BigInteger bigInteger) {
        return bigInteger.isProbablePrime(this.zDWsfFRp);
    }

    public Or.Gyx10a zDWsfFRp() {
        return this.dUI84 ? osx7Pl0E() : ivfTYNl();
    }

    public N1vNRFSd(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    public void q1ORKN(Or.VI3TfJlk vI3TfJlk) {
        int iAXYSYCVY = vI3TfJlk.aXYSYCVY();
        int iELbhX59K = vI3TfJlk.eLbhX59K();
        if (iAXYSYCVY >= 1024 && iAXYSYCVY <= 3072 && iAXYSYCVY % RedirectTrail.MAX_SERIALIZED_LEN == 0) {
            if (iAXYSYCVY == 1024 && iELbhX59K != 160) {
                throw new IllegalArgumentException("N must be 160 for L = 1024");
            }
            if (iAXYSYCVY == 2048 && iELbhX59K != 224 && iELbhX59K != 256) {
                throw new IllegalArgumentException("N must be 224 or 256 for L = 2048");
            }
            if (iAXYSYCVY == 3072 && iELbhX59K != 256) {
                throw new IllegalArgumentException("N must be 256 for L = 3072");
            }
            if (this.eszJ2B0a.getDigestSize() * 8 >= iELbhX59K) {
                this.aXYSYCVY = iAXYSYCVY;
                this.eLbhX59K = iELbhX59K;
                this.zDWsfFRp = vI3TfJlk.eszJ2B0a();
                this.ivfTYNl = Math.max(oZ7qYn(iAXYSYCVY), (this.zDWsfFRp + 1) / 2);
                this.osx7Pl0E = vI3TfJlk.zDWsfFRp();
                this.dUI84 = true;
                this.oZ7qYn = vI3TfJlk.ivfTYNl();
                return;
            }
            throw new IllegalStateException(UMYqOM.rlTTfpoZvLrr);
        }
        throw new IllegalArgumentException("L values must be between 1024 and 3072 and a multiple of 1024");
    }
}
