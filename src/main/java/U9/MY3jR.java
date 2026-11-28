package U9;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static final char[] eszJ2B0a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String aXYSYCVY(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            byte[] bArrDigest = messageDigest.digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & UByte.MAX_VALUE)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            LogUtil.INSTANCE.error("HexUtil", "Exception  :: " + e10.getMessage(), e10);
            return null;
        }
    }

    public static int eszJ2B0a(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        if (c10 < 'a' || c10 > 'f') {
            throw new IllegalArgumentException("invalid hex digit");
        }
        return c10 - 'W';
    }
}
