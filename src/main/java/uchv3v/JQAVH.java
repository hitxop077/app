package uchv3v;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import f5zilcb.Kuh1mAB7;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static boolean eLbhX59K = false;
    public static final int eszJ2B0a = 12451000;
    public static boolean zDWsfFRp = false;
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean();
    public static final AtomicBoolean ivfTYNl = new AtomicBoolean();

    public static void aXYSYCVY(Context context, int i10) {
        int iZPJpxWz = XbU7b.oZ7qYn().zPJpxWz(context, i10);
        if (iZPJpxWz != 0) {
            Intent intentZDWsfFRp = XbU7b.oZ7qYn().zDWsfFRp(context, iZPJpxWz, "e");
            new StringBuilder(String.valueOf(iZPJpxWz).length() + 46);
            if (intentZDWsfFRp != null) {
                throw new GU39Hcg(iZPJpxWz, "Google Play Services not available", intentZDWsfFRp);
            }
            throw new W7Cnq5(iZPJpxWz);
        }
    }

    public static boolean dUI84(Context context) {
        if (!zDWsfFRp) {
            try {
                PackageInfo packageInfoIvfTYNl = d3ujkzn.LNd998w.eszJ2B0a(context).ivfTYNl("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                Bv3FS.eszJ2B0a(context);
                if (packageInfoIvfTYNl == null || Bv3FS.zDWsfFRp(packageInfoIvfTYNl, false) || !Bv3FS.zDWsfFRp(packageInfoIvfTYNl, true)) {
                    eLbhX59K = false;
                } else {
                    eLbhX59K = true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } finally {
                zDWsfFRp = true;
            }
        }
        return eLbhX59K || !an89d.JQAVH.aXYSYCVY();
    }

    public static int eLbhX59K(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public static void eszJ2B0a(Context context) {
        if (aXYSYCVY.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (SecurityException unused) {
        }
    }

    public static Context ivfTYNl(Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static int oZ7qYn(Context context, int i10) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        try {
            context.getResources().getString(VVpVRy.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !ivfTYNl.get()) {
            int iEszJ2B0a = Kuh1mAB7.eszJ2B0a(context);
            if (iEszJ2B0a == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (iEszJ2B0a != eszJ2B0a) {
                throw new GooglePlayServicesIncorrectManifestValueException(iEszJ2B0a);
            }
        }
        boolean z10 = (an89d.JQAVH.zDWsfFRp(context) || an89d.JQAVH.dUI84(context)) ? false : true;
        f5zilcb.VVpVRy.eszJ2B0a(i10 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z10) {
            try {
                packageInfo = packageManager.getPackageInfo(SFConstants.COM_ANDROID_VENDING, Build.VERSION.SDK_INT >= 28 ? 134225984 : 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing.");
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
            Bv3FS.eszJ2B0a(context);
            if (!Bv3FS.zDWsfFRp(packageInfo2, true)) {
                String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid.");
            } else {
                if (!z10) {
                    if (z10) {
                    }
                    if (an89d.JmXmcSi.eszJ2B0a(packageInfo2.versionCode) < an89d.JmXmcSi.eszJ2B0a(i10)) {
                        int i11 = packageInfo2.versionCode;
                        new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i10).length() + 11 + String.valueOf(i11).length());
                        return 2;
                    }
                    applicationInfo = packageInfo2.applicationInfo;
                    if (applicationInfo == null) {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    }
                    if (applicationInfo.enabled) {
                        return 0;
                    }
                    return 3;
                }
                f5zilcb.VVpVRy.uTIfLNK0(packageInfo);
                if (!Bv3FS.zDWsfFRp(packageInfo, true)) {
                    String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid.");
                } else {
                    if (z10 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        if (an89d.JmXmcSi.eszJ2B0a(packageInfo2.versionCode) < an89d.JmXmcSi.eszJ2B0a(i10)) {
                            int i12 = packageInfo2.versionCode;
                            new StringBuilder(String.valueOf(packageName).length() + 49 + String.valueOf(i10).length() + 11 + String.valueOf(i12).length());
                            return 2;
                        }
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            try {
                                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException unused3) {
                                String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info.");
                                return 1;
                            }
                        }
                        if (applicationInfo.enabled) {
                            return 3;
                        }
                        return 0;
                    }
                    String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services.");
                }
            }
            return 9;
        } catch (PackageManager.NameNotFoundException unused4) {
            String.valueOf(packageName).concat(" requires Google Play services, but they are missing.");
            return 1;
        }
    }

    public static Resources osx7Pl0E(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static boolean q1ORKN(Context context, int i10, String str) {
        return an89d.O5Z56VT6.aXYSYCVY(context, i10, str);
    }

    public static boolean qLLw0g(int i10) {
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 9;
    }

    public static boolean rjljd6i(Context context, int i10) {
        if (i10 == 18) {
            return true;
        }
        if (i10 == 1) {
            return uTIfLNK0(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean uTIfLNK0(Context context, String str) throws PackageManager.NameNotFoundException {
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it2 = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it2.hasNext()) {
                if (str.equals(it2.next().getAppPackageName())) {
                    return true;
                }
            }
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
            if (zEquals) {
                return applicationInfo.enabled;
            }
            return applicationInfo.enabled && !zPJpxWz(context);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
    }

    public static String zDWsfFRp(int i10) {
        return ConnectionResult.aB0u11(i10);
    }

    public static boolean zPJpxWz(Context context) {
        Object systemService = context.getSystemService(PaytmDbTables$ContactLogColumns.USER);
        f5zilcb.VVpVRy.uTIfLNK0(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }
}
