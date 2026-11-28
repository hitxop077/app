package pswdyn;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.paytm.phoenix.provider.download.FileDownloadDefaultParamsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 {
    public static final File dUI84;
    public static final boolean ivfTYNl;
    public static volatile Jg4Z0Io9 oZ7qYn;
    public static final boolean osx7Pl0E;
    public int aXYSYCVY;
    public boolean eLbhX59K = true;
    public final AtomicBoolean zDWsfFRp = new AtomicBoolean(false);
    public final int eszJ2B0a = FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT;

    static {
        int i10 = Build.VERSION.SDK_INT;
        ivfTYNl = i10 < 29;
        osx7Pl0E = i10 >= 28;
        dUI84 = new File("/proc/self/fd");
    }

    public static Jg4Z0Io9 aXYSYCVY() {
        if (oZ7qYn == null) {
            synchronized (Jg4Z0Io9.class) {
                try {
                    if (oZ7qYn == null) {
                        oZ7qYn = new Jg4Z0Io9();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return oZ7qYn;
    }

    public static boolean ivfTYNl() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it2 = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it2.hasNext()) {
            if (Build.MODEL.startsWith((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean dUI84(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zOsx7Pl0E = osx7Pl0E(i10, i11, z10, z11);
        if (zOsx7Pl0E) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zOsx7Pl0E;
    }

    public final int eLbhX59K() {
        if (ivfTYNl()) {
            return 500;
        }
        return this.eszJ2B0a;
    }

    public final boolean eszJ2B0a() {
        return ivfTYNl && !this.zDWsfFRp.get();
    }

    public void oZ7qYn() {
        wjvz9nzo.Bv3FS.aXYSYCVY();
        this.zDWsfFRp.set(true);
    }

    public boolean osx7Pl0E(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!osx7Pl0E) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (eszJ2B0a()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z11) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i10 < 0 || i11 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (zDWsfFRp()) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }

    public final synchronized boolean zDWsfFRp() {
        try {
            boolean z10 = true;
            int i10 = this.aXYSYCVY + 1;
            this.aXYSYCVY = i10;
            if (i10 >= 50) {
                this.aXYSYCVY = 0;
                if (dUI84.list().length >= eLbhX59K()) {
                    z10 = false;
                }
                this.eLbhX59K = z10;
                if (!z10) {
                    Log.isLoggable("Downsampler", 5);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.eLbhX59K;
    }
}
