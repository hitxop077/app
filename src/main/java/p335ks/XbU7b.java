package p335ks;

import javax.crypto.SecretKey;
import org.bouncycastle.crypto.GU39Hcg;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements SecretKey {
    private final GU39Hcg converter;
    private final char[] password;

    public XbU7b(char[] cArr, GU39Hcg gU39Hcg) {
        char[] cArr2 = new char[cArr.length];
        this.password = cArr2;
        this.converter = gU39Hcg;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF1";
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
