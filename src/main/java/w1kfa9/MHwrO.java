package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MHwrO extends androidx.camera.core.impl.NUIvmoc {
    public final CameraCaptureSession.CaptureCallback eszJ2B0a;

    public MHwrO(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.eszJ2B0a = captureCallback;
    }

    public static MHwrO ivfTYNl(CameraCaptureSession.CaptureCallback captureCallback) {
        return new MHwrO(captureCallback);
    }

    public CameraCaptureSession.CaptureCallback osx7Pl0E() {
        return this.eszJ2B0a;
    }
}
