package fe6rs;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import arfdww15.Ctz0A;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VX4rr {
    public static final Ctz0A eLbhX59K = new Ctz0A("SplitInstallInfoProvider");
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public VX4rr(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = context.getPackageName();
    }

    public static String aXYSYCVY(String str) {
        return str.startsWith("config.") ? "" : str.split("\\.config\\.", 2)[0];
    }

    public static boolean ivfTYNl(String str) {
        return str.startsWith("config.") || str.contains(".config.");
    }

    public static final Set oZ7qYn(PackageInfo packageInfo) {
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet = new HashSet();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                eLbhX59K.eszJ2B0a("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet, string.split(",", -1));
                hashSet.remove("");
                hashSet.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            eLbhX59K.eszJ2B0a("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet, strArr);
        } else {
            eLbhX59K.eszJ2B0a("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        ZQB7k zQB7kEszJ2B0a = AL02fFI.eszJ2B0a();
        if (zQB7kEszJ2B0a != null) {
            hashSet.addAll(zQB7kEszJ2B0a.zza());
        }
        return hashSet;
    }

    public static final Set osx7Pl0E(PackageInfo packageInfo) {
        HashSet hashSet = new HashSet();
        for (String str : oZ7qYn(packageInfo)) {
            if (!ivfTYNl(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    public final PackageInfo dUI84() {
        try {
            return this.eszJ2B0a.getPackageManager().getPackageInfo(this.aXYSYCVY, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            eLbhX59K.aXYSYCVY("App is not found in PackageManager", new Object[0]);
            return null;
        }
    }

    public final Set eLbhX59K() {
        PackageInfo packageInfoDUI84 = dUI84();
        return (packageInfoDUI84 == null || packageInfoDUI84.applicationInfo == null) ? new HashSet() : osx7Pl0E(packageInfoDUI84);
    }

    public final CWlPQz9u eszJ2B0a(Bundle bundle) {
        if (bundle == null) {
            eLbhX59K.ivfTYNl("No metadata found in Context.", new Object[0]);
            return null;
        }
        int i10 = bundle.getInt("com.android.vending.splits");
        if (i10 == 0) {
            eLbhX59K.ivfTYNl("No metadata found in AndroidManifest.", new Object[0]);
            return null;
        }
        try {
            CWlPQz9u cWlPQz9uEszJ2B0a = AfGFIA.eszJ2B0a(this.eszJ2B0a.getResources().getXml(i10), new QLaNltKD());
            if (cWlPQz9uEszJ2B0a == null) {
                eLbhX59K.ivfTYNl("Can't parse languages metadata.", new Object[0]);
            }
            return cWlPQz9uEszJ2B0a;
        } catch (Resources.NotFoundException unused) {
            eLbhX59K.ivfTYNl("Resource with languages metadata doesn't exist.", new Object[0]);
            return null;
        }
    }

    public final Set zDWsfFRp() {
        ApplicationInfo applicationInfo;
        PackageInfo packageInfoDUI84 = dUI84();
        HashSet hashSet = null;
        if (packageInfoDUI84 != null && (applicationInfo = packageInfoDUI84.applicationInfo) != null) {
            CWlPQz9u cWlPQz9uEszJ2B0a = eszJ2B0a(applicationInfo.metaData);
            if (cWlPQz9uEszJ2B0a == null) {
                return null;
            }
            hashSet = new HashSet();
            Set setOZ7qYn = oZ7qYn(packageInfoDUI84);
            setOZ7qYn.add("");
            Set setOsx7Pl0E = osx7Pl0E(packageInfoDUI84);
            setOsx7Pl0E.add("");
            for (Map.Entry entry : cWlPQz9uEszJ2B0a.eszJ2B0a(setOsx7Pl0E).entrySet()) {
                if (setOZ7qYn.containsAll((Collection) entry.getValue())) {
                    hashSet.add((String) entry.getKey());
                }
            }
        }
        return hashSet;
    }
}
