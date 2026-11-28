package C8;

import android.content.Context;
import android.os.Build;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.oauth.OauthModule;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static /* synthetic */ String zDWsfFRp(LNd998w lNd998w, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        return lNd998w.eLbhX59K(context);
    }

    public final String aXYSYCVY() {
        return p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().ivfTYNl();
    }

    public final Pair dUI84(byte[] bArr) {
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
            return new Pair(jSONObject.getString("responseCode"), jSONObject.getString("message"));
        } catch (Exception e10) {
            e10.printStackTrace();
            return new Pair("", "");
        }
    }

    public final String eLbhX59K(Context context) {
        if (context == null) {
            context = OauthModule.getOathDataProvider().getApplicationContext();
        }
        String strBaBvqf = Lx1jI.baBvqf(context, null);
        Intrinsics.checkNotNullExpressionValue(strBaBvqf, "getDeviceIdentifier(...)");
        return strBaBvqf;
    }

    public final String eszJ2B0a() {
        return p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().zDWsfFRp();
    }

    public final String ivfTYNl() {
        String strEncodeToString;
        String str = eszJ2B0a() + SFMiYa.COLON + aXYSYCVY();
        if (Build.VERSION.SDK_INT >= 26) {
            Base64.Encoder encoder = Base64.getEncoder();
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            strEncodeToString = encoder.encodeToString(bytes);
            Intrinsics.checkNotNull(strEncodeToString);
        } else {
            byte[] bytes2 = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            strEncodeToString = android.util.Base64.encodeToString(bytes2, 0);
            Intrinsics.checkNotNull(strEncodeToString);
        }
        return "Basic " + strEncodeToString;
    }

    public final HashMap oZ7qYn() {
        HashMap map = new HashMap();
        map.put("Client-Id", eszJ2B0a());
        map.put("X-Device-Identifier", zDWsfFRp(this, null, 1, null));
        return map;
    }

    public final Pair osx7Pl0E(PBNetworkCustomError pBNetworkCustomError) {
        PBNetworkResponse pBNetworkResponse;
        byte[] bArr;
        if (uTIfLNK0(pBNetworkCustomError)) {
            return new Pair("ERROR_NETWORK_TIMEOUT", "");
        }
        if (q1ORKN(pBNetworkCustomError)) {
            return new Pair("ERROR_NETWORK_FAIL", "");
        }
        if (pBNetworkCustomError != null && (pBNetworkResponse = pBNetworkCustomError.networkResponse) != null && (bArr = pBNetworkResponse.data) != null) {
            Pair pair = bArr.length == 0 ? new Pair("", "") : eszJ2B0a.dUI84(bArr);
            if (pair != null) {
                return pair;
            }
        }
        return new Pair("", "");
    }

    public final boolean q1ORKN(PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError == null || pBNetworkCustomError.getStatusCode() != -1) {
            return false;
        }
        return pBNetworkCustomError.getErrorType() == PBNetworkCustomError.ErrorType.NoConnectionError || pBNetworkCustomError.getErrorType() == PBNetworkCustomError.ErrorType.NetworkError;
    }

    public final byte[] qLLw0g(String str, String str2) throws SignatureException {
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

    public final String rjljd6i(Map map, Map map2, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Gson gson = new Gson();
        String json = map != null ? gson.toJson(map) : "";
        String json2 = map2 != null ? gson.toJson(map2) : "";
        StringBuilder sb2 = new StringBuilder();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = json.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sb2.append(android.util.Base64.encodeToString(bytes, 1));
        sb2.append(".");
        byte[] bytes2 = json2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        sb2.append(android.util.Base64.encodeToString(bytes2, 1));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace = new Regex("\r").replace(new Regex("\n").replace(string, ""), "");
        String str2 = strReplace + "." + android.util.Base64.encodeToString(qLLw0g(strReplace, key), 9);
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return new Regex("\r").replace(new Regex("\n").replace(str2, ""), "");
    }

    public final boolean uTIfLNK0(PBNetworkCustomError pBNetworkCustomError) {
        return (pBNetworkCustomError != null ? pBNetworkCustomError.getErrorType() : null) == PBNetworkCustomError.ErrorType.TimeOutError;
    }

    public final String zPJpxWz(Map claim) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        String strAXYSYCVY = aXYSYCVY();
        Map mutableMap = MapsKt.toMutableMap(claim);
        Object obj = claim.get("iss");
        String strRjljd6i = rjljd6i(map, mutableMap, obj instanceof String ? (String) obj : null, strAXYSYCVY);
        return strRjljd6i == null ? "" : strRjljd6i;
    }
}
