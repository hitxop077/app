package p254i8;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import fc6oya3h.RFQ3AA8;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class EY5bX {
    public static String aXYSYCVY = "";
    public static boolean eszJ2B0a;

    static {
        LazyKt.lazy(new Function0() { // from class: i8.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EY5bX.aXYSYCVY();
            }
        });
    }

    public static final ItX6BnZf aXYSYCVY() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new ItX6BnZf();
        }
        return null;
    }

    public static final PGzD6265 eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                return new PGzD6265("UNKNOWN", "");
            }
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return new PGzD6265("WIFI", "WIFI");
                }
                if (activeNetworkInfo.getType() != 0) {
                    return new PGzD6265("UNKNOWN", "");
                }
                Object systemService2 = context.getSystemService(HicDZW.KEY_PHONE);
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                int i10 = Build.VERSION.SDK_INT;
                switch (((TelephonyManager) systemService2).getDataNetworkType()) {
                    case 1:
                        return new PGzD6265("2G", "GPRS");
                    case 2:
                        return new PGzD6265("2G", "EDGE");
                    case 3:
                        return new PGzD6265("3G", "UMTS");
                    case 4:
                        return new PGzD6265("2G", "CDMA");
                    case 5:
                        return new PGzD6265("3G", "EVDO_0");
                    case 6:
                        return new PGzD6265("3G", "EVDO_A");
                    case 7:
                        return new PGzD6265("2G", "RTT");
                    case 8:
                        return new PGzD6265("3G", "HSDPA");
                    case 9:
                        return new PGzD6265("3G", "HSUPA");
                    case 10:
                        return new PGzD6265("3G", "HSPA");
                    case 11:
                        return new PGzD6265("2G", "IDEN");
                    case 12:
                        return new PGzD6265("3G", "EVDO_B");
                    case 13:
                        return (i10 < 31 || !eszJ2B0a) ? new PGzD6265("4G", "LTE") : new PGzD6265("5G", aXYSYCVY);
                    case 14:
                        return new PGzD6265("3G", "EGRPD");
                    case 15:
                        return new PGzD6265("3G", "HSPAP");
                    case 16:
                        return new PGzD6265("2G", "GSM");
                    case 17:
                        return new PGzD6265("3G", "TD_SCDMA");
                    case 18:
                        return (i10 < 31 || !eszJ2B0a) ? new PGzD6265("4G", "IWLAN") : new PGzD6265("5G", aXYSYCVY);
                    case 19:
                        return (i10 < 31 || !eszJ2B0a) ? new PGzD6265("4G", "LTE_CA") : new PGzD6265("5G", aXYSYCVY);
                    case 20:
                        return new PGzD6265("5G", "NR");
                    default:
                        return new PGzD6265("UNKNOWN", "");
                }
            }
            return new PGzD6265("UNKNOWN", "");
        } catch (Exception unused) {
            return new PGzD6265("UNKNOWN", "");
        }
    }
}
