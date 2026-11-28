package S;

import android.content.SharedPreferences;
import android.util.Base64;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import ku.XbU7b;
import org.json.JSONException;
import org.json.JSONObject;
import p183g.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public static final String[] eLbhX59K = {XbU7b.ANY_MARKER, "FCM", "GCM", ""};
    public final String aXYSYCVY;
    public final SharedPreferences eszJ2B0a;

    public AAnYcst(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5.q1ORKN().getSharedPreferences("com.google.android.gms.appid", 0);
        this.aXYSYCVY = aXYSYCVY(w7Cnq5);
    }

    public static String aXYSYCVY(W7Cnq5 w7Cnq5) {
        String strZDWsfFRp = w7Cnq5.rJCQt16().zDWsfFRp();
        if (strZDWsfFRp != null) {
            return strZDWsfFRp;
        }
        String strELbhX59K = w7Cnq5.rJCQt16().eLbhX59K();
        if (!strELbhX59K.startsWith("1:") && !strELbhX59K.startsWith("2:")) {
            return strELbhX59K;
        }
        String[] strArrSplit = strELbhX59K.split(SFMiYa.COLON);
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static String eLbhX59K(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public final String dUI84() {
        String string;
        synchronized (this.eszJ2B0a) {
            string = this.eszJ2B0a.getString("|S|id", null);
        }
        return string;
    }

    public final String eszJ2B0a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    public final PublicKey ivfTYNl(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.toString();
            return null;
        }
    }

    public final String oZ7qYn() {
        synchronized (this.eszJ2B0a) {
            try {
                String string = this.eszJ2B0a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyIvfTYNl = ivfTYNl(string);
                if (publicKeyIvfTYNl == null) {
                    return null;
                }
                return eLbhX59K(publicKeyIvfTYNl);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String osx7Pl0E() {
        synchronized (this.eszJ2B0a) {
            try {
                String strDUI84 = dUI84();
                if (strDUI84 != null) {
                    return strDUI84;
                }
                return oZ7qYn();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String rjljd6i() {
        synchronized (this.eszJ2B0a) {
            try {
                for (String str : eLbhX59K) {
                    String string = this.eszJ2B0a.getString(eszJ2B0a(this.aXYSYCVY, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = zDWsfFRp(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String zDWsfFRp(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }
}
