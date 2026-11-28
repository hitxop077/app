package b8fb4bsn;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public final String eszJ2B0a;

    public HicDZW(String str) {
        this.eszJ2B0a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    public static String osx7Pl0E(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return str + " : " + str2;
    }

    public final int aXYSYCVY(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", osx7Pl0E(this.eszJ2B0a, "Play Store app is either not installed or not the official version", objArr));
        }
        return 0;
    }

    public final int eLbhX59K(Throwable th2, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", osx7Pl0E(this.eszJ2B0a, str, objArr), th2);
        }
        return 0;
    }

    public final int eszJ2B0a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", osx7Pl0E(this.eszJ2B0a, "Already connected to the service.", objArr));
        }
        return 0;
    }

    public final int ivfTYNl(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", osx7Pl0E(this.eszJ2B0a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }

    public final int zDWsfFRp(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", osx7Pl0E(this.eszJ2B0a, str, objArr));
        }
        return 0;
    }
}
