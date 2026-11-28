package S0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.preference.PreferenceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements SensorEventListener {
    public Sensor gmzPK;
    public final Context njNibPNp;
    public U0.N1vNRFSd vo5p9AUA;

    public MY3jR(Context context) {
        this.njNibPNp = context;
    }

    public void aXYSYCVY() {
        if (this.gmzPK != null) {
            ((SensorManager) this.njNibPNp.getSystemService("sensor")).unregisterListener(this);
            this.vo5p9AUA = null;
            this.gmzPK = null;
        }
    }

    public void eszJ2B0a(U0.N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
        if (U0.XbU7b.readPref(PreferenceManager.getDefaultSharedPreferences(this.njNibPNp)) == U0.XbU7b.AUTO) {
            SensorManager sensorManager = (SensorManager) this.njNibPNp.getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(5);
            this.gmzPK = defaultSensor;
            if (defaultSensor != null) {
                sensorManager.registerListener(this, defaultSensor, 3);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f10 = sensorEvent.values[0];
        U0.N1vNRFSd n1vNRFSd = this.vo5p9AUA;
        if (n1vNRFSd != null) {
            if (f10 <= 45.0f) {
                n1vNRFSd.uTIfLNK0(true);
            } else if (f10 >= 450.0f) {
                n1vNRFSd.uTIfLNK0(false);
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
