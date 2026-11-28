package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QLQNwrw {
    public static volatile com.google.common.base.U080F eszJ2B0a = com.google.common.base.U080F.absent();
    public static final Object aXYSYCVY = new Object();

    public static boolean aXYSYCVY(Context context, Uri uri) {
        boolean z10 = false;
        if (!"com.google.android.gms.phenotype".equals(uri.getAuthority())) {
            return false;
        }
        if (eszJ2B0a.isPresent()) {
            return ((Boolean) eszJ2B0a.get()).booleanValue();
        }
        synchronized (aXYSYCVY) {
            try {
                if (eszJ2B0a.isPresent()) {
                    return ((Boolean) eszJ2B0a.get()).booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                    }
                    eszJ2B0a = com.google.common.base.U080F.of(Boolean.valueOf(z10));
                    return ((Boolean) eszJ2B0a.get()).booleanValue();
                }
                if (eszJ2B0a(context)) {
                    z10 = true;
                }
                eszJ2B0a = com.google.common.base.U080F.of(Boolean.valueOf(z10));
                return ((Boolean) eszJ2B0a.get()).booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean eszJ2B0a(Context context) {
        try {
            return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
