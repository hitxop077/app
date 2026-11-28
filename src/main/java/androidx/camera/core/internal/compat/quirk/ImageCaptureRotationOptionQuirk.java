package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.CuakH3s9;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.S104V;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ImageCaptureRotationOptionQuirk implements S104V {
    public static boolean dUI84() {
        String str = Build.FINGERPRINT;
        if (str.startsWith(SFMiYa.URL_TYPE_GENERIC) || str.startsWith(SDKConstants.UNKNOWN)) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("google_sdk") || str2.contains("Emulator") || str2.contains("Cuttlefish") || str2.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith(SFMiYa.URL_TYPE_GENERIC) && Build.DEVICE.startsWith(SFMiYa.URL_TYPE_GENERIC)) || Build.PRODUCT.equals("google_sdk") || Build.HARDWARE.contains("ranchu");
    }

    public static boolean oZ7qYn() {
        dUI84();
        return false;
    }

    public static boolean q1ORKN() {
        return zPJpxWz() || rjljd6i() || oZ7qYn();
    }

    public static boolean rjljd6i() {
        return "HONOR".equalsIgnoreCase(Build.BRAND) && "STK-LX1".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean zPJpxWz() {
        return "HUAWEI".equalsIgnoreCase(Build.BRAND) && "SNE-LX1".equalsIgnoreCase(Build.MODEL);
    }

    public boolean qLLw0g(D4KLUvX.MY3jR mY3jR) {
        return mY3jR != CuakH3s9.rjljd6i;
    }
}
