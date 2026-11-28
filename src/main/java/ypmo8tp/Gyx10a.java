package ypmo8tp;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a {
    public static Intent aXYSYCVY(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strZDWsfFRp = zDWsfFRp(context, componentName);
        if (strZDWsfFRp == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strZDWsfFRp);
        return zDWsfFRp(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String eLbhX59K(Activity activity) {
        try {
            return zDWsfFRp(activity, activity.getComponentName());
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static Intent eszJ2B0a(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        String strELbhX59K = eLbhX59K(activity);
        if (strELbhX59K == null) {
            return null;
        }
        ComponentName componentName = new ComponentName(activity, strELbhX59K);
        try {
            return zDWsfFRp(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static void ivfTYNl(Activity activity, Intent intent) {
        activity.navigateUpTo(intent);
    }

    public static boolean osx7Pl0E(Activity activity, Intent intent) {
        return activity.shouldUpRecreateTask(intent);
    }

    public static String zDWsfFRp(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }
}
