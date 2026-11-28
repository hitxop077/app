package p428ns;

import Or.JQAVH;
import Or.VVpVRy;
import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends DHParameterSpec {
    public final int gmzPK;
    public final BigInteger njNibPNp;
    public final BigInteger vo5p9AUA;
    public VVpVRy zYD7SXW6;

    public AAnYcst(JQAVH jqavh) {
        this(jqavh.osx7Pl0E(), jqavh.dUI84(), jqavh.aXYSYCVY(), jqavh.eLbhX59K(), jqavh.ivfTYNl(), jqavh.zDWsfFRp());
        this.zYD7SXW6 = jqavh.oZ7qYn();
    }

    public BigInteger aXYSYCVY() {
        return this.njNibPNp;
    }

    public JQAVH eszJ2B0a() {
        return new JQAVH(getP(), getG(), this.njNibPNp, this.gmzPK, getL(), this.vo5p9AUA, this.zYD7SXW6);
    }

    public AAnYcst(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10) {
        this(bigInteger, bigInteger2, bigInteger3, bigInteger4, 0, i10);
    }

    public AAnYcst(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, int i10, int i11) {
        super(bigInteger, bigInteger3, i11);
        this.njNibPNp = bigInteger2;
        this.vo5p9AUA = bigInteger4;
        this.gmzPK = i10;
    }
}
