package com.paytmbank.walletnew;

import android.util.Base64;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ITxD9 {
    public static final ITxD9 eszJ2B0a = new ITxD9();
    public static final String aXYSYCVY = "HmacSHA256";
    public static final String eLbhX59K = ".";

    public final byte[] aXYSYCVY(String str, String str2) throws SignatureException {
        try {
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            Intrinsics.checkNotNullExpressionValue(mac, "getInstance(...)");
            mac.init(secretKeySpec);
            Charset charsetForName = Charset.forName("US-ASCII");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes2 = str.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return mac.doFinal(bytes2);
        } catch (InvalidKeyException unused) {
            throw new SignatureException("error building signature, invalid key HmacSHA256");
        } catch (NoSuchAlgorithmException unused2) {
            throw new SignatureException("error building signature, no such algorithm in device HmacSHA256");
        }
    }

    public final String eszJ2B0a(Map map, Map map2, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Gson gson = new Gson();
        String json = map != null ? gson.toJson(map) : "";
        String json2 = map2 != null ? gson.toJson(map2) : "";
        StringBuilder sb2 = new StringBuilder();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sb2.append(Base64.encodeToString(bytes, 1));
        sb2.append(".");
        byte[] bytes2 = json2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        sb2.append(Base64.encodeToString(bytes2, 1));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace = new Regex("\r").replace(new Regex("\n").replace(string, ""), "");
        String str2 = strReplace + "." + Base64.encodeToString(aXYSYCVY(strReplace, key), 9);
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return new Regex("\r").replace(new Regex("\n").replace(str2, ""), "");
    }
}
