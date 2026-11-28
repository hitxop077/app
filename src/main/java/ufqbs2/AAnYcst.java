package ufqbs2;

import dwu4u.W7Cnq5;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final void eLbhX59K(Map parameters) {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            if (!aXYSYCVY || parameters.isEmpty()) {
                return;
            }
            try {
                List<String> list = CollectionsKt.toList(parameters.keySet());
                JSONObject jSONObject = new JSONObject();
                for (String str : list) {
                    Object obj = parameters.get(str);
                    if (obj == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String str2 = (String) obj;
                    AAnYcst aAnYcst = eszJ2B0a;
                    if (aAnYcst.zDWsfFRp(str) || aAnYcst.zDWsfFRp(str2)) {
                        parameters.remove(str);
                        if (!eLbhX59K) {
                            str2 = "";
                        }
                        jSONObject.put(str, str2);
                    }
                }
                if (jSONObject.length() != 0) {
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "restrictiveParamJson.toString()");
                    parameters.put("_onDeviceParams", string);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public static final void eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(AAnYcst.class)) {
            return;
        }
        try {
            aXYSYCVY = true;
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            eLbhX59K = W7Cnq5.zDWsfFRp("FBSDKFeatureIntegritySample", O5Z56VT6.uTIfLNK0(), false);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, AAnYcst.class);
        }
    }

    public final String aXYSYCVY(String str) {
        String str2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            float[] fArr = new float[30];
            for (int i10 = 0; i10 < 30; i10++) {
                fArr[i10] = 0.0f;
            }
            spfdptq.XbU7b xbU7b = spfdptq.XbU7b.eszJ2B0a;
            String[] strArrRJCQt16 = spfdptq.XbU7b.rJCQt16(spfdptq.XbU7b.MY3jR.MTML_INTEGRITY_DETECT, new float[][]{fArr}, new String[]{str});
            return (strArrRJCQt16 == null || (str2 = strArrRJCQt16[0]) == null) ? "none" : str2;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final boolean zDWsfFRp(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return !Intrinsics.areEqual("none", aXYSYCVY(str));
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
