package p335ks;

import javax.crypto.SecretKey;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements SecretKey {
    private final org.bouncycastle.crypto.GU39Hcg converter;
    private final char[] password;

    public GU39Hcg(char[] cArr, org.bouncycastle.crypto.GU39Hcg gU39Hcg) {
        this.password = MY3jR.zPJpxWz(cArr);
        this.converter = gU39Hcg;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    @Override // java.security.Key
    public String getFormat() {
        return this.converter.getType();
    }

    public char[] getPassword() {
        return this.password;
    }
}
