package net.one97.paytm.moneytransfer.base.helper;

import android.os.Bundle;
import android.util.Base64;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String aXYSYCVY() {
        try {
            String strAXYSYCVY = Zj.N1vNRFSd.eszJ2B0a.aXYSYCVY();
            if (strAXYSYCVY == null) {
                return null;
            }
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = strAXYSYCVY.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return Base64.encodeToString(bytes, 0);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public final boolean dUI84(String str) {
        return !(str == null || str.length() == 0);
    }

    public final HashMap eLbhX59K(Bundle bundle) {
        Serializable serializable = bundle.getSerializable("credBlocks");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        return (HashMap) serializable;
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a(String str, String str2, String str3) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        n1vNRFSd.setmErrorCode(str2);
        if (str3 != null) {
            str2 = str3;
        } else if (StringsKt.isBlank(str2)) {
            str2 = null;
        }
        n1vNRFSd.setValue(str2);
        return n1vNRFSd;
    }

    public final Triple ivfTYNl(String str, String str2, Function3 function3) {
        if (StringsKt.isBlank(str)) {
            str = str2 == null ? "UNKNOWN_ERROR" : str2;
        }
        if (!StringsKt.equals(str, SDKConstants.MPIN_BACK_PRESS_MESSAGE, true)) {
            function3.invoke(str + "," + str2, "mpin_error", aXYSYCVY());
        }
        Zj.N1vNRFSd.eszJ2B0a.eLbhX59K();
        return new Triple(Boolean.FALSE, null, eszJ2B0a(str, str2 == null ? "" : str2, str2));
    }

    public final boolean oZ7qYn(String str, String recoveryErrorCodesGtm) {
        Intrinsics.checkNotNullParameter(recoveryErrorCodesGtm, "recoveryErrorCodesGtm");
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Set setZPJpxWz = zPJpxWz(recoveryErrorCodesGtm);
        if (setZPJpxWz.isEmpty()) {
            setZPJpxWz = SetsKt.setOf("1008");
        }
        return setZPJpxWz.contains(str);
    }

    public final Triple osx7Pl0E(Bundle bundle, Function0 function0, Function3 function3) {
        function0.invoke();
        Map mapZDWsfFRp = zDWsfFRp(qLLw0g(eLbhX59K(bundle), function3), function3);
        MTSDKInteractor.eszJ2B0a.sVizei();
        Objects.toString(mapZDWsfFRp);
        if (mapZDWsfFRp.isEmpty()) {
            function3.invoke("Unknown error", "mpin_error", aXYSYCVY());
            Zj.N1vNRFSd.eszJ2B0a.eLbhX59K();
        }
        return new Triple(Boolean.valueOf(!mapZDWsfFRp.isEmpty()), mapZDWsfFRp, null);
    }

    public final HashMap qLLw0g(HashMap map, Function3 function3) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
                JSONObject jSONObject = new JSONObject((String) entry.getValue());
                String next = jSONObject.keys().next();
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString(next));
                jSONObject2.put("credType", next);
                map2.put(str, jSONObject2.toString());
            } catch (JSONException e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                String message = e10.getMessage();
                if (message == null) {
                    message = "Failed to process credential block";
                }
                function3.invoke(message, "credential_processing_error", map.toString());
            }
        }
        return map2;
    }

    public final Triple rjljd6i(Bundle data, Function0 clearIntegrityMaps, Function3 hawkEyeLogger) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clearIntegrityMaps, "clearIntegrityMaps");
        Intrinsics.checkNotNullParameter(hawkEyeLogger, "hawkEyeLogger");
        String string = data.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        String string2 = data.getString("errorCode");
        MTSDKInteractor.eszJ2B0a.sVizei();
        if (!dUI84(string) && !dUI84(string2)) {
            return osx7Pl0E(data, clearIntegrityMaps, hawkEyeLogger);
        }
        if (string == null) {
            string = "";
        }
        return ivfTYNl(string, string2, hawkEyeLogger);
    }

    public final Map zDWsfFRp(HashMap map, Function3 function3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            try {
                JSONObject jSONObject = new JSONObject((String) entry.getValue()).getJSONObject("data");
                linkedHashMap.put(str, jSONObject.getString("code") + "," + jSONObject.getString("ki") + "," + jSONObject.getString("encryptedBase64String"));
            } catch (JSONException e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                String message = e10.getMessage();
                if (message == null) {
                    message = "Failed to extract MPIN data";
                }
                function3.invoke(message, "mpin_parsing", null);
            }
        }
        return linkedHashMap;
    }

    public final Set zPJpxWz(String recoveryErrorCodesGtm) {
        Intrinsics.checkNotNullParameter(recoveryErrorCodesGtm, "recoveryErrorCodesGtm");
        List listSplit$default = StringsKt.split$default((CharSequence) recoveryErrorCodesGtm, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }
}
