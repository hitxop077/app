package p400n0;

import Q.AAnYcst;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p306k.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc {
    public final Map aXYSYCVY = Collections.synchronizedMap(new HashMap());
    public final AAnYcst eszJ2B0a;

    public NUIvmoc(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public void eszJ2B0a(String str, com.google.firebase.remoteconfig.internal.AAnYcst aAnYcst) {
        JSONObject jSONObjectOptJSONObject;
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get();
        if (mY3jR == null) {
            return;
        }
        JSONObject jSONObjectRjljd6i = aAnYcst.rjljd6i();
        if (jSONObjectRjljd6i.length() < 1) {
            return;
        }
        JSONObject jSONObjectDUI84 = aAnYcst.dUI84();
        if (jSONObjectDUI84.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectRjljd6i.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.aXYSYCVY) {
                try {
                    if (strOptString.equals(this.aXYSYCVY.get(str))) {
                        return;
                    }
                    this.aXYSYCVY.put(str, strOptString);
                    Bundle bundle = new Bundle();
                    bundle.putString("arm_key", str);
                    bundle.putString("arm_value", jSONObjectDUI84.optString(str));
                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                    mY3jR.eLbhX59K("fp", "personalization_assignment", bundle);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_fpid", strOptString);
                    mY3jR.eLbhX59K("fp", "_fpc", bundle2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
