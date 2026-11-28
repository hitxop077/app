package androidx.biometric;

import android.os.Build;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static int aXYSYCVY(N1vNRFSd.LNd998w lNd998w, N1vNRFSd.RFQ3AA8 rfq3aa8) {
        if (lNd998w.eszJ2B0a() != 0) {
            return lNd998w.eszJ2B0a();
        }
        int i10 = rfq3aa8 != null ? 15 : 255;
        return lNd998w.dUI84() ? 32768 | i10 : i10;
    }

    public static boolean eLbhX59K(int i10) {
        return (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0;
    }

    public static String eszJ2B0a(int i10) {
        if (i10 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i10 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i10 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i10 != 32783) {
            return i10 != 33023 ? String.valueOf(i10) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    public static boolean ivfTYNl(int i10) {
        if (i10 != 15 && i10 != 255) {
            if (i10 == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i10 != 32783) {
                return i10 == 33023 || i10 == 0;
            }
            int i11 = Build.VERSION.SDK_INT;
            return i11 < 28 || i11 > 29;
        }
        return true;
    }

    public static boolean osx7Pl0E(int i10) {
        return (i10 & 255) == 255;
    }

    public static boolean zDWsfFRp(int i10) {
        return (i10 & 32767) != 0;
    }
}
