package Ft;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static Context aXYSYCVY;
    public static Bundle eLbhX59K;
    public static final Object eszJ2B0a = new Object();

    public static boolean aXYSYCVY(Context context) {
        boolean z10 = false;
        try {
            Class.forName("org.chromium.net.impl.NativeCronetEngineBuilderImpl", false, N1vNRFSd.class.getClassLoader());
            z10 = true;
        } catch (ClassNotFoundException unused) {
        }
        return eszJ2B0a(context).getBoolean("android.net.http.EnableTelemetry", !z10);
    }

    public static boolean eLbhX59K(Context context, MY3jR.AAnYcst aAnYcst) {
        return eszJ2B0a(context).getBoolean("android.net.http.EnableTelemetry", aAnYcst == MY3jR.AAnYcst.CRONET_SOURCE_PLATFORM || aAnYcst == MY3jR.AAnYcst.CRONET_SOURCE_PLAY_SERVICES);
    }

    public static Bundle eszJ2B0a(Context context) {
        Bundle bundle;
        ServiceInfo serviceInfo;
        Bundle bundle2;
        Context applicationContext = context.getApplicationContext();
        synchronized (eszJ2B0a) {
            if (applicationContext != aXYSYCVY) {
                Ct.MY3jR mY3jREszJ2B0a = Ct.MY3jR.eszJ2B0a("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new ComponentName(applicationContext, "android.net.http.MetaDataHolder"), 787072);
                    } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                        serviceInfo = null;
                    }
                    if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                        bundle2 = new Bundle();
                    }
                    eLbhX59K = bundle2;
                    aXYSYCVY = applicationContext;
                    if (mY3jREszJ2B0a != null) {
                        mY3jREszJ2B0a.close();
                    }
                } catch (Throwable th2) {
                    if (mY3jREszJ2B0a != null) {
                        try {
                            mY3jREszJ2B0a.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            bundle = eLbhX59K;
        }
        return bundle;
    }

    public static boolean zDWsfFRp(Context context) {
        return eszJ2B0a(context).getBoolean("android.net.http.ReadHttpFlags", true);
    }
}
