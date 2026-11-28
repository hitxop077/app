package Sr;

import Or.AliKj1I;
import Or.LksRT6;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.TPlO3;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements org.bouncycastle.crypto.O5Z56VT6 {
    public boolean dUI84;
    public RkdvoZ oZ7qYn;
    public SecureRandom rjljd6i;

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (this.dUI84) {
            throw new IllegalStateException("not initialised for verifying");
        }
        AliKj1I aliKj1I = (AliKj1I) this.oZ7qYn;
        BigInteger bigIntegerIvfTYNl = aliKj1I.aXYSYCVY().ivfTYNl();
        int iBitLength = bigIntegerIvfTYNl.bitLength();
        BigInteger bigInteger3 = new BigInteger(1, bArr);
        if (bigInteger3.bitLength() > iBitLength) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for ECNR key.");
        }
        BigInteger bigIntegerELbhX59K = eLbhX59K(aliKj1I, bigInteger, bigInteger2);
        return bigIntegerELbhX59K != null && bigIntegerELbhX59K.equals(bigInteger3.mod(bigIntegerIvfTYNl));
    }

    public final BigInteger eLbhX59K(AliKj1I aliKj1I, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerIvfTYNl = aliKj1I.aXYSYCVY().ivfTYNl();
        if (bigInteger.compareTo(p638us.LNd998w.aXYSYCVY) < 0 || bigInteger.compareTo(bigIntegerIvfTYNl) >= 0 || bigInteger2.compareTo(p638us.LNd998w.eszJ2B0a) < 0 || bigInteger2.compareTo(bigIntegerIvfTYNl) >= 0) {
            return null;
        }
        p638us.HicDZW hicDZWETQUrp = p638us.RFQ3AA8.jAM6dcNA(aliKj1I.aXYSYCVY().aXYSYCVY(), bigInteger2, aliKj1I.eLbhX59K(), bigInteger).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            return null;
        }
        return bigInteger.subtract(hicDZWETQUrp.osx7Pl0E().oyaOvpOs()).mod(bigIntegerIvfTYNl);
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair;
        BigInteger bigIntegerMod;
        if (!this.dUI84) {
            throw new IllegalStateException("not initialised for signing");
        }
        BigInteger order = getOrder();
        BigInteger bigInteger = new BigInteger(1, bArr);
        PGzD6265 pGzD6265 = (PGzD6265) this.oZ7qYn;
        if (bigInteger.compareTo(order) >= 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("input too large for ECNR key");
        }
        do {
            ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
            eCKeyPairGenerator.eszJ2B0a(new LksRT6(pGzD6265.aXYSYCVY(), this.rjljd6i));
            aAnYcstGenerateKeyPair = eCKeyPairGenerator.generateKeyPair();
            bigIntegerMod = ((AliKj1I) aAnYcstGenerateKeyPair.aXYSYCVY()).eLbhX59K().osx7Pl0E().oyaOvpOs().add(bigInteger).mod(order);
        } while (bigIntegerMod.equals(p638us.LNd998w.eszJ2B0a));
        return new BigInteger[]{bigIntegerMod, ((PGzD6265) aAnYcstGenerateKeyPair.eszJ2B0a()).eLbhX59K().subtract(bigIntegerMod.multiply(pGzD6265.eLbhX59K())).mod(order)};
    }

    @Override // org.bouncycastle.crypto.O5Z56VT6
    public BigInteger getOrder() {
        return this.oZ7qYn.aXYSYCVY().ivfTYNl();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        RkdvoZ rkdvoZ;
        this.dUI84 = z10;
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                this.rjljd6i = tPlO3.aXYSYCVY();
                jqavh = tPlO3.eszJ2B0a();
            } else {
                this.rjljd6i = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
            }
            rkdvoZ = (PGzD6265) jqavh;
        } else {
            rkdvoZ = (AliKj1I) jqavh;
        }
        this.oZ7qYn = rkdvoZ;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("ECNR", this.oZ7qYn, z10));
    }
}
