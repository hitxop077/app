package p164fa;

import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public Cipher aXYSYCVY;
    public SecretKeySpec eszJ2B0a;

    public final void aXYSYCVY(String str) throws Exception {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                this.eszJ2B0a = new SecretKeySpec(RFQ3AA8.eLbhX59K(str), Constants.ALGTHM_TYPE_AES);
                Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
                this.aXYSYCVY = cipher;
                if (cipher != null) {
                    cipher.init(2, this.eszJ2B0a, new IvParameterSpec(new byte[16]));
                }
            } catch (NoSuchAlgorithmException unused) {
                throw new Exception("Invalid Java Version");
            } catch (NoSuchPaddingException unused2) {
                throw new Exception("Invalid Key");
            } catch (Exception e10) {
                throw e10;
            }
        }
    }

    public final String eLbhX59K(String message, String str) {
        byte[] bArrDoFinal;
        Intrinsics.checkNotNullParameter(message, "message");
        if (str != null) {
            try {
                if (str.length() != 0) {
                    zDWsfFRp(str);
                    Cipher cipher = this.aXYSYCVY;
                    if (cipher != null) {
                        byte[] bytes = message.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        bArrDoFinal = cipher.doFinal(bytes);
                    } else {
                        bArrDoFinal = null;
                    }
                    String strAXYSYCVY = RFQ3AA8.aXYSYCVY(bArrDoFinal);
                    Intrinsics.checkNotNull(strAXYSYCVY);
                    return strAXYSYCVY;
                }
            } catch (BadPaddingException | Exception unused) {
            }
        }
        return "";
    }

    public final String eszJ2B0a(String str, String str2) {
        if (str2 != null) {
            try {
                if (str2.length() != 0) {
                    aXYSYCVY(str2);
                    Cipher cipher = this.aXYSYCVY;
                    byte[] bArrDoFinal = cipher != null ? cipher.doFinal(RFQ3AA8.eLbhX59K(str)) : null;
                    Intrinsics.checkNotNull(bArrDoFinal);
                    return new String(bArrDoFinal, Charsets.UTF_8);
                }
            } catch (BadPaddingException | Exception unused) {
            }
        }
        return "";
    }

    public final void zDWsfFRp(String str) throws Exception {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    return;
                }
                this.eszJ2B0a = new SecretKeySpec(RFQ3AA8.eLbhX59K(str), Constants.ALGTHM_TYPE_AES);
                Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
                this.aXYSYCVY = cipher;
                if (cipher != null) {
                    cipher.init(1, this.eszJ2B0a, new IvParameterSpec(new byte[16]));
                }
            } catch (NoSuchMethodError e10) {
                throw e10;
            } catch (InvalidAlgorithmParameterException unused) {
                Cipher cipher2 = this.aXYSYCVY;
                if (cipher2 != null) {
                    cipher2.init(1, this.eszJ2B0a, new IvParameterSpec(new byte[12]));
                }
            } catch (NoSuchAlgorithmException unused2) {
                throw new NoSuchAlgorithmException("Invalid Java Version");
            } catch (NoSuchPaddingException unused3) {
                throw new NoSuchPaddingException("Invalid Key");
            } catch (Exception e11) {
                throw e11;
            }
        }
    }
}
