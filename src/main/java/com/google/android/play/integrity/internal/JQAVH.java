package com.google.android.play.integrity.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final FsJiNjAN eszJ2B0a = new FsJiNjAN("PhoneskyVerificationUtils");

    public static boolean aXYSYCVY(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(SFConstants.COM_ANDROID_VENDING, 0).enabled) {
                try {
                    if (eLbhX59K(context.getPackageManager().getPackageInfo(SFConstants.COM_ANDROID_VENDING, 64).signatures)) {
                        return true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    eszJ2B0a.ivfTYNl("Play Store package is not found.", new Object[0]);
                }
            } else {
                eszJ2B0a.ivfTYNl("Play Store package is disabled.", new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            eszJ2B0a.ivfTYNl("Play Store package is not found.", new Object[0]);
        }
        return false;
    }

    public static boolean eLbhX59K(Signature[] signatureArr) {
        if (signatureArr == null || (signatureArr.length) == 0) {
            eszJ2B0a.ivfTYNl("Play Store package is not signed -- possibly self-built package. Could not verify.", new Object[0]);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            String strEszJ2B0a = HicDZW.eszJ2B0a(signature.toByteArray());
            arrayList.add(strEszJ2B0a);
            if ("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEszJ2B0a)) {
                return true;
            }
            String str = Build.TAGS;
            if ((str.contains("dev-keys") || str.contains("test-keys")) && "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEszJ2B0a)) {
                return true;
            }
        }
        FsJiNjAN fsJiNjAN = eszJ2B0a;
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) ", ");
            }
        }
        fsJiNjAN.ivfTYNl(String.format("Play Store package certs are not valid. Found these sha256 certs: [%s].", sb2.toString()), new Object[0]);
        return false;
    }

    public static int eszJ2B0a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(SFConstants.COM_ANDROID_VENDING, 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && applicationInfo.enabled && eLbhX59K(packageInfo.signatures)) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }
}
