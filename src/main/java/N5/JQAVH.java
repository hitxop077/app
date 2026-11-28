package N5;

import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JQAVH {
    public static HicDZW eszJ2B0a;

    public static void aXYSYCVY(TelephonyManager telephonyManager, Lx1jI handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        PhoneStateListener phoneStateListener = eszJ2B0a;
        if (phoneStateListener != null && telephonyManager != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
                Unit unit = Unit.INSTANCE;
            } catch (Exception unused) {
                Unit unit2 = Unit.INSTANCE;
            }
        }
        HicDZW hicDZW = new HicDZW(handler);
        eszJ2B0a = hicDZW;
        if (telephonyManager != null) {
            try {
                telephonyManager.listen(hicDZW, 32);
            } catch (SecurityException e10) {
                String str = "SecurityException while registering PhoneStateListener: " + e10.getMessage();
                eszJ2B0a = null;
                handler.eLbhX59K(str);
                return;
            } catch (Exception e11) {
                String str2 = "Error while registering PhoneStateListener: " + e11.getMessage();
                eszJ2B0a = null;
                handler.eLbhX59K(str2);
                return;
            }
        }
        handler.eszJ2B0a();
    }

    public static void eszJ2B0a(TelephonyManager telephonyManager) {
        HicDZW hicDZW = eszJ2B0a;
        if (hicDZW != null && telephonyManager != null) {
            try {
                telephonyManager.listen(hicDZW, 0);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        eszJ2B0a = null;
    }
}
