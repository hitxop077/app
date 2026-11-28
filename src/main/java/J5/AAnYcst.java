package J5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.paytm.l.m.h.RBN;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p497q7.SFMiYa;
import p762z5.N1vNRFSd;
import p762z5.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends K5.MY3jR {
    public static volatile AAnYcst ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR();
    public final L5.AAnYcst aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        L5.MY3jR buildTagsProvider = L5.MY3jR.eszJ2B0a;
        N1vNRFSd fileChecker = N1vNRFSd.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildTagsProvider, "buildTagsProvider");
        Intrinsics.checkNotNullParameter(fileChecker, "fileChecker");
        this.eszJ2B0a = context;
        this.aXYSYCVY = buildTagsProvider;
        this.eLbhX59K = fileChecker;
    }

    public static String[] ivfTYNl() {
        List listEmptyList;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream == null) {
                return null;
            }
            String next = new Scanner(inputStream).useDelimiter("\\A").next();
            Intrinsics.checkNotNull(next);
            List<String> listSplit = new Regex("\n").split(next, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            return (String[]) listEmptyList.toArray(new String[0]);
        } catch (IOException e10) {
            e10.getMessage();
            if (Intrinsics.areEqual(String.valueOf(e10.getMessage()), "IO Error occurred")) {
                return new String[]{"ro.hooked:[1]"};
            }
            return null;
        } catch (NoSuchElementException e11) {
            e11.getMessage();
            return null;
        }
    }

    public final Pair aXYSYCVY(List paths) {
        String[] strArr;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(paths, "paths");
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream == null) {
                strArr = null;
            } else {
                String next = new Scanner(inputStream).useDelimiter("\\A").next();
                Intrinsics.checkNotNull(next);
                List<String> listSplit = new Regex("\n").split(next, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                strArr = (String[]) listEmptyList.toArray(new String[0]);
            }
        } catch (IOException | NoSuchElementException unused) {
        }
        if (strArr == null) {
            return new Pair(Boolean.FALSE, "");
        }
        for (String str : strArr) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 4) {
                String str2 = (String) listSplit$default.get(1);
                String str3 = (String) listSplit$default.get(3);
                Iterator it2 = paths.iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    if (StringsKt.equals(str2, str4, true)) {
                        Iterator it3 = StringsKt.split$default((CharSequence) str3, new String[]{","}, false, 0, 6, (Object) null).iterator();
                        while (it3.hasNext()) {
                            if (StringsKt.equals((String) it3.next(), "rw", true)) {
                                return new Pair(Boolean.TRUE, str4);
                            }
                        }
                    }
                }
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair dUI84(List packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        Iterator it2 = packages.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            try {
                packageManager.getPackageInfo(str, 0);
                return new Pair(Boolean.TRUE, str);
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception unused2) {
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair eLbhX59K(List paths, String binary) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(binary, "binary");
        Iterator it2 = paths.iterator();
        while (it2.hasNext()) {
            String str = ((String) it2.next()) + binary;
            if (((N1vNRFSd) this.eLbhX59K).eszJ2B0a(str)) {
                return new Pair(Boolean.TRUE, str);
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair eszJ2B0a() {
        HashMap map = new HashMap();
        map.put("ro.debuggable", "1");
        map.put("ro.secure", "0");
        map.put("ro.hooked", "1");
        String[] strArrIvfTYNl = ivfTYNl();
        if (strArrIvfTYNl == null) {
            return new Pair(Boolean.FALSE, "props_read_error");
        }
        for (String str : strArrIvfTYNl) {
            for (String str2 : map.keySet()) {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) ("[" + map.get(str2) + "]"), false, 2, (Object) null)) {
                        return new Pair(Boolean.TRUE, str2);
                    }
                }
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair oZ7qYn(List packages) {
        Intrinsics.checkNotNullParameter(packages, "packages");
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        Iterator it2 = packages.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            try {
                packageManager.getPackageInfo(str, 0);
                return new Pair(Boolean.TRUE, str);
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception unused2) {
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair osx7Pl0E(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        int size = paths.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = paths.get(i10) + SFMiYa.BINARY_SU;
        }
        try {
            int iCfr = new RBN().cfr(strArr);
            if (iCfr <= 0) {
                return new Pair(Boolean.FALSE, "");
            }
            Boolean bool = Boolean.TRUE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("native_root_detected_at_index_");
            sb2.append(iCfr - 1);
            return new Pair(bool, sb2.toString());
        } catch (UnsatisfiedLinkError unused) {
            return new Pair(Boolean.FALSE, "native_library_link_error");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final Pair rjljd6i(List list) {
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            try {
                packageManager.getPackageInfo(str, 0);
                return new Pair(Boolean.TRUE, str);
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception unused2) {
                return new Pair(Boolean.FALSE, "");
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair zDWsfFRp(List whitelistPaths) {
        Set setEmptySet;
        Intrinsics.checkNotNullParameter(whitelistPaths, "whitelistPaths");
        PackageManager packageManager = this.eszJ2B0a.getPackageManager();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(new Intent("android.intent.action.UID_REMOVED"), 0);
            Intrinsics.checkNotNullExpressionValue(listQueryBroadcastReceivers, "queryBroadcastReceivers(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = listQueryBroadcastReceivers.iterator();
            while (it2.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it2.next()).activityInfo;
                String str = activityInfo != null ? activityInfo.packageName : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            setEmptySet = CollectionsKt.toSet(arrayList);
        } catch (Exception unused) {
            setEmptySet = SetsKt.emptySet();
        }
        try {
            List<PackageInfo> installedPackages = packageManager.getInstalledPackages(4096);
            Intrinsics.checkNotNull(installedPackages);
            for (PackageInfo packageInfo : installedPackages) {
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr != null) {
                    boolean zContains = ArraysKt.contains(strArr, "android.permission.UPDATE_PACKAGES_WITHOUT_USER_ACTION");
                    boolean zContains2 = ArraysKt.contains(strArr, "android.permission.HIDE_OVERLAY_WINDOWS");
                    boolean zContains3 = setEmptySet.contains(packageInfo.packageName);
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    boolean z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                    if (zContains && zContains2 && zContains3 && !z10 && !whitelistPaths.contains(packageInfo.packageName)) {
                        String str2 = "android.permission.UPDATE_PACKAGES_WITHOUT_USER_ACTION, android.permission.HIDE_OVERLAY_WINDOWS, android.intent.action.UID_REMOVED";
                        try {
                            p585t5.AAnYcst aAnYcst = p585t5.AAnYcst.eszJ2B0a;
                            String packageName = packageInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                            aAnYcst.eImdmIyv("mgxh", str2, packageName);
                        } catch (Exception unused2) {
                        }
                        return new Pair(Boolean.TRUE, packageInfo.packageName);
                    }
                }
            }
            return new Pair(Boolean.FALSE, "");
        } catch (Exception unused3) {
            return new Pair(Boolean.FALSE, "");
        }
    }
}
