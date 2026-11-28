package p164fa;

import android.util.Base64;
import easypay.manager.Constants;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY(String plainText, String iKey, String iIv) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(iKey, "iKey");
        Intrinsics.checkNotNullParameter(iIv, "iIv");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = iKey.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Charset charsetForName2 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        byte[] bytes2 = iIv.getBytes(charsetForName2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        Cipher cipher = Cipher.getInstance(NativeInteractor.INSTANCE.aesTransForm());
        cipher.init(1, new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES), new IvParameterSpec(bytes2));
        Charset charsetForName3 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName3, "forName(...)");
        byte[] bytes3 = plainText.getBytes(charsetForName3);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        String strAXYSYCVY = RFQ3AA8.aXYSYCVY(cipher.doFinal(bytes3));
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "HextoString(...)");
        return strAXYSYCVY;
    }

    public static String eLbhX59K(String plainText, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, publicKey);
        byte[] bytes = plainText.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strAXYSYCVY = RFQ3AA8.aXYSYCVY(cipher.doFinal(bytes));
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "HextoString(...)");
        return strAXYSYCVY;
    }

    public static String eszJ2B0a() throws NoSuchAlgorithmException {
        SecureRandom secureRandom = new SecureRandom();
        KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
        keyGenerator.init(128, secureRandom);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        LogUtil logUtil = LogUtil.INSTANCE;
        secretKeyGenerateKey.toString();
        logUtil.getClass();
        secretKeyGenerateKey.getEncoded().toString();
        Intrinsics.checkNotNullExpressionValue(RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded()), "asHex(...)");
        String strZDWsfFRp = RFQ3AA8.zDWsfFRp(secretKeyGenerateKey.getEncoded());
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "asHex(...)");
        return strZDWsfFRp;
    }

    public static String ivfTYNl(String plainText, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Cipher cipher = Cipher.getInstance(NativeInteractor.INSTANCE.rSATransForm());
        cipher.init(1, publicKey);
        byte[] bytes = plainText.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strAXYSYCVY = RFQ3AA8.aXYSYCVY(cipher.doFinal(bytes));
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "HextoString(...)");
        return strAXYSYCVY;
    }

    public static PublicKey osx7Pl0E(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (InvalidKeySpecException | Exception unused) {
            return null;
        }
    }

    public static PrivateKey zDWsfFRp(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
        } catch (InvalidKeySpecException | Exception unused) {
            return null;
        }
    }
}
