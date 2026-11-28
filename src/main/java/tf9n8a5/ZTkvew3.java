package tf9n8a5;

import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZTkvew3 {
    public static RkdvoZ eszJ2B0a(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return RkdvoZ.NO_DEFAULT_NETWORK;
        }
        if (!networkCapabilities.hasCapability(12)) {
            return RkdvoZ.NO_INTERNET_CAPABILITY;
        }
        if (networkCapabilities.hasCapability(16)) {
            return RkdvoZ.VALIDATED;
        }
        return networkCapabilities.hasCapability(17) ? RkdvoZ.CAPTIVE_PORTAL : RkdvoZ.NOT_VALIDATED;
    }
}
