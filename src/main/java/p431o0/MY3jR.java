package p431o0;

import com.google.firebase.remoteconfig.internal.AAnYcst;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p369m0.Lx1jI;
import p400n0.N1vNRFSd;
import p490q0.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public N1vNRFSd aXYSYCVY;
    public N1vNRFSd eszJ2B0a;

    public MY3jR(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = n1vNRFSd2;
    }

    public static MY3jR eszJ2B0a(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2) {
        return new MY3jR(n1vNRFSd, n1vNRFSd2);
    }

    public static String zDWsfFRp(N1vNRFSd n1vNRFSd, String str) {
        AAnYcst aAnYcstOsx7Pl0E = n1vNRFSd.osx7Pl0E();
        if (aAnYcstOsx7Pl0E == null) {
            return null;
        }
        try {
            return aAnYcstOsx7Pl0E.dUI84().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public p490q0.N1vNRFSd aXYSYCVY(AAnYcst aAnYcst) throws Lx1jI {
        JSONArray jSONArrayZPJpxWz = aAnYcst.zPJpxWz();
        long jQLLw0g = aAnYcst.qLLw0g();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < jSONArrayZPJpxWz.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArrayZPJpxWz.getJSONObject(i10);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray);
                }
                String strOptString = jSONArray.optString(0, "");
                hashSet.add(LNd998w.eszJ2B0a().zDWsfFRp(string).osx7Pl0E(jSONObject.getString("variantId")).aXYSYCVY(strOptString).eLbhX59K(eLbhX59K(strOptString)).ivfTYNl(jQLLw0g).eszJ2B0a());
            } catch (JSONException e10) {
                throw new Lx1jI("Exception parsing rollouts metadata to create RolloutsState.", e10);
            }
        }
        return p490q0.N1vNRFSd.eszJ2B0a(hashSet);
    }

    public final String eLbhX59K(String str) {
        String strZDWsfFRp = zDWsfFRp(this.eszJ2B0a, str);
        if (strZDWsfFRp != null) {
            return strZDWsfFRp;
        }
        String strZDWsfFRp2 = zDWsfFRp(this.aXYSYCVY, str);
        return strZDWsfFRp2 != null ? strZDWsfFRp2 : "";
    }
}
