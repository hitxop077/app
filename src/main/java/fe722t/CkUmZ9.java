package fe722t;

import app.metrics.analytics.NativeCrypto;
import java.nio.charset.Charset;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CkUmZ9 {
    public static String aXYSYCVY(String str, String str2) {
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Lazy lazy = NativeCrypto.zPJpxWz;
        Mac mac = Mac.getInstance((String) lazy.getValue());
        mac.init(new SecretKeySpec(bytes, (String) lazy.getValue()));
        return ArraysKt.joinToString$default(mac.doFinal(str2.getBytes(charset)), (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: fe722t.Ncz6mJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CkUmZ9.eszJ2B0a(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public static final CharSequence eszJ2B0a(byte b10) {
        return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
    }
}
