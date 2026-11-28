package p104db;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppScanResult;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.AppStatus;
import tf9n8a5.F2eIDhA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static final AppScanResult eszJ2B0a(F2eIDhA8 f2eIDhA8, int i10, AppStatus appStatus, List list) {
        String packageName = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        String packageName2 = f2eIDhA8.aXYSYCVY.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
        return new AppScanResult(packageName, packageName2, null, i10, appStatus, list, f2eIDhA8.eLbhX59K, false, 132, null);
    }
}
