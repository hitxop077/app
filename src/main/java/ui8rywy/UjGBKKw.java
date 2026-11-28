package ui8rywy;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.navigation.internal.BX.meAnPBps;
import com.facebook.GraphRequest;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class UjGBKKw {
    public static SharedPreferences zPJpxWz;
    public static final UjGBKKw eszJ2B0a = new UjGBKKw();
    public static final String aXYSYCVY = UjGBKKw.class.getName();
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);
    public static final AtomicBoolean zDWsfFRp = new AtomicBoolean(false);
    public static final MY3jR ivfTYNl = new MY3jR(true, "com.facebook.sdk.AutoInitEnabled");
    public static final MY3jR osx7Pl0E = new MY3jR(true, "com.facebook.sdk.AutoLogAppEventsEnabled");
    public static final MY3jR dUI84 = new MY3jR(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");
    public static final MY3jR oZ7qYn = new MY3jR(false, "auto_event_setup_enabled");
    public static final MY3jR rjljd6i = new MY3jR(true, "com.facebook.sdk.MonitorEnabled");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public String aXYSYCVY;
        public Boolean eLbhX59K;
        public boolean eszJ2B0a;
        public long zDWsfFRp;

        public MY3jR(boolean z10, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = key;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void dUI84(Boolean bool) {
            this.eLbhX59K = bool;
        }

        public final long eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final boolean ivfTYNl() {
            Boolean bool = this.eLbhX59K;
            return bool == null ? this.eszJ2B0a : bool.booleanValue();
        }

        public final void osx7Pl0E(long j10) {
            this.zDWsfFRp = j10;
        }

        public final Boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    public static final boolean dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return false;
        }
        try {
            eszJ2B0a.zPJpxWz();
            return oZ7qYn.ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return false;
        }
    }

    public static final boolean ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return false;
        }
        try {
            eszJ2B0a.zPJpxWz();
            return ivfTYNl.ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return false;
        }
    }

    public static final boolean osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return false;
        }
        try {
            UjGBKKw ujGBKKw = eszJ2B0a;
            ujGBKKw.zPJpxWz();
            return ujGBKKw.aXYSYCVY();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return false;
        }
    }

    public static final void rjljd6i(long j10) {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return;
        }
        try {
            if (dUI84.ivfTYNl()) {
                dwu4u.Bv3FS bv3FS = dwu4u.Bv3FS.eszJ2B0a;
                dwu4u.GU39Hcg gU39HcgRJCQt16 = dwu4u.Bv3FS.rJCQt16(O5Z56VT6.uTIfLNK0(), false);
                if (gU39HcgRJCQt16 != null && gU39HcgRJCQt16.eLbhX59K()) {
                    dwu4u.MY3jR mY3jRIvfTYNl = dwu4u.MY3jR.osx7Pl0E.ivfTYNl(O5Z56VT6.q1ORKN());
                    String strOZ7qYn = (mY3jRIvfTYNl == null || mY3jRIvfTYNl.oZ7qYn() == null) ? null : mY3jRIvfTYNl.oZ7qYn();
                    if (strOZ7qYn != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("advertiser_id", strOZ7qYn);
                        bundle.putString("fields", "auto_event_setup_enabled");
                        GraphRequest graphRequestC1pvtY = GraphRequest.uYRSwDm.c1pvtY(null, CJRConstants.APP, null);
                        graphRequestC1pvtY.egsKh(bundle);
                        JSONObject jSONObjectELbhX59K = graphRequestC1pvtY.qLLw0g().eLbhX59K();
                        if (jSONObjectELbhX59K != null) {
                            MY3jR mY3jR = oZ7qYn;
                            mY3jR.dUI84(Boolean.valueOf(jSONObjectELbhX59K.optBoolean("auto_event_setup_enabled", false)));
                            mY3jR.osx7Pl0E(j10);
                            eszJ2B0a.oyaOvpOs(mY3jR);
                        }
                    }
                }
            }
            zDWsfFRp.set(false);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
        }
    }

    public static final void uYRSwDm() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return;
        }
        try {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            besgcl9a.Qq2TyU2J qq2TyU2J = new besgcl9a.Qq2TyU2J(contextQ1ORKN);
            Bundle bundle2 = new Bundle();
            if (!dwu4u.RkdvoZ.rrOpSI()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            qq2TyU2J.zDWsfFRp("fb_auto_applink", bundle2);
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
        }
    }

    public static final boolean zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return false;
        }
        try {
            eszJ2B0a.zPJpxWz();
            return dUI84.ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return false;
        }
    }

    public final boolean aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            Map mapDUI84 = dwu4u.Bv3FS.dUI84();
            if (mapDUI84 != null && !mapDUI84.isEmpty()) {
                Boolean bool = (Boolean) mapDUI84.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) mapDUI84.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean boolELbhX59K = eLbhX59K();
                if (boolELbhX59K != null) {
                    return boolELbhX59K.booleanValue();
                }
                if (bool2 == null) {
                    return true;
                }
                return bool2.booleanValue();
            }
            return osx7Pl0E.ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final Boolean eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            Boolean boolRJCQt16 = rJCQt16();
            if (boolRJCQt16 != null) {
                return boolRJCQt16;
            }
            Boolean boolQ1ORKN = q1ORKN();
            if (boolQ1ORKN == null) {
                return null;
            }
            return boolQ1ORKN;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void jAM6dcNA(MY3jR mY3jR) {
        String str = "";
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            rtsRj();
            try {
                SharedPreferences sharedPreferences = zPJpxWz;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(mY3jR.aXYSYCVY(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    mY3jR.dUI84(Boolean.valueOf(jSONObject.getBoolean("value")));
                    mY3jR.osx7Pl0E(jSONObject.getLong("last_timestamp"));
                }
            } catch (JSONException e10) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void mTWLV() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Context contextQ1ORKN = O5Z56VT6.q1ORKN();
            ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                zDWsfFRp();
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            MY3jR mY3jR = oZ7qYn;
            jAM6dcNA(mY3jR);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (mY3jR.zDWsfFRp() == null || jCurrentTimeMillis - mY3jR.eLbhX59K() >= 604800000) {
                mY3jR.dUI84(null);
                mY3jR.osx7Pl0E(0L);
                if (zDWsfFRp.compareAndSet(false, true)) {
                    O5Z56VT6.rtsRj().execute(new Runnable() { // from class: ui8rywy.I1KGSb0S
                        @Override // java.lang.Runnable
                        public final void run() {
                            UjGBKKw.rjljd6i(jCurrentTimeMillis);
                        }
                    });
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oyaOvpOs(MY3jR mY3jR) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            rtsRj();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", mY3jR.zDWsfFRp());
                jSONObject.put("last_timestamp", mY3jR.eLbhX59K());
                SharedPreferences sharedPreferences = zPJpxWz;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(mY3jR.aXYSYCVY(), jSONObject.toString()).apply();
                yxejkub();
            } catch (Exception e10) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final Boolean q1ORKN() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            rtsRj();
            try {
                Context contextQ1ORKN = O5Z56VT6.q1ORKN();
                ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    MY3jR mY3jR = osx7Pl0E;
                    if (bundle.containsKey(mY3jR.aXYSYCVY())) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(mY3jR.aXYSYCVY()));
                    }
                }
            } catch (PackageManager.NameNotFoundException e10) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void qLLw0g(MY3jR... mY3jRArr) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            int length = mY3jRArr.length;
            int i10 = 0;
            while (i10 < length) {
                MY3jR mY3jR = mY3jRArr[i10];
                i10++;
                if (mY3jR == oZ7qYn) {
                    oZ7qYn();
                } else if (mY3jR.zDWsfFRp() == null) {
                    jAM6dcNA(mY3jR);
                    if (mY3jR.zDWsfFRp() == null) {
                        uTIfLNK0(mY3jR);
                    }
                } else {
                    oyaOvpOs(mY3jR);
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void rtsRj() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (eLbhX59K.get()) {
            } else {
                throw new AXWzg4r("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void uTIfLNK0(MY3jR mY3jR) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            rtsRj();
            try {
                Context contextQ1ORKN = O5Z56VT6.q1ORKN();
                ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(mY3jR.aXYSYCVY())) {
                    return;
                }
                mY3jR.dUI84(Boolean.valueOf(applicationInfo.metaData.getBoolean(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a())));
                return;
            } catch (PackageManager.NameNotFoundException e10) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.wZvYQ(aXYSYCVY, e10);
                return;
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
        btgy23u.MY3jR.aXYSYCVY(th2, this);
    }

    public final void yxejkub() {
        int i10;
        int i11;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (eLbhX59K.get() && O5Z56VT6.wtGiK9b()) {
                Context contextQ1ORKN = O5Z56VT6.q1ORKN();
                int i12 = 0;
                int i13 = (ivfTYNl.ivfTYNl() ? 1 : 0) | ((osx7Pl0E.ivfTYNl() ? 1 : 0) << 1) | ((dUI84.ivfTYNl() ? 1 : 0) << 2) | ((rjljd6i.ivfTYNl() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = zPJpxWz;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                int i14 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i14 != i13) {
                    SharedPreferences sharedPreferences2 = zPJpxWz;
                    if (sharedPreferences2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i13).apply();
                    try {
                        ApplicationInfo applicationInfo = contextQ1ORKN.getPackageManager().getApplicationInfo(contextQ1ORKN.getPackageName(), 128);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                        if (applicationInfo.metaData != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            i10 = 0;
                            i11 = 0;
                            while (true) {
                                int i15 = i12 + 1;
                                try {
                                    i10 |= (applicationInfo.metaData.containsKey(strArr[i12]) ? 1 : 0) << i12;
                                    i11 |= (applicationInfo.metaData.getBoolean(strArr[i12], zArr[i12]) ? 1 : 0) << i12;
                                    if (i15 > 3) {
                                        break;
                                    } else {
                                        i12 = i15;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                    i12 = i11;
                                    i11 = i12;
                                }
                            }
                            i12 = i10;
                        } else {
                            i11 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                        i10 = 0;
                    }
                    besgcl9a.Qq2TyU2J qq2TyU2J = new besgcl9a.Qq2TyU2J(contextQ1ORKN);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i12);
                    bundle.putInt("initial", i11);
                    bundle.putInt("previous", i14);
                    bundle.putInt("current", i13);
                    qq2TyU2J.aXYSYCVY(bundle);
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void zPJpxWz() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (O5Z56VT6.wtGiK9b() && eLbhX59K.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
                zPJpxWz = sharedPreferences;
                qLLw0g(osx7Pl0E, dUI84, ivfTYNl);
                oZ7qYn();
                mTWLV();
                yxejkub();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public static final Boolean rJCQt16() {
        String str = "";
        if (btgy23u.MY3jR.zDWsfFRp(UjGBKKw.class)) {
            return null;
        }
        try {
            eszJ2B0a.rtsRj();
            try {
                SharedPreferences sharedPreferences = zPJpxWz;
                if (sharedPreferences == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(osx7Pl0E.aXYSYCVY(), "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean(meAnPBps.BQM));
                }
                return null;
            } catch (JSONException e10) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.wZvYQ(aXYSYCVY, e10);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, UjGBKKw.class);
            return null;
        }
    }
}
