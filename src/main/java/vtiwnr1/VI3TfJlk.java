package vtiwnr1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static boolean aXYSYCVY(Context context, File file, String str, String str2, Lx1jI lx1jI) {
        Uri uriOZ7qYn = FileProvider.oZ7qYn(context, str, file);
        context.grantUriPermission(str2, uriOZ7qYn, 1);
        return lx1jI.dUI84(uriOZ7qYn, 1, null);
    }

    public static boolean eszJ2B0a(Context context, String str, String str2) {
        IntentFilter intentFilter;
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent().setAction("android.support.customtabs.action.CustomTabsService").setPackage(str), 64);
        if (resolveInfoResolveService == null || (intentFilter = resolveInfoResolveService.filter) == null) {
            return false;
        }
        return intentFilter.hasCategory(str2);
    }
}
