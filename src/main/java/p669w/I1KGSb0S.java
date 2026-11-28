package p669w;

import R.GU39Hcg;
import R.VVpVRy;
import a4dh7ol.Lx1jI;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p579t.W7Cnq5;
import p698x.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class I1KGSb0S implements UjGBKKw {
    public static final Pattern dUI84 = Pattern.compile("[^\\p{Alnum}]");
    public static final String oZ7qYn = Pattern.quote("/");
    public final Context aXYSYCVY;
    public final String eLbhX59K;
    public final QChIE25g eszJ2B0a;
    public final ZKBAd ivfTYNl;
    public UjGBKKw.MY3jR osx7Pl0E;
    public final GU39Hcg zDWsfFRp;

    public I1KGSb0S(Context context, String str, GU39Hcg gU39Hcg, ZKBAd zKBAd) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.aXYSYCVY = context;
        this.eLbhX59K = str;
        this.zDWsfFRp = gU39Hcg;
        this.ivfTYNl = zKBAd;
        this.eszJ2B0a = new QChIE25g();
    }

    public static String eLbhX59K() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    public static String ivfTYNl(String str) {
        return dUI84.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    public static boolean qLLw0g(String str) {
        return str != null && str.startsWith("SYN_");
    }

    public final synchronized String aXYSYCVY(String str, SharedPreferences sharedPreferences) {
        String strIvfTYNl;
        strIvfTYNl = ivfTYNl(UUID.randomUUID().toString());
        W7Cnq5.osx7Pl0E().rjljd6i("Created new Crashlytics installation ID: " + strIvfTYNl + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strIvfTYNl).putString("firebase.installation.id", str).apply();
        return strIvfTYNl;
    }

    public String dUI84() {
        return this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
    }

    @Override // p669w.UjGBKKw
    public synchronized UjGBKKw.MY3jR eszJ2B0a() {
        if (!uYRSwDm()) {
            return this.osx7Pl0E;
        }
        W7Cnq5.osx7Pl0E().rjljd6i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesRJCQt16 = HicDZW.rJCQt16(this.aXYSYCVY);
        String string = sharedPreferencesRJCQt16.getString("firebase.installation.id", null);
        W7Cnq5.osx7Pl0E().rjljd6i("Cached Firebase Installation ID: " + string);
        if (this.ivfTYNl.zDWsfFRp()) {
            RNKsLmd rNKsLmdZDWsfFRp = zDWsfFRp(false);
            W7Cnq5.osx7Pl0E().rjljd6i("Fetched Firebase Installation ID: " + rNKsLmdZDWsfFRp.aXYSYCVY());
            if (rNKsLmdZDWsfFRp.aXYSYCVY() == null) {
                rNKsLmdZDWsfFRp = new RNKsLmd(string == null ? eLbhX59K() : string, null);
            }
            if (Objects.equals(rNKsLmdZDWsfFRp.aXYSYCVY(), string)) {
                this.osx7Pl0E = UjGBKKw.MY3jR.eszJ2B0a(q1ORKN(sharedPreferencesRJCQt16), rNKsLmdZDWsfFRp);
            } else {
                this.osx7Pl0E = UjGBKKw.MY3jR.eszJ2B0a(aXYSYCVY(rNKsLmdZDWsfFRp.aXYSYCVY(), sharedPreferencesRJCQt16), rNKsLmdZDWsfFRp);
            }
        } else if (qLLw0g(string)) {
            this.osx7Pl0E = UjGBKKw.MY3jR.aXYSYCVY(q1ORKN(sharedPreferencesRJCQt16));
        } else {
            this.osx7Pl0E = UjGBKKw.MY3jR.aXYSYCVY(aXYSYCVY(eLbhX59K(), sharedPreferencesRJCQt16));
        }
        W7Cnq5.osx7Pl0E().rjljd6i("Install IDs: " + this.osx7Pl0E);
        return this.osx7Pl0E;
    }

    public String oZ7qYn() {
        return String.format(Locale.US, "%s/%s", uTIfLNK0(Build.MANUFACTURER), uTIfLNK0(Build.MODEL));
    }

    public String osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final String q1ORKN(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    public String rjljd6i() {
        return uTIfLNK0(Build.VERSION.INCREMENTAL);
    }

    public final String uTIfLNK0(String str) {
        return str.replaceAll(oZ7qYn, "");
    }

    public final boolean uYRSwDm() {
        UjGBKKw.MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR != null) {
            return mY3jR.ivfTYNl() == null && this.ivfTYNl.zDWsfFRp();
        }
        return true;
    }

    public RNKsLmd zDWsfFRp(boolean z10) {
        String strAXYSYCVY;
        XbU7b.ivfTYNl();
        String str = null;
        if (z10) {
            try {
                strAXYSYCVY = ((VVpVRy) Lx1jI.aXYSYCVY(this.zDWsfFRp.eszJ2B0a(false), 10000L, TimeUnit.MILLISECONDS)).aXYSYCVY();
            } catch (Exception e10) {
                W7Cnq5.osx7Pl0E().q1ORKN("Error getting Firebase authentication token.", e10);
                strAXYSYCVY = null;
            }
        } else {
            strAXYSYCVY = null;
        }
        try {
            str = (String) Lx1jI.aXYSYCVY(this.zDWsfFRp.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            W7Cnq5.osx7Pl0E().q1ORKN("Error getting Firebase installation id.", e11);
        }
        return new RNKsLmd(str, strAXYSYCVY);
    }

    public String zPJpxWz() {
        return uTIfLNK0(Build.VERSION.RELEASE);
    }
}
