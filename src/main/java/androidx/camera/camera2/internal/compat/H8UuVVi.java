package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi extends LksRT6 {
    public H8UuVVi(CameraCaptureSession cameraCaptureSession) {
        super(cameraCaptureSession, null);
    }

    @Override // androidx.camera.camera2.internal.compat.LksRT6, androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int aXYSYCVY(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.captureBurstRequests(list, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.LksRT6, androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int eLbhX59K(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.setRepeatingBurstRequests(list, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.compat.LksRT6, androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int zDWsfFRp(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
