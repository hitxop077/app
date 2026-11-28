package d0jit6e;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 implements N1vNRFSd {
    public final CameraDevice.CameraDeviceSetup eszJ2B0a;

    public RFQ3AA8(CameraManager cameraManager, String str) {
        this.eszJ2B0a = cameraManager.getCameraDeviceSetup(str);
    }

    public static long aXYSYCVY() {
        String property = System.getProperty("ro.build.date.utc");
        if (property == null) {
            return 0L;
        }
        try {
            return Long.parseLong(property) * 1000;
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    @Override // d0jit6e.N1vNRFSd
    public N1vNRFSd.MY3jR eszJ2B0a(SessionConfiguration sessionConfiguration) {
        return new N1vNRFSd.MY3jR(this.eszJ2B0a.isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2, 2, aXYSYCVY());
    }
}
