package p497q7;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import fc6oya3h.RFQ3AA8;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RkdvoZ {
    public static boolean aXYSYCVY;
    public static final RkdvoZ eszJ2B0a = new RkdvoZ();
    public static String eLbhX59K = "";
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: q7.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RkdvoZ.zDWsfFRp();
        }
    });
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            Intrinsics.checkNotNullParameter(telephonyDisplayInfo, "telephonyDisplayInfo");
            telephonyDisplayInfo.getNetworkType();
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            if (overrideNetworkType == 3) {
                RkdvoZ.rjljd6i(true);
                RkdvoZ.zPJpxWz("NR_NSA");
            } else if (overrideNetworkType == 4) {
                RkdvoZ.rjljd6i(true);
                RkdvoZ.zPJpxWz("NR_NSA_MMWAVE");
            } else if (overrideNetworkType != 5) {
                RkdvoZ.rjljd6i(false);
                RkdvoZ.zPJpxWz("");
            } else {
                RkdvoZ.rjljd6i(true);
                RkdvoZ.zPJpxWz("NR_ADVANCED");
            }
            RkdvoZ.dUI84();
            RkdvoZ.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String networkType, String networkSubType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            Intrinsics.checkNotNullParameter(networkSubType, "networkSubType");
            this.eszJ2B0a = networkType;
            this.aXYSYCVY = networkSubType;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "NetworkInfo(networkType=" + this.eszJ2B0a + ", networkSubType=" + this.aXYSYCVY + ")";
        }
    }

    public static final String dUI84() {
        return eLbhX59K;
    }

    public static final MY3jR ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                return new MY3jR("UNKNOWN", "");
            }
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return new MY3jR("WIFI", "WIFI");
                }
                if (activeNetworkInfo.getType() != 0) {
                    return new MY3jR("UNKNOWN", "");
                }
                Object systemService2 = context.getSystemService(HicDZW.KEY_PHONE);
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                switch (((TelephonyManager) systemService2).getDataNetworkType()) {
                    case 1:
                        return new MY3jR("2G", "GPRS");
                    case 2:
                        return new MY3jR("2G", "EDGE");
                    case 3:
                        return new MY3jR("3G", "UMTS");
                    case 4:
                        return new MY3jR("2G", "CDMA");
                    case 5:
                        return new MY3jR("3G", "EVDO_0");
                    case 6:
                        return new MY3jR("3G", "EVDO_A");
                    case 7:
                        return new MY3jR("2G", "RTT");
                    case 8:
                        return new MY3jR("3G", "HSDPA");
                    case 9:
                        return new MY3jR("3G", "HSUPA");
                    case 10:
                        return new MY3jR("3G", "HSPA");
                    case 11:
                        return new MY3jR("2G", "IDEN");
                    case 12:
                        return new MY3jR("3G", "EVDO_B");
                    case 13:
                        return eszJ2B0a.osx7Pl0E("LTE");
                    case 14:
                        return new MY3jR("3G", "EGRPD");
                    case 15:
                        return new MY3jR("3G", "HSPAP");
                    case 16:
                        return new MY3jR("2G", "GSM");
                    case 17:
                        return new MY3jR("3G", "TD_SCDMA");
                    case 18:
                        return eszJ2B0a.osx7Pl0E("IWLAN");
                    case 19:
                        return eszJ2B0a.osx7Pl0E("LTE_CA");
                    case 20:
                        return new MY3jR("5G", "NR");
                    default:
                        return new MY3jR("UNKNOWN", "");
                }
            }
            return new MY3jR("UNKNOWN", "");
        } catch (Exception unused) {
            return new MY3jR("UNKNOWN", "");
        }
    }

    public static final boolean oZ7qYn() {
        return aXYSYCVY;
    }

    public static final void rjljd6i(boolean z10) {
        aXYSYCVY = z10;
    }

    public static final AAnYcst zDWsfFRp() {
        if (Build.VERSION.SDK_INT >= 31) {
            return new AAnYcst();
        }
        return null;
    }

    public static final void zPJpxWz(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        eLbhX59K = str;
    }

    public final void aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            AAnYcst aAnYcst = (AAnYcst) zDWsfFRp.getValue();
            if (aAnYcst != null) {
                telephonyManager.unregisterTelephonyCallback(H8UuVVi.eszJ2B0a(aAnYcst));
            }
        }
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            AAnYcst aAnYcst = (AAnYcst) zDWsfFRp.getValue();
            if (aAnYcst != null) {
                telephonyManager.registerTelephonyCallback(Executors.newSingleThreadExecutor(), H8UuVVi.eszJ2B0a(aAnYcst));
            }
        }
    }

    public final MY3jR osx7Pl0E(String str) {
        return (Build.VERSION.SDK_INT < 31 || !aXYSYCVY) ? new MY3jR("4G", str) : new MY3jR("5G", eLbhX59K);
    }
}
