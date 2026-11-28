package Sr;

import Er.EY5bX;
import Or.AliKj1I;
import Or.B7egvu;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.TPlO3;
import Or.XR9Xco;
import java.math.BigInteger;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 implements QLaNltKD, p638us.LNd998w {
    public final RFQ3AA8 dUI84;
    public final LksRT6 oZ7qYn;
    public p638us.HicDZW q1ORKN;
    public XR9Xco qLLw0g;
    public final AAnYcst rjljd6i;
    public RkdvoZ uTIfLNK0;
    public byte[] uYRSwDm;
    public int zPJpxWz;

    public O5Z56VT6() {
        this(AXWzg4r.eszJ2B0a, new EY5bX());
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        osx7Pl0E();
        byte[] bArrOZ7qYn = oZ7qYn();
        BigInteger bigIntegerIvfTYNl = this.qLLw0g.ivfTYNl();
        BigInteger bigIntegerIvfTYNl2 = ivfTYNl(bigIntegerIvfTYNl, bArrOZ7qYn);
        BigInteger bigIntegerELbhX59K = ((PGzD6265) this.uTIfLNK0).eLbhX59K();
        p638us.GU39Hcg gU39HcgDUI84 = dUI84();
        while (true) {
            BigInteger bigIntegerAXYSYCVY = this.dUI84.aXYSYCVY();
            BigInteger bigIntegerMod = bigIntegerIvfTYNl2.add(gU39HcgDUI84.eszJ2B0a(this.qLLw0g.aXYSYCVY(), bigIntegerAXYSYCVY).eTQUrp().osx7Pl0E().oyaOvpOs()).mod(bigIntegerIvfTYNl);
            BigInteger bigInteger = p638us.LNd998w.eszJ2B0a;
            if (!bigIntegerMod.equals(bigInteger) && !bigIntegerMod.add(bigIntegerAXYSYCVY).equals(bigIntegerIvfTYNl)) {
                BigInteger bigIntegerMod2 = wt.AAnYcst.uTIfLNK0(bigIntegerIvfTYNl, bigIntegerELbhX59K.add(p638us.LNd998w.aXYSYCVY)).multiply(bigIntegerAXYSYCVY.subtract(bigIntegerMod.multiply(bigIntegerELbhX59K)).mod(bigIntegerIvfTYNl)).mod(bigIntegerIvfTYNl);
                if (!bigIntegerMod2.equals(bigInteger)) {
                    try {
                        try {
                            byte[] bArrAXYSYCVY = this.rjljd6i.aXYSYCVY(this.qLLw0g.ivfTYNl(), bigIntegerMod, bigIntegerMod2);
                            zPJpxWz();
                            return bArrAXYSYCVY;
                        } catch (Exception e10) {
                            throw new org.bouncycastle.crypto.Lx1jI("unable to encode signature: " + e10.getMessage(), e10);
                        }
                    } catch (Throwable th2) {
                        zPJpxWz();
                        throw th2;
                    }
                }
            }
        }
    }

    public p638us.GU39Hcg dUI84() {
        return new p638us.Lx1jI();
    }

    public final void eLbhX59K(LksRT6 lksRT6, p638us.XbU7b xbU7b) {
        byte[] bArrIvfTYNl = xbU7b.ivfTYNl();
        lksRT6.update(bArrIvfTYNl, 0, bArrIvfTYNl.length);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        osx7Pl0E();
        try {
            BigInteger[] bigIntegerArrEszJ2B0a = this.rjljd6i.eszJ2B0a(this.qLLw0g.ivfTYNl(), bArr);
            return qLLw0g(bigIntegerArrEszJ2B0a[0], bigIntegerArrEszJ2B0a[1]);
        } catch (Exception unused) {
            return false;
        } finally {
            zPJpxWz();
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArrAXYSYCVY;
        p638us.HicDZW hicDZWELbhX59K;
        if (jqavh instanceof B7egvu) {
            B7egvu b7egvu = (B7egvu) jqavh;
            org.bouncycastle.crypto.JQAVH jqavhAXYSYCVY = b7egvu.aXYSYCVY();
            byte[] bArrEszJ2B0a = b7egvu.eszJ2B0a();
            if (bArrEszJ2B0a.length >= 8192) {
                throw new IllegalArgumentException("SM2 user ID must be less than 2^13 bits long");
            }
            bArrAXYSYCVY = bArrEszJ2B0a;
            jqavh = jqavhAXYSYCVY;
        } else {
            bArrAXYSYCVY = xt.XbU7b.aXYSYCVY("31323334353637383132333435363738");
        }
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                RkdvoZ rkdvoZ = (RkdvoZ) tPlO3.eszJ2B0a();
                this.uTIfLNK0 = rkdvoZ;
                XR9Xco xR9XcoAXYSYCVY = rkdvoZ.aXYSYCVY();
                this.qLLw0g = xR9XcoAXYSYCVY;
                this.dUI84.eszJ2B0a(xR9XcoAXYSYCVY.ivfTYNl(), tPlO3.aXYSYCVY());
            } else {
                RkdvoZ rkdvoZ2 = (RkdvoZ) jqavh;
                this.uTIfLNK0 = rkdvoZ2;
                XR9Xco xR9XcoAXYSYCVY2 = rkdvoZ2.aXYSYCVY();
                this.qLLw0g = xR9XcoAXYSYCVY2;
                this.dUI84.eszJ2B0a(xR9XcoAXYSYCVY2.ivfTYNl(), org.bouncycastle.crypto.Gyx10a.zDWsfFRp());
            }
            BigInteger bigIntegerELbhX59K = ((PGzD6265) this.uTIfLNK0).eLbhX59K();
            BigInteger bigIntegerSubtract = this.qLLw0g.ivfTYNl().subtract(wt.AAnYcst.aXYSYCVY);
            if (bigIntegerELbhX59K.compareTo(p638us.LNd998w.aXYSYCVY) < 0 || bigIntegerELbhX59K.compareTo(bigIntegerSubtract) >= 0) {
                throw new IllegalArgumentException("SM2 private key out of range");
            }
            hicDZWELbhX59K = dUI84().eszJ2B0a(this.qLLw0g.aXYSYCVY(), bigIntegerELbhX59K).eTQUrp();
        } else {
            RkdvoZ rkdvoZ3 = (RkdvoZ) jqavh;
            this.uTIfLNK0 = rkdvoZ3;
            this.qLLw0g = rkdvoZ3.aXYSYCVY();
            hicDZWELbhX59K = ((AliKj1I) this.uTIfLNK0).eLbhX59K();
        }
        this.q1ORKN = hicDZWELbhX59K;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("ECNR", this.uTIfLNK0, z10));
        this.oZ7qYn.reset();
        this.uYRSwDm = rjljd6i(bArrAXYSYCVY);
        this.zPJpxWz = 1;
    }

    public BigInteger ivfTYNl(BigInteger bigInteger, byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public final byte[] oZ7qYn() {
        byte[] bArr = new byte[this.oZ7qYn.getDigestSize()];
        this.oZ7qYn.doFinal(bArr, 0);
        return bArr;
    }

    public final void osx7Pl0E() {
        int i10 = this.zPJpxWz;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("SM2Signer needs to be initialized");
            }
        } else {
            LksRT6 lksRT6 = this.oZ7qYn;
            byte[] bArr = this.uYRSwDm;
            lksRT6.update(bArr, 0, bArr.length);
            this.zPJpxWz = 2;
        }
    }

    public final boolean qLLw0g(BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerIvfTYNl = this.qLLw0g.ivfTYNl();
        BigInteger bigInteger3 = p638us.LNd998w.aXYSYCVY;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(bigIntegerIvfTYNl) >= 0 || bigInteger2.compareTo(bigInteger3) < 0 || bigInteger2.compareTo(bigIntegerIvfTYNl) >= 0) {
            return false;
        }
        BigInteger bigIntegerIvfTYNl2 = ivfTYNl(bigIntegerIvfTYNl, oZ7qYn());
        BigInteger bigIntegerMod = bigInteger.add(bigInteger2).mod(bigIntegerIvfTYNl);
        if (bigIntegerMod.equals(p638us.LNd998w.eszJ2B0a)) {
            return false;
        }
        p638us.HicDZW hicDZWETQUrp = p638us.RFQ3AA8.jAM6dcNA(this.qLLw0g.aXYSYCVY(), bigInteger2, ((AliKj1I) this.uTIfLNK0).eLbhX59K(), bigIntegerMod).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            return false;
        }
        return bigIntegerIvfTYNl2.add(hicDZWETQUrp.osx7Pl0E().oyaOvpOs()).mod(bigIntegerIvfTYNl).equals(bigInteger);
    }

    public final byte[] rjljd6i(byte[] bArr) {
        zDWsfFRp(this.oZ7qYn, bArr);
        eLbhX59K(this.oZ7qYn, this.qLLw0g.eszJ2B0a().yxejkub());
        eLbhX59K(this.oZ7qYn, this.qLLw0g.eszJ2B0a().mTWLV());
        eLbhX59K(this.oZ7qYn, this.qLLw0g.aXYSYCVY().osx7Pl0E());
        eLbhX59K(this.oZ7qYn, this.qLLw0g.aXYSYCVY().dUI84());
        eLbhX59K(this.oZ7qYn, this.q1ORKN.osx7Pl0E());
        eLbhX59K(this.oZ7qYn, this.q1ORKN.dUI84());
        return oZ7qYn();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        osx7Pl0E();
        this.oZ7qYn.update(b10);
    }

    public final void zDWsfFRp(LksRT6 lksRT6, byte[] bArr) {
        int length = bArr.length * 8;
        lksRT6.update((byte) (length >>> 8));
        lksRT6.update((byte) length);
        lksRT6.update(bArr, 0, bArr.length);
    }

    public void zPJpxWz() {
        int i10 = this.zPJpxWz;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("SM2Signer needs to be initialized");
            }
            this.oZ7qYn.reset();
            this.zPJpxWz = 1;
        }
    }

    public O5Z56VT6(AAnYcst aAnYcst, LksRT6 lksRT6) {
        this.dUI84 = new NUIvmoc();
        this.zPJpxWz = 0;
        this.rjljd6i = aAnYcst;
        this.oZ7qYn = lksRT6;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        osx7Pl0E();
        this.oZ7qYn.update(bArr, i10, i11);
    }

    public O5Z56VT6(LksRT6 lksRT6) {
        this(AXWzg4r.eszJ2B0a, lksRT6);
    }
}
