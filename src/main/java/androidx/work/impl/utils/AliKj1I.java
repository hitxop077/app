package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AliKj1I {
    public static final String eszJ2B0a = androidx.work.H8UuVVi.rjljd6i("PackageManagerHelper");

    public static boolean aXYSYCVY(int i10, boolean z10) {
        if (i10 == 0) {
            return z10;
        }
        return i10 == 1;
    }

    public static void eLbhX59K(Context context, Class cls, boolean z10) {
        try {
            if (z10 == aXYSYCVY(eszJ2B0a(context, cls.getName()), false)) {
                androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            androidx.work.H8UuVVi h8UuVViIvfTYNl = androidx.work.H8UuVVi.ivfTYNl();
            String str = eszJ2B0a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z10 ? p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON : "disabled");
            h8UuVViIvfTYNl.eszJ2B0a(str, sb2.toString());
        } catch (Exception e10) {
            androidx.work.H8UuVVi h8UuVViIvfTYNl2 = androidx.work.H8UuVVi.ivfTYNl();
            String str2 = eszJ2B0a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z10 ? p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON : "disabled");
            h8UuVViIvfTYNl2.aXYSYCVY(str2, sb3.toString(), e10);
        }
    }

    public static int eszJ2B0a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }
}
