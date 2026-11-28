package fe722t;

import android.os.Build;
import app.metrics.analytics.HandshakeConstants;
import app.metrics.analytics.NativeCrypto;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.UByte;
import kotlin.jvm.functions.Function0;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ArqY6z {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: fe722t.DuA2vx
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ArqY6z.ivfTYNl();
        }
    });
    public static final char[] aXYSYCVY = "0123456789ABCDEF".toCharArray();
    public static final char[] eLbhX59K = "0123456789abcdef".toCharArray();

    public static String aXYSYCVY(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance((String) HandshakeConstants.zDWsfFRp.getValue());
        cipher.init(1, (PublicKey) eszJ2B0a.getValue());
        return zDWsfFRp(cipher.doFinal(str.getBytes(Charsets.UTF_8)), aXYSYCVY);
    }

    public static String eLbhX59K(String str, String str2, String str3) {
        NativeCrypto nativeCrypto = NativeCrypto.eszJ2B0a;
        String string = StringsKt.trim((CharSequence) str).toString();
        int length = string.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) Integer.parseInt(string.substring(i11, i11 + 2), CharsKt.checkRadix(16));
        }
        Charset charset = Charsets.UTF_8;
        return new String(nativeCrypto.f4bPf(bArr, str2.getBytes(charset), str3.getBytes(charset)), charset);
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        NativeCrypto nativeCrypto = NativeCrypto.eszJ2B0a;
        Charset charset = Charsets.UTF_8;
        return zDWsfFRp(nativeCrypto.wtGiK9b(str.getBytes(charset), str2.getBytes(charset), str3.getBytes(charset)), eLbhX59K);
    }

    public static final PublicKey ivfTYNl() {
        String str = (String) HandshakeConstants.aXYSYCVY.getValue();
        return KeyFactory.getInstance((String) NativeCrypto.aXYSYCVY.getValue()).generatePublic(new X509EncodedKeySpec(Build.VERSION.SDK_INT >= 26 ? Base64.getDecoder().decode(str) : android.util.Base64.decode(str, 2)));
    }

    public static String zDWsfFRp(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & UByte.MAX_VALUE) >>> 4];
            i10 += 2;
            cArr2[i11] = cArr[b10 & 15];
        }
        return new String(cArr2);
    }
}
