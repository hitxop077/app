package p610u;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import p579t.W7Cnq5;
import p640v.AAnYcst;
import p640v.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements AAnYcst, AAnYcst {
    public MY3jR eszJ2B0a;

    public static String aXYSYCVY(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // p640v.AAnYcst
    public void eszJ2B0a(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        W7Cnq5.osx7Pl0E().aXYSYCVY("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // p610u.AAnYcst
    public void jAM6dcNA(String str, Bundle bundle) {
        MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            try {
                mY3jR.eszJ2B0a("$A$:" + aXYSYCVY(str, bundle));
            } catch (JSONException unused) {
                W7Cnq5.osx7Pl0E().qLLw0g("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
