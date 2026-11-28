package Br;

import Or.AliKj1I;
import Or.CuakH3s9;
import Or.PGzD6265;
import Or.XR9Xco;
import java.math.BigInteger;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public PGzD6265 aXYSYCVY;
    public BigInteger eLbhX59K;
    public final LksRT6 eszJ2B0a;

    public W7Cnq5(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    public void aXYSYCVY(org.bouncycastle.crypto.JQAVH jqavh) {
        CuakH3s9 cuakH3s9 = (CuakH3s9) jqavh;
        this.aXYSYCVY = (PGzD6265) cuakH3s9.eszJ2B0a();
        this.eLbhX59K = new BigInteger(1, wt.MY3jR.sVizei(cuakH3s9.aXYSYCVY()));
        Gyx10a.eszJ2B0a(HicDZW.aXYSYCVY("ECVKO", this.aXYSYCVY));
    }

    public byte[] eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        AliKj1I aliKj1I = (AliKj1I) jqavh;
        XR9Xco xR9XcoAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
        if (!xR9XcoAXYSYCVY.equals(aliKj1I.aXYSYCVY())) {
            throw new IllegalStateException("ECVKO public key has wrong domain parameters");
        }
        BigInteger bigIntegerMod = xR9XcoAXYSYCVY.eLbhX59K().multiply(this.eLbhX59K).multiply(this.aXYSYCVY.eLbhX59K()).mod(xR9XcoAXYSYCVY.ivfTYNl());
        p638us.HicDZW hicDZWEszJ2B0a = p638us.RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), aliKj1I.eLbhX59K());
        if (hicDZWEszJ2B0a.n84TFkA9()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECVKO");
        }
        p638us.HicDZW hicDZWETQUrp = hicDZWEszJ2B0a.eImdmIyv(bigIntegerMod).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECVKO");
        }
        byte[] bArrQ1ORKN = hicDZWETQUrp.q1ORKN(false);
        int length = bArrQ1ORKN.length;
        int i10 = length / 2;
        int i11 = i10 * 2;
        int i12 = length - i11;
        wt.MY3jR.m7KrVcu(bArrQ1ORKN, i12, i10);
        wt.MY3jR.m7KrVcu(bArrQ1ORKN, length - i10, i10);
        byte[] bArr = new byte[this.eszJ2B0a.getDigestSize()];
        this.eszJ2B0a.update(bArrQ1ORKN, i12, i11);
        this.eszJ2B0a.doFinal(bArr, 0);
        return bArr;
    }
}
