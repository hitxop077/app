package Z4;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONArray;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static p220h5.MY3jR aXYSYCVY(Context context) {
        C6.AAnYcst aAnYcstIvfTYNl = ivfTYNl(context);
        return new p220h5.MY3jR.C1392MY3jR().c1pvtY(p497q7.LNd998w.gOqrBax(context)).eImdmIyv(p497q7.LNd998w.yxejkub(context)).jAM6dcNA(aAnYcstIvfTYNl.bsO5Vo("auth_token", null, false)).eTQUrp(aAnYcstIvfTYNl.qLLw0g("location_enable", false, false)).wtGiK9b(aAnYcstIvfTYNl.bsO5Vo("server_end_points", null, false)).rtsRj(aAnYcstIvfTYNl.bsO5Vo("bank_end_points_error_sdk", null, false)).oyaOvpOs(p220h5.MY3jR.zDWsfFRp(aAnYcstIvfTYNl.bsO5Vo("bank_verticals_error_sdk", null, false))).mTWLV(aAnYcstIvfTYNl.qLLw0g("bank_upload_enabled_error_sdk", true, false)).bsO5Vo(aAnYcstIvfTYNl.bsO5Vo("build_flavour", null, false)).rJCQt16(aAnYcstIvfTYNl.bsO5Vo("app_flavour", null, false)).sMxPLer(aAnYcstIvfTYNl.bsO5Vo("client_name", null, false)).mK94T(aAnYcstIvfTYNl.rJCQt16("event_upload_time_in_sec", 0, false)).n84TFkA9(aAnYcstIvfTYNl.rJCQt16("batch_size", 10, false)).nyeBEo(aAnYcstIvfTYNl.rJCQt16("errorsdk_sql_timeout", ModuleDescriptor.MODULE_VERSION, false)).yxejkub();
    }

    public static long eLbhX59K(Context context) {
        return C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).rtsRj("db_check_time", 0L, false);
    }

    public static void eszJ2B0a(Context context, long j10) {
        C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).nyeBEo("db_check_time", j10, false);
    }

    public static C6.AAnYcst ivfTYNl(Context context) {
        return C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public static void osx7Pl0E(Context context, p220h5.MY3jR mY3jR) {
        C6.AAnYcst aAnYcstIvfTYNl = ivfTYNl(context);
        aAnYcstIvfTYNl.wtGiK9b("auth_token", mY3jR.aXYSYCVY(), false);
        aAnYcstIvfTYNl.eImdmIyv("location_enable", mY3jR.yxejkub(), false);
        if (mY3jR.q1ORKN() != null) {
            aAnYcstIvfTYNl.wtGiK9b("server_end_points", mY3jR.q1ORKN(), false);
        }
        if (mY3jR.eLbhX59K() != null) {
            aAnYcstIvfTYNl.wtGiK9b("bank_end_points_error_sdk", mY3jR.eLbhX59K(), false);
        }
        aAnYcstIvfTYNl.eImdmIyv("bank_upload_enabled_error_sdk", mY3jR.uYRSwDm(), false);
        if (mY3jR.ivfTYNl() != null) {
            JSONArray jSONArray = new JSONArray((Collection) mY3jR.ivfTYNl());
            jSONArray.toString();
            aAnYcstIvfTYNl.wtGiK9b("bank_verticals_error_sdk", jSONArray.toString(), false);
        }
        aAnYcstIvfTYNl.wtGiK9b("build_flavour", mY3jR.dUI84(), false);
        aAnYcstIvfTYNl.wtGiK9b("app_flavour", mY3jR.eszJ2B0a(), false);
        aAnYcstIvfTYNl.wtGiK9b("client_name", mY3jR.oZ7qYn(), false);
        if (mY3jR.qLLw0g() > 0) {
            aAnYcstIvfTYNl.eTQUrp("event_upload_time_in_sec", mY3jR.qLLw0g(), false);
        }
        aAnYcstIvfTYNl.eTQUrp("batch_size", mY3jR.osx7Pl0E(), false);
        aAnYcstIvfTYNl.eTQUrp("errorsdk_sql_timeout", mY3jR.uTIfLNK0(), false);
    }

    public static Map zDWsfFRp(Context context, p495q5.MY3jR mY3jR) {
        String strDUI84 = aXYSYCVY(context).dUI84();
        HashMap map = new HashMap();
        if (strDUI84 == null || strDUI84.equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) {
            map.put("error_sdk_mapper", mY3jR.zDWsfFRp());
            map.put("error_sdk_app_id", mY3jR.eLbhX59K());
            return map;
        }
        map.put("error_sdk_mapper", mY3jR.aXYSYCVY());
        map.put("error_sdk_app_id", mY3jR.eszJ2B0a());
        return map;
    }
}
