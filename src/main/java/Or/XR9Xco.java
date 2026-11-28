package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco implements p638us.LNd998w {
    public final p638us.N1vNRFSd dUI84;
    public final byte[] oZ7qYn;
    public BigInteger q1ORKN;
    public final BigInteger qLLw0g;
    public final p638us.HicDZW rjljd6i;
    public final BigInteger zPJpxWz;

    public XR9Xco(p638us.N1vNRFSd n1vNRFSd, p638us.HicDZW hicDZW, BigInteger bigInteger) {
        this(n1vNRFSd, hicDZW, bigInteger, p638us.LNd998w.aXYSYCVY, null);
    }

    public static p638us.HicDZW oZ7qYn(p638us.N1vNRFSd n1vNRFSd, p638us.HicDZW hicDZW) {
        if (hicDZW == null) {
            throw new NullPointerException("Point cannot be null");
        }
        p638us.HicDZW hicDZWETQUrp = p638us.RFQ3AA8.qLLw0g(n1vNRFSd, hicDZW).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            throw new IllegalArgumentException("Point at infinity");
        }
        if (hicDZWETQUrp.sMxPLer()) {
            return hicDZWETQUrp;
        }
        throw new IllegalArgumentException("Point not on curve");
    }

    public p638us.HicDZW aXYSYCVY() {
        return this.rjljd6i;
    }

    public BigInteger dUI84(BigInteger bigInteger) {
        if (bigInteger == null) {
            throw new NullPointerException("Scalar cannot be null");
        }
        if (bigInteger.compareTo(p638us.LNd998w.aXYSYCVY) < 0 || bigInteger.compareTo(ivfTYNl()) >= 0) {
            throw new IllegalArgumentException("Scalar is not in the interval [1, n - 1]");
        }
        return bigInteger;
    }

    public BigInteger eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return this.dUI84.uTIfLNK0(xR9Xco.dUI84) && this.rjljd6i.ivfTYNl(xR9Xco.rjljd6i) && this.zPJpxWz.equals(xR9Xco.zPJpxWz);
    }

    public p638us.N1vNRFSd eszJ2B0a() {
        return this.dUI84;
    }

    public int hashCode() {
        return ((((this.dUI84.hashCode() ^ 1028) * 257) ^ this.rjljd6i.hashCode()) * 257) ^ this.zPJpxWz.hashCode();
    }

    public BigInteger ivfTYNl() {
        return this.zPJpxWz;
    }

    public byte[] osx7Pl0E() {
        return wt.MY3jR.oZ7qYn(this.oZ7qYn);
    }

    public p638us.HicDZW rjljd6i(p638us.HicDZW hicDZW) {
        return oZ7qYn(eszJ2B0a(), hicDZW);
    }

    public synchronized BigInteger zDWsfFRp() {
        try {
            if (this.q1ORKN == null) {
                this.q1ORKN = wt.AAnYcst.uYRSwDm(this.zPJpxWz, this.qLLw0g);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.q1ORKN;
    }

    public XR9Xco(p638us.N1vNRFSd n1vNRFSd, p638us.HicDZW hicDZW, BigInteger bigInteger, BigInteger bigInteger2) {
        this(n1vNRFSd, hicDZW, bigInteger, bigInteger2, null);
    }

    public XR9Xco(p638us.N1vNRFSd n1vNRFSd, p638us.HicDZW hicDZW, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.q1ORKN = null;
        if (n1vNRFSd == null) {
            throw new NullPointerException("curve");
        }
        if (bigInteger == null) {
            throw new NullPointerException("n");
        }
        this.dUI84 = n1vNRFSd;
        this.rjljd6i = oZ7qYn(n1vNRFSd, hicDZW);
        this.zPJpxWz = bigInteger;
        this.qLLw0g = bigInteger2;
        this.oZ7qYn = wt.MY3jR.oZ7qYn(bArr);
    }

    public XR9Xco(p725xr.GU39Hcg gU39Hcg) {
        this(gU39Hcg.zDWsfFRp(), gU39Hcg.ivfTYNl(), gU39Hcg.q1ORKN(), gU39Hcg.dUI84(), gU39Hcg.yxejkub());
    }
}
