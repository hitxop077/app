package easypay.utils;

import android.util.Base64;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY = ".";
    public static String eLbhX59K = "HS256";
    public static String eszJ2B0a = "HmacSHA256";
    public static String ivfTYNl = "clientId";
    public static String osx7Pl0E = "ts";
    public static String zDWsfFRp = "alg";

    public static String aXYSYCVY(Map map, Map map2, String str) {
        Gson gson = new Gson();
        String json = map != null ? gson.toJson(map) : "";
        String strReplaceAll = (Base64.encodeToString(json.getBytes(), 1) + aXYSYCVY + Base64.encodeToString(gson.toJson(map2).getBytes(), 1)).replaceAll("\n", "").replaceAll("\r", "");
        return (strReplaceAll + aXYSYCVY + Base64.encodeToString(eLbhX59K(strReplaceAll, str), 9)).replaceAll("\n", "").replaceAll("\r", "");
    }

    public static byte[] eLbhX59K(String str, String str2) throws SignatureException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), eszJ2B0a);
            Mac mac = Mac.getInstance(eszJ2B0a);
            mac.init(secretKeySpec);
            return mac.doFinal(str.getBytes(StandardCharsets.US_ASCII));
        } catch (InvalidKeyException unused) {
            throw new SignatureException("error building signature, invalid key " + eszJ2B0a);
        } catch (NoSuchAlgorithmException unused2) {
            throw new SignatureException("error building signature, no such algorithm in device " + eszJ2B0a);
        }
    }

    public static String eszJ2B0a(String str, String str2) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put(zDWsfFRp, eLbhX59K);
        map2.put(ivfTYNl, str);
        map2.put(osx7Pl0E, String.valueOf(System.currentTimeMillis()));
        try {
            return aXYSYCVY(map, map2, str2);
        } catch (Exception e10) {
            AssistLogs.printError("JWT token creation failed", AAnYcst.class.getSimpleName(), e10);
            return "";
        }
    }
}
