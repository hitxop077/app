package Sr;

import Or.TPlO3;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements org.bouncycastle.crypto.O5Z56VT6 {
    public final RFQ3AA8 dUI84;
    public Or.U080F oZ7qYn;
    public SecureRandom rjljd6i;

    public LNd998w() {
        this.dUI84 = new NUIvmoc();
    }

    private BigInteger eLbhX59K(BigInteger bigInteger, byte[] bArr) {
        if (bigInteger.bitLength() >= bArr.length * 8) {
            return new BigInteger(1, bArr);
        }
        int iBitLength = bigInteger.bitLength() / 8;
        byte[] bArr2 = new byte[iBitLength];
        System.arraycopy(bArr, 0, bArr2, 0, iBitLength);
        return new BigInteger(1, bArr2);
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        Or.Gyx10a gyx10aAXYSYCVY = this.oZ7qYn.aXYSYCVY();
        BigInteger bigIntegerELbhX59K = gyx10aAXYSYCVY.eLbhX59K();
        BigInteger bigIntegerELbhX59K2 = eLbhX59K(bigIntegerELbhX59K, bArr);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        if (bigIntegerValueOf.compareTo(bigInteger) >= 0 || bigIntegerELbhX59K.compareTo(bigInteger) <= 0 || bigIntegerValueOf.compareTo(bigInteger2) >= 0 || bigIntegerELbhX59K.compareTo(bigInteger2) <= 0) {
            return false;
        }
        BigInteger bigIntegerUYRSwDm = wt.AAnYcst.uYRSwDm(bigIntegerELbhX59K, bigInteger2);
        BigInteger bigIntegerMod = bigIntegerELbhX59K2.multiply(bigIntegerUYRSwDm).mod(bigIntegerELbhX59K);
        BigInteger bigIntegerMod2 = bigInteger.multiply(bigIntegerUYRSwDm).mod(bigIntegerELbhX59K);
        BigInteger bigIntegerAXYSYCVY = gyx10aAXYSYCVY.aXYSYCVY();
        return gyx10aAXYSYCVY.eszJ2B0a().modPow(bigIntegerMod, bigIntegerAXYSYCVY).multiply(((Or.O5Z56VT6) this.oZ7qYn).eLbhX59K().modPow(bigIntegerMod2, bigIntegerAXYSYCVY)).mod(bigIntegerAXYSYCVY).mod(bigIntegerELbhX59K).equals(bigInteger);
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        Or.Gyx10a gyx10aAXYSYCVY = this.oZ7qYn.aXYSYCVY();
        BigInteger bigIntegerELbhX59K = gyx10aAXYSYCVY.eLbhX59K();
        BigInteger bigIntegerELbhX59K2 = eLbhX59K(bigIntegerELbhX59K, bArr);
        BigInteger bigIntegerELbhX59K3 = ((Or.NUIvmoc) this.oZ7qYn).eLbhX59K();
        if (this.dUI84.eLbhX59K()) {
            this.dUI84.zDWsfFRp(bigIntegerELbhX59K, bigIntegerELbhX59K3, bArr);
        } else {
            this.dUI84.eszJ2B0a(bigIntegerELbhX59K, this.rjljd6i);
        }
        BigInteger bigIntegerAXYSYCVY = this.dUI84.aXYSYCVY();
        BigInteger bigIntegerMod = gyx10aAXYSYCVY.eszJ2B0a().modPow(bigIntegerAXYSYCVY.add(zDWsfFRp(bigIntegerELbhX59K, this.rjljd6i)), gyx10aAXYSYCVY.aXYSYCVY()).mod(bigIntegerELbhX59K);
        return new BigInteger[]{bigIntegerMod, wt.AAnYcst.uTIfLNK0(bigIntegerELbhX59K, bigIntegerAXYSYCVY).multiply(bigIntegerELbhX59K2.add(bigIntegerELbhX59K3.multiply(bigIntegerMod))).mod(bigIntegerELbhX59K)};
    }

    @Override // org.bouncycastle.crypto.O5Z56VT6
    public BigInteger getOrder() {
        return this.oZ7qYn.aXYSYCVY().eLbhX59K();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    @Override // org.bouncycastle.crypto.NUIvmoc
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        Or.U080F u080f;
        SecureRandom secureRandomAXYSYCVY;
        boolean z11;
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                this.oZ7qYn = (Or.NUIvmoc) tPlO3.eszJ2B0a();
                secureRandomAXYSYCVY = tPlO3.aXYSYCVY();
            } else {
                u080f = (Or.NUIvmoc) jqavh;
            }
            org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.aXYSYCVY("DSA", this.oZ7qYn, z10));
            if (z10 || this.dUI84.eLbhX59K()) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.rjljd6i = ivfTYNl(z11, secureRandomAXYSYCVY);
        }
        u080f = (Or.O5Z56VT6) jqavh;
        this.oZ7qYn = u080f;
        secureRandomAXYSYCVY = null;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.aXYSYCVY("DSA", this.oZ7qYn, z10));
        if (z10) {
            z11 = false;
        } else {
            z11 = false;
        }
        this.rjljd6i = ivfTYNl(z11, secureRandomAXYSYCVY);
    }

    public SecureRandom ivfTYNl(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return org.bouncycastle.crypto.Gyx10a.ivfTYNl(secureRandom);
        }
        return null;
    }

    public final BigInteger zDWsfFRp(BigInteger bigInteger, SecureRandom secureRandom) {
        return wt.AAnYcst.ivfTYNl(7, org.bouncycastle.crypto.Gyx10a.ivfTYNl(secureRandom)).add(BigInteger.valueOf(128L)).multiply(bigInteger);
    }

    public LNd998w(RFQ3AA8 rfq3aa8) {
        this.dUI84 = rfq3aa8;
    }
}
