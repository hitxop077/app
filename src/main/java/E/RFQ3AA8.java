package E;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p669w.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements Bv3FS {
    public final B.AAnYcst aXYSYCVY;
    public final p579t.W7Cnq5 eLbhX59K;
    public final String eszJ2B0a;

    public RFQ3AA8(String str, B.AAnYcst aAnYcst) {
        this(str, aAnYcst, p579t.W7Cnq5.osx7Pl0E());
    }

    public final B.MY3jR aXYSYCVY(B.MY3jR mY3jR, Lx1jI lx1jI) {
        eLbhX59K(mY3jR, "X-CRASHLYTICS-GOOGLE-APP-ID", lx1jI.eszJ2B0a);
        eLbhX59K(mY3jR, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        eLbhX59K(mY3jR, "X-CRASHLYTICS-API-CLIENT-VERSION", RkdvoZ.uYRSwDm());
        eLbhX59K(mY3jR, "Accept", "application/json");
        eLbhX59K(mY3jR, "X-CRASHLYTICS-DEVICE-MODEL", lx1jI.aXYSYCVY);
        eLbhX59K(mY3jR, "X-CRASHLYTICS-OS-BUILD-VERSION", lx1jI.eLbhX59K);
        eLbhX59K(mY3jR, "X-CRASHLYTICS-OS-DISPLAY-VERSION", lx1jI.zDWsfFRp);
        eLbhX59K(mY3jR, "X-CRASHLYTICS-INSTALLATION-ID", lx1jI.ivfTYNl.eszJ2B0a().eLbhX59K());
        return mY3jR;
    }

    public JSONObject dUI84(B.RFQ3AA8 rfq3aa8) {
        int iAXYSYCVY = rfq3aa8.aXYSYCVY();
        this.eLbhX59K.rjljd6i("Settings response code was: " + iAXYSYCVY);
        if (oZ7qYn(iAXYSYCVY)) {
            return ivfTYNl(rfq3aa8.eszJ2B0a());
        }
        this.eLbhX59K.zDWsfFRp("Settings request failed; (status: " + iAXYSYCVY + ") from " + this.eszJ2B0a);
        return null;
    }

    public final void eLbhX59K(B.MY3jR mY3jR, String str, String str2) {
        if (str2 != null) {
            mY3jR.zDWsfFRp(str, str2);
        }
    }

    @Override // E.Bv3FS
    public JSONObject eszJ2B0a(Lx1jI lx1jI, boolean z10) {
        p698x.XbU7b.zDWsfFRp();
        if (!z10) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapOsx7Pl0E = osx7Pl0E(lx1jI);
            B.MY3jR mY3jRAXYSYCVY = aXYSYCVY(zDWsfFRp(mapOsx7Pl0E), lx1jI);
            this.eLbhX59K.aXYSYCVY("Requesting settings from " + this.eszJ2B0a);
            this.eLbhX59K.rjljd6i("Settings query params were: " + mapOsx7Pl0E);
            return dUI84(mY3jRAXYSYCVY.eLbhX59K());
        } catch (IOException e10) {
            this.eLbhX59K.ivfTYNl("Settings request failed.", e10);
            return null;
        }
    }

    public final JSONObject ivfTYNl(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e10) {
            this.eLbhX59K.q1ORKN("Failed to parse settings JSON from " + this.eszJ2B0a, e10);
            this.eLbhX59K.qLLw0g("Settings response " + str);
            return null;
        }
    }

    public boolean oZ7qYn(int i10) {
        return i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203;
    }

    public final Map osx7Pl0E(Lx1jI lx1jI) {
        HashMap map = new HashMap();
        map.put("build_version", lx1jI.oZ7qYn);
        map.put("display_version", lx1jI.dUI84);
        map.put("source", Integer.toString(lx1jI.rjljd6i));
        String str = lx1jI.osx7Pl0E;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public B.MY3jR zDWsfFRp(Map map) {
        return this.aXYSYCVY.eszJ2B0a(this.eszJ2B0a, map).zDWsfFRp("User-Agent", "Crashlytics Android SDK/" + RkdvoZ.uYRSwDm()).zDWsfFRp("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    public RFQ3AA8(String str, B.AAnYcst aAnYcst, p579t.W7Cnq5 w7Cnq5) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.eLbhX59K = w7Cnq5;
        this.aXYSYCVY = aAnYcst;
        this.eszJ2B0a = str;
    }
}
