package Ai;

import Ac.HicDZW;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.CPitRVD;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final String aXYSYCVY(Context context, String feature, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(str, "default");
        String strBsO5Vo = CPitRVD.eszJ2B0a.eszJ2B0a(context).bsO5Vo("feature_" + feature, str, false);
        return strBsO5Vo == null ? str : strBsO5Vo;
    }

    public static final boolean eLbhX59K(Context context, String featureName, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (str == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("version", 0);
            String strOptString = jSONObject.optString("value", "");
            CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext);
            if (iOptInt > eszJ2B0a.eszJ2B0a(context, featureName)) {
                aAnYcstEszJ2B0a.wtGiK9b("feature_" + featureName, strOptString, false);
                aAnYcstEszJ2B0a.eTQUrp("version_" + featureName, iOptInt, false);
                return true;
            }
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
        return false;
    }

    public final int eszJ2B0a(Context context, String str) {
        return C6.AAnYcst.jAM6dcNA(CPitRVD.eszJ2B0a.eszJ2B0a(context), "version_" + str, 0, false, 4, null);
    }
}
