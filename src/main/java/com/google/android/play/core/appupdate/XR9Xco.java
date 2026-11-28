package com.google.android.play.core.appupdate;

import a9xhjro.ZKBAd;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco {
    public static final a9xhjro.O5Z56VT6 ivfTYNl = new a9xhjro.O5Z56VT6("AppUpdateService");
    public static final Intent osx7Pl0E = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage(SFConstants.COM_ANDROID_VENDING);
    public final String aXYSYCVY;
    public final Context eLbhX59K;
    public a9xhjro.ItX6BnZf eszJ2B0a;
    public final LksRT6 zDWsfFRp;

    public XR9Xco(Context context, LksRT6 lksRT6) {
        this.aXYSYCVY = context.getPackageName();
        this.eLbhX59K = context;
        this.zDWsfFRp = lksRT6;
        if (a9xhjro.RFQ3AA8.eszJ2B0a(context)) {
            this.eszJ2B0a = new a9xhjro.ItX6BnZf(ZKBAd.eszJ2B0a(context), ivfTYNl, "AppUpdateService", osx7Pl0E, Gyx10a.eszJ2B0a, null);
        }
    }

    public static /* bridge */ /* synthetic */ Bundle aXYSYCVY(XR9Xco xR9Xco, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(rjljd6i());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(xR9Xco.eLbhX59K.getPackageManager().getPackageInfo(xR9Xco.eLbhX59K.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            ivfTYNl.aXYSYCVY("The current version of the app could not be retrieved", new Object[0]);
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    public static /* bridge */ /* synthetic */ MY3jR osx7Pl0E(XR9Xco xR9Xco, Bundle bundle, String str) {
        int i10 = bundle.getInt("version.code", -1);
        int i11 = bundle.getInt("update.availability");
        int i12 = bundle.getInt("install.status", 0);
        Integer numValueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i13 = bundle.getInt("in.app.update.priority", 0);
        long j10 = bundle.getLong("bytes.downloaded");
        long j11 = bundle.getLong("total.bytes.to.download");
        long j12 = bundle.getLong("additional.size.required");
        long jEszJ2B0a = xR9Xco.zDWsfFRp.eszJ2B0a();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap map = new HashMap();
        map.put("blocking.destructive.intent", qLLw0g(bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        map.put("nonblocking.destructive.intent", qLLw0g(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        map.put("blocking.intent", qLLw0g(bundle.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        map.put("nonblocking.intent", qLLw0g(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return MY3jR.osx7Pl0E(str, i10, i11, i12, numValueOf, i13, j10, j11, j12, jEszJ2B0a, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    public static HashSet qLLw0g(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }

    public static Bundle rjljd6i() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapEszJ2B0a = a9xhjro.U080F.eszJ2B0a("app_update");
        bundle2.putInt("playcore_version_code", ((Integer) mapEszJ2B0a.get("java")).intValue());
        if (mapEszJ2B0a.containsKey(p497q7.SFMiYa.NATIVE)) {
            bundle2.putInt("playcore_native_version", ((Integer) mapEszJ2B0a.get(p497q7.SFMiYa.NATIVE)).intValue());
        }
        if (mapEszJ2B0a.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapEszJ2B0a.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    public static Task zPJpxWz() {
        ivfTYNl.aXYSYCVY("onError(%d)", -9);
        return a4dh7ol.Lx1jI.ivfTYNl(new ib355ar.MY3jR(-9));
    }

    public final Task ivfTYNl(String str) {
        if (this.eszJ2B0a == null) {
            return zPJpxWz();
        }
        ivfTYNl.zDWsfFRp("requestUpdateInfo(%s)", str);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.eszJ2B0a.rtsRj(new NUIvmoc(this, hicDZW, str, hicDZW), hicDZW);
        return hicDZW.eszJ2B0a();
    }

    public final Task zDWsfFRp(String str) {
        if (this.eszJ2B0a == null) {
            return zPJpxWz();
        }
        ivfTYNl.zDWsfFRp("completeUpdate(%s)", str);
        a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.eszJ2B0a.rtsRj(new O5Z56VT6(this, hicDZW, hicDZW, str), hicDZW);
        return hicDZW.eszJ2B0a();
    }
}
