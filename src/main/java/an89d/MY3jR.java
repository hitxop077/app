package an89d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final Object eszJ2B0a = new Object();

    public static MessageDigest aXYSYCVY(String str) {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    public static byte[] eszJ2B0a(Context context, String str) {
        MessageDigest messageDigestAXYSYCVY;
        PackageInfo packageInfoIvfTYNl = d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl(str, 64);
        Signature[] signatureArr = packageInfoIvfTYNl.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (messageDigestAXYSYCVY = aXYSYCVY("SHA1")) == null) {
            return null;
        }
        return messageDigestAXYSYCVY.digest(packageInfoIvfTYNl.signatures[0].toByteArray());
    }
}
