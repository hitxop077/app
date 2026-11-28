package com.google.android.exoplayer2.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import qukrtz9r.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements SensorEventListener {
    public final InterfaceC0844MY3jR[] fdmP9GD;
    public boolean vskcqLTQ;
    public final Display xINpNt2d;
    public final float[] njNibPNp = new float[16];
    public final float[] vo5p9AUA = new float[16];
    public final float[] gmzPK = new float[16];
    public final float[] zYD7SXW6 = new float[3];

    /* JADX INFO: renamed from: com.google.android.exoplayer2.video.spherical.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0844MY3jR {
        void eszJ2B0a(float[] fArr, float f10);
    }

    public MY3jR(Display display, InterfaceC0844MY3jR... interfaceC0844MY3jRArr) {
        this.xINpNt2d = display;
        this.fdmP9GD = interfaceC0844MY3jRArr;
    }

    public static void ivfTYNl(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    public final void aXYSYCVY(float[] fArr, float f10) {
        for (InterfaceC0844MY3jR interfaceC0844MY3jR : this.fdmP9GD) {
            interfaceC0844MY3jR.eszJ2B0a(fArr, f10);
        }
    }

    public final void eLbhX59K(float[] fArr) {
        if (!this.vskcqLTQ) {
            RFQ3AA8.eszJ2B0a(this.gmzPK, fArr);
            this.vskcqLTQ = true;
        }
        float[] fArr2 = this.vo5p9AUA;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.vo5p9AUA, 0, this.gmzPK, 0);
    }

    public final float eszJ2B0a(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.vo5p9AUA);
        SensorManager.getOrientation(this.vo5p9AUA, this.zYD7SXW6);
        return this.zYD7SXW6[2];
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.njNibPNp, sensorEvent.values);
        zDWsfFRp(this.njNibPNp, this.xINpNt2d.getRotation());
        float fEszJ2B0a = eszJ2B0a(this.njNibPNp);
        ivfTYNl(this.njNibPNp);
        eLbhX59K(this.njNibPNp);
        aXYSYCVY(this.njNibPNp, fEszJ2B0a);
    }

    public final void zDWsfFRp(float[] fArr, int i10) {
        if (i10 != 0) {
            int i11 = 129;
            int i12 = 1;
            if (i10 == 1) {
                i12 = 129;
                i11 = 2;
            } else if (i10 == 2) {
                i12 = 130;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                i11 = 130;
            }
            float[] fArr2 = this.vo5p9AUA;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.vo5p9AUA, i11, i12, fArr);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
