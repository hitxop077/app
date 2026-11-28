package Br;

import java.math.BigInteger;
import org.bouncycastle.crypto.Gyx10a;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements org.bouncycastle.crypto.LNd998w {
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(1);
    public Or.GU39Hcg eszJ2B0a;

    @Override // org.bouncycastle.crypto.LNd998w
    public int aXYSYCVY() {
        return (this.eszJ2B0a.eLbhX59K().aXYSYCVY().osx7Pl0E().bitLength() + 7) / 8;
    }

    public final BigInteger eLbhX59K(Or.JQAVH jqavh, Or.Lx1jI lx1jI, Or.Bv3FS bv3FS, Or.Lx1jI lx1jI2, Or.Bv3FS bv3FS2, Or.Bv3FS bv3FS3) {
        BigInteger bigIntegerDUI84 = jqavh.dUI84();
        BigInteger bigIntegerPow = BigInteger.valueOf(2L).pow((bigIntegerDUI84.bitLength() + 1) / 2);
        return bv3FS3.eLbhX59K().multiply(bv3FS.eLbhX59K().modPow(bv3FS3.eLbhX59K().mod(bigIntegerPow).add(bigIntegerPow), jqavh.osx7Pl0E())).modPow(lx1jI2.eLbhX59K().add(bv3FS2.eLbhX59K().mod(bigIntegerPow).add(bigIntegerPow).multiply(lx1jI.eLbhX59K())).mod(bigIntegerDUI84), jqavh.osx7Pl0E());
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public BigInteger eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        Or.HicDZW hicDZW = (Or.HicDZW) jqavh;
        Or.Lx1jI lx1jIELbhX59K = this.eszJ2B0a.eLbhX59K();
        if (!this.eszJ2B0a.eLbhX59K().aXYSYCVY().equals(hicDZW.aXYSYCVY().aXYSYCVY())) {
            throw new IllegalStateException("MQV public key components have wrong domain parameters");
        }
        if (this.eszJ2B0a.eLbhX59K().aXYSYCVY().dUI84() == null) {
            throw new IllegalStateException("MQV key domain parameters do not have Q set");
        }
        BigInteger bigIntegerELbhX59K = eLbhX59K(lx1jIELbhX59K.aXYSYCVY(), lx1jIELbhX59K, hicDZW.aXYSYCVY(), this.eszJ2B0a.eszJ2B0a(), this.eszJ2B0a.aXYSYCVY(), hicDZW.eszJ2B0a());
        if (bigIntegerELbhX59K.equals(aXYSYCVY)) {
            throw new IllegalStateException("1 is not a valid agreement value for MQV");
        }
        return bigIntegerELbhX59K;
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        Or.GU39Hcg gU39Hcg = (Or.GU39Hcg) jqavh;
        this.eszJ2B0a = gU39Hcg;
        Gyx10a.eszJ2B0a(HicDZW.eszJ2B0a("MQV", gU39Hcg.eLbhX59K()));
    }
}
