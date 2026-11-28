package E;

import org.json.JSONObject;
import p669w.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy implements HicDZW {
    public static LNd998w.MY3jR aXYSYCVY(JSONObject jSONObject) {
        return new LNd998w.MY3jR(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    public static LNd998w.AAnYcst eLbhX59K(JSONObject jSONObject) {
        return new LNd998w.AAnYcst(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    public static long zDWsfFRp(GMtmhHQ gMtmhHQ, long j10, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : gMtmhHQ.eszJ2B0a() + (j10 * 1000);
    }

    @Override // E.HicDZW
    public LNd998w eszJ2B0a(GMtmhHQ gMtmhHQ, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new LNd998w(zDWsfFRp(gMtmhHQ, iOptInt2, jSONObject), jSONObject.has("session") ? eLbhX59K(jSONObject.getJSONObject("session")) : eLbhX59K(new JSONObject()), aXYSYCVY(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
