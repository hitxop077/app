package p480pl;

import android.content.SharedPreferences;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.nativesdk.BuildConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static String eszJ2B0a = "selectedType";

    public static String aXYSYCVY() {
        return osx7Pl0E().getString("automation_id", "");
    }

    public static String dUI84() {
        SharedPreferences sharedPreferencesOsx7Pl0E = osx7Pl0E();
        sharedPreferencesOsx7Pl0E.getString(eszJ2B0a, "");
        return sharedPreferencesOsx7Pl0E.getString(eszJ2B0a, "");
    }

    public static String eLbhX59K() {
        return "release";
    }

    public static String eszJ2B0a() {
        return "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=";
    }

    public static String ivfTYNl() {
        return "9a071762-a499-4bd9-914a-4361e7c3f4bc";
    }

    public static void jAM6dcNA(String str) {
        SharedPreferences.Editor editorEdit = osx7Pl0E().edit();
        editorEdit.putString("automation_id", str);
        editorEdit.commit();
    }

    public static boolean mTWLV() {
        return false;
    }

    public static boolean oZ7qYn() {
        return false;
    }

    public static SharedPreferences osx7Pl0E() {
        return CJRJarvisApplication.getAppContext().getSharedPreferences("qabuild_pref", 0);
    }

    public static boolean q1ORKN() {
        return false;
    }

    public static boolean qLLw0g() {
        return false;
    }

    public static void rJCQt16(String str) {
        dUI84();
        mTWLV();
    }

    public static boolean rjljd6i() {
        return false;
    }

    public static void rtsRj(Boolean bool) {
        SharedPreferences.Editor editorEdit = osx7Pl0E().edit();
        editorEdit.putBoolean("network_interception_status", bool.booleanValue());
        editorEdit.commit();
    }

    public static boolean uTIfLNK0() {
        return false;
    }

    public static boolean uYRSwDm() {
        return true;
    }

    public static boolean yxejkub() {
        return osx7Pl0E().getBoolean("network_interception_status", false);
    }

    public static String zDWsfFRp() {
        rJCQt16("getClientId called value>>>> Not debug : market-app");
        return BuildConfig.CLIENT_ID;
    }

    public static boolean zPJpxWz() {
        return true;
    }
}
