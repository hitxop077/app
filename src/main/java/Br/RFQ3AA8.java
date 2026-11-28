package Br;

import Or.AliKj1I;
import Or.PGzD6265;
import Or.XR9Xco;
import com.aa.util.EncryptionUtil;
import java.math.BigInteger;
import org.bouncycastle.crypto.Gyx10a;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements org.bouncycastle.crypto.LNd998w {
    public PGzD6265 eszJ2B0a;

    @Override // org.bouncycastle.crypto.LNd998w
    public int aXYSYCVY() {
        return (this.eszJ2B0a.aXYSYCVY().eszJ2B0a().n84TFkA9() + 7) / 8;
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public BigInteger eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        AliKj1I aliKj1I = (AliKj1I) jqavh;
        XR9Xco xR9XcoAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        if (!xR9XcoAXYSYCVY.equals(aliKj1I.aXYSYCVY())) {
            throw new IllegalStateException("ECDH public key has wrong domain parameters");
        }
        BigInteger bigIntegerELbhX59K = this.eszJ2B0a.eLbhX59K();
        p638us.HicDZW hicDZWEszJ2B0a = p638us.RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), aliKj1I.eLbhX59K());
        if (hicDZWEszJ2B0a.n84TFkA9()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECDH");
        }
        BigInteger bigIntegerELbhX59K2 = xR9XcoAXYSYCVY.eLbhX59K();
        if (!bigIntegerELbhX59K2.equals(p638us.LNd998w.aXYSYCVY)) {
            bigIntegerELbhX59K = xR9XcoAXYSYCVY.zDWsfFRp().multiply(bigIntegerELbhX59K).mod(xR9XcoAXYSYCVY.ivfTYNl());
            hicDZWEszJ2B0a = p638us.RFQ3AA8.rJCQt16(hicDZWEszJ2B0a, bigIntegerELbhX59K2);
        }
        p638us.HicDZW hicDZWETQUrp = hicDZWEszJ2B0a.eImdmIyv(bigIntegerELbhX59K).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
        }
        return hicDZWETQUrp.osx7Pl0E().oyaOvpOs();
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        PGzD6265 pGzD6265 = (PGzD6265) jqavh;
        this.eszJ2B0a = pGzD6265;
        Gyx10a.eszJ2B0a(HicDZW.aXYSYCVY(EncryptionUtil.ECDH, pGzD6265));
    }
}
