package besgcl9a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import p524r4.SuggestionCacheConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc {
    public static final Object dUI84;
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static ScheduledThreadPoolExecutor ivfTYNl;
    public static String oZ7qYn;
    public static U080F.AAnYcst osx7Pl0E;
    public static boolean rjljd6i;
    public static final String zDWsfFRp;
    public static String zPJpxWz;
    public besgcl9a.MY3jR aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: besgcl9a.NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0764MY3jR implements dwu4u.VVpVRy.MY3jR {
            @Override // dwu4u.VVpVRy.MY3jR
            public void eszJ2B0a(String str) {
                NUIvmoc.eLbhX59K.oyaOvpOs(str);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void mTWLV() {
            HashSet hashSet = new HashSet();
            Iterator it2 = VVpVRy.mTWLV().iterator();
            while (it2.hasNext()) {
                hashSet.add(((besgcl9a.MY3jR) it2.next()).getApplicationId());
            }
            Iterator it3 = hashSet.iterator();
            while (it3.hasNext()) {
                dwu4u.Bv3FS.rJCQt16((String) it3.next(), true);
            }
        }

        public static final void uYRSwDm(Context context, NUIvmoc logger) {
            Intrinsics.checkNotNullParameter(context, "$context");
            Intrinsics.checkNotNullParameter(logger, "$logger");
            Bundle bundle = new Bundle();
            String[] strArr = {"com.facebook.core.Core", "com.facebook.login.Login", "com.facebook.share.Share", "com.facebook.places.Places", "com.facebook.messenger.Messenger", "com.facebook.applinks.AppLinks", "com.facebook.marketing.Marketing", "com.facebook.gamingservices.GamingServices", "com.facebook.all.All", "com.android.billingclient.api.BillingClient", "com.android.vending.billing.IInAppBillingService"};
            String[] strArr2 = {"core_lib_included", "login_lib_included", "share_lib_included", "places_lib_included", "messenger_lib_included", "applinks_lib_included", "marketing_lib_included", "gamingservices_lib_included", "all_lib_included", "billing_client_lib_included", "billing_service_lib_included"};
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = i10 + 1;
                String str = strArr[i10];
                String str2 = strArr2[i10];
                try {
                    Class.forName(str);
                    bundle.putInt(str2, 1);
                    i11 |= 1 << i10;
                } catch (ClassNotFoundException unused) {
                }
                if (i12 > 10) {
                    break;
                } else {
                    i10 = i12;
                }
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (sharedPreferences.getInt("kitsBitmask", 0) != i11) {
                sharedPreferences.edit().putInt("kitsBitmask", i11).apply();
                logger.yxejkub("fb_sdk_initialize", null, bundle);
            }
        }

        public final void dUI84() {
            if (zPJpxWz() != U080F.AAnYcst.EXPLICIT_ONLY) {
                VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
                VVpVRy.q1ORKN(GMtmhHQ.EAGER_FLUSHING_EVENT);
            }
        }

        public final void jAM6dcNA(String str) {
            dwu4u.Gyx10a.ivfTYNl.aXYSYCVY(ui8rywy.ItX6BnZf.DEVELOPER_ERRORS, "AppEvents", str);
        }

        public final Executor oZ7qYn() {
            if (NUIvmoc.aXYSYCVY() == null) {
                yxejkub();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutorAXYSYCVY = NUIvmoc.aXYSYCVY();
            if (scheduledThreadPoolExecutorAXYSYCVY != null) {
                return scheduledThreadPoolExecutorAXYSYCVY;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final void osx7Pl0E(Application application, String str) {
            Intrinsics.checkNotNullParameter(application, "application");
            if (!ui8rywy.O5Z56VT6.wtGiK9b()) {
                throw new ui8rywy.HicDZW("The Facebook sdk must be initialized before calling activateApp");
            }
            RFQ3AA8.zDWsfFRp();
            UjGBKKw.ivfTYNl();
            if (str == null) {
                str = ui8rywy.O5Z56VT6.uTIfLNK0();
            }
            ui8rywy.O5Z56VT6.egsKh(application, str);
            hby71.XbU7b.c1pvtY(application, str);
        }

        public final void oyaOvpOs(String str) {
            SharedPreferences sharedPreferences = ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            if (str != null) {
                sharedPreferences.edit().putString("install_referrer", str).apply();
            }
        }

        public final String q1ORKN() {
            String strZDWsfFRp;
            synchronized (NUIvmoc.ivfTYNl()) {
                strZDWsfFRp = NUIvmoc.zDWsfFRp();
            }
            return strZDWsfFRp;
        }

        public final String qLLw0g() {
            dwu4u.VVpVRy vVpVRy = dwu4u.VVpVRy.eszJ2B0a;
            dwu4u.VVpVRy.zDWsfFRp(new C0764MY3jR());
            return ui8rywy.O5Z56VT6.q1ORKN().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("install_referrer", null);
        }

        public final void rJCQt16(LNd998w lNd998w, besgcl9a.MY3jR mY3jR) {
            VVpVRy.dUI84(mY3jR, lNd998w);
            dwu4u.LNd998w lNd998w2 = dwu4u.LNd998w.eszJ2B0a;
            if (dwu4u.LNd998w.dUI84(dwu4u.LNd998w.AAnYcst.OnDevicePostInstallEventProcessing) && rcdojyi7.RFQ3AA8.zDWsfFRp()) {
                rcdojyi7.RFQ3AA8.ivfTYNl(mY3jR.getApplicationId(), lNd998w);
            }
            if (lNd998w.getIsImplicit() || NUIvmoc.osx7Pl0E()) {
                return;
            }
            if (Intrinsics.areEqual(lNd998w.getName(), "fb_mobile_activate_app")) {
                NUIvmoc.dUI84(true);
            } else {
                dwu4u.Gyx10a.ivfTYNl.aXYSYCVY(ui8rywy.ItX6BnZf.APP_EVENTS, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
            }
        }

        public final String rjljd6i(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (NUIvmoc.eszJ2B0a() == null) {
                synchronized (NUIvmoc.ivfTYNl()) {
                    try {
                        if (NUIvmoc.eszJ2B0a() == null) {
                            NUIvmoc.oZ7qYn(context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null));
                            if (NUIvmoc.eszJ2B0a() == null) {
                                UUID uuidRandomUUID = UUID.randomUUID();
                                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
                                NUIvmoc.oZ7qYn(Intrinsics.stringPlus("XZ", uuidRandomUUID));
                                context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", NUIvmoc.eszJ2B0a()).apply();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            String strEszJ2B0a = NUIvmoc.eszJ2B0a();
            if (strEszJ2B0a != null) {
                return strEszJ2B0a;
            }
            throw new IllegalStateException("Required value was null.");
        }

        public final void rtsRj() {
            VVpVRy.rtsRj();
        }

        public final void uTIfLNK0(final Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ui8rywy.O5Z56VT6.mTWLV()) {
                final NUIvmoc nUIvmoc = new NUIvmoc(context, str, (AccessToken) null);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorAXYSYCVY = NUIvmoc.aXYSYCVY();
                if (scheduledThreadPoolExecutorAXYSYCVY == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorAXYSYCVY.execute(new Runnable() { // from class: besgcl9a.Gyx10a
                    @Override // java.lang.Runnable
                    public final void run() {
                        NUIvmoc.MY3jR.uYRSwDm(context, nUIvmoc);
                    }
                });
            }
        }

        public final void yxejkub() {
            synchronized (NUIvmoc.ivfTYNl()) {
                if (NUIvmoc.aXYSYCVY() != null) {
                    return;
                }
                NUIvmoc.rjljd6i(new ScheduledThreadPoolExecutor(1));
                Unit unit = Unit.INSTANCE;
                Runnable runnable = new Runnable() { // from class: besgcl9a.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        NUIvmoc.MY3jR.mTWLV();
                    }
                };
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorAXYSYCVY = NUIvmoc.aXYSYCVY();
                if (scheduledThreadPoolExecutorAXYSYCVY == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scheduledThreadPoolExecutorAXYSYCVY.scheduleAtFixedRate(runnable, 0L, SuggestionCacheConfig.DEFAULT_TTL_SECONDS, TimeUnit.SECONDS);
            }
        }

        public final U080F.AAnYcst zPJpxWz() {
            U080F.AAnYcst aAnYcstELbhX59K;
            synchronized (NUIvmoc.ivfTYNl()) {
                aAnYcstELbhX59K = NUIvmoc.eLbhX59K();
            }
            return aAnYcstELbhX59K;
        }

        public MY3jR() {
        }
    }

    static {
        String canonicalName = NUIvmoc.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        zDWsfFRp = canonicalName;
        osx7Pl0E = U080F.AAnYcst.AUTO;
        dUI84 = new Object();
    }

    public NUIvmoc(String activityName, String str, AccessToken accessToken) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        dwu4u.IMpOqqn.rjljd6i();
        this.eszJ2B0a = activityName;
        accessToken = accessToken == null ? AccessToken.INSTANCE.ivfTYNl() : accessToken;
        if (accessToken == null || accessToken.uYRSwDm() || !(str == null || Intrinsics.areEqual(str, accessToken.getApplicationId()))) {
            if (str == null) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                str = dwu4u.RkdvoZ.egsKh(ui8rywy.O5Z56VT6.q1ORKN());
            }
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            this.aXYSYCVY = new besgcl9a.MY3jR(null, str);
        } else {
            this.aXYSYCVY = new besgcl9a.MY3jR(accessToken);
        }
        eLbhX59K.yxejkub();
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return null;
        }
        try {
            return ivfTYNl;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return null;
        }
    }

    public static final /* synthetic */ void dUI84(boolean z10) {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return;
        }
        try {
            rjljd6i = z10;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
        }
    }

    public static final /* synthetic */ U080F.AAnYcst eLbhX59K() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return null;
        }
        try {
            return osx7Pl0E;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return null;
        }
    }

    public static final /* synthetic */ String eszJ2B0a() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return null;
        }
        try {
            return oZ7qYn;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return null;
        }
    }

    public static final /* synthetic */ Object ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return null;
        }
        try {
            return dUI84;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return null;
        }
    }

    public static final /* synthetic */ void oZ7qYn(String str) {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return;
        }
        try {
            oZ7qYn = str;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
        }
    }

    public static final /* synthetic */ boolean osx7Pl0E() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return false;
        }
        try {
            return rjljd6i;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return false;
        }
    }

    public static final /* synthetic */ void rjljd6i(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return;
        }
        try {
            ivfTYNl = scheduledThreadPoolExecutor;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
        }
    }

    public static final /* synthetic */ String zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(NUIvmoc.class)) {
            return null;
        }
        try {
            return zPJpxWz;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, NUIvmoc.class);
            return null;
        }
    }

    public final void jAM6dcNA(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            rJCQt16(bigDecimal, currency, bundle, true);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void mTWLV(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        Throwable th2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (bigDecimal == null || currency == null) {
                dwu4u.RkdvoZ rkdvoZ = dwu4u.RkdvoZ.eszJ2B0a;
                dwu4u.RkdvoZ.akPTh9t(zDWsfFRp, "purchaseAmount and currency cannot be null");
                return;
            }
            if (bundle == null) {
                try {
                    bundle = new Bundle();
                } catch (Throwable th3) {
                    th2 = th3;
                    btgy23u.MY3jR.aXYSYCVY(th2, this);
                }
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                uTIfLNK0(str, Double.valueOf(bigDecimal.doubleValue()), bundle2, true, hby71.XbU7b.uTIfLNK0());
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                btgy23u.MY3jR.aXYSYCVY(th2, this);
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void q1ORKN(String str, Bundle bundle) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            try {
                uTIfLNK0(str, null, bundle, false, hby71.XbU7b.uTIfLNK0());
            } catch (Throwable th2) {
                th = th2;
                btgy23u.MY3jR.aXYSYCVY(th, this);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void qLLw0g(String str, double d10, Bundle bundle) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            try {
                uTIfLNK0(str, Double.valueOf(d10), bundle, false, hby71.XbU7b.uTIfLNK0());
            } catch (Throwable th2) {
                th = th2;
                btgy23u.MY3jR.aXYSYCVY(th, this);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void rJCQt16(BigDecimal bigDecimal, Currency currency, Bundle bundle, boolean z10) {
        Throwable th2;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (bigDecimal == null) {
                eLbhX59K.jAM6dcNA("purchaseAmount cannot be null");
                return;
            }
            if (currency == null) {
                eLbhX59K.jAM6dcNA("currency cannot be null");
                return;
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            try {
                bundle2.putString("fb_currency", currency.getCurrencyCode());
                try {
                    uTIfLNK0("fb_mobile_purchase", Double.valueOf(bigDecimal.doubleValue()), bundle2, z10, hby71.XbU7b.uTIfLNK0());
                    eLbhX59K.dUI84();
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    btgy23u.MY3jR.aXYSYCVY(th2, this);
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
        }
    }

    public final void uTIfLNK0(String str, Double d10, Bundle bundle, boolean z10, UUID uuid) {
        if (btgy23u.MY3jR.zDWsfFRp(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            dwu4u.W7Cnq5 w7Cnq5 = dwu4u.W7Cnq5.eszJ2B0a;
            if (dwu4u.W7Cnq5.zDWsfFRp("app_events_killswitch", ui8rywy.O5Z56VT6.uTIfLNK0(), false)) {
                dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ui8rywy.ItX6BnZf.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                return;
            }
            if (ufqbs2.MY3jR.aXYSYCVY(str)) {
                return;
            }
            try {
                try {
                    ufqbs2.RFQ3AA8.oZ7qYn(bundle, str);
                    ufqbs2.LNd998w.ivfTYNl(bundle);
                    eLbhX59K.rJCQt16(new LNd998w(this.eszJ2B0a, str, d10, bundle, z10, hby71.XbU7b.yxejkub(), uuid), this.aXYSYCVY);
                } catch (JSONException e10) {
                    dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ui8rywy.ItX6BnZf.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e10.toString());
                }
            } catch (ui8rywy.HicDZW e11) {
                dwu4u.Gyx10a.ivfTYNl.eLbhX59K(ui8rywy.ItX6BnZf.APP_EVENTS, "AppEvents", "Invalid app event: %s", e11.toString());
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void uYRSwDm(String str, String str2) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_is_suggested_event", "1");
            bundle.putString("_button_text", str2);
            q1ORKN(str, bundle);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void yxejkub(String str, Double d10, Bundle bundle) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            try {
                uTIfLNK0(str, d10, bundle, true, hby71.XbU7b.uTIfLNK0());
            } catch (Throwable th2) {
                th = th2;
                btgy23u.MY3jR.aXYSYCVY(th, this);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void zPJpxWz() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
            VVpVRy.q1ORKN(GMtmhHQ.EXPLICIT);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public NUIvmoc(Context context, String str, AccessToken accessToken) {
        this(dwu4u.RkdvoZ.rtsRj(context), str, accessToken);
    }
}
