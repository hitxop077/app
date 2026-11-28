package E;

import org.json.JSONObject;
import p669w.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public final GMtmhHQ eszJ2B0a;

    public GU39Hcg(GMtmhHQ gMtmhHQ) {
        this.eszJ2B0a = gMtmhHQ;
    }

    public static HicDZW eszJ2B0a(int i10) {
        if (i10 == 3) {
            return new VVpVRy();
        }
        p579t.W7Cnq5.osx7Pl0E().zDWsfFRp("Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.");
        return new AAnYcst();
    }

    public LNd998w aXYSYCVY(JSONObject jSONObject) {
        return eszJ2B0a(jSONObject.getInt("settings_version")).eszJ2B0a(this.eszJ2B0a, jSONObject);
    }
}
