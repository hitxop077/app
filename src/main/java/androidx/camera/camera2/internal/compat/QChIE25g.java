package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class QChIE25g extends UjGBKKw {
    public QChIE25g(CameraDevice cameraDevice) {
        super((CameraDevice) wodoxfe.HicDZW.dUI84(cameraDevice), null);
    }

    @Override // androidx.camera.camera2.internal.compat.UjGBKKw, androidx.camera.camera2.internal.compat.ZKBAd.MY3jR
    public void eszJ2B0a(n31mu2.VI3TfJlk vI3TfJlk) throws GU39Hcg {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) vI3TfJlk.zPJpxWz();
        wodoxfe.HicDZW.dUI84(sessionConfiguration);
        try {
            this.eszJ2B0a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }
}
