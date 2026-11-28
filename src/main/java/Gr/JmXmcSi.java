package Gr;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi implements org.bouncycastle.crypto.MY3jR {
    public SecureRandom aXYSYCVY;
    public boolean eLbhX59K;
    public Or.I1KGSb0S eszJ2B0a;
    public int zDWsfFRp;
    public static final BigInteger ivfTYNl = BigInteger.valueOf(0);
    public static final BigInteger osx7Pl0E = BigInteger.valueOf(1);
    public static final BigInteger dUI84 = BigInteger.valueOf(2);

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        return this.eLbhX59K ? (this.zDWsfFRp - 1) / 8 : ((this.zDWsfFRp + 7) / 8) * 2;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        return this.eLbhX59K ? ((this.zDWsfFRp + 7) / 8) * 2 : (this.zDWsfFRp - 1) / 8;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        SecureRandom secureRandomZDWsfFRp;
        if (jqavh instanceof Or.TPlO3) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            this.eszJ2B0a = (Or.I1KGSb0S) tPlO3.eszJ2B0a();
            secureRandomZDWsfFRp = tPlO3.aXYSYCVY();
        } else {
            this.eszJ2B0a = (Or.I1KGSb0S) jqavh;
            secureRandomZDWsfFRp = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
        }
        this.aXYSYCVY = secureRandomZDWsfFRp;
        this.eLbhX59K = z10;
        this.zDWsfFRp = this.eszJ2B0a.aXYSYCVY().eLbhX59K().bitLength();
        Or.I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        if (z10) {
            if (!(i1KGSb0S instanceof Or.UvR31Td)) {
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
            }
        } else if (!(i1KGSb0S instanceof Or.QChIE25g)) {
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("RSA", Dr.MY3jR.eszJ2B0a(this.eszJ2B0a.aXYSYCVY().eLbhX59K()), this.eszJ2B0a, TPlO3.eszJ2B0a(z10)));
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        BigInteger bigIntegerIvfTYNl;
        if (this.eszJ2B0a == null) {
            throw new IllegalStateException("ElGamal engine not initialised");
        }
        if (i11 > (this.eLbhX59K ? (this.zDWsfFRp + 6) / 8 : getInputBlockSize())) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for ElGamal cipher.\n");
        }
        BigInteger bigIntegerELbhX59K = this.eszJ2B0a.aXYSYCVY().eLbhX59K();
        if (this.eszJ2B0a instanceof Or.QChIE25g) {
            int i12 = i11 / 2;
            byte[] bArr2 = new byte[i12];
            byte[] bArr3 = new byte[i12];
            System.arraycopy(bArr, i10, bArr2, 0, i12);
            System.arraycopy(bArr, i10 + i12, bArr3, 0, i12);
            return wt.AAnYcst.eLbhX59K(new BigInteger(1, bArr2).modPow(bigIntegerELbhX59K.subtract(osx7Pl0E).subtract(((Or.QChIE25g) this.eszJ2B0a).eLbhX59K()), bigIntegerELbhX59K).multiply(new BigInteger(1, bArr3)).mod(bigIntegerELbhX59K));
        }
        if (i10 != 0 || i11 != bArr.length) {
            byte[] bArr4 = new byte[i11];
            System.arraycopy(bArr, i10, bArr4, 0, i11);
            bArr = bArr4;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(bigIntegerELbhX59K) >= 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for ElGamal cipher.\n");
        }
        Or.UvR31Td uvR31Td = (Or.UvR31Td) this.eszJ2B0a;
        int iBitLength = bigIntegerELbhX59K.bitLength();
        while (true) {
            bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(iBitLength, this.aXYSYCVY);
            if (!bigIntegerIvfTYNl.equals(ivfTYNl) && bigIntegerIvfTYNl.compareTo(bigIntegerELbhX59K.subtract(dUI84)) <= 0) {
                break;
            }
        }
        BigInteger bigIntegerModPow = this.eszJ2B0a.aXYSYCVY().eszJ2B0a().modPow(bigIntegerIvfTYNl, bigIntegerELbhX59K);
        BigInteger bigIntegerMod = bigInteger.multiply(uvR31Td.eLbhX59K().modPow(bigIntegerIvfTYNl, bigIntegerELbhX59K)).mod(bigIntegerELbhX59K);
        byte[] byteArray = bigIntegerModPow.toByteArray();
        byte[] byteArray2 = bigIntegerMod.toByteArray();
        int outputBlockSize = getOutputBlockSize();
        byte[] bArr5 = new byte[outputBlockSize];
        int i13 = outputBlockSize / 2;
        if (byteArray.length > i13) {
            System.arraycopy(byteArray, 1, bArr5, i13 - (byteArray.length - 1), byteArray.length - 1);
        } else {
            System.arraycopy(byteArray, 0, bArr5, i13 - byteArray.length, byteArray.length);
        }
        if (byteArray2.length > i13) {
            System.arraycopy(byteArray2, 1, bArr5, outputBlockSize - (byteArray2.length - 1), byteArray2.length - 1);
            return bArr5;
        }
        System.arraycopy(byteArray2, 0, bArr5, outputBlockSize - byteArray2.length, byteArray2.length);
        return bArr5;
    }
}
