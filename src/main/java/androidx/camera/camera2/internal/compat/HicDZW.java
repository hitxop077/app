package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraCaptureSession.CaptureCallback {
        public final Executor aXYSYCVY;
        public final CameraCaptureSession.CaptureCallback eszJ2B0a;

        public AAnYcst(Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
            this.aXYSYCVY = executor;
            this.eszJ2B0a = captureCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final Surface surface, final long j10) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    RFQ3AA8.eszJ2B0a(this.njNibPNp.eszJ2B0a, cameraCaptureSession, captureRequest, surface, j10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureFailure captureFailure) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureResult captureResult) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(final CameraCaptureSession cameraCaptureSession, final int i10) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureSequenceAborted(cameraCaptureSession, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(final CameraCaptureSession cameraCaptureSession, final int i10, final long j10) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureSequenceCompleted(cameraCaptureSession, i10, j10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final long j10, final long j11) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        int aXYSYCVY(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback);

        int eLbhX59K(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback);

        CameraCaptureSession eszJ2B0a();

        int zDWsfFRp(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CameraCaptureSession.StateCallback {
        public final Executor aXYSYCVY;
        public final CameraCaptureSession.StateCallback eszJ2B0a;

        public RFQ3AA8(Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.aXYSYCVY = executor;
            this.eszJ2B0a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.Gyx10a
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onActive(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.AXWzg4r
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.eszJ2B0a(this.njNibPNp.eszJ2B0a, cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onClosed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.XR9Xco
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onConfigureFailed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onConfigured(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(final CameraCaptureSession cameraCaptureSession) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.Jg4Z0Io9
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onReady(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(final CameraCaptureSession cameraCaptureSession, final Surface surface) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.eszJ2B0a(this.njNibPNp.eszJ2B0a, cameraCaptureSession, surface);
                }
            });
        }
    }

    public HicDZW(CameraCaptureSession cameraCaptureSession, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a = new H8UuVVi(cameraCaptureSession);
        } else {
            this.eszJ2B0a = LksRT6.ivfTYNl(cameraCaptureSession, handler);
        }
    }

    public static HicDZW ivfTYNl(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new HicDZW(cameraCaptureSession, handler);
    }

    public int aXYSYCVY(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.eLbhX59K(list, executor, captureCallback);
    }

    public int eLbhX59K(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.zDWsfFRp(captureRequest, executor, captureCallback);
    }

    public int eszJ2B0a(List list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.eszJ2B0a.aXYSYCVY(list, executor, captureCallback);
    }

    public CameraCaptureSession zDWsfFRp() {
        return this.eszJ2B0a.eszJ2B0a();
    }
}
