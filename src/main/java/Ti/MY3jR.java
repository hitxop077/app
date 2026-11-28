package Ti;

import Mi.AAnYcst;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void eszJ2B0a(String status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appupdate_status", status);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", string);
        String string2 = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        JSONObject jSONObject3 = new JSONObject();
        EventType eventType = EventType.EVENT_PHOENIX;
        jSONObject3.put("brKey", eventType.getValue());
        jSONObject3.put("brData", string2);
        AAnYcst aAnYcst = AAnYcst.njNibPNp;
        String string3 = jSONObject3.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        aAnYcst.eszJ2B0a(eventType, string3);
    }
}
