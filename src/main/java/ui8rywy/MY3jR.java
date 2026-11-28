package ui8rywy;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C2284MY3jR zDWsfFRp = new C2284MY3jR(null);
    public final AAnYcst aXYSYCVY;
    public AliKj1I eLbhX59K;
    public final SharedPreferences eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final AliKj1I eszJ2B0a() {
            return new AliKj1I(O5Z56VT6.q1ORKN(), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: ui8rywy.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2284MY3jR {
        public /* synthetic */ C2284MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2284MY3jR() {
        }
    }

    public MY3jR(SharedPreferences sharedPreferences, AAnYcst tokenCachingStrategyFactory) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(tokenCachingStrategyFactory, "tokenCachingStrategyFactory");
        this.eszJ2B0a = sharedPreferences;
        this.aXYSYCVY = tokenCachingStrategyFactory;
    }

    public final AccessToken aXYSYCVY() {
        String string = this.eszJ2B0a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return AccessToken.INSTANCE.aXYSYCVY(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void dUI84(AccessToken accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        try {
            this.eszJ2B0a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.yxejkub().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    public final AccessToken eLbhX59K() {
        Bundle bundleELbhX59K = zDWsfFRp().eLbhX59K();
        if (bundleELbhX59K == null || !AliKj1I.eLbhX59K.dUI84(bundleELbhX59K)) {
            return null;
        }
        return AccessToken.INSTANCE.eLbhX59K(bundleELbhX59K);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (oZ7qYn()) {
            zDWsfFRp().eszJ2B0a();
        }
    }

    public final boolean ivfTYNl() {
        return this.eszJ2B0a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    public final boolean oZ7qYn() {
        return O5Z56VT6.jdF33N();
    }

    public final AccessToken osx7Pl0E() {
        if (ivfTYNl()) {
            return aXYSYCVY();
        }
        if (!oZ7qYn()) {
            return null;
        }
        AccessToken accessTokenELbhX59K = eLbhX59K();
        if (accessTokenELbhX59K != null) {
            dUI84(accessTokenELbhX59K);
            zDWsfFRp().eszJ2B0a();
        }
        return accessTokenELbhX59K;
    }

    public final AliKj1I zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            if (this.eLbhX59K == null) {
                synchronized (this) {
                    try {
                        if (this.eLbhX59K == null) {
                            this.eLbhX59K = this.aXYSYCVY.eszJ2B0a();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            AliKj1I aliKj1I = this.eLbhX59K;
            if (aliKj1I != null) {
                return aliKj1I;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th3) {
            btgy23u.MY3jR.aXYSYCVY(th3, this);
            return null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MY3jR() {
        SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new AAnYcst());
    }
}
