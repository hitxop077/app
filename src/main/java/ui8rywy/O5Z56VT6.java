package ui8rywy;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.Profile;
import com.facebook.internal.BoltsMeasurementEventListener;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 {
    public static boolean c1pvtY;
    public static volatile String dUI84;
    public static volatile String ivfTYNl;
    public static boolean jAM6dcNA;
    public static volatile Boolean oZ7qYn;
    public static volatile String osx7Pl0E;
    public static dwu4u.VI3TfJlk q1ORKN;
    public static boolean qLLw0g;
    public static boolean rJCQt16;
    public static boolean rtsRj;
    public static Context uTIfLNK0;
    public static Executor zDWsfFRp;
    public static volatile boolean zPJpxWz;
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();
    public static final String aXYSYCVY = O5Z56VT6.class.getCanonicalName();
    public static final HashSet eLbhX59K = SetsKt.hashSetOf(ItX6BnZf.DEVELOPER_ERRORS);
    public static AtomicLong rjljd6i = new AtomicLong(65536);
    public static int uYRSwDm = 64206;
    public static final ReentrantLock yxejkub = new ReentrantLock();
    public static String mTWLV = dwu4u.Jg4Z0Io9.eszJ2B0a();
    public static final AtomicBoolean oyaOvpOs = new AtomicBoolean(false);
    public static volatile String n84TFkA9 = "instagram.com";
    public static volatile String bsO5Vo = "facebook.com";
    public static MY3jR sMxPLer = new MY3jR() { // from class: ui8rywy.JQAVH
        @Override // ui8rywy.O5Z56VT6.MY3jR
        public final GraphRequest eszJ2B0a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.AAnYcst aAnYcst) {
            return O5Z56VT6.mK94T(accessToken, str, jSONObject, aAnYcst);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        GraphRequest eszJ2B0a(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.AAnYcst aAnYcst);
    }

    public static final void aNB31q(boolean z10) {
        if (z10) {
            rJCQt16 = true;
        }
    }

    public static final String bsO5Vo() {
        AccessToken accessTokenIvfTYNl = AccessToken.INSTANCE.ivfTYNl();
        return dwu4u.RkdvoZ.wtGiK9b(accessTokenIvfTYNl != null ? accessTokenIvfTYNl.getGraphDomain() : null);
    }

    public static final long c1pvtY() {
        dwu4u.IMpOqqn.rjljd6i();
        return rjljd6i.get();
    }

    public static final void ceTXybVl(Context applicationContext, String applicationId) {
        Intrinsics.checkNotNullParameter(applicationContext, "$applicationContext");
        Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
        eszJ2B0a.z3luKc(applicationContext, applicationId);
    }

    public static final synchronized void d3penA(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        f4bPf(applicationContext, null);
    }

    public static final String eImdmIyv() {
        return "17.0.2";
    }

    public static final boolean eTQUrp() {
        return zPJpxWz;
    }

    public static final void egsKh(Context context, final String applicationId) {
        if (btgy23u.MY3jR.zDWsfFRp(O5Z56VT6.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            final Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            dwu4u.W7Cnq5 w7Cnq5 = dwu4u.W7Cnq5.eszJ2B0a;
            if (!dwu4u.W7Cnq5.zDWsfFRp("app_events_killswitch", uTIfLNK0(), false)) {
                rtsRj().execute(new Runnable() { // from class: ui8rywy.NUIvmoc
                    @Override // java.lang.Runnable
                    public final void run() {
                        O5Z56VT6.ceTXybVl(applicationContext, applicationId);
                    }
                });
            }
            dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
            if (dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.OnDeviceEventProcessing) && rcdojyi7.RFQ3AA8.zDWsfFRp()) {
                rcdojyi7.RFQ3AA8.dUI84(applicationId, "com.facebook.sdk.attributionTracking");
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, O5Z56VT6.class);
        }
    }

    public static final synchronized void f4bPf(Context applicationContext, final AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        AtomicBoolean atomicBoolean = oyaOvpOs;
        if (atomicBoolean.get()) {
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a();
            }
            return;
        }
        dwu4u.IMpOqqn.aXYSYCVY(applicationContext, false);
        dwu4u.IMpOqqn.eLbhX59K(applicationContext, false);
        Context applicationContext2 = applicationContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext.applicationContext");
        uTIfLNK0 = applicationContext2;
        besgcl9a.U080F.aXYSYCVY.aXYSYCVY(applicationContext);
        Context context = uTIfLNK0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            throw null;
        }
        fk0tr(context);
        String str = ivfTYNl;
        if (str == null || str.length() == 0) {
            throw new HicDZW("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        }
        String str2 = dUI84;
        if (str2 == null || str2.length() == 0) {
            throw new HicDZW("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
        }
        atomicBoolean.set(true);
        if (yxejkub()) {
            zPJpxWz();
        }
        Context context2 = uTIfLNK0;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            throw null;
        }
        if ((context2 instanceof Application) && UjGBKKw.osx7Pl0E()) {
            hby71.XbU7b xbU7b = hby71.XbU7b.eszJ2B0a;
            Context context3 = uTIfLNK0;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                throw null;
            }
            hby71.XbU7b.c1pvtY((Application) context3, ivfTYNl);
        }
        hby71.HicDZW hicDZWEszJ2B0a = hby71.HicDZW.aXYSYCVY.eszJ2B0a();
        if (hicDZWEszJ2B0a != null) {
            Context context4 = uTIfLNK0;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
                throw null;
            }
            hicDZWEszJ2B0a.rjljd6i((Application) context4);
        }
        dwu4u.Bv3FS.oZ7qYn();
        dwu4u.AXWzg4r.uTIfLNK0();
        BoltsMeasurementEventListener.Companion mY3jR = BoltsMeasurementEventListener.INSTANCE;
        Context context5 = uTIfLNK0;
        if (context5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            throw null;
        }
        mY3jR.eszJ2B0a(context5);
        q1ORKN = new dwu4u.VI3TfJlk(new Callable() { // from class: ui8rywy.Lx1jI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return O5Z56VT6.myMyVU();
            }
        });
        dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.Instrument, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.Bv3FS
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                O5Z56VT6.sgXstV(z10);
            }
        });
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.AppEvents, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.VVpVRy
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                O5Z56VT6.ydGaB1bU(z10);
            }
        });
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.ChromeCustomTabsPrefetching, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.SFMiYa
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                O5Z56VT6.aNB31q(z10);
            }
        });
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.IgnoreAppSwitchToLoggedOut, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.U080F
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                O5Z56VT6.fIz14cTt(z10);
            }
        });
        dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.BypassAppSwitch, new dwu4u.LNd998w.MY3jR() { // from class: ui8rywy.VI3TfJlk
            @Override // dwu4u.LNd998w.MY3jR
            public final void eszJ2B0a(boolean z10) {
                O5Z56VT6.sVizei(z10);
            }
        });
        rtsRj().execute(new FutureTask(new Callable(aAnYcst) { // from class: ui8rywy.Gyx10a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return O5Z56VT6.m7KrVcu(null);
            }
        }));
    }

    public static final void fIz14cTt(boolean z10) {
        if (z10) {
            jAM6dcNA = true;
        }
    }

    public static final void fk0tr(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (ivfTYNl == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (StringsKt.startsWith$default(lowerCase, "fb", false, 2, (Object) null)) {
                        String strSubstring = str.substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        ivfTYNl = strSubstring;
                    } else {
                        ivfTYNl = str;
                    }
                } else if (obj instanceof Number) {
                    throw new HicDZW("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (osx7Pl0E == null) {
                osx7Pl0E = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (dUI84 == null) {
                dUI84 = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (uYRSwDm == 64206) {
                uYRSwDm = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (oZ7qYn == null) {
                oZ7qYn = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final boolean gA0EO(ItX6BnZf behavior) {
        boolean z10;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        HashSet hashSet = eLbhX59K;
        synchronized (hashSet) {
            z10 = eTQUrp() && hashSet.contains(behavior);
        }
        return z10;
    }

    public static final boolean jAM6dcNA() {
        return UjGBKKw.dUI84();
    }

    public static final boolean jdF33N() {
        return qLLw0g;
    }

    public static final Void m7KrVcu(AAnYcst aAnYcst) {
        XbU7b.osx7Pl0E.ivfTYNl().zPJpxWz();
        ZKBAd.zDWsfFRp.eszJ2B0a().zDWsfFRp();
        if (AccessToken.INSTANCE.dUI84()) {
            Profile.Companion aAnYcst2 = Profile.INSTANCE;
            if (aAnYcst2.aXYSYCVY() == null) {
                aAnYcst2.eszJ2B0a();
            }
        }
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
        besgcl9a.U080F.MY3jR mY3jR = besgcl9a.U080F.aXYSYCVY;
        mY3jR.ivfTYNl(q1ORKN(), ivfTYNl);
        UjGBKKw.uYRSwDm();
        Context applicationContext = q1ORKN().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext().applicationContext");
        mY3jR.osx7Pl0E(applicationContext).eszJ2B0a();
        return null;
    }

    public static final GraphRequest mK94T(AccessToken accessToken, String str, JSONObject jSONObject, GraphRequest.AAnYcst aAnYcst) {
        return GraphRequest.uYRSwDm.eTQUrp(accessToken, str, jSONObject, aAnYcst);
    }

    public static final boolean mTWLV() {
        return UjGBKKw.osx7Pl0E();
    }

    public static final File myMyVU() {
        Context context = uTIfLNK0;
        if (context != null) {
            return context.getCacheDir();
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        throw null;
    }

    public static final String n84TFkA9() {
        dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
        String str = aXYSYCVY;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{mTWLV}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        dwu4u.RkdvoZ.akPTh9t(str, str2);
        return mTWLV;
    }

    public static final synchronized boolean nyeBEo() {
        return c1pvtY;
    }

    public static final String oyaOvpOs() {
        return bsO5Vo;
    }

    public static final Context q1ORKN() {
        dwu4u.IMpOqqn.rjljd6i();
        Context context = uTIfLNK0;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        throw null;
    }

    public static final boolean qLLw0g() {
        return UjGBKKw.zDWsfFRp();
    }

    public static final String rJCQt16() {
        dwu4u.IMpOqqn.rjljd6i();
        String str = dUI84;
        if (str != null) {
            return str;
        }
        throw new HicDZW("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public static final void rrOpSI(String str) {
        dUI84 = str;
    }

    public static final Executor rtsRj() {
        ReentrantLock reentrantLock = yxejkub;
        reentrantLock.lock();
        try {
            if (zDWsfFRp == null) {
                zDWsfFRp = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            Executor executor = zDWsfFRp;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final boolean sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        dwu4u.IMpOqqn.rjljd6i();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final void sVizei(boolean z10) {
        if (z10) {
            rtsRj = true;
        }
    }

    public static final void sgXstV(boolean z10) {
        if (z10) {
            y4gxcc7c.W7Cnq5.zDWsfFRp();
        }
    }

    public static final String uTIfLNK0() {
        dwu4u.IMpOqqn.rjljd6i();
        String str = ivfTYNl;
        if (str != null) {
            return str;
        }
        throw new HicDZW("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final String uYRSwDm() {
        dwu4u.IMpOqqn.rjljd6i();
        return osx7Pl0E;
    }

    public static final boolean wtGiK9b() {
        return oyaOvpOs.get();
    }

    public static final void ydGaB1bU(boolean z10) {
        if (z10) {
            besgcl9a.ItX6BnZf.eszJ2B0a();
        }
    }

    public static final boolean yxejkub() {
        return UjGBKKw.ivfTYNl();
    }

    public static final void zPJpxWz() {
        c1pvtY = true;
    }

    public final void z3luKc(Context context, String str) {
        try {
            if (btgy23u.MY3jR.zDWsfFRp(this)) {
                return;
            }
            try {
                dwu4u.MY3jR mY3jRIvfTYNl = dwu4u.MY3jR.osx7Pl0E.ivfTYNl(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
                String strStringPlus = Intrinsics.stringPlus(str, "ping");
                long j10 = sharedPreferences.getLong(strStringPlus, 0L);
                try {
                    hby71.GU39Hcg gU39Hcg = hby71.GU39Hcg.eszJ2B0a;
                    JSONObject jSONObjectEszJ2B0a = hby71.GU39Hcg.eszJ2B0a(hby71.GU39Hcg.MY3jR.MOBILE_INSTALL_EVENT, mY3jRIvfTYNl, besgcl9a.U080F.aXYSYCVY.aXYSYCVY(context), sMxPLer(context), context);
                    String strQLLw0g = besgcl9a.NUIvmoc.eLbhX59K.qLLw0g();
                    if (strQLLw0g != null) {
                        jSONObjectEszJ2B0a.put("install_referrer", strQLLw0g);
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str2 = String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                    GraphRequest graphRequestEszJ2B0a = sMxPLer.eszJ2B0a(null, str2, jSONObjectEszJ2B0a, null);
                    if (j10 == 0 && graphRequestEszJ2B0a.qLLw0g().aXYSYCVY() == null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putLong(strStringPlus, System.currentTimeMillis());
                        editorEdit.apply();
                        dwu4u.Gyx10a.MY3jR mY3jR = dwu4u.Gyx10a.ivfTYNl;
                        ItX6BnZf itX6BnZf = ItX6BnZf.APP_EVENTS;
                        String TAG = aXYSYCVY;
                        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                        mY3jR.aXYSYCVY(itX6BnZf, TAG, "MOBILE_APP_INSTALL has been logged");
                    }
                } catch (JSONException e10) {
                    throw new HicDZW("An error occurred while publishing install.", e10);
                }
            } catch (Exception e11) {
                dwu4u.RkdvoZ.wZvYQ("Facebook-publish", e11);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
