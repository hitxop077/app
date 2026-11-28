package n0wir8t;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.OTtpwH;
import nuw20tz.I1KGSb0S;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends oyh4h.Bv3FS {
    public static final D4KLUvX.MY3jR sVizei = D4KLUvX.MY3jR.eszJ2B0a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final D4KLUvX.MY3jR m7KrVcu = D4KLUvX.MY3jR.eszJ2B0a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final D4KLUvX.MY3jR rrOpSI = D4KLUvX.MY3jR.eszJ2B0a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final D4KLUvX.MY3jR hOK23P5 = D4KLUvX.MY3jR.eszJ2B0a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final D4KLUvX.MY3jR yiLiUsMh = D4KLUvX.MY3jR.eszJ2B0a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final D4KLUvX.MY3jR gOqrBax = D4KLUvX.MY3jR.eszJ2B0a("camera2.captureRequest.tag", Object.class);
    public static final D4KLUvX.MY3jR bzHsCEa = D4KLUvX.MY3jR.eszJ2B0a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* JADX INFO: renamed from: n0wir8t.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C1570MY3jR implements I1KGSb0S {
        public final B7jyquGm eszJ2B0a = B7jyquGm.zlPyDfl();

        @Override // nuw20tz.I1KGSb0S
        public MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public C1570MY3jR dUI84(CaptureRequest.Key key, Object obj, D4KLUvX.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a.uYRSwDm(MY3jR.dhljW(key), rfq3aa8, obj);
            return this;
        }

        public C1570MY3jR eLbhX59K(D4KLUvX d4KLUvX) {
            zDWsfFRp(d4KLUvX, D4KLUvX.RFQ3AA8.OPTIONAL);
            return this;
        }

        public MY3jR eszJ2B0a() {
            return new MY3jR(OTtpwH.baBvqf(this.eszJ2B0a));
        }

        public C1570MY3jR osx7Pl0E(CaptureRequest.Key key, Object obj) {
            this.eszJ2B0a.f4bPf(MY3jR.dhljW(key), obj);
            return this;
        }

        public C1570MY3jR zDWsfFRp(D4KLUvX d4KLUvX, D4KLUvX.RFQ3AA8 rfq3aa8) {
            for (D4KLUvX.MY3jR mY3jR : d4KLUvX.dUI84()) {
                this.eszJ2B0a.uYRSwDm(mY3jR, rfq3aa8, d4KLUvX.eszJ2B0a(mY3jR));
            }
            return this;
        }
    }

    public MY3jR(D4KLUvX d4KLUvX) {
        super(d4KLUvX);
    }

    public static D4KLUvX.MY3jR dhljW(CaptureRequest.Key key) {
        return D4KLUvX.MY3jR.aXYSYCVY("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public int baBvqf(int i10) {
        return ((Integer) getConfig().zDWsfFRp(sVizei, Integer.valueOf(i10))).intValue();
    }

    public long cn2fu(long j10) {
        return ((Long) getConfig().zDWsfFRp(m7KrVcu, Long.valueOf(j10))).longValue();
    }

    public CameraCaptureSession.CaptureCallback gbFHS2(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) getConfig().zDWsfFRp(yiLiUsMh, captureCallback);
    }

    public String oFBLnx7(String str) {
        return (String) getConfig().zDWsfFRp(bzHsCEa, str);
    }

    public oyh4h.Bv3FS pXVfQS() {
        return oyh4h.Bv3FS.MY3jR.zDWsfFRp(getConfig()).eLbhX59K();
    }

    public CameraCaptureSession.StateCallback supclA(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) getConfig().zDWsfFRp(hOK23P5, stateCallback);
    }

    public CameraDevice.StateCallback zlPyDfl(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) getConfig().zDWsfFRp(rrOpSI, stateCallback);
    }
}
