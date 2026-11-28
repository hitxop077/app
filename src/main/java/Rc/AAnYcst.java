package Rc;

import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (jsonObject.length() > 0) {
            android.support.v4.media.MY3jR.eszJ2B0a(new Gson().fromJson(jsonObject.toString(), MY3jR.class));
        }
        return null;
    }
}
