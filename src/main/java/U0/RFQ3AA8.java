package U0;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.preference.PreferenceManager;
import android.view.Display;
import android.view.WindowManager;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public Point aXYSYCVY;
    public Point eLbhX59K;
    public final Context eszJ2B0a;

    public RFQ3AA8(Context context) {
        this.eszJ2B0a = context;
    }

    public Point aXYSYCVY() {
        return this.eLbhX59K;
    }

    public void dUI84(Camera camera, boolean z10) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters == null) {
            return;
        }
        parameters.flatten();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.eszJ2B0a);
        osx7Pl0E(parameters, defaultSharedPreferences, z10);
        LNd998w.osx7Pl0E(parameters, defaultSharedPreferences.getBoolean("preferences_auto_focus", true), defaultSharedPreferences.getBoolean("preferences_disable_continuous_focus", true), z10);
        if (!z10) {
            if (defaultSharedPreferences.getBoolean("preferences_invert_scan", false)) {
                LNd998w.oZ7qYn(parameters);
            }
            if (!defaultSharedPreferences.getBoolean("preferences_disable_barcode_scene_mode", true)) {
                LNd998w.zDWsfFRp(parameters);
            }
            if (!defaultSharedPreferences.getBoolean("preferences_disable_metering", true)) {
                LNd998w.qLLw0g(parameters);
                LNd998w.dUI84(parameters);
                LNd998w.rjljd6i(parameters);
            }
        }
        Point point = this.eLbhX59K;
        parameters.setPreviewSize(point.x, point.y);
        parameters.flatten();
        if (Build.MODEL.equalsIgnoreCase("nexus 5x")) {
            camera.setDisplayOrientation(270);
        } else {
            camera.setDisplayOrientation(90);
        }
        camera.setParameters(parameters);
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (previewSize != null) {
            Point point2 = this.eLbhX59K;
            if (point2.x == previewSize.width && point2.y == previewSize.height) {
                return;
            }
            Point point3 = this.eLbhX59K;
            int i10 = point3.x;
            int i11 = point3.y;
            Point point4 = this.eLbhX59K;
            point4.x = previewSize.width;
            point4.y = previewSize.height;
        }
    }

    public Point eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a(Camera.Parameters parameters, boolean z10, boolean z11) {
        LNd998w.zPJpxWz(parameters, z10);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.eszJ2B0a);
        if (z11 || defaultSharedPreferences.getBoolean("preferences_disable_exposure", true)) {
            return;
        }
        LNd998w.ivfTYNl(parameters, z10);
    }

    public void ivfTYNl(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Display defaultDisplay = ((WindowManager) this.eszJ2B0a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.aXYSYCVY = point;
        Objects.toString(this.aXYSYCVY);
        this.eLbhX59K = LNd998w.aXYSYCVY(parameters, this.aXYSYCVY);
        Objects.toString(this.eLbhX59K);
    }

    public void oZ7qYn(Camera camera, boolean z10) {
        Camera.Parameters parameters = camera.getParameters();
        eszJ2B0a(parameters, z10, false);
        camera.setParameters(parameters);
    }

    public final void osx7Pl0E(Camera.Parameters parameters, SharedPreferences sharedPreferences, boolean z10) {
        eszJ2B0a(parameters, XbU7b.readPref(sharedPreferences) == XbU7b.ON, z10);
    }

    public boolean zDWsfFRp(Camera camera) {
        Camera.Parameters parameters;
        String flashMode;
        return (camera == null || (parameters = camera.getParameters()) == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }
}
