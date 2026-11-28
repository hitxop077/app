package p428ns;

import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa implements SecretKey {
    private String algorithm;

    public SFMiYa(String str) {
        this.algorithm = str;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return null;
    }
}
