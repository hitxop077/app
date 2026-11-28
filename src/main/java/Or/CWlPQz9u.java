package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class CWlPQz9u implements org.bouncycastle.crypto.JQAVH {
    public BigInteger gmzPK;
    public BigInteger njNibPNp;
    public BigInteger vo5p9AUA;
    public Kuh1mAB7 zYD7SXW6;

    public CWlPQz9u(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.njNibPNp = bigInteger;
        this.vo5p9AUA = bigInteger2;
        this.gmzPK = bigInteger3;
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp;
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CWlPQz9u)) {
            return false;
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
        return cWlPQz9u.aXYSYCVY().equals(this.njNibPNp) && cWlPQz9u.eLbhX59K().equals(this.vo5p9AUA) && cWlPQz9u.eszJ2B0a().equals(this.gmzPK);
    }

    public BigInteger eszJ2B0a() {
        return this.gmzPK;
    }

    public int hashCode() {
        return (this.njNibPNp.hashCode() ^ this.vo5p9AUA.hashCode()) ^ this.gmzPK.hashCode();
    }

    public CWlPQz9u(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Kuh1mAB7 kuh1mAB7) {
        this.gmzPK = bigInteger3;
        this.njNibPNp = bigInteger;
        this.vo5p9AUA = bigInteger2;
        this.zYD7SXW6 = kuh1mAB7;
    }
}
