package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GMtmhHQ {
    public final MY3jR aXYSYCVY;
    public final String eLbhX59K;
    public final Map eszJ2B0a = new HashMap();
    public ZTkvew3 zDWsfFRp = null;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface MY3jR {
        Object aXYSYCVY(CameraCharacteristics.Key key);

        CameraCharacteristics eszJ2B0a();
    }

    public GMtmhHQ(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.aXYSYCVY = new RkdvoZ(cameraCharacteristics);
        } else {
            this.aXYSYCVY = new IMpOqqn(cameraCharacteristics);
        }
        this.eLbhX59K = str;
    }

    public static GMtmhHQ qLLw0g(CameraCharacteristics cameraCharacteristics, String str) {
        return new GMtmhHQ(cameraCharacteristics, str);
    }

    public String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean dUI84(CameraCharacteristics.Key key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public int eLbhX59K() {
        Integer num = (!osx7Pl0E() || Build.VERSION.SDK_INT < 35) ? null : (Integer) eszJ2B0a(CameraCharacteristics.FLASH_TORCH_STRENGTH_DEFAULT_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public Object eszJ2B0a(CameraCharacteristics.Key key) {
        if (dUI84(key)) {
            return this.aXYSYCVY.aXYSYCVY(key);
        }
        synchronized (this) {
            try {
                Object obj = this.eszJ2B0a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object objAXYSYCVY = this.aXYSYCVY.aXYSYCVY(key);
                if (objAXYSYCVY != null) {
                    this.eszJ2B0a.put(key, objAXYSYCVY);
                }
                return objAXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ZTkvew3 ivfTYNl() {
        if (this.zDWsfFRp == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) eszJ2B0a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                this.zDWsfFRp = ZTkvew3.rjljd6i(streamConfigurationMap, new pahtxf.SFMiYa(this.eLbhX59K));
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.zDWsfFRp;
    }

    public boolean oZ7qYn() {
        return osx7Pl0E() && Build.VERSION.SDK_INT >= 35 && zDWsfFRp() > 1;
    }

    public final boolean osx7Pl0E() {
        Boolean bool = (Boolean) eszJ2B0a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        return bool != null && bool.booleanValue();
    }

    public boolean rjljd6i() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.aXYSYCVY.aXYSYCVY(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public int zDWsfFRp() {
        Integer num = (!osx7Pl0E() || Build.VERSION.SDK_INT < 35) ? null : (Integer) eszJ2B0a(CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    public CameraCharacteristics zPJpxWz() {
        return this.aXYSYCVY.eszJ2B0a();
    }
}
