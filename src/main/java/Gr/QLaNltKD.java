package Gr;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class QLaNltKD {
    public boolean aXYSYCVY;
    public Or.FtRxP0tp eszJ2B0a;

    public byte[] aXYSYCVY(BigInteger bigInteger) {
        byte[] bArr;
        byte[] byteArray = bigInteger.toByteArray();
        if (!this.aXYSYCVY) {
            if (byteArray[0] == 0) {
                int length = byteArray.length - 1;
                bArr = new byte[length];
                System.arraycopy(byteArray, 1, bArr, 0, length);
            } else {
                int length2 = byteArray.length;
                bArr = new byte[length2];
                System.arraycopy(byteArray, 0, bArr, 0, length2);
            }
            wt.MY3jR.mK94T(byteArray, (byte) 0);
            return bArr;
        }
        if (byteArray[0] == 0 && byteArray.length > zDWsfFRp()) {
            int length3 = byteArray.length - 1;
            byte[] bArr2 = new byte[length3];
            System.arraycopy(byteArray, 1, bArr2, 0, length3);
            return bArr2;
        }
        if (byteArray.length >= zDWsfFRp()) {
            return byteArray;
        }
        int iZDWsfFRp = zDWsfFRp();
        byte[] bArr3 = new byte[iZDWsfFRp];
        System.arraycopy(byteArray, 0, bArr3, iZDWsfFRp - byteArray.length, byteArray.length);
        return bArr3;
    }

    public BigInteger dUI84(BigInteger bigInteger) {
        Or.PNhZ1c pNhZ1c;
        BigInteger bigIntegerZPJpxWz;
        Or.FtRxP0tp ftRxP0tp = this.eszJ2B0a;
        if (!(ftRxP0tp instanceof Or.PNhZ1c) || (bigIntegerZPJpxWz = (pNhZ1c = (Or.PNhZ1c) ftRxP0tp).zPJpxWz()) == null) {
            return bigInteger.modPow(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.zDWsfFRp());
        }
        BigInteger bigIntegerRjljd6i = pNhZ1c.rjljd6i();
        BigInteger bigIntegerQLLw0g = pNhZ1c.qLLw0g();
        BigInteger bigIntegerDUI84 = pNhZ1c.dUI84();
        BigInteger bigIntegerOZ7qYn = pNhZ1c.oZ7qYn();
        BigInteger bigIntegerQ1ORKN = pNhZ1c.q1ORKN();
        BigInteger bigIntegerModPow = bigInteger.remainder(bigIntegerRjljd6i).modPow(bigIntegerDUI84, bigIntegerRjljd6i);
        BigInteger bigIntegerModPow2 = bigInteger.remainder(bigIntegerQLLw0g).modPow(bigIntegerOZ7qYn, bigIntegerQLLw0g);
        BigInteger bigIntegerAdd = bigIntegerModPow.subtract(bigIntegerModPow2).multiply(bigIntegerQ1ORKN).mod(bigIntegerRjljd6i).multiply(bigIntegerQLLw0g).add(bigIntegerModPow2);
        if (bigIntegerAdd.modPow(bigIntegerZPJpxWz, pNhZ1c.zDWsfFRp()).equals(bigInteger)) {
            return bigIntegerAdd;
        }
        throw new IllegalStateException("RSA engine faulty decryption/signing detected");
    }

    public int eLbhX59K() {
        int iBitLength = (this.eszJ2B0a.zDWsfFRp().bitLength() + 7) / 8;
        return this.aXYSYCVY ? iBitLength - 1 : iBitLength;
    }

    public BigInteger eszJ2B0a(byte[] bArr, int i10, int i11) {
        if (i11 > eLbhX59K() + 1) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for RSA cipher.");
        }
        if (i11 == eLbhX59K() + 1 && !this.aXYSYCVY) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for RSA cipher.");
        }
        if (i10 != 0 || i11 != bArr.length) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            bArr = bArr2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(this.eszJ2B0a.zDWsfFRp()) < 0) {
            return bigInteger;
        }
        throw new org.bouncycastle.crypto.AXWzg4r("input too large for RSA cipher.");
    }

    public final org.bouncycastle.crypto.SFMiYa ivfTYNl(boolean z10, boolean z11) {
        boolean z12 = false;
        boolean z13 = z10 && z11;
        boolean z14 = !z10 && z11;
        if (!z10 && !z11) {
            z12 = true;
        }
        if (z13) {
            return org.bouncycastle.crypto.SFMiYa.SIGNING;
        }
        if (z14) {
            return org.bouncycastle.crypto.SFMiYa.ENCRYPTION;
        }
        return z12 ? org.bouncycastle.crypto.SFMiYa.VERIFYING : org.bouncycastle.crypto.SFMiYa.DECRYPTION;
    }

    public void osx7Pl0E(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof Or.TPlO3) {
            jqavh = ((Or.TPlO3) jqavh).eszJ2B0a();
        }
        this.aXYSYCVY = z10;
        Or.FtRxP0tp ftRxP0tp = (Or.FtRxP0tp) jqavh;
        this.eszJ2B0a = ftRxP0tp;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("RSA", Dr.MY3jR.eszJ2B0a(ftRxP0tp.zDWsfFRp()), this.eszJ2B0a, ivfTYNl(this.eszJ2B0a.eszJ2B0a(), z10)));
    }

    public int zDWsfFRp() {
        int iBitLength = (this.eszJ2B0a.zDWsfFRp().bitLength() + 7) / 8;
        return this.aXYSYCVY ? iBitLength : iBitLength - 1;
    }
}
