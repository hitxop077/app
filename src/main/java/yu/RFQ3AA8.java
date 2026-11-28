package yu;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static final Triple eszJ2B0a(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 128);
            if (packageArchiveInfo == null) {
                return new Triple(null, null, null);
            }
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            if (applicationInfo != null) {
                applicationInfo.sourceDir = str;
            }
            if (applicationInfo != null) {
                applicationInfo.publicSourceDir = str;
            }
            String packageName = packageArchiveInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            return new Triple(packageName, packageArchiveInfo.versionName, Long.valueOf(Build.VERSION.SDK_INT >= 28 ? packageArchiveInfo.getLongVersionCode() : packageArchiveInfo.versionCode));
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "PathChecker", e10.toString(), null, 4, null);
            return new Triple(null, null, null);
        }
    }
}
