package bcbyb2;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.LIN30P;
import java.util.Arrays;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Y1YjOjK6 {
    public final Bundle aXYSYCVY;
    public Bundle eLbhX59K;
    public final String eszJ2B0a;
    public final /* synthetic */ JWMyM zDWsfFRp;

    public Y1YjOjK6(JWMyM jWMyM, String str, Bundle bundle) {
        this.zDWsfFRp = jWMyM;
        f5zilcb.VVpVRy.dUI84(str);
        this.eszJ2B0a = str;
        this.aXYSYCVY = new Bundle();
    }

    public final void aXYSYCVY(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor editorEdit = this.zDWsfFRp.egsKh().edit();
        if (bundle.size() == 0) {
            editorEdit.remove(this.eszJ2B0a);
        } else {
            editorEdit.putString(this.eszJ2B0a, eLbhX59K(bundle));
        }
        editorEdit.apply();
        this.eLbhX59K = bundle;
    }

    public final String eLbhX59K(Bundle bundle) {
        JSONArray jSONArray = new JSONArray();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("n", str);
                    if (LIN30P.eszJ2B0a() && this.zDWsfFRp.eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
                        if (obj instanceof String) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", String.valueOf(obj));
                            jSONObject.put("t", "d");
                        } else {
                            this.zDWsfFRp.dUI84().gA0EO().aXYSYCVY("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } else {
                        jSONObject.put("v", String.valueOf(obj));
                        if (obj instanceof String) {
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("t", "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put("t", "d");
                        } else {
                            this.zDWsfFRp.dUI84().gA0EO().aXYSYCVY("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e10) {
                    this.zDWsfFRp.dUI84().gA0EO().aXYSYCVY("Cannot serialize bundle value to SharedPreferences", e10);
                }
            }
        }
        return jSONArray.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    public final Bundle eszJ2B0a() {
        byte b10;
        if (this.eLbhX59K == null) {
            String string = this.zDWsfFRp.egsKh().getString(this.eszJ2B0a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals(RMYshdd.fwtkP)) {
                                                b10 = 4;
                                            } else {
                                                b10 = -1;
                                            }
                                        } else if (string3.equals("ia")) {
                                            b10 = 3;
                                        } else {
                                            b10 = -1;
                                        }
                                    } else if (string3.equals("s")) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b10 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b10 == 2) {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            } else if (b10 != 3) {
                                if (b10 != 4) {
                                    this.zDWsfFRp.dUI84().gA0EO().aXYSYCVY("Unrecognized persisted bundle type. Type", string3);
                                } else if (LIN30P.eszJ2B0a() && this.zDWsfFRp.eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                    int length = jSONArray2.length();
                                    long[] jArr = new long[length];
                                    for (int i11 = 0; i11 < length; i11++) {
                                        jArr[i11] = jSONArray2.optLong(i11);
                                    }
                                    bundle.putLongArray(string2, jArr);
                                }
                            } else if (LIN30P.eszJ2B0a() && this.zDWsfFRp.eLbhX59K().jAM6dcNA(Qq2TyU2J.pfHToxF)) {
                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                int length2 = jSONArray3.length();
                                int[] iArr = new int[length2];
                                for (int i12 = 0; i12 < length2; i12++) {
                                    iArr[i12] = jSONArray3.optInt(i12);
                                }
                                bundle.putIntArray(string2, iArr);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.zDWsfFRp.dUI84().gA0EO().eszJ2B0a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.eLbhX59K = bundle;
                } catch (JSONException unused2) {
                    this.zDWsfFRp.dUI84().gA0EO().eszJ2B0a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.eLbhX59K == null) {
                this.eLbhX59K = this.aXYSYCVY;
            }
        }
        return this.eLbhX59K;
    }
}
