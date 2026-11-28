package net.one97.paytm.utils;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.Jgaqro;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FOuNY {
    public static Sensor dUI84;
    public static int ivfTYNl;
    public static int oZ7qYn;
    public static SensorManager osx7Pl0E;
    public static float rjljd6i;
    public static final FOuNY eszJ2B0a = new FOuNY();
    public static final String aXYSYCVY = "ScreenBrightnessUtils";
    public static final int eLbhX59K = 200;
    public static int zDWsfFRp = 80;
    public static final MY3jR zPJpxWz = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
            String unused = FOuNY.aXYSYCVY;
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.sensor.getType() != 5) {
                String unused = FOuNY.aXYSYCVY;
                event.sensor.getType();
            } else {
                FOuNY fOuNY = FOuNY.eszJ2B0a;
                fOuNY.mTWLV((int) event.values[0]);
                String unused2 = FOuNY.aXYSYCVY;
                fOuNY.rjljd6i();
            }
        }
    }

    public static final void uTIfLNK0(Context context, Window window) {
        Sensor sensor;
        try {
            SensorManager sensorManager = osx7Pl0E;
            if (sensorManager != null && (sensor = dUI84) != null && sensorManager != null) {
                sensorManager.unregisterListener(zPJpxWz, sensor);
            }
            eszJ2B0a.zDWsfFRp(context, window);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public final void aXYSYCVY(Window window, Context context) throws Settings.SettingNotFoundException {
        if (Jgaqro.eszJ2B0a.eszJ2B0a().myMyVU(context)) {
            ivfTYNl = -2;
            uYRSwDm(context);
        } else {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = ivfTYNl / 100;
            window.setAttributes(attributes);
            Settings.System.getInt(window.getContext().getContentResolver(), "screen_brightness");
        }
    }

    public final int dUI84() {
        return oZ7qYn("scrBrt", zDWsfFRp);
    }

    public final void ivfTYNl() {
        Sensor sensor;
        try {
            SensorManager sensorManager = osx7Pl0E;
            if (sensorManager != null && (sensor = dUI84) != null && sensorManager != null) {
                sensorManager.unregisterListener(zPJpxWz, sensor);
            }
            osx7Pl0E = null;
            dUI84 = null;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public final void mTWLV(int i10) {
        oZ7qYn = i10;
    }

    public final int oZ7qYn(String str, int i10) {
        return Jgaqro.eszJ2B0a.eszJ2B0a().aNB31q(str, i10);
    }

    public final int osx7Pl0E() {
        return oZ7qYn("ambLightThres", eLbhX59K);
    }

    public final void q1ORKN(final Context context, final Window window) {
        try {
            ivfTYNl();
            Object systemService = context.getSystemService("sensor");
            SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
            osx7Pl0E = sensorManager;
            Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(5) : null;
            dUI84 = defaultSensor;
            if (defaultSensor != null) {
                SensorManager sensorManager2 = osx7Pl0E;
                if (sensorManager2 != null) {
                    sensorManager2.registerListener(zPJpxWz, defaultSensor, 2);
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.utils.EfnyevO
                    @Override // java.lang.Runnable
                    public final void run() {
                        FOuNY.uTIfLNK0(context, window);
                    }
                }, 300L);
            }
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            ivfTYNl();
        }
    }

    public final int qLLw0g() {
        return ivfTYNl;
    }

    public final int rjljd6i() {
        return oZ7qYn;
    }

    public final void uYRSwDm(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            int i10 = ivfTYNl;
            if (i10 == -1) {
                str = "not_applied";
            } else {
                str = i10 == -2 ? "skipped" : Ac.RFQ3AA8.GTM_KEY_PDP_OFFER_APPLIED;
            }
            String str2 = str;
            MathKt.roundToInt(rjljd6i);
            Jgaqro.eszJ2B0a.eszJ2B0a().yiLiUsMh(context, "auto_brightness", str2, String.valueOf(MathKt.roundToInt(rjljd6i)), String.valueOf(ivfTYNl), String.valueOf(((oZ7qYn + 50) / 100) * 100), "", "ScreenBrightnessUtils", "Jarvis");
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
    }

    public final void yxejkub(Context context, Window windows) {
        int i10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windows, "windows");
        Jgaqro jgaqro = Jgaqro.eszJ2B0a;
        if ((!jgaqro.eszJ2B0a().bsO5Vo(context) && !jgaqro.eszJ2B0a().myMyVU(context)) || (i10 = ivfTYNl) == -1 || i10 == -2) {
            return;
        }
        if (ivfTYNl != 0) {
            aXYSYCVY(windows, context);
        } else {
            q1ORKN(context, windows);
        }
    }

    public final void zDWsfFRp(Context context, Window window) {
        if (oZ7qYn >= osx7Pl0E()) {
            try {
                rjljd6i = (Settings.System.getInt(context.getContentResolver(), "screen_brightness") / 255.0f) * 100;
                int iDUI84 = dUI84();
                if (rjljd6i < iDUI84) {
                    ivfTYNl = iDUI84;
                    aXYSYCVY(window, context);
                } else {
                    ivfTYNl = -1;
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
                e10.getMessage();
            }
        } else {
            osx7Pl0E();
            ivfTYNl = -1;
        }
        uYRSwDm(context);
    }

    public final float zPJpxWz() {
        return rjljd6i;
    }
}
