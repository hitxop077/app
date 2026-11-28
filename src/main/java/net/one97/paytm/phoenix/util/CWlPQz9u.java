package net.one97.paytm.phoenix.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CWlPQz9u {
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NETWORK_WIFI,
        NETWORK_MOBILE_FAST,
        NETWORK_MOBILE_MIDDLE,
        NETWORK_MOBILE_SLOW,
        NETWORK_NO_CONNECTION,
        NETWORK_TYPE_UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final synchronized MY3jR aXYSYCVY(Context context) {
        Object systemService;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.eLbhX59K("PhoenixNetworkUtil", "exception detail", th2);
            return MY3jR.NETWORK_TYPE_UNKNOWN;
        }
        return eszJ2B0a.eszJ2B0a(((ConnectivityManager) systemService).getActiveNetworkInfo());
    }

    public final MY3jR eszJ2B0a(NetworkInfo networkInfo) {
        try {
            if (networkInfo == null) {
                return MY3jR.NETWORK_NO_CONNECTION;
            }
            if (!networkInfo.isConnected()) {
                return MY3jR.NETWORK_NO_CONNECTION;
            }
            int type = networkInfo.getType();
            int subtype = networkInfo.getSubtype();
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixNetworkUtil", "type: " + type + " subType: " + subtype);
            if (type == 1 || type == 9) {
                return MY3jR.NETWORK_WIFI;
            }
            if (type != 0) {
                return MY3jR.NETWORK_TYPE_UNKNOWN;
            }
            switch (subtype) {
                case 0:
                    return MY3jR.NETWORK_TYPE_UNKNOWN;
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return MY3jR.NETWORK_MOBILE_SLOW;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                    return MY3jR.NETWORK_MOBILE_MIDDLE;
                case 13:
                    return MY3jR.NETWORK_MOBILE_FAST;
                default:
                    return MY3jR.NETWORK_MOBILE_MIDDLE;
            }
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eLbhX59K("PhoenixNetworkUtil", "", e10);
            return MY3jR.NETWORK_TYPE_UNKNOWN;
        }
    }
}
