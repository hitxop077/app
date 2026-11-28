package h2jhy0;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static boolean aXYSYCVY(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }

    public static boolean eLbhX59K(int i10) {
        return i10 == 7 || i10 == 9;
    }

    public static String eszJ2B0a(Context context, int i10) {
        if (context == null) {
            return "";
        }
        if (i10 == 1) {
            return context.getString(SFMiYa.fingerprint_error_hw_not_available);
        }
        if (i10 != 7) {
            switch (i10) {
                case 9:
                    break;
                case 10:
                    return context.getString(SFMiYa.fingerprint_error_user_canceled);
                case 11:
                    return context.getString(SFMiYa.fingerprint_error_no_fingerprints);
                case 12:
                    return context.getString(SFMiYa.fingerprint_error_hw_not_present);
                default:
                    return context.getString(SFMiYa.default_error_msg);
            }
        }
        return context.getString(SFMiYa.fingerprint_error_lockout);
    }
}
