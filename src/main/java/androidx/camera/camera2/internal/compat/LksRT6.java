package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LksRT6 implements HicDZW.MY3jR {
    public final Object aXYSYCVY;
    public final CameraCaptureSession eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Handler eszJ2B0a;

        public MY3jR(Handler handler) {
            this.eszJ2B0a = handler;
        }
    }

    public LksRT6(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.eszJ2B0a = (CameraCaptureSession) wodoxfe.HicDZW.dUI84(cameraCaptureSession);
        this.aXYSYCVY = obj;
    }

    public static HicDZW.MY3jR ivfTYNl(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new LksRT6(cameraCaptureSession, new MY3jR(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int aXYSYCVY(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.captureBurst(list, new HicDZW.AAnYcst(executor, captureCallback), ((MY3jR) this.aXYSYCVY).eszJ2B0a);
    }

    @Override // androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int eLbhX59K(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.setRepeatingBurst(list, new HicDZW.AAnYcst(executor, captureCallback), ((MY3jR) this.aXYSYCVY).eszJ2B0a);
    }

    @Override // androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public CameraCaptureSession eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.camera2.internal.compat.HicDZW.MY3jR
    public int zDWsfFRp(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.setRepeatingRequest(captureRequest, new HicDZW.AAnYcst(executor, captureCallback), ((MY3jR) this.aXYSYCVY).eszJ2B0a);
    }
}
