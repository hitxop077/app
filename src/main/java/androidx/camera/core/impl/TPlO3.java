package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class TPlO3 {
    public static final nuw20tz.JmXmcSi eszJ2B0a = new nuw20tz.JmXmcSi.MY3jR().aXYSYCVY(2).eszJ2B0a();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends Exception {
        private final int mAvailableCameraCount;

        public AAnYcst(String str, int i10, Throwable th2) {
            super(str, th2);
            this.mAvailableCameraCount = i10;
        }

        public int getAvailableCameraCount() {
            return this.mAvailableCameraCount;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int eszJ2B0a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void eszJ2B0a(Context context, AL02fFI aL02fFI, nuw20tz.JmXmcSi jmXmcSi) throws AAnYcst {
        Integer numZDWsfFRp;
        if (Build.VERSION.SDK_INT >= 34 && MY3jR.eszJ2B0a(context) != 0) {
            nuw20tz.BcXKTU.eszJ2B0a("CameraValidator", "Virtual device with ID: " + MY3jR.eszJ2B0a(context) + " has " + aL02fFI.uTIfLNK0().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e10 = null;
        if (jmXmcSi != null) {
            try {
                numZDWsfFRp = jmXmcSi.zDWsfFRp();
                if (numZDWsfFRp == null) {
                    nuw20tz.BcXKTU.q1ORKN("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e11) {
                nuw20tz.BcXKTU.zDWsfFRp("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e11);
                return;
            }
        } else {
            numZDWsfFRp = null;
        }
        nuw20tz.BcXKTU.eszJ2B0a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numZDWsfFRp);
        PackageManager packageManager = context.getPackageManager();
        int i10 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (jmXmcSi == null || numZDWsfFRp.intValue() == 1)) {
                nuw20tz.JmXmcSi.zDWsfFRp.dUI84(aL02fFI.uTIfLNK0());
                i10 = 1;
            }
        } catch (IllegalArgumentException e12) {
            e10 = e12;
            nuw20tz.BcXKTU.uTIfLNK0("CameraValidator", "Camera LENS_FACING_BACK verification failed", e10);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (jmXmcSi == null || numZDWsfFRp.intValue() == 0)) {
                nuw20tz.JmXmcSi.eLbhX59K.dUI84(aL02fFI.uTIfLNK0());
                i10++;
            }
        } catch (IllegalArgumentException e13) {
            e10 = e13;
            nuw20tz.BcXKTU.uTIfLNK0("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e10);
        }
        try {
            eszJ2B0a.dUI84(aL02fFI.uTIfLNK0());
            nuw20tz.BcXKTU.eszJ2B0a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (e10 == null) {
            return;
        }
        nuw20tz.BcXKTU.eLbhX59K("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + aL02fFI.uTIfLNK0());
        throw new AAnYcst("Expected camera missing from device.", i10, e10);
    }
}
