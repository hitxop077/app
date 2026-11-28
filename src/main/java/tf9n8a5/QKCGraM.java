package tf9n8a5;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QKCGraM {
    public static String eszJ2B0a(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            return p164fa.AAnYcst.eLbhX59K(str2, p164fa.AAnYcst.osx7Pl0E(str));
        } catch (Exception e10) {
            if (e10 instanceof NoSuchAlgorithmException) {
                throw new NoSuchAlgorithmException(e10);
            }
            if (e10 instanceof NoSuchPaddingException) {
                throw new NoSuchPaddingException(e10.getMessage());
            }
            if (e10 instanceof UnsupportedOperationException) {
                throw new UnsupportedOperationException(e10);
            }
            if (e10 instanceof InvalidKeyException) {
                throw new InvalidKeyException(e10);
            }
            if (e10 instanceof IllegalStateException) {
                throw new IllegalStateException(e10);
            }
            if (e10 instanceof IllegalBlockSizeException) {
                throw new IllegalBlockSizeException(e10.getMessage());
            }
            if (e10 instanceof BadPaddingException) {
                throw new BadPaddingException(e10.getMessage());
            }
            if (e10 instanceof AEADBadTagException) {
                throw new AEADBadTagException(e10.getMessage());
            }
            return "";
        }
    }
}
