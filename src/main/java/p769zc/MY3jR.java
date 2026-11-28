package p769zc;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements SensorEventListener {
    public static final C2396MY3jR gmzPK = new C2396MY3jR(null);
    public static float zYD7SXW6;
    public final SensorManager njNibPNp;
    public final Sensor vo5p9AUA;

    /* JADX INFO: renamed from: zc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2396MY3jR {
        public /* synthetic */ C2396MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float eszJ2B0a() {
            return MY3jR.zYD7SXW6;
        }

        public C2396MY3jR() {
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.njNibPNp = sensorManager;
        this.vo5p9AUA = sensorManager.getDefaultSensor(1);
    }

    public static final float aXYSYCVY() {
        return gmzPK.eszJ2B0a();
    }

    public final void eLbhX59K() {
        Sensor sensor = this.vo5p9AUA;
        if (sensor != null) {
            this.njNibPNp.registerListener(this, sensor, 2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.sensor.getType() != 1) {
            return;
        }
        float[] fArr = event.values;
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        zYD7SXW6 = Math.abs(((float) Math.sqrt(((f10 * f10) + (f11 * f11)) + (f12 * f12))) - 9.80665f);
    }

    public final void zDWsfFRp() {
        this.njNibPNp.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
