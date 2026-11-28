package p335ks;

import javax.crypto.SecretKey;
import org.bouncycastle.crypto.RNKsLmd;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements SecretKey {
    private final char[] password;
    private final boolean useWrongZeroLengthConversion;

    public HicDZW(char[] cArr) {
        this(cArr, false);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "PKCS12";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return (this.useWrongZeroLengthConversion && this.password.length == 0) ? new byte[2] : RNKsLmd.PKCS12PasswordToBytes(this.password);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS12";
    }

    public char[] getPassword() {
        return this.password;
    }

    public HicDZW(char[] cArr, boolean z10) {
        cArr = cArr == null ? new char[0] : cArr;
        char[] cArr2 = new char[cArr.length];
        this.password = cArr2;
        this.useWrongZeroLengthConversion = z10;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }
}
