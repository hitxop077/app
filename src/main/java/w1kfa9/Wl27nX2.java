package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Wl27nX2 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CameraCaptureSession.StateCallback {
        public final List eszJ2B0a = new ArrayList();

        public MY3jR(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it2.next();
                if (!(stateCallback instanceof AAnYcst)) {
                    this.eszJ2B0a.add(stateCallback);
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraCaptureSession.StateCallback) it2.next()).onActive(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                androidx.camera.camera2.internal.compat.N1vNRFSd.eszJ2B0a((CameraCaptureSession.StateCallback) it2.next(), cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraCaptureSession.StateCallback) it2.next()).onClosed(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraCaptureSession.StateCallback) it2.next()).onConfigureFailed(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraCaptureSession.StateCallback) it2.next()).onConfigured(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((CameraCaptureSession.StateCallback) it2.next()).onReady(cameraCaptureSession);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                androidx.camera.camera2.internal.compat.AAnYcst.eszJ2B0a((CameraCaptureSession.StateCallback) it2.next(), cameraCaptureSession, surface);
            }
        }
    }

    public static CameraCaptureSession.StateCallback aXYSYCVY() {
        return new AAnYcst();
    }

    public static CameraCaptureSession.StateCallback eszJ2B0a(List list) {
        if (list.isEmpty()) {
            return aXYSYCVY();
        }
        return list.size() == 1 ? (CameraCaptureSession.StateCallback) list.get(0) : new MY3jR(list);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraCaptureSession.StateCallback {
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        }
    }
}
