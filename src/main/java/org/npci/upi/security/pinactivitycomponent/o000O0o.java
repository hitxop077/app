package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o000O0o {
    public static Context OooO00o(Context context, String str) {
        return OooO0O0(context, str);
    }

    public static Context OooO0O0(Context context, String str) {
        String[] strArrSplit = str.split("_");
        Locale locale = new Locale(str);
        if (strArrSplit.length == 2) {
            locale = new Locale(strArrSplit[0], strArrSplit[1]);
        }
        Locale.setDefault(locale);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale);
        return context.createConfigurationContext(configuration);
    }

    public static Context OooO0OO(Context context, String str) {
        String[] strArrSplit = str.split("_");
        Locale locale = new Locale(str);
        if (strArrSplit.length == 2) {
            locale = new Locale(strArrSplit[0], strArrSplit[1]);
        }
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }
}
