package coil.util;

import android.os.SystemClock;
import java.io.File;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final File aXYSYCVY = new File("/proc/self/fd");
    public static int eLbhX59K = 30;
    public static long zDWsfFRp = SystemClock.uptimeMillis();
    public static boolean ivfTYNl = true;

    public final synchronized boolean aXYSYCVY(O5Z56VT6 o5z56vt6) {
        try {
            if (eszJ2B0a()) {
                eLbhX59K = 0;
                zDWsfFRp = SystemClock.uptimeMillis();
                String[] list = aXYSYCVY.list();
                if (list == null) {
                    list = new String[0];
                }
                int length = list.length;
                boolean z10 = length < 800;
                ivfTYNl = z10;
                if (!z10 && o5z56vt6 != null && o5z56vt6.aXYSYCVY() <= 5) {
                    o5z56vt6.eszJ2B0a("FileDescriptorCounter", 5, "Unable to allocate more hardware bitmaps. Number of used file descriptors: " + length, null);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public final boolean eszJ2B0a() {
        int i10 = eLbhX59K;
        eLbhX59K = i10 + 1;
        return i10 >= 30 || SystemClock.uptimeMillis() > zDWsfFRp + ((long) SDKConstants.DEFAULT_TIMEOUT);
    }
}
