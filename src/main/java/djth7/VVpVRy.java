package djth7;

import Jk.lHPv.dmEsJK;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class VVpVRy implements SensorEventListener {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public AAnYcst njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void eszJ2B0a(AAnYcst aAnYcst) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            this.njNibPNp = aAnYcst;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(sensor, "sensor");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (!btgy23u.MY3jR.zDWsfFRp(this)) {
            try {
                Intrinsics.checkNotNullParameter(sensorEvent, dmEsJK.eFgfpfstUg);
                AAnYcst aAnYcst = this.njNibPNp;
                if (aAnYcst != null) {
                    float[] fArr = sensorEvent.values;
                    double d10 = fArr[0] / 9.80665f;
                    double d11 = fArr[1] / 9.80665f;
                    double d12 = fArr[2] / 9.80665f;
                    if (Math.sqrt((d10 * d10) + (d11 * d11) + (d12 * d12)) > 2.3d) {
                        aAnYcst.eszJ2B0a();
                    }
                }
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        }
    }
}
