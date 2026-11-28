package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a implements org.bouncycastle.crypto.JQAVH {
    public BigInteger gmzPK;
    public BigInteger njNibPNp;
    public BigInteger vo5p9AUA;
    public AXWzg4r zYD7SXW6;

    public Gyx10a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.njNibPNp = bigInteger3;
        this.gmzPK = bigInteger;
        this.vo5p9AUA = bigInteger2;
    }

    public BigInteger aXYSYCVY() {
        return this.gmzPK;
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return gyx10a.aXYSYCVY().equals(this.gmzPK) && gyx10a.eLbhX59K().equals(this.vo5p9AUA) && gyx10a.eszJ2B0a().equals(this.njNibPNp);
    }

    public BigInteger eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return (aXYSYCVY().hashCode() ^ eLbhX59K().hashCode()) ^ eszJ2B0a().hashCode();
    }

    public AXWzg4r zDWsfFRp() {
        return this.zYD7SXW6;
    }

    public Gyx10a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, AXWzg4r aXWzg4r) {
        this.njNibPNp = bigInteger3;
        this.gmzPK = bigInteger;
        this.vo5p9AUA = bigInteger2;
        this.zYD7SXW6 = aXWzg4r;
    }
}
