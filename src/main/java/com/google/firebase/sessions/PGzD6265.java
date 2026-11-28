package com.google.firebase.sessions;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 {
    public static final I.MY3jR aXYSYCVY;
    public static final PGzD6265 eszJ2B0a = new PGzD6265();

    static {
        I.MY3jR mY3jRRjljd6i = new K.LNd998w().zPJpxWz(RFQ3AA8.eszJ2B0a).qLLw0g(true).rjljd6i();
        Intrinsics.checkNotNullExpressionValue(mY3jRRjljd6i, "JsonDataEncoderBuilder()…lues(true)\n      .build()");
        aXYSYCVY = mY3jRRjljd6i;
    }

    public final AAnYcst aXYSYCVY(p183g.W7Cnq5 firebaseApp) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Context contextQ1ORKN = firebaseApp.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(contextQ1ORKN, "firebaseApp.applicationContext");
        String packageName = contextQ1ORKN.getPackageName();
        PackageInfo packageInfo = contextQ1ORKN.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        String strELbhX59K = firebaseApp.rJCQt16().eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "firebaseApp.options.applicationId");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        AXWzg4r aXWzg4r = AXWzg4r.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String str = packageInfo.versionName;
        String str2 = str == null ? strValueOf : str;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
        Context contextQ1ORKN2 = firebaseApp.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(contextQ1ORKN2, "firebaseApp.applicationContext");
        JmXmcSi jmXmcSiZDWsfFRp = jg4Z0Io9.zDWsfFRp(contextQ1ORKN2);
        Context contextQ1ORKN3 = firebaseApp.q1ORKN();
        Intrinsics.checkNotNullExpressionValue(contextQ1ORKN3, "firebaseApp.applicationContext");
        return new AAnYcst(strELbhX59K, MODEL, "2.0.5", RELEASE, aXWzg4r, new MY3jR(packageName, str2, strValueOf, MANUFACTURER, jmXmcSiZDWsfFRp, jg4Z0Io9.eLbhX59K(contextQ1ORKN3)));
    }

    public final I.MY3jR eLbhX59K() {
        return aXYSYCVY;
    }

    public final IMpOqqn eszJ2B0a(p183g.W7Cnq5 firebaseApp, RkdvoZ sessionDetails, com.google.firebase.sessions.settings.XbU7b sessionsSettings, Map subscribers, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(sessionDetails, "sessionDetails");
        Intrinsics.checkNotNullParameter(sessionsSettings, "sessionsSettings");
        Intrinsics.checkNotNullParameter(subscribers, "subscribers");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        return new IMpOqqn(HicDZW.SESSION_START, new ZKBAd(sessionDetails.aXYSYCVY(), sessionDetails.eszJ2B0a(), sessionDetails.eLbhX59K(), sessionDetails.zDWsfFRp(), new N1vNRFSd(zDWsfFRp((com.google.firebase.sessions.api.AAnYcst) subscribers.get(com.google.firebase.sessions.api.AAnYcst.MY3jR.PERFORMANCE)), zDWsfFRp((com.google.firebase.sessions.api.AAnYcst) subscribers.get(com.google.firebase.sessions.api.AAnYcst.MY3jR.CRASHLYTICS)), sessionsSettings.aXYSYCVY()), firebaseInstallationId, firebaseAuthenticationToken), aXYSYCVY(firebaseApp));
    }

    public final LNd998w zDWsfFRp(com.google.firebase.sessions.api.AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            return LNd998w.COLLECTION_SDK_NOT_INSTALLED;
        }
        return aAnYcst.eszJ2B0a() ? LNd998w.COLLECTION_ENABLED : LNd998w.COLLECTION_DISABLED;
    }
}
