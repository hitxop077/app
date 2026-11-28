package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class UjGBKKw implements org.bouncycastle.crypto.JQAVH {
    public int gmzPK;
    public BigInteger njNibPNp;
    public BigInteger vo5p9AUA;

    public UjGBKKw(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public int aXYSYCVY() {
        return this.gmzPK;
    }

    public BigInteger eLbhX59K() {
        return this.vo5p9AUA;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UjGBKKw)) {
            return false;
        }
        UjGBKKw ujGBKKw = (UjGBKKw) obj;
        return ujGBKKw.eLbhX59K().equals(this.vo5p9AUA) && ujGBKKw.eszJ2B0a().equals(this.njNibPNp) && ujGBKKw.aXYSYCVY() == this.gmzPK;
    }

    public BigInteger eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return (eLbhX59K().hashCode() ^ eszJ2B0a().hashCode()) + this.gmzPK;
    }

    public UjGBKKw(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        this.njNibPNp = bigInteger2;
        this.vo5p9AUA = bigInteger;
        this.gmzPK = i10;
    }
}
