package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.camera2.internal.compat.GMtmhHQ;
import androidx.camera.core.impl.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CaptureSessionStuckWhenCreatingBeforeClosingCameraQuirk implements S104V {
    public static boolean dUI84(GMtmhHQ gMtmhHQ) {
        return oZ7qYn(gMtmhHQ);
    }

    public static boolean oZ7qYn(GMtmhHQ gMtmhHQ) {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && gMtmhHQ.aXYSYCVY().equals("1");
    }
}
