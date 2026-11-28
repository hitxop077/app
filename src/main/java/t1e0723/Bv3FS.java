package t1e0723;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static final SecureRandom eszJ2B0a = new SecureRandom();

    public static String eszJ2B0a() {
        byte[] bArr = new byte[16];
        eszJ2B0a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
