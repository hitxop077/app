package p428ns;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends EncodedKeySpec {
    public final String eszJ2B0a;

    public JQAVH(byte[] bArr) {
        String str;
        super(bArr);
        byte b10 = bArr[0];
        if (b10 == 48) {
            str = "ASN.1";
        } else {
            if (b10 != 111) {
                throw new IllegalArgumentException("unknown byte encoding");
            }
            str = "OpenSSH";
        }
        this.eszJ2B0a = str;
    }

    @Override // java.security.spec.EncodedKeySpec
    public String getFormat() {
        return this.eszJ2B0a;
    }
}
