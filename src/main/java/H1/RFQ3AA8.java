package H1;

import C1.JQAVH;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static String[] aXYSYCVY = {"x", "y", SFMiYa.WIDTH, "height"};
    public static float eLbhX59K = Resources.getSystem().getDisplayMetrics().density;
    public static WindowManager eszJ2B0a;

    public static class AAnYcst {
        public final float aXYSYCVY;
        public final float eszJ2B0a;

        public AAnYcst(float f10, float f11) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
        }
    }

    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[JQAVH.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[JQAVH.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static AAnYcst aXYSYCVY(JSONObject jSONObject) {
        float fEszJ2B0a;
        float fEszJ2B0a2;
        if (eszJ2B0a != null) {
            Point point = new Point(0, 0);
            eszJ2B0a.getDefaultDisplay().getRealSize(point);
            fEszJ2B0a = eszJ2B0a(point.x);
            fEszJ2B0a2 = eszJ2B0a(point.y);
        } else {
            fEszJ2B0a = 0.0f;
            fEszJ2B0a2 = 0.0f;
        }
        return new AAnYcst(fEszJ2B0a, fEszJ2B0a2);
    }

    public static void dUI84(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with setting has window focus", e10);
        }
    }

    public static JSONObject eLbhX59K(int i10, int i11, int i12, int i13) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", eszJ2B0a(i10));
            jSONObject.put("y", eszJ2B0a(i11));
            jSONObject.put(SFMiYa.WIDTH, eszJ2B0a(i12));
            jSONObject.put("height", eszJ2B0a(i13));
            return jSONObject;
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with creating viewStateObject", e10);
            return jSONObject;
        }
    }

    public static float eszJ2B0a(int i10) {
        return i10 / eLbhX59K;
    }

    public static void ivfTYNl(JSONObject jSONObject, JQAVH jqavh) {
        try {
            jSONObject.put("noOutputDevice", qLLw0g(jqavh));
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with setting output device status", e10);
        }
    }

    public static boolean jAM6dcNA(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    public static boolean mTWLV(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!q1ORKN(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            if (!jSONArrayOptJSONArray.optString(i10, "").equals(jSONArrayOptJSONArray2.optString(i10, ""))) {
                return false;
            }
        }
        return true;
    }

    public static boolean n84TFkA9(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && rtsRj(jSONObject, jSONObject2) && oyaOvpOs(jSONObject, jSONObject2) && jAM6dcNA(jSONObject, jSONObject2) && rJCQt16(jSONObject, jSONObject2) && mTWLV(jSONObject, jSONObject2) && yxejkub(jSONObject, jSONObject2);
    }

    public static void oZ7qYn(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with setting ad session id", e10);
        }
    }

    public static void osx7Pl0E(JSONObject jSONObject, I1.AAnYcst.MY3jR mY3jR) {
        E1.N1vNRFSd n1vNRFSdEszJ2B0a = mY3jR.eszJ2B0a();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = mY3jR.eLbhX59K().iterator();
        while (it2.hasNext()) {
            jSONArray.put((String) it2.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", n1vNRFSdEszJ2B0a.zDWsfFRp());
            jSONObject.put("friendlyObstructionPurpose", n1vNRFSdEszJ2B0a.aXYSYCVY());
            jSONObject.put("friendlyObstructionReason", n1vNRFSdEszJ2B0a.eszJ2B0a());
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with setting friendly obstruction", e10);
        }
    }

    public static boolean oyaOvpOs(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    public static boolean q1ORKN(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    public static boolean qLLw0g(JQAVH jqavh) {
        return MY3jR.eszJ2B0a[jqavh.ordinal()] == 1;
    }

    public static boolean rJCQt16(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    public static void rjljd6i(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e10) {
            LNd998w.aXYSYCVY("JSONException during JSONObject.put for name [" + str + "]", e10);
        }
    }

    public static boolean rtsRj(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : aXYSYCVY) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    public static void uTIfLNK0(JSONObject jSONObject) {
        AAnYcst aAnYcstAXYSYCVY = aXYSYCVY(jSONObject);
        try {
            jSONObject.put(SFMiYa.WIDTH, aAnYcstAXYSYCVY.eszJ2B0a);
            jSONObject.put("height", aAnYcstAXYSYCVY.aXYSYCVY);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public static void uYRSwDm(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e10) {
            LNd998w.aXYSYCVY("Error with setting not visible reason", e10);
        }
    }

    public static boolean yxejkub(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!q1ORKN(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            if (!n84TFkA9(jSONArrayOptJSONArray.optJSONObject(i10), jSONArrayOptJSONArray2.optJSONObject(i10))) {
                return false;
            }
        }
        return true;
    }

    public static void zDWsfFRp(Context context) {
        if (context != null) {
            eLbhX59K = context.getResources().getDisplayMetrics().density;
            eszJ2B0a = (WindowManager) context.getSystemService("window");
        }
    }

    public static void zPJpxWz(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
