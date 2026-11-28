package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface NkLCk {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class AAnYcst {
        public final ScheduledExecutorService aXYSYCVY;
        public final Handler eLbhX59K;
        public final Executor eszJ2B0a;
        public final androidx.camera.core.impl.DuA2vx ivfTYNl;
        public final androidx.camera.core.impl.DuA2vx osx7Pl0E;
        public final JnxaAci zDWsfFRp;

        public AAnYcst(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, JnxaAci jnxaAci, androidx.camera.core.impl.DuA2vx duA2vx, androidx.camera.core.impl.DuA2vx duA2vx2) {
            this.eszJ2B0a = executor;
            this.aXYSYCVY = scheduledExecutorService;
            this.eLbhX59K = handler;
            this.zDWsfFRp = jnxaAci;
            this.ivfTYNl = duA2vx;
            this.osx7Pl0E = duA2vx2;
        }

        public MY3jR eszJ2B0a() {
            return new JjvEnYw(this.ivfTYNl, this.osx7Pl0E, this.zDWsfFRp, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        n31mu2.VI3TfJlk aXYSYCVY(int i10, List list, RFQ3AA8 rfq3aa8);

        Executor eszJ2B0a();

        kh5243.N1vNRFSd mTWLV(CameraDevice cameraDevice, n31mu2.VI3TfJlk vI3TfJlk, List list);

        boolean stop();

        kh5243.N1vNRFSd yxejkub(List list, long j10);
    }

    void close();

    int dUI84(List list, CameraCaptureSession.CaptureCallback captureCallback);

    RFQ3AA8 eLbhX59K();

    void ivfTYNl();

    int oZ7qYn(List list, CameraCaptureSession.CaptureCallback captureCallback);

    CameraDevice osx7Pl0E();

    void q1ORKN();

    kh5243.N1vNRFSd qLLw0g();

    androidx.camera.camera2.internal.compat.HicDZW rjljd6i();

    int uTIfLNK0(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    List uYRSwDm(CaptureRequest captureRequest);

    void zDWsfFRp(int i10);

    void zPJpxWz();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static abstract class RFQ3AA8 {
        public abstract void bsO5Vo(NkLCk nkLCk);

        public abstract void n84TFkA9(NkLCk nkLCk);

        public abstract void oyaOvpOs(NkLCk nkLCk);

        public abstract void sMxPLer(NkLCk nkLCk);

        public void jAM6dcNA(NkLCk nkLCk) {
        }

        public void rJCQt16(NkLCk nkLCk) {
        }

        public void rtsRj(NkLCk nkLCk) {
        }

        public void c1pvtY(NkLCk nkLCk, Surface surface) {
        }
    }
}
