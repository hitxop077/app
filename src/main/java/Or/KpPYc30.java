package Or;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class KpPYc30 extends org.bouncycastle.crypto.ItX6BnZf {
    public BigInteger eLbhX59K;
    public int zDWsfFRp;

    public KpPYc30(BigInteger bigInteger, SecureRandom secureRandom, int i10, int i11) {
        super(secureRandom, i10);
        if (i10 < 12) {
            throw new IllegalArgumentException("key strength too small");
        }
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("public exponent cannot be even");
        }
        this.eLbhX59K = bigInteger;
        this.zDWsfFRp = i11;
    }

    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public BigInteger zDWsfFRp() {
        return this.eLbhX59K;
    }
}
