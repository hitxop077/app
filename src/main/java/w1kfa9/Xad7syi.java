package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Xad7syi extends CameraCaptureSession.CaptureCallback {
    public final androidx.camera.core.impl.NUIvmoc eszJ2B0a;

    public Xad7syi(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        if (nUIvmoc == null) {
            throw new NullPointerException("cameraCaptureCallback is null");
        }
        this.eszJ2B0a = nUIvmoc;
    }

    public final int eszJ2B0a(CaptureRequest captureRequest) {
        Integer num;
        if ((captureRequest.getTag() instanceof androidx.camera.core.impl.JnxaAci) && (num = (Integer) ((androidx.camera.core.impl.JnxaAci) captureRequest.getTag()).zDWsfFRp("CAPTURE_CONFIG_ID_KEY")) != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        androidx.camera.core.impl.JnxaAci jnxaAciAXYSYCVY;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            wodoxfe.HicDZW.aXYSYCVY(tag instanceof androidx.camera.core.impl.JnxaAci, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            jnxaAciAXYSYCVY = (androidx.camera.core.impl.JnxaAci) tag;
        } else {
            jnxaAciAXYSYCVY = androidx.camera.core.impl.JnxaAci.aXYSYCVY();
        }
        this.eszJ2B0a.aXYSYCVY(eszJ2B0a(captureRequest), new GU39Hcg(jnxaAciAXYSYCVY, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.eszJ2B0a.eLbhX59K(eszJ2B0a(captureRequest), new androidx.camera.core.impl.AXWzg4r(androidx.camera.core.impl.AXWzg4r.MY3jR.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.eszJ2B0a.zDWsfFRp(eszJ2B0a(captureRequest));
    }
}
