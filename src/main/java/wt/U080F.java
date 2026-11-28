package wt;

import java.math.BigInteger;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class U080F {
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();

    public static class AAnYcst implements PrivilegedAction {
        public final /* synthetic */ String eszJ2B0a;

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.eszJ2B0a);
        }
    }

    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return Security.getProperty(this.eszJ2B0a);
        }
    }

    public static int aXYSYCVY(String str, int i10) {
        String strELbhX59K = eLbhX59K(str);
        return strELbhX59K != null ? Integer.parseInt(strELbhX59K) : i10;
    }

    public static boolean dUI84(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        return (str.charAt(0) == 't' || str.charAt(0) == 'T') && (str.charAt(1) == 'r' || str.charAt(1) == 'R') && ((str.charAt(2) == 'u' || str.charAt(2) == 'U') && (str.charAt(3) == 'e' || str.charAt(3) == 'E'));
    }

    public static String eLbhX59K(String str) {
        String str2;
        String str3 = (String) AccessController.doPrivileged(new MY3jR(str));
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) eszJ2B0a.get();
        return (map == null || (str2 = (String) map.get(str)) == null) ? (String) AccessController.doPrivileged(new AAnYcst(str)) : str2;
    }

    public static BigInteger eszJ2B0a(String str) {
        String strELbhX59K = eLbhX59K(str);
        if (strELbhX59K != null) {
            return new BigInteger(strELbhX59K);
        }
        return null;
    }

    public static boolean ivfTYNl(String str, boolean z10) {
        try {
            String strELbhX59K = eLbhX59K(str);
            return z10 ? dUI84(strELbhX59K) : osx7Pl0E(strELbhX59K);
        } catch (AccessControlException unused) {
            return false;
        }
    }

    public static boolean osx7Pl0E(String str) {
        if (str == null || str.length() != 5) {
            return false;
        }
        return (str.charAt(0) == 'f' || str.charAt(0) == 'F') && (str.charAt(1) == 'a' || str.charAt(1) == 'A') && ((str.charAt(2) == 'l' || str.charAt(2) == 'L') && ((str.charAt(3) == 's' || str.charAt(3) == 'S') && (str.charAt(4) == 'e' || str.charAt(4) == 'E')));
    }

    public static boolean zDWsfFRp(String str) {
        try {
            return dUI84(eLbhX59K(str));
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
