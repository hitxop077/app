package mhwsu0;

import android.app.Activity;
import dwu4u.Bv3FS;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static final Set eLbhX59K = new LinkedHashSet();
    public static final Set zDWsfFRp = new LinkedHashSet();

    public static final synchronized void aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            O5Z56VT6.rtsRj().execute(new Runnable() { // from class: mhwsu0.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    N1vNRFSd.eLbhX59K();
                }
            });
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final void eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = aXYSYCVY;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            eszJ2B0a.zDWsfFRp();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final boolean ivfTYNl(String event) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return zDWsfFRp.contains(event);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return false;
        }
    }

    public static final void oZ7qYn(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (!aXYSYCVY.get() || !MY3jR.osx7Pl0E() || (eLbhX59K.isEmpty() && zDWsfFRp.isEmpty())) {
                    W7Cnq5.zYD7SXW6.aXYSYCVY(activity);
                    return;
                }
                W7Cnq5.zYD7SXW6.eszJ2B0a(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
        }
    }

    public static final boolean osx7Pl0E(String event) {
        if (btgy23u.MY3jR.zDWsfFRp(N1vNRFSd.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return eLbhX59K.contains(event);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, N1vNRFSd.class);
            return false;
        }
    }

    public final void dUI84(String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    Set set = eLbhX59K;
                    String string = jSONArray2.getString(i11);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    set.add(string);
                    if (i12 >= length2) {
                        break;
                    } else {
                        i11 = i12;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i13 = i10 + 1;
                Set set2 = zDWsfFRp;
                String string2 = jSONArray.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string2, "jsonArray.getString(i)");
                set2.add(string2);
                if (i13 >= length) {
                    return;
                } else {
                    i10 = i13;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void zDWsfFRp() {
        String strYxejkub;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            dwu4u.GU39Hcg gU39HcgRJCQt16 = Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
            if (gU39HcgRJCQt16 != null && (strYxejkub = gU39HcgRJCQt16.yxejkub()) != null) {
                dUI84(strYxejkub);
                if (eLbhX59K.isEmpty() && zDWsfFRp.isEmpty()) {
                    return;
                }
                spfdptq.XbU7b xbU7b = spfdptq.XbU7b.eszJ2B0a;
                File fileQ1ORKN = spfdptq.XbU7b.q1ORKN(spfdptq.XbU7b.MY3jR.MTML_APP_EVENT_PREDICTION);
                if (fileQ1ORKN == null) {
                    return;
                }
                MY3jR.zDWsfFRp(fileQ1ORKN);
                Activity activityQ1ORKN = hby71.XbU7b.q1ORKN();
                if (activityQ1ORKN != null) {
                    oZ7qYn(activityQ1ORKN);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
