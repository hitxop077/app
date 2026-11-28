package p269io.netty.util.internal;

import java.security.AccessController;
import java.security.PrivilegedAction;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LksRT6 {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(LksRT6.class);

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String run() {
            return System.getProperty(this.eszJ2B0a);
        }
    }

    public static String aXYSYCVY(String str) {
        return eLbhX59K(str, null);
    }

    public static String eLbhX59K(String str, String str2) {
        VVpVRy.eszJ2B0a(str, "key");
        try {
            str = System.getSecurityManager() == null ? System.getProperty(str) : (String) AccessController.doPrivileged(new MY3jR(str));
        } catch (SecurityException e10) {
            eszJ2B0a.warn("Unable to retrieve a system property '{}'; default values will be used.", str, e10);
            str = null;
        }
        return str == null ? str2 : str;
    }

    public static boolean eszJ2B0a(String str) {
        return aXYSYCVY(str) != null;
    }

    public static int ivfTYNl(String str, int i10) {
        String strAXYSYCVY = aXYSYCVY(str);
        if (strAXYSYCVY == null) {
            return i10;
        }
        String strTrim = strAXYSYCVY.trim();
        try {
            return Integer.parseInt(strTrim);
        } catch (Exception unused) {
            eszJ2B0a.warn("Unable to parse the integer system property '{}':{} - using the default value: {}", str, strTrim, Integer.valueOf(i10));
            return i10;
        }
    }

    public static long osx7Pl0E(String str, long j10) {
        String strAXYSYCVY = aXYSYCVY(str);
        if (strAXYSYCVY == null) {
            return j10;
        }
        String strTrim = strAXYSYCVY.trim();
        try {
            return Long.parseLong(strTrim);
        } catch (Exception unused) {
            eszJ2B0a.warn("Unable to parse the long integer system property '{}':{} - using the default value: {}", str, strTrim, Long.valueOf(j10));
            return j10;
        }
    }

    public static boolean zDWsfFRp(String str, boolean z10) {
        String strAXYSYCVY = aXYSYCVY(str);
        if (strAXYSYCVY != null) {
            String lowerCase = strAXYSYCVY.trim().toLowerCase();
            if (!lowerCase.isEmpty()) {
                if ("true".equals(lowerCase) || "yes".equals(lowerCase) || "1".equals(lowerCase)) {
                    return true;
                }
                if (SDKConstants.FALSE.equals(lowerCase) || "no".equals(lowerCase) || "0".equals(lowerCase)) {
                    return false;
                }
                eszJ2B0a.warn("Unable to parse the boolean system property '{}':{} - using the default value: {}", str, lowerCase, Boolean.valueOf(z10));
                return z10;
            }
        }
        return z10;
    }
}
