package f5zilcb;

import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public W7Cnq5(String str) {
        this(str, null);
    }

    public void aXYSYCVY(String str, String str2) {
        if (eszJ2B0a(3)) {
            rjljd6i(str2);
        }
    }

    public void dUI84(String str, String str2) {
        if (eszJ2B0a(5)) {
            rjljd6i(str2);
        }
    }

    public void eLbhX59K(String str, String str2) {
        if (eszJ2B0a(6)) {
            rjljd6i(str2);
        }
    }

    public boolean eszJ2B0a(int i10) {
        return Log.isLoggable(this.eszJ2B0a, i10);
    }

    public void ivfTYNl(String str, String str2) {
        if (eszJ2B0a(4)) {
            rjljd6i(str2);
        }
    }

    public void oZ7qYn(String str, String str2, Throwable th2) {
        if (eszJ2B0a(5)) {
            rjljd6i(str2);
        }
    }

    public void osx7Pl0E(String str, String str2) {
        if (eszJ2B0a(2)) {
            rjljd6i(str2);
        }
    }

    public final String rjljd6i(String str) {
        String str2 = this.aXYSYCVY;
        return str2 == null ? str : str2.concat(str);
    }

    public void zDWsfFRp(String str, String str2, Throwable th2) {
        if (eszJ2B0a(6)) {
            rjljd6i(str2);
        }
    }

    public W7Cnq5(String str, String str2) {
        VVpVRy.uYRSwDm(str, "log tag cannot be null");
        VVpVRy.eLbhX59K(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.eszJ2B0a = str;
        this.aXYSYCVY = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
