package p497q7;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import fc6oya3h.RFQ3AA8;
import kotlin.jvm.internal.Intrinsics;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FsJiNjAN {
    public static final FsJiNjAN eszJ2B0a = new FsJiNjAN();

    public final int aXYSYCVY(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 1;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 2;
            case 13:
            case 18:
                return 3;
            default:
                return 0;
        }
    }

    public final String eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        NetworkInfo networkInfoEszJ2B0a = eszJ2B0a(context);
        if (networkInfoEszJ2B0a != null && networkInfoEszJ2B0a.isConnected()) {
            int type = networkInfoEszJ2B0a.getType();
            if (type != 0) {
                return (type == 1 || type == 9) ? "WIFI" : "UNKNOWN";
            }
            if (Build.VERSION.SDK_INT >= 31 && RkdvoZ.oZ7qYn()) {
                return "5G";
            }
            int iAXYSYCVY = aXYSYCVY(zDWsfFRp(context));
            if (iAXYSYCVY != 0) {
                if (iAXYSYCVY == 1) {
                    return "2G";
                }
                if (iAXYSYCVY != 2) {
                    return iAXYSYCVY != 3 ? "UNKNOWN" : "4G";
                }
                return "3G";
            }
        }
        return "UNKNOWN";
    }

    public final NetworkInfo eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return ((ConnectivityManager) systemService).getActiveNetworkInfo();
    }

    public final int zDWsfFRp(Context context) {
        if (RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
            return 0;
        }
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) systemService).getNetworkType();
    }
}
