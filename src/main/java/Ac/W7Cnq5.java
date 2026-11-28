package Ac;

import android.util.Base64;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class W7Cnq5 {
    public static String eszJ2B0a(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(p497q7.Lx1jI.znIff(str));
        SecretKeySpec secretKeySpec = new SecretKeySpec(p497q7.Lx1jI.znIff(str2), Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(Constants.ALGTHM_CBC_PAD_AES);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(Base64.decode(str3, 0)));
    }
}
