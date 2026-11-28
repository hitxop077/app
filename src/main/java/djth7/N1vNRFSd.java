package djth7;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.GraphRequest;
import dwu4u.RkdvoZ;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static SensorManager eLbhX59K;
    public static String ivfTYNl;
    public static volatile boolean oZ7qYn;
    public static Bv3FS zDWsfFRp;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final VVpVRy aXYSYCVY = new VVpVRy();
    public static final AtomicBoolean osx7Pl0E = new AtomicBoolean(true);
    public static final AtomicBoolean dUI84 = new AtomicBoolean(false);

    public static final String dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return null;
        }
        try {
            if (ivfTYNl == null) {
                ivfTYNl = UUID.randomUUID().toString();
            }
            String str = ivfTYNl;
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return null;
        }
    }

    public static final void ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            osx7Pl0E.set(false);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final boolean oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return false;
        }
        try {
            return dUI84.get();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return false;
        }
    }

    public static final void osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            osx7Pl0E.set(true);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void q1ORKN(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (osx7Pl0E.get()) {
                W7Cnq5.osx7Pl0E.eszJ2B0a().ivfTYNl(activity);
                Context applicationContext = activity.getApplicationContext();
                final String strUTIfLNK0 = O5Z56VT6.uTIfLNK0();
                final dwu4u.GU39Hcg gU39HcgOsx7Pl0E = dwu4u.Bv3FS.osx7Pl0E(strUTIfLNK0);
                if (Intrinsics.areEqual(gU39HcgOsx7Pl0E == null ? null : Boolean.valueOf(gU39HcgOsx7Pl0E.eLbhX59K()), Boolean.TRUE) || eszJ2B0a.rjljd6i()) {
                    SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
                    if (sensorManager == null) {
                        return;
                    }
                    eLbhX59K = sensorManager;
                    Sensor defaultSensor = sensorManager.getDefaultSensor(1);
                    Bv3FS bv3FS = new Bv3FS(activity);
                    zDWsfFRp = bv3FS;
                    VVpVRy vVpVRy = aXYSYCVY;
                    vVpVRy.eszJ2B0a(new VVpVRy.AAnYcst() { // from class: djth7.RFQ3AA8
                        @Override // djth7.VVpVRy.AAnYcst
                        public final void eszJ2B0a() {
                            N1vNRFSd.uTIfLNK0(gU39HcgOsx7Pl0E, strUTIfLNK0);
                        }
                    });
                    sensorManager.registerListener(vVpVRy, defaultSensor, 2);
                    if (gU39HcgOsx7Pl0E != null && gU39HcgOsx7Pl0E.eLbhX59K()) {
                        bv3FS.oZ7qYn();
                    }
                }
                N1vNRFSd n1vNRFSd = eszJ2B0a;
                if (!n1vNRFSd.rjljd6i() || dUI84.get()) {
                    return;
                }
                n1vNRFSd.eLbhX59K(strUTIfLNK0);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void qLLw0g(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (osx7Pl0E.get()) {
                W7Cnq5.osx7Pl0E.eszJ2B0a().oZ7qYn(activity);
                Bv3FS bv3FS = zDWsfFRp;
                if (bv3FS != null) {
                    bv3FS.q1ORKN();
                }
                SensorManager sensorManager = eLbhX59K;
                if (sensorManager == null) {
                    return;
                }
                sensorManager.unregisterListener(aXYSYCVY);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void uTIfLNK0(dwu4u.GU39Hcg gU39Hcg, String appId) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(appId, "$appId");
            boolean z10 = gU39Hcg != null && gU39Hcg.eLbhX59K();
            boolean zJAM6dcNA = O5Z56VT6.jAM6dcNA();
            if (z10 && zJAM6dcNA) {
                eszJ2B0a.eLbhX59K(appId);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void uYRSwDm(boolean z10) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            dUI84.set(z10);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void zDWsfFRp(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            dwu4u.MY3jR mY3jRIvfTYNl = dwu4u.MY3jR.osx7Pl0E.ivfTYNl(O5Z56VT6.q1ORKN());
            JSONArray jSONArray = new JSONArray();
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            jSONArray.put(str2);
            if ((mY3jRIvfTYNl == null ? null : mY3jRIvfTYNl.oZ7qYn()) != null) {
                jSONArray.put(mY3jRIvfTYNl.oZ7qYn());
            } else {
                jSONArray.put("");
            }
            jSONArray.put("0");
            jSONArray.put(hby71.W7Cnq5.osx7Pl0E() ? "1" : "0");
            Locale localeEImdmIyv = RkdvoZ.eImdmIyv();
            jSONArray.put(localeEImdmIyv.getLanguage() + '_' + ((Object) localeEImdmIyv.getCountry()));
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "extInfoArray.toString()");
            bundle.putString("device_session_id", dUI84());
            bundle.putString("extinfo", string);
            GraphRequest.RFQ3AA8 rfq3aa8 = GraphRequest.uYRSwDm;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            boolean z10 = true;
            String str3 = String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
            JSONObject jSONObjectELbhX59K = rfq3aa8.nyeBEo(null, str3, bundle, null).qLLw0g().eLbhX59K();
            AtomicBoolean atomicBoolean = dUI84;
            if (jSONObjectELbhX59K == null || !jSONObjectELbhX59K.optBoolean("is_app_indexing_enabled", false)) {
                z10 = false;
            }
            atomicBoolean.set(z10);
            if (atomicBoolean.get()) {
                Bv3FS bv3FS = zDWsfFRp;
                if (bv3FS != null) {
                    bv3FS.oZ7qYn();
                }
            } else {
                ivfTYNl = null;
            }
            oZ7qYn = false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void zPJpxWz(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            W7Cnq5.osx7Pl0E.eszJ2B0a().osx7Pl0E(activity);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public final void eLbhX59K(final String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (oZ7qYn) {
                return;
            }
            oZ7qYn = true;
            O5Z56VT6.rtsRj().execute(new Runnable() { // from class: djth7.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.zDWsfFRp(str);
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final boolean rjljd6i() {
        btgy23u.MY3jR.zDWsfFRp(this);
        return false;
    }
}
