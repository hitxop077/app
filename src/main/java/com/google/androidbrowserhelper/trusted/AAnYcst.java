package com.google.androidbrowserhelper.trusted;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final String aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, String str) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
        }
    }

    public static MY3jR aXYSYCVY(PackageManager packageManager) {
        String str = null;
        Intent data = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.fromParts("http", "", null));
        String str2 = eszJ2B0a;
        if (str2 != null) {
            data.setPackage(str2);
        }
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(data, 65536);
        listQueryIntentActivities.addAll(packageManager.queryIntentActivities(data, 131072));
        Map mapEszJ2B0a = eszJ2B0a(packageManager);
        Iterator<ResolveInfo> it2 = listQueryIntentActivities.iterator();
        String str3 = null;
        while (it2.hasNext()) {
            String str4 = it2.next().activityInfo.packageName;
            int iIntValue = mapEszJ2B0a.containsKey(str4) ? ((Integer) mapEszJ2B0a.get(str4)).intValue() : 2;
            if (iIntValue == 0) {
                return new MY3jR(0, str4);
            }
            if (iIntValue != 1) {
                if (iIntValue == 2 && str3 == null) {
                    str3 = str4;
                }
            } else if (str == null) {
                str = str4;
            }
        }
        return str != null ? new MY3jR(1, str) : new MY3jR(2, str3);
    }

    public static Map eszJ2B0a(PackageManager packageManager) {
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 64);
        HashMap map = new HashMap();
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            int i10 = 0;
            if (hirp4pk.MY3jR.dUI84(packageManager, str)) {
                map.put(str, 0);
            } else {
                IntentFilter intentFilter = resolveInfo.filter;
                if (intentFilter != null && intentFilter.hasCategory("androidx.browser.trusted.category.TrustedWebActivities")) {
                    i10 = 1;
                }
                map.put(str, Integer.valueOf(i10 ^ 1));
            }
        }
        return map;
    }
}
