package hby71;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static volatile HicDZW eLbhX59K;
    public final Lazy eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.APPLINK_INFO", 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HicDZW eszJ2B0a() {
            HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a();
            if (hicDZWEszJ2B0a != null) {
                return hicDZWEszJ2B0a;
            }
            synchronized (this) {
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (!O5Z56VT6.wtGiK9b()) {
                    return null;
                }
                HicDZW hicDZWEszJ2B0a2 = HicDZW.eszJ2B0a();
                if (hicDZWEszJ2B0a2 == null) {
                    hicDZWEszJ2B0a2 = new HicDZW(defaultConstructorMarker);
                    HicDZW.aXYSYCVY(hicDZWEszJ2B0a2);
                }
                return hicDZWEszJ2B0a2;
            }
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            HicDZW hicDZWEszJ2B0a = HicDZW.aXYSYCVY.eszJ2B0a();
            if (hicDZWEszJ2B0a == null) {
                return;
            }
            hicDZWEszJ2B0a.dUI84(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            HicDZW hicDZWEszJ2B0a = HicDZW.aXYSYCVY.eszJ2B0a();
            if (hicDZWEszJ2B0a == null) {
                return;
            }
            hicDZWEszJ2B0a.dUI84(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    }

    public /* synthetic */ HicDZW(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ void aXYSYCVY(HicDZW hicDZW) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            eLbhX59K = hicDZW;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }

    public static final /* synthetic */ HicDZW eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            return eLbhX59K;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public final void dUI84(Activity activity) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "activity.intent");
            oZ7qYn(data, intent);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final String eLbhX59K(Intent intent) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(intent, "intent");
            Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString("campaign_ids");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final String ivfTYNl(String key) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            return osx7Pl0E().getString(key, null);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void oZ7qYn(Uri uri, Intent intent) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String strZDWsfFRp = zDWsfFRp(uri);
            if (strZDWsfFRp == null) {
                strZDWsfFRp = eLbhX59K(intent);
            }
            if (strZDWsfFRp != null) {
                osx7Pl0E().edit().putString("campaign_ids", strZDWsfFRp).apply();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final SharedPreferences osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Object value = this.eszJ2B0a.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void rjljd6i(Application application) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            application.registerActivityLifecycleCallbacks(new RFQ3AA8());
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final String zDWsfFRp(Uri uri) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter("al_applink_data");
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter).getString("campaign_ids");
            } catch (Exception unused) {
                return null;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public HicDZW() {
        this.eszJ2B0a = LazyKt.lazy(AAnYcst.INSTANCE);
    }
}
