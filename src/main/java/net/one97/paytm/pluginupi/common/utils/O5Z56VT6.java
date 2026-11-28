package net.one97.paytm.pluginupi.common.utils;

import android.util.Base64;
import android.util.Pair;
import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class O5Z56VT6 {
    public static byte[] aXYSYCVY(String str) {
        try {
            return Base64.decode(str, 2);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public static Pair eLbhX59K() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return new Pair(bArr, Base64.encodeToString(bArr, 2));
    }

    public static byte[] eszJ2B0a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr3));
        return cipher.doFinal(bArr);
    }

    public static byte[] zDWsfFRp(String str, String str2) {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArrDecode);
            return messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e10) {
            ZKBAd.ivfTYNl(e10);
            return null;
        }
    }
}
