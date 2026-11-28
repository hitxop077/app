package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class TPlO3 implements org.bouncycastle.crypto.JQAVH {
    public SecureRandom njNibPNp;
    public org.bouncycastle.crypto.JQAVH vo5p9AUA;

    public TPlO3(org.bouncycastle.crypto.JQAVH jqavh, SecureRandom secureRandom) {
        this.njNibPNp = org.bouncycastle.crypto.Gyx10a.ivfTYNl(secureRandom);
        this.vo5p9AUA = jqavh;
    }

    public SecureRandom aXYSYCVY() {
        return this.njNibPNp;
    }

    public org.bouncycastle.crypto.JQAVH eszJ2B0a() {
        return this.vo5p9AUA;
    }
}
