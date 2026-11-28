package Ad;

import Ac.HicDZW;
import android.content.Context;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public HashMap eszJ2B0a = new HashMap();

    public final MY3jR aXYSYCVY(Set keys, Context context) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a.putAll(AAnYcst.eszJ2B0a.eLbhX59K(keys, context));
        return this;
    }

    public final String eLbhX59K(Context context, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        try {
            HashMap map = new HashMap();
            map.putAll(this.eszJ2B0a);
            map.put("eventType", eventType);
            AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
            map.putAll(aAnYcst.aXYSYCVY(context));
            if (!aAnYcst.eszJ2B0a(map)) {
                return "";
            }
            aAnYcst.ivfTYNl(map);
            String json = new Gson().toJson(map);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Throwable th2) {
            HicDZW.zDWsfFRp(th2);
            return "";
        }
    }

    public final MY3jR eszJ2B0a(HashMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = data;
        return this;
    }
}
