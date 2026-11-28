package C6;

import android.util.Base64;
import easypay.manager.Constants;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: C6.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.eLbhX59K();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: C6.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.rjljd6i();
        }
    });
    public static final int zDWsfFRp = 8;

    public static final String eLbhX59K() {
        byte[] bArrDecode = Base64.decode("QUVTL0NCQy9QS0NTNVBhZGRpbmc", 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    public static final String rjljd6i() {
        byte[] bArrDecode = Base64.decode("UEJLREYyV2l0aEhtYWNTSEEx", 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new String(bArrDecode, Charsets.UTF_8);
    }

    public final byte[] dUI84() {
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(oZ7qYn());
            Intrinsics.checkNotNullExpressionValue(secretKeyFactory, "getInstance(...)");
            char[] charArray = "sampleText".toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            byte[] bytes = "exampleSalt".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] encoded = secretKeyFactory.generateSecret(new PBEKeySpec(charArray, bytes, 10, 128)).getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
            return encoded;
        } catch (NoSuchAlgorithmException e10) {
            e10.getMessage();
            return new byte[0];
        } catch (InvalidKeySpecException e11) {
            e11.getMessage();
            return new byte[0];
        }
    }

    public final String ivfTYNl(String textToEncrypt) {
        Intrinsics.checkNotNullParameter(textToEncrypt, "textToEncrypt");
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(dUI84(), Constants.ALGTHM_TYPE_AES);
            Cipher cipher = Cipher.getInstance(osx7Pl0E());
            Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = "A1232B23X834Z8F2".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bytes));
            byte[] bytes2 = textToEncrypt.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return Base64.encodeToString(bArrDoFinal, 0);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.eLbhX59K("PreferenceCrypto.encrypt: Empty key or invalid key - " + e10.getMessage());
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final String oZ7qYn() {
        return (String) eLbhX59K.getValue();
    }

    public final String osx7Pl0E() {
        return (String) aXYSYCVY.getValue();
    }

    public final String zDWsfFRp(String textToDecrypt, String prefName) {
        Intrinsics.checkNotNullParameter(textToDecrypt, "textToDecrypt");
        Intrinsics.checkNotNullParameter(prefName, "prefName");
        try {
            byte[] bArrDecode = Base64.decode(textToDecrypt, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(dUI84(), Constants.ALGTHM_TYPE_AES);
            Cipher cipher = Cipher.getInstance(osx7Pl0E());
            Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = "A1232B23X834Z8F2".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bytes));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, charset);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.eLbhX59K("prefName: " + prefName);
            Ac.HicDZW.eLbhX59K("textToDecrypt: " + textToDecrypt);
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }
}
