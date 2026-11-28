package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends org.bouncycastle.crypto.ItX6BnZf {
    public JQAVH eLbhX59K;

    public XbU7b(SecureRandom secureRandom, JQAVH jqavh) {
        super(secureRandom, zDWsfFRp(jqavh));
        this.eLbhX59K = jqavh;
    }

    public static int zDWsfFRp(JQAVH jqavh) {
        return jqavh.zDWsfFRp() != 0 ? jqavh.zDWsfFRp() : jqavh.osx7Pl0E().bitLength();
    }

    public JQAVH eLbhX59K() {
        return this.eLbhX59K;
    }
}
