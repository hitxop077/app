package C5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class O5Z56VT6 {
    public static List eszJ2B0a(Context context, List permissions, List packageWhitelist, List trustedInstallerPackages) {
        Object objM429constructorimpl;
        String str;
        Object objM429constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(packageWhitelist, "packageWhitelist");
        Intrinsics.checkNotNullParameter(trustedInstallerPackages, "trustedInstallerPackages");
        if (permissions.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            List<PackageInfo> installedPackages = packageManager.getInstalledPackages(4096);
            Intrinsics.checkNotNull(installedPackages);
            ArrayList arrayList = new ArrayList();
            for (PackageInfo packageInfo : installedPackages) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo != null && (applicationInfo.flags & 1) == 0 && !packageWhitelist.contains(packageInfo.packageName)) {
                    Intrinsics.checkNotNull(packageManager);
                    String packageName = packageInfo.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    if (Build.VERSION.SDK_INT >= 30) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(packageManager.getInstallSourceInfo(packageName).getInstallingPackageName());
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        str = (String) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
                    } else {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(packageManager.getInstallerPackageName(packageName));
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
                        }
                        str = (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                    }
                    if (str == null || !trustedInstallerPackages.contains(str)) {
                        String[] strArr = packageInfo.requestedPermissions;
                        if (strArr != null && !permissions.isEmpty()) {
                            Iterator it2 = permissions.iterator();
                            while (it2.hasNext()) {
                                if (ArraysKt.contains(strArr, (String) it2.next())) {
                                    String str2 = packageInfo.packageName;
                                    if (str == null) {
                                        str = "NA";
                                    }
                                    arrayList.add(new Pair(str2, str));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            e10.getMessage();
            return CollectionsKt.emptyList();
        }
    }
}
