package Br;

import Or.TPlO3;
import java.math.BigInteger;
import org.bouncycastle.crypto.Gyx10a;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements org.bouncycastle.crypto.LNd998w {
    public static final BigInteger eLbhX59K = BigInteger.valueOf(1);
    public Or.JQAVH aXYSYCVY;
    public Or.Lx1jI eszJ2B0a;

    @Override // org.bouncycastle.crypto.LNd998w
    public int aXYSYCVY() {
        return (this.eszJ2B0a.aXYSYCVY().osx7Pl0E().bitLength() + 7) / 8;
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public BigInteger eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        Or.Bv3FS bv3FS = (Or.Bv3FS) jqavh;
        if (!bv3FS.aXYSYCVY().equals(this.aXYSYCVY)) {
            throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
        }
        BigInteger bigIntegerOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        BigInteger bigIntegerELbhX59K = bv3FS.eLbhX59K();
        if (bigIntegerELbhX59K != null) {
            BigInteger bigInteger = eLbhX59K;
            if (bigIntegerELbhX59K.compareTo(bigInteger) > 0 && bigIntegerELbhX59K.compareTo(bigIntegerOsx7Pl0E.subtract(bigInteger)) < 0) {
                BigInteger bigIntegerModPow = bigIntegerELbhX59K.modPow(this.eszJ2B0a.eLbhX59K(), bigIntegerOsx7Pl0E);
                if (bigIntegerModPow.equals(bigInteger)) {
                    throw new IllegalStateException("Shared key can't be 1");
                }
                return bigIntegerModPow;
            }
        }
        throw new IllegalArgumentException("Diffie-Hellman public key is weak");
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        if (jqavh instanceof TPlO3) {
            jqavh = ((TPlO3) jqavh).eszJ2B0a();
        }
        Or.AAnYcst aAnYcst = (Or.AAnYcst) jqavh;
        if (!(aAnYcst instanceof Or.Lx1jI)) {
            throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
        }
        Or.Lx1jI lx1jI = (Or.Lx1jI) aAnYcst;
        this.eszJ2B0a = lx1jI;
        this.aXYSYCVY = lx1jI.aXYSYCVY();
        Gyx10a.eszJ2B0a(HicDZW.eszJ2B0a("DHB", this.eszJ2B0a));
    }
}
