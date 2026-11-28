package Es;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p754yr.AliKj1I;

/* JADX INFO: loaded from: classes5.dex */
public abstract class O5Z56VT6 {
    public static final byte[] eszJ2B0a = xt.XbU7b.eszJ2B0a("416E6F6E796D6F75732053656E64657220202020");

    public static byte[] eszJ2B0a(AliKj1I aliKj1I, MY3jR mY3jR) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        p754yr.Bv3FS bv3FS = (p754yr.Bv3FS) aliKj1I.zDWsfFRp();
        byte[] encoded = bv3FS.aXYSYCVY().getEncoded();
        byteArrayOutputStream.write(encoded, 1, encoded.length - 1);
        byteArrayOutputStream.write(aliKj1I.aXYSYCVY());
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(bv3FS.ivfTYNl());
        byteArrayOutputStream.write(bv3FS.osx7Pl0E());
        byteArrayOutputStream.write(eszJ2B0a);
        byteArrayOutputStream.write(mY3jR.eszJ2B0a(aliKj1I));
        return byteArrayOutputStream.toByteArray();
    }
}
