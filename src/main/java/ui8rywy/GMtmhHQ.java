package ui8rywy;

import android.content.SharedPreferences;
import com.facebook.Profile;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final SharedPreferences eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public GMtmhHQ() {
        SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this.eszJ2B0a = sharedPreferences;
    }

    public final Profile aXYSYCVY() {
        String string = this.eszJ2B0a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new Profile(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final void eLbhX59K(Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        JSONObject jSONObjectAXYSYCVY = profile.aXYSYCVY();
        if (jSONObjectAXYSYCVY != null) {
            this.eszJ2B0a.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectAXYSYCVY.toString()).apply();
        }
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }
}
