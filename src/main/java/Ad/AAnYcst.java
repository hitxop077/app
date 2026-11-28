package Ad;

import Bd.HawkEyeMaskRegex;
import Bd.N1vNRFSd;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final HashMap aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LNd998w.eszJ2B0a.oZ7qYn(context);
    }

    public final Map eLbhX59K(Set keys, Context context) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(context, "context");
        return LNd998w.eszJ2B0a.q1ORKN(keys, context);
    }

    public final boolean eszJ2B0a(HashMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return N1vNRFSd.osx7Pl0E.aXYSYCVY().bsO5Vo(data);
    }

    public final void ivfTYNl(HashMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HawkEyeMaskRegex hawkEyeMaskRegex = new HawkEyeMaskRegex(PBHawkeyeErrorHandler.VAL_HAWKEYE_PII_MASK_REGEX, 80);
        if (data.isEmpty()) {
            return;
        }
        Object obj = data.get("customMessage");
        if ((obj instanceof String) && ((CharSequence) obj).length() > 0) {
            String strRtsRj = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj, hawkEyeMaskRegex);
            if (strRtsRj.length() > 0) {
                data.put("customMessage", strRtsRj);
            }
        }
        Object obj2 = data.get("customMessage1");
        if ((obj2 instanceof String) && ((CharSequence) obj2).length() > 0) {
            String strRtsRj2 = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj2, hawkEyeMaskRegex);
            if (strRtsRj2.length() > 0) {
                data.put("customMessage1", strRtsRj2);
            }
        }
        Object obj3 = data.get("customMessage2");
        if ((obj3 instanceof String) && ((CharSequence) obj3).length() > 0) {
            String strRtsRj3 = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj3, hawkEyeMaskRegex);
            if (strRtsRj3.length() > 0) {
                data.put("customMessage2", strRtsRj3);
            }
        }
        Object obj4 = data.get("uri");
        if ((obj4 instanceof String) && ((CharSequence) obj4).length() > 0) {
            String strRtsRj4 = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj4, hawkEyeMaskRegex);
            if (strRtsRj4.length() > 0) {
                data.put("uri", strRtsRj4);
            }
        }
        if (data.get("deepLinkLogData") instanceof HashMap) {
            Object obj5 = data.get("deepLinkLogData");
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type java.util.HashMap<*, *>");
            Object obj6 = ((HashMap) obj5).get(SFMiYa.DEEP_LINK_URL);
            if ((obj6 instanceof String) && ((CharSequence) obj6).length() > 0) {
                String strRtsRj5 = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj6, hawkEyeMaskRegex);
                if (strRtsRj5.length() > 0) {
                    data.put(SFMiYa.DEEP_LINK_URL, strRtsRj5);
                }
            }
        }
        if (data.get("qrData") instanceof HashMap) {
            Object obj7 = data.get("qrData");
            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type java.util.HashMap<*, *>");
            Object obj8 = ((HashMap) obj7).get("qrPayload");
            if ((obj8 instanceof String) && ((CharSequence) obj8).length() > 0) {
                String strRtsRj6 = N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj((String) obj8, hawkEyeMaskRegex);
                if (strRtsRj6.length() > 0) {
                    Object obj9 = data.get("qrData");
                    Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
                    ((HashMap) obj9).put("qrPayload", strRtsRj6);
                }
            }
        }
        Object obj10 = data.get("perfData");
        if (obj10 instanceof D7.AAnYcst) {
            D7.AAnYcst aAnYcst = (D7.AAnYcst) obj10;
            HashMap<String, String> traceDynamicAttributes = aAnYcst.getTraceDynamicAttributes();
            if (traceDynamicAttributes.isEmpty() || TextUtils.isEmpty(traceDynamicAttributes.get("webLink"))) {
                return;
            }
            String str = traceDynamicAttributes.get("webLink");
            String strRtsRj7 = str != null ? N1vNRFSd.osx7Pl0E.aXYSYCVY().rtsRj(str, hawkEyeMaskRegex) : null;
            if (TextUtils.isEmpty(strRtsRj7) || strRtsRj7 == null) {
                return;
            }
            aAnYcst.putAttribute("webLink", strRtsRj7);
        }
    }

    public final void osx7Pl0E(String hawkEyeData, Application context, String eventType) {
        Intrinsics.checkNotNullParameter(hawkEyeData, "hawkEyeData");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (TextUtils.isEmpty(hawkEyeData)) {
            return;
        }
        PI2oT3rO.uTIfLNK0(hawkEyeData, context, eventType);
    }

    public final boolean zDWsfFRp() {
        return N1vNRFSd.osx7Pl0E.aXYSYCVY().rJCQt16();
    }
}
