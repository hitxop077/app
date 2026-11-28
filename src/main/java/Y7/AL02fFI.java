package Y7;

import android.content.Context;
import easypay.manager.Constants;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AL02fFI {
    public static String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("bankappmanager/rawData", "assetName");
        try {
            InputStream inputStreamOpen = context.getAssets().open("bankappmanager/rawData");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            byte[] bytes = "520Hfy3aDNpolPTH".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES);
            Cipher cipher = Cipher.getInstance(Constants.ALGTHM_TYPE_AES);
            cipher.init(2, secretKeySpec);
            CipherInputStream cipherInputStream = new CipherInputStream(inputStreamOpen, cipher);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i10 = cipherInputStream.read();
                if (i10 == -1) {
                    return sb2.toString();
                }
                sb2.append((char) i10);
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            QChIE25g.eszJ2B0a("Decryption local JSON failed", null, message, null, null, 58);
            e10.printStackTrace();
            return null;
        }
    }
}
