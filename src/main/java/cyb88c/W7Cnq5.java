package cyb88c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;
import y2bg43qq.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 {
    public Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eszJ2B0a;

        public AAnYcst(boolean z10, boolean z11) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
        }
    }

    public static int eszJ2B0a(Context context, Gyx10a gyx10a) {
        Bundle extras = gyx10a.aXYSYCVY().eszJ2B0a.getExtras();
        Integer num = extras == null ? null : (Integer) extras.get("androidx.browser.customtabs.extra.COLOR_SCHEME");
        if (num == null || num.intValue() == 0) {
            return (context.getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 1;
        }
        return num.intValue();
    }

    public static boolean ivfTYNl(ResolveInfo resolveInfo, String str) {
        IntentFilter intentFilter;
        return (resolveInfo == null || (intentFilter = resolveInfo.filter) == null || !intentFilter.hasCategory(str)) ? false : true;
    }

    public Integer aXYSYCVY(Context context, String str, Gyx10a gyx10a) {
        Intent intent = gyx10a.aXYSYCVY().eszJ2B0a;
        if (!dUI84(context, str)) {
            return hirp4pk.MY3jR.oZ7qYn(str) ? -1 : null;
        }
        if (osx7Pl0E(context, str)) {
            return vtiwnr1.N1vNRFSd.eszJ2B0a(intent, eszJ2B0a(context, gyx10a)).eLbhX59K;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        return (Integer) extras.get("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR");
    }

    public final boolean dUI84(Context context, String str) {
        return zDWsfFRp(context, str).eszJ2B0a;
    }

    public Integer eLbhX59K(Context context, String str, Gyx10a gyx10a) {
        Intent intent = gyx10a.aXYSYCVY().eszJ2B0a;
        if (osx7Pl0E(context, str)) {
            return vtiwnr1.N1vNRFSd.eszJ2B0a(intent, eszJ2B0a(context, gyx10a)).eszJ2B0a;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        return (Integer) extras.get("android.support.customtabs.extra.TOOLBAR_COLOR");
    }

    public final boolean osx7Pl0E(Context context, String str) {
        return zDWsfFRp(context, str).aXYSYCVY;
    }

    public final AAnYcst zDWsfFRp(Context context, String str) {
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.get(str);
        if (aAnYcst != null) {
            return aAnYcst;
        }
        if (hirp4pk.MY3jR.ivfTYNl(context.getPackageManager(), str)) {
            boolean z10 = true;
            AAnYcst aAnYcst2 = new AAnYcst(z10, z10);
            this.eszJ2B0a.put(str, aAnYcst2);
            return aAnYcst2;
        }
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent().setAction("android.support.customtabs.action.CustomTabsService").setPackage(str), 64);
        AAnYcst aAnYcst3 = new AAnYcst(ivfTYNl(resolveInfoResolveService, "androidx.browser.customtabs.category.NavBarColorCustomization"), ivfTYNl(resolveInfoResolveService, "androidx.browser.customtabs.category.ColorSchemeCustomization"));
        this.eszJ2B0a.put(str, aAnYcst3);
        return aAnYcst3;
    }
}
