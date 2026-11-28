package p577ss;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import p638us.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements AlgorithmParameterSpec {
    public HicDZW gmzPK;
    public p638us.N1vNRFSd njNibPNp;
    public byte[] vo5p9AUA;
    public BigInteger xINpNt2d;
    public BigInteger zYD7SXW6;

    public N1vNRFSd(p638us.N1vNRFSd n1vNRFSd, HicDZW hicDZW, BigInteger bigInteger) {
        this.njNibPNp = n1vNRFSd;
        this.gmzPK = hicDZW.eTQUrp();
        this.zYD7SXW6 = bigInteger;
        this.xINpNt2d = BigInteger.valueOf(1L);
        this.vo5p9AUA = null;
    }

    public HicDZW aXYSYCVY() {
        return this.gmzPK;
    }

    public BigInteger eLbhX59K() {
        return this.xINpNt2d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return eszJ2B0a().uTIfLNK0(n1vNRFSd.eszJ2B0a()) && aXYSYCVY().ivfTYNl(n1vNRFSd.aXYSYCVY());
    }

    public p638us.N1vNRFSd eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        return eszJ2B0a().hashCode() ^ aXYSYCVY().hashCode();
    }

    public byte[] ivfTYNl() {
        return this.vo5p9AUA;
    }

    public BigInteger zDWsfFRp() {
        return this.zYD7SXW6;
    }

    public N1vNRFSd(p638us.N1vNRFSd n1vNRFSd, HicDZW hicDZW, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.njNibPNp = n1vNRFSd;
        this.gmzPK = hicDZW.eTQUrp();
        this.zYD7SXW6 = bigInteger;
        this.xINpNt2d = bigInteger2;
        this.vo5p9AUA = bArr;
    }
}
