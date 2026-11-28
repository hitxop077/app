package net.one97.paytm.scanner.utils;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NUIvmoc {
    public static byte[] aXYSYCVY(String str, String str2) throws SignatureException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            return mac.doFinal(str.getBytes(StandardCharsets.US_ASCII));
        } catch (InvalidKeyException unused) {
            throw new SignatureException("error building signature, invalid key HmacSHA256");
        } catch (NoSuchAlgorithmException unused2) {
            throw new SignatureException("error building signature, no such algorithm in device HmacSHA256");
        }
    }

    public static String eszJ2B0a(Map map, Map map2, String str, String str2) {
        String json;
        Gson gson = new Gson();
        String json2 = map != null ? gson.toJson(map) : "";
        if (map2 != null) {
            if (!TextUtils.isEmpty(str)) {
                map2.put("iss", str);
            }
            json = gson.toJson(map2);
        } else {
            json = "";
        }
        String strReplaceAll = (Base64.encodeToString(json2.getBytes(), 1) + "." + Base64.encodeToString(json.getBytes(), 1)).replaceAll("\n", "").replaceAll("\r", "");
        return (strReplaceAll + "." + Base64.encodeToString(aXYSYCVY(strReplaceAll, str2), 9)).replaceAll("\n", "").replaceAll("\r", "");
    }
}
