package p669w;

import a4dh7ol.HicDZW;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p183g.W7Cnq5;
import p698x.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZKBAd {
    public final W7Cnq5 aXYSYCVY;
    public Boolean dUI84;
    public final Object eLbhX59K;
    public final SharedPreferences eszJ2B0a;
    public boolean ivfTYNl;
    public final HicDZW oZ7qYn;
    public boolean osx7Pl0E;
    public HicDZW zDWsfFRp;

    public ZKBAd(W7Cnq5 w7Cnq5) {
        Object obj = new Object();
        this.eLbhX59K = obj;
        this.zDWsfFRp = new HicDZW();
        this.ivfTYNl = false;
        this.osx7Pl0E = false;
        this.oZ7qYn = new HicDZW();
        Context contextQ1ORKN = w7Cnq5.q1ORKN();
        this.aXYSYCVY = w7Cnq5;
        this.eszJ2B0a = HicDZW.rJCQt16(contextQ1ORKN);
        Boolean boolAXYSYCVY = aXYSYCVY();
        this.dUI84 = boolAXYSYCVY == null ? eszJ2B0a(contextQ1ORKN) : boolAXYSYCVY;
        synchronized (obj) {
            try {
                if (zDWsfFRp()) {
                    this.zDWsfFRp.ivfTYNl(null);
                    this.ivfTYNl = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Boolean dUI84(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e10) {
            p579t.W7Cnq5.osx7Pl0E().ivfTYNl("Could not read data collection permission from manifest", e10);
            return null;
        }
    }

    public final Boolean aXYSYCVY() {
        if (!this.eszJ2B0a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.osx7Pl0E = false;
        return Boolean.valueOf(this.eszJ2B0a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    public void eLbhX59K(boolean z10) {
        if (!z10) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.oZ7qYn.ivfTYNl(null);
    }

    public final Boolean eszJ2B0a(Context context) {
        Boolean boolDUI84 = dUI84(context);
        if (boolDUI84 == null) {
            this.osx7Pl0E = false;
            return null;
        }
        this.osx7Pl0E = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolDUI84));
    }

    public final boolean ivfTYNl() {
        try {
            return this.aXYSYCVY.sMxPLer();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public Task oZ7qYn() {
        Task taskEszJ2B0a;
        synchronized (this.eLbhX59K) {
            taskEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        }
        return taskEszJ2B0a;
    }

    public final void osx7Pl0E(boolean z10) {
        String str;
        String str2 = z10 ? "ENABLED" : SDKConstants.UPI_DISABLED;
        if (this.dUI84 == null) {
            str = "global Firebase setting";
        } else {
            str = this.osx7Pl0E ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        p579t.W7Cnq5.osx7Pl0E().aXYSYCVY(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    public Task rjljd6i() {
        return AAnYcst.aXYSYCVY(this.oZ7qYn.eszJ2B0a(), oZ7qYn());
    }

    public synchronized boolean zDWsfFRp() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.dUI84;
            zBooleanValue = bool != null ? bool.booleanValue() : ivfTYNl();
            osx7Pl0E(zBooleanValue);
        } catch (Throwable th2) {
            throw th2;
        }
        return zBooleanValue;
    }
}
