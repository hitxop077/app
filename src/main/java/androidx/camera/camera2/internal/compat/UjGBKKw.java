package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class UjGBKKw extends I1KGSb0S {
    public UjGBKKw(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    public static UjGBKKw ivfTYNl(CameraDevice cameraDevice, Handler handler) {
        return new UjGBKKw(cameraDevice, new UvR31Td.MY3jR(handler));
    }

    @Override // androidx.camera.camera2.internal.compat.ZKBAd.MY3jR
    public void eszJ2B0a(n31mu2.VI3TfJlk vI3TfJlk) throws GU39Hcg {
        UvR31Td.eLbhX59K(this.eszJ2B0a, vI3TfJlk);
        HicDZW.RFQ3AA8 rfq3aa8 = new HicDZW.RFQ3AA8(vI3TfJlk.eszJ2B0a(), vI3TfJlk.ivfTYNl());
        List listELbhX59K = vI3TfJlk.eLbhX59K();
        Handler handler = ((UvR31Td.MY3jR) wodoxfe.HicDZW.dUI84((UvR31Td.MY3jR) this.aXYSYCVY)).eszJ2B0a;
        n31mu2.HicDZW hicDZWAXYSYCVY = vI3TfJlk.aXYSYCVY();
        try {
            if (hicDZWAXYSYCVY != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) hicDZWAXYSYCVY.eszJ2B0a();
                wodoxfe.HicDZW.dUI84(inputConfiguration);
                this.eszJ2B0a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, n31mu2.VI3TfJlk.oZ7qYn(listELbhX59K), rfq3aa8, handler);
            } else if (vI3TfJlk.zDWsfFRp() == 1) {
                this.eszJ2B0a.createConstrainedHighSpeedCaptureSession(UvR31Td.zDWsfFRp(listELbhX59K), rfq3aa8, handler);
            } else {
                this.eszJ2B0a.createCaptureSessionByOutputConfigurations(n31mu2.VI3TfJlk.oZ7qYn(listELbhX59K), rfq3aa8, handler);
            }
        } catch (CameraAccessException e10) {
            throw GU39Hcg.toCameraAccessExceptionCompat(e10);
        }
    }
}
