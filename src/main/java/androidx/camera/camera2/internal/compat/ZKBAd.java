package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraDevice.StateCallback {
        public final Executor aXYSYCVY;
        public final CameraDevice.StateCallback eszJ2B0a;

        public AAnYcst(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.aXYSYCVY = executor;
            this.eszJ2B0a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onClosed(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i10) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onError(cameraDevice, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.onOpened(cameraDevice);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(n31mu2.VI3TfJlk vI3TfJlk);
    }

    public ZKBAd(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a = new QChIE25g(cameraDevice);
        } else {
            this.eszJ2B0a = UjGBKKw.ivfTYNl(cameraDevice, handler);
        }
    }

    public static ZKBAd aXYSYCVY(CameraDevice cameraDevice, Handler handler) {
        return new ZKBAd(cameraDevice, handler);
    }

    public void eszJ2B0a(n31mu2.VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a.eszJ2B0a(vI3TfJlk);
    }
}
