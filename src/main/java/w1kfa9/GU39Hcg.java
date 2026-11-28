package w1kfa9;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import java.nio.BufferUnderflowException;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg implements androidx.camera.core.impl.PGzD6265 {
    public final CaptureResult aXYSYCVY;
    public final androidx.camera.core.impl.JnxaAci eszJ2B0a;

    public GU39Hcg(androidx.camera.core.impl.JnxaAci jnxaAci, CaptureResult captureResult) {
        this.eszJ2B0a = jnxaAci;
        this.aXYSYCVY = captureResult;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.JnxaAci aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.XR9Xco dUI84() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return androidx.camera.core.impl.XR9Xco.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return androidx.camera.core.impl.XR9Xco.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return androidx.camera.core.impl.XR9Xco.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                nuw20tz.BcXKTU.eLbhX59K("C2CameraCaptureResult", "Undefined af mode: " + num);
                return androidx.camera.core.impl.XR9Xco.UNKNOWN;
            }
        }
        return androidx.camera.core.impl.XR9Xco.OFF;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.IMpOqqn eLbhX59K() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return androidx.camera.core.impl.IMpOqqn.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return androidx.camera.core.impl.IMpOqqn.NONE;
        }
        if (iIntValue == 2) {
            return androidx.camera.core.impl.IMpOqqn.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return androidx.camera.core.impl.IMpOqqn.FIRED;
        }
        nuw20tz.BcXKTU.eLbhX59K("C2CameraCaptureResult", "Undefined flash state: " + num);
        return androidx.camera.core.impl.IMpOqqn.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public long eszJ2B0a() {
        Long l10 = (Long) this.aXYSYCVY.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.Jg4Z0Io9 oZ7qYn() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return androidx.camera.core.impl.Jg4Z0Io9.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return androidx.camera.core.impl.Jg4Z0Io9.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return androidx.camera.core.impl.Jg4Z0Io9.CONVERGED;
            }
            if (iIntValue == 3) {
                return androidx.camera.core.impl.Jg4Z0Io9.LOCKED;
            }
            if (iIntValue == 4) {
                return androidx.camera.core.impl.Jg4Z0Io9.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                nuw20tz.BcXKTU.eLbhX59K("C2CameraCaptureResult", "Undefined ae state: " + num);
                return androidx.camera.core.impl.Jg4Z0Io9.UNKNOWN;
            }
        }
        return androidx.camera.core.impl.Jg4Z0Io9.SEARCHING;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.RkdvoZ osx7Pl0E() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return androidx.camera.core.impl.RkdvoZ.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return androidx.camera.core.impl.RkdvoZ.INACTIVE;
        }
        if (iIntValue == 1) {
            return androidx.camera.core.impl.RkdvoZ.METERING;
        }
        if (iIntValue == 2) {
            return androidx.camera.core.impl.RkdvoZ.CONVERGED;
        }
        if (iIntValue == 3) {
            return androidx.camera.core.impl.RkdvoZ.LOCKED;
        }
        nuw20tz.BcXKTU.eLbhX59K("C2CameraCaptureResult", "Undefined awb state: " + num);
        return androidx.camera.core.impl.RkdvoZ.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.JmXmcSi qLLw0g() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return androidx.camera.core.impl.JmXmcSi.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return androidx.camera.core.impl.JmXmcSi.OFF;
        }
        if (iIntValue == 1) {
            return androidx.camera.core.impl.JmXmcSi.ON;
        }
        if (iIntValue == 2) {
            return androidx.camera.core.impl.JmXmcSi.ON_AUTO_FLASH;
        }
        if (iIntValue == 3) {
            return androidx.camera.core.impl.JmXmcSi.ON_ALWAYS_FLASH;
        }
        if (iIntValue == 4) {
            return androidx.camera.core.impl.JmXmcSi.ON_AUTO_FLASH_REDEYE;
        }
        if (iIntValue != 5) {
            return androidx.camera.core.impl.JmXmcSi.UNKNOWN;
        }
        return Build.VERSION.SDK_INT >= 28 ? androidx.camera.core.impl.JmXmcSi.ON_EXTERNAL_FLASH : androidx.camera.core.impl.JmXmcSi.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.LksRT6 rjljd6i() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return androidx.camera.core.impl.LksRT6.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return androidx.camera.core.impl.LksRT6.OFF;
            case 1:
                return androidx.camera.core.impl.LksRT6.AUTO;
            case 2:
                return androidx.camera.core.impl.LksRT6.INCANDESCENT;
            case 3:
                return androidx.camera.core.impl.LksRT6.FLUORESCENT;
            case 4:
                return androidx.camera.core.impl.LksRT6.WARM_FLUORESCENT;
            case 5:
                return androidx.camera.core.impl.LksRT6.DAYLIGHT;
            case 6:
                return androidx.camera.core.impl.LksRT6.CLOUDY_DAYLIGHT;
            case 7:
                return androidx.camera.core.impl.LksRT6.TWILIGHT;
            case 8:
                return androidx.camera.core.impl.LksRT6.SHADE;
            default:
                return androidx.camera.core.impl.LksRT6.UNKNOWN;
        }
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public void zDWsfFRp(irvr1b.GU39Hcg.AAnYcst aAnYcst) {
        super.zDWsfFRp(aAnYcst);
        try {
            Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                aAnYcst.uTIfLNK0(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            nuw20tz.BcXKTU.q1ORKN("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.aXYSYCVY.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            aAnYcst.osx7Pl0E(l10.longValue());
        }
        Float f10 = (Float) this.aXYSYCVY.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            aAnYcst.q1ORKN(f10.floatValue());
        }
        Integer numValueOf = (Integer) this.aXYSYCVY.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            aAnYcst.qLLw0g(numValueOf.intValue());
        }
        Float f11 = (Float) this.aXYSYCVY.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            aAnYcst.oZ7qYn(f11.floatValue());
        }
        Integer num3 = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            irvr1b.GU39Hcg.RFQ3AA8 rfq3aa8 = irvr1b.GU39Hcg.RFQ3AA8.AUTO;
            if (num3.intValue() == 0) {
                rfq3aa8 = irvr1b.GU39Hcg.RFQ3AA8.MANUAL;
            }
            aAnYcst.uYRSwDm(rfq3aa8);
        }
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public CaptureResult zPJpxWz() {
        return this.aXYSYCVY;
    }

    @Override // androidx.camera.core.impl.PGzD6265
    public androidx.camera.core.impl.H8UuVVi ivfTYNl() {
        Integer num = (Integer) this.aXYSYCVY.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return androidx.camera.core.impl.H8UuVVi.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return androidx.camera.core.impl.H8UuVVi.INACTIVE;
            case 1:
            case 3:
                return androidx.camera.core.impl.H8UuVVi.SCANNING;
            case 2:
                return androidx.camera.core.impl.H8UuVVi.PASSIVE_FOCUSED;
            case 4:
                return androidx.camera.core.impl.H8UuVVi.LOCKED_FOCUSED;
            case 5:
                return androidx.camera.core.impl.H8UuVVi.LOCKED_NOT_FOCUSED;
            case 6:
                return androidx.camera.core.impl.H8UuVVi.PASSIVE_NOT_FOCUSED;
            default:
                nuw20tz.BcXKTU.eLbhX59K("C2CameraCaptureResult", AKXHYEfN.sHwJGp + num);
                return androidx.camera.core.impl.H8UuVVi.UNKNOWN;
        }
    }

    public GU39Hcg(CaptureResult captureResult) {
        this(androidx.camera.core.impl.JnxaAci.aXYSYCVY(), captureResult);
    }
}
