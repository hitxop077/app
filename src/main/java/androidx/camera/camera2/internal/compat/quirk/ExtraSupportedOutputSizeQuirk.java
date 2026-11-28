package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedOutputSizeQuirk implements S104V {
    public static boolean rjljd6i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean zPJpxWz() {
        return rjljd6i();
    }

    public Size[] dUI84(int i10) {
        return (i10 == 34 && rjljd6i()) ? oZ7qYn() : new Size[0];
    }

    public final Size[] oZ7qYn() {
        return new Size[]{new Size(1440, 1080), new Size(960, 720)};
    }
}
