package mhwsu0;

import android.content.SharedPreferences;
import android.view.View;
import dwu4u.RkdvoZ;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static SharedPreferences eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Map aXYSYCVY = new LinkedHashMap();
    public static final AtomicBoolean zDWsfFRp = new AtomicBoolean(false);

    public static final String aXYSYCVY(View view, String text) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(text, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", text);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = yowbxd6.XbU7b.zPJpxWz(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            return RkdvoZ.rCZ0V(jSONObject.toString());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
            return null;
        }
    }

    public static final void eszJ2B0a(String pathID, String predictedEvent) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(pathID, "pathID");
            Intrinsics.checkNotNullParameter(predictedEvent, "predictedEvent");
            if (!zDWsfFRp.get()) {
                eszJ2B0a.eLbhX59K();
            }
            Map map = aXYSYCVY;
            map.put(pathID, predictedEvent);
            SharedPreferences sharedPreferences = eLbhX59K;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shardPreferences");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            editorEdit.putString("SUGGESTED_EVENTS_HISTORY", RkdvoZ.htsFy(MapsKt.toMap(map))).apply();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final String zDWsfFRp(String pathID) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(pathID, "pathID");
            Map map = aXYSYCVY;
            if (map.containsKey(pathID)) {
                return (String) map.get(pathID);
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
            return null;
        }
    }

    public final void eLbhX59K() {
        String str = "";
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = zDWsfFRp;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");
            eLbhX59K = sharedPreferences;
            Map map = aXYSYCVY;
            RkdvoZ rkdvoZ = RkdvoZ.eszJ2B0a;
            SharedPreferences sharedPreferences2 = eLbhX59K;
            if (sharedPreferences2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shardPreferences");
                throw null;
            }
            String string = sharedPreferences2.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(RkdvoZ.kOOHmYh(str));
            atomicBoolean.set(true);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
