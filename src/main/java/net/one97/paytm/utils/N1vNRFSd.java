package net.one97.paytm.utils;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static final String eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            System.currentTimeMillis();
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            String str = applicationInfo.className;
            boolean z10 = context.getApplicationContext() instanceof Application;
            String className = applicationInfo.className;
            if (className != null) {
                Intrinsics.checkNotNullExpressionValue(className, "className");
                if (StringsKt.contains$default((CharSequence) className, (CharSequence) "CJRJarvisApplication", false, 2, (Object) null)) {
                    System.currentTimeMillis();
                    return "out";
                }
            }
            System.currentTimeMillis();
            return "In";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
