package mo6arccs;

import android.text.TextUtils;
import android.util.Log;
import f5zilcb.VVpVRy;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public final boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;
    public String zDWsfFRp;

    public AAnYcst(String str) {
        VVpVRy.oZ7qYn(str, "The log tag cannot be null or empty.");
        this.eszJ2B0a = str;
        this.aXYSYCVY = str.length() <= 23;
        this.eLbhX59K = false;
    }

    public void aXYSYCVY(Throwable th2, String str, Object... objArr) {
        if (dUI84()) {
            osx7Pl0E(str, objArr);
        }
    }

    public final boolean dUI84() {
        if (this.eLbhX59K) {
            return true;
        }
        return this.aXYSYCVY && Log.isLoggable(this.eszJ2B0a, 3);
    }

    public void eLbhX59K(String str, Object... objArr) {
        osx7Pl0E(str, objArr);
    }

    public void eszJ2B0a(String str, Object... objArr) {
        if (dUI84()) {
            osx7Pl0E(str, objArr);
        }
    }

    public void ivfTYNl(String str, Object... objArr) {
        osx7Pl0E(str, objArr);
    }

    public final String osx7Pl0E(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        if (TextUtils.isEmpty(this.zDWsfFRp)) {
            return str;
        }
        String strValueOf = String.valueOf(this.zDWsfFRp);
        String strValueOf2 = String.valueOf(str);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public void zDWsfFRp(Throwable th2, String str, Object... objArr) {
        osx7Pl0E(str, objArr);
    }
}
