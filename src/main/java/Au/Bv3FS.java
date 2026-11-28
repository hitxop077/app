package Au;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS {
    public static boolean eszJ2B0a(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zAreEqual = Intrinsics.areEqual(key, "ai.protectt.app.runtime.module.iop");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                return bundle.getBoolean(key, zAreEqual);
            }
        } catch (Throwable th2) {
            LogUtil logUtil = LogUtil.INSTANCE;
            th2.getLocalizedMessage();
            logUtil.getClass();
        }
        return zAreEqual;
    }
}
