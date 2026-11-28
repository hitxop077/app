package zy642j;

import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static byte[] aXYSYCVY(byte[] bArr) {
        if (YcaGN.eszJ2B0a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(YcaGN.eTQUrp(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray(CJRConstants.KEY_KEYS);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(zDWsfFRp(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(zDWsfFRp(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return YcaGN.oFBLnx7(sb2.toString());
        } catch (JSONException e10) {
            String strValueOf = String.valueOf(YcaGN.eTQUrp(bArr));
            t3jmd7k.O5Z56VT6.zDWsfFRp("ClearKeyUtil", strValueOf.length() != 0 ? "Failed to adjust response data: ".concat(strValueOf) : new String("Failed to adjust response data: "), e10);
            return bArr;
        }
    }

    public static String eLbhX59K(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    public static byte[] eszJ2B0a(byte[] bArr) {
        return YcaGN.eszJ2B0a >= 27 ? bArr : YcaGN.oFBLnx7(eLbhX59K(YcaGN.eTQUrp(bArr)));
    }

    public static String zDWsfFRp(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
