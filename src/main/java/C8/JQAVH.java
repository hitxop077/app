package C8;

import android.os.Build;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final String eszJ2B0a(String rsaKey, String plain) {
        PublicKey publicKeyGeneratePublic;
        Intrinsics.checkNotNullParameter(rsaKey, "rsaKey");
        Intrinsics.checkNotNullParameter(plain, "plain");
        if (rsaKey.length() == 0 || plain.length() == 0) {
            return "";
        }
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 26) {
                publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(rsaKey)));
                Intrinsics.checkNotNull(publicKeyGeneratePublic);
            } else {
                byte[] bytes = rsaKey.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(android.util.Base64.decode(bytes, 2)));
                Intrinsics.checkNotNull(publicKeyGeneratePublic);
            }
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-256ANDMGF1PADDING");
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bytes2 = plain.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            return i10 >= 26 ? Base64.getEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 2);
        } catch (Exception e10) {
            if (p498q8.MY3jR.eszJ2B0a) {
                e10.printStackTrace();
            }
            e10.getMessage();
            return "";
        }
    }
}
