package Br;

import Or.AliKj1I;
import Or.DrXCNOo9;
import Or.PGzD6265;
import Or.XR9Xco;
import Or.ZnYtB8l;
import java.math.BigInteger;
import org.bouncycastle.crypto.Gyx10a;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements org.bouncycastle.crypto.LNd998w {
    public ZnYtB8l eszJ2B0a;

    @Override // org.bouncycastle.crypto.LNd998w
    public int aXYSYCVY() {
        return (this.eszJ2B0a.eLbhX59K().aXYSYCVY().eszJ2B0a().n84TFkA9() + 7) / 8;
    }

    public final p638us.HicDZW eLbhX59K(XR9Xco xR9Xco, PGzD6265 pGzD6265, PGzD6265 pGzD6266, AliKj1I aliKj1I, AliKj1I aliKj1I2, AliKj1I aliKj1I3) {
        BigInteger bigIntegerIvfTYNl = xR9Xco.ivfTYNl();
        int iBitLength = (bigIntegerIvfTYNl.bitLength() + 1) / 2;
        BigInteger bigIntegerShiftLeft = p638us.LNd998w.aXYSYCVY.shiftLeft(iBitLength);
        p638us.N1vNRFSd n1vNRFSdEszJ2B0a = xR9Xco.eszJ2B0a();
        p638us.HicDZW hicDZWEszJ2B0a = p638us.RFQ3AA8.eszJ2B0a(n1vNRFSdEszJ2B0a, aliKj1I.eLbhX59K());
        p638us.HicDZW hicDZWEszJ2B0a2 = p638us.RFQ3AA8.eszJ2B0a(n1vNRFSdEszJ2B0a, aliKj1I2.eLbhX59K());
        p638us.HicDZW hicDZWEszJ2B0a3 = p638us.RFQ3AA8.eszJ2B0a(n1vNRFSdEszJ2B0a, aliKj1I3.eLbhX59K());
        BigInteger bigIntegerMod = pGzD6265.eLbhX59K().multiply(hicDZWEszJ2B0a.osx7Pl0E().oyaOvpOs().mod(bigIntegerShiftLeft).setBit(iBitLength)).add(pGzD6266.eLbhX59K()).mod(bigIntegerIvfTYNl);
        BigInteger bit = hicDZWEszJ2B0a3.osx7Pl0E().oyaOvpOs().mod(bigIntegerShiftLeft).setBit(iBitLength);
        BigInteger bigIntegerMod2 = xR9Xco.eLbhX59K().multiply(bigIntegerMod).mod(bigIntegerIvfTYNl);
        return p638us.RFQ3AA8.jAM6dcNA(hicDZWEszJ2B0a2, bit.multiply(bigIntegerMod2).mod(bigIntegerIvfTYNl), hicDZWEszJ2B0a3, bigIntegerMod2);
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public BigInteger eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        if (U080F.zDWsfFRp("org.bouncycastle.ec.disable_mqv")) {
            throw new IllegalStateException("ECMQV explicitly disabled");
        }
        DrXCNOo9 drXCNOo9 = (DrXCNOo9) jqavh;
        PGzD6265 pGzD6265ELbhX59K = this.eszJ2B0a.eLbhX59K();
        XR9Xco xR9XcoAXYSYCVY = pGzD6265ELbhX59K.aXYSYCVY();
        if (!xR9XcoAXYSYCVY.equals(drXCNOo9.aXYSYCVY().aXYSYCVY())) {
            throw new IllegalStateException("ECMQV public key components have wrong domain parameters");
        }
        p638us.HicDZW hicDZWETQUrp = eLbhX59K(xR9XcoAXYSYCVY, pGzD6265ELbhX59K, this.eszJ2B0a.eszJ2B0a(), this.eszJ2B0a.aXYSYCVY(), drXCNOo9.aXYSYCVY(), drXCNOo9.eszJ2B0a()).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for MQV");
        }
        return hicDZWETQUrp.osx7Pl0E().oyaOvpOs();
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        ZnYtB8l znYtB8l = (ZnYtB8l) jqavh;
        this.eszJ2B0a = znYtB8l;
        Gyx10a.eszJ2B0a(HicDZW.aXYSYCVY("ECMQV", znYtB8l.eLbhX59K()));
    }
}
