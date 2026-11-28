package hirp4pk;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc {
    public static List aXYSYCVY(Object obj) {
        if (!(obj instanceof JSONArray)) {
            return Collections.singletonList(obj.toString());
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            arrayList.add(jSONArray.getString(i10));
        }
        return arrayList;
    }

    public static List eLbhX59K(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            arrayList.add(new rc50y.AAnYcst.MY3jR(jSONObject.getString("name"), aXYSYCVY(jSONObject.get("accept"))));
        }
        return arrayList;
    }

    public static boolean eszJ2B0a(Intent intent) {
        String action = intent.getAction();
        return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
    }

    public static rc50y.MY3jR ivfTYNl(Intent intent) {
        List parcelableArrayListExtra = null;
        if (!eszJ2B0a(intent)) {
            return null;
        }
        if ("android.intent.action.SEND".equals(intent.getAction())) {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
            if (uri != null) {
                parcelableArrayListExtra = Collections.singletonList(uri);
            }
        } else {
            parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
        }
        return new rc50y.MY3jR(intent.getStringExtra("android.intent.extra.SUBJECT"), intent.getStringExtra("android.intent.extra.TEXT"), parcelableArrayListExtra);
    }

    public static rc50y.AAnYcst zDWsfFRp(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("action");
        String strOptString = jSONObject.optString("method", null);
        String strOptString2 = jSONObject.optString("enctype", null);
        JSONObject jSONObject2 = jSONObject.getJSONObject("params");
        return new rc50y.AAnYcst(string, strOptString, strOptString2, new rc50y.AAnYcst.C2217AAnYcst(jSONObject2.optString("title", "title"), jSONObject2.optString("text", "text"), eLbhX59K(jSONObject2.optJSONArray("files"))));
    }
}
