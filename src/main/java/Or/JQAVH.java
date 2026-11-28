package Or;

import easypay.manager.Constants;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH implements org.bouncycastle.crypto.JQAVH {
    public int fdmP9GD;
    public BigInteger gmzPK;
    public BigInteger njNibPNp;
    public BigInteger vo5p9AUA;
    public VVpVRy vskcqLTQ;
    public int xINpNt2d;
    public BigInteger zYD7SXW6;

    public JQAVH(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public static int eszJ2B0a(int i10) {
        return (i10 != 0 && i10 < 160) ? i10 : Constants.ACTION_NB_PREVIOUS_BTN_CLICKED;
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp;
    }

    public BigInteger dUI84() {
        return this.gmzPK;
    }

    public BigInteger eLbhX59K() {
        return this.zYD7SXW6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        if (dUI84() != null) {
            if (!dUI84().equals(jqavh.dUI84())) {
                return false;
            }
        } else if (jqavh.dUI84() != null) {
            return false;
        }
        return jqavh.osx7Pl0E().equals(this.vo5p9AUA) && jqavh.aXYSYCVY().equals(this.njNibPNp);
    }

    public int hashCode() {
        return (osx7Pl0E().hashCode() ^ aXYSYCVY().hashCode()) ^ (dUI84() != null ? dUI84().hashCode() : 0);
    }

    public int ivfTYNl() {
        return this.xINpNt2d;
    }

    public VVpVRy oZ7qYn() {
        return this.vskcqLTQ;
    }

    public BigInteger osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public int zDWsfFRp() {
        return this.fdmP9GD;
    }

    public JQAVH(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, eszJ2B0a(i10), i10, null, null);
    }

    public JQAVH(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, int i11, BigInteger bigInteger4, VVpVRy vVpVRy) {
        if (i11 != 0) {
            if (i11 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i11 < i10) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i10 > bigInteger.bitLength() && !wt.U080F.zDWsfFRp("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.njNibPNp = bigInteger2;
        this.vo5p9AUA = bigInteger;
        this.gmzPK = bigInteger3;
        this.xINpNt2d = i10;
        this.fdmP9GD = i11;
        this.zYD7SXW6 = bigInteger4;
        this.vskcqLTQ = vVpVRy;
    }

    public JQAVH(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, VVpVRy vVpVRy) {
        this(bigInteger, bigInteger2, bigInteger3, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, 0, bigInteger4, vVpVRy);
    }
}
