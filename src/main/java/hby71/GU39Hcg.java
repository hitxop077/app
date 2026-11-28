package hby71;

import android.content.Context;
import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import ui8rywy.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final Map aXYSYCVY = MapsKt.hashMapOf(TuplesKt.to(MY3jR.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), TuplesKt.to(MY3jR.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static MY3jR[] valuesCustom() {
            MY3jR[] mY3jRArrValuesCustom = values();
            return (MY3jR[]) Arrays.copyOf(mY3jRArrValuesCustom, mY3jRArrValuesCustom.length);
        }
    }

    public static final JSONObject eszJ2B0a(MY3jR activityType, dwu4u.MY3jR mY3jR, String str, boolean z10, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(GAUtil.EVENT, aXYSYCVY.get(activityType));
        String strZDWsfFRp = besgcl9a.U080F.aXYSYCVY.zDWsfFRp();
        if (strZDWsfFRp != null) {
            jSONObject.put("app_user_id", strZDWsfFRp);
        }
        RkdvoZ.ajI4U(jSONObject, mY3jR, str, z10, context);
        try {
            RkdvoZ.yRhi0ouT(jSONObject, context);
        } catch (Exception e10) {
            Gyx10a.ivfTYNl.eLbhX59K(ItX6BnZf.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e10.toString());
        }
        JSONObject jSONObjectETQUrp = RkdvoZ.eTQUrp();
        if (jSONObjectETQUrp != null) {
            Iterator<String> itKeys = jSONObjectETQUrp.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectETQUrp.get(next));
            }
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
