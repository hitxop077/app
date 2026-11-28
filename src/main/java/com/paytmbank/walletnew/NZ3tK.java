package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NZ3tK {
    public static void aXYSYCVY(DuP75 duP75, String str, String str2, int i10, String str3, Context context, Fragment fragment) {
        eszJ2B0a(context, fragment).eszJ2B0a(duP75, str, str2, i10, str3);
    }

    public static ZNtCTIY eLbhX59K(Context context, Fragment fragment) {
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        return ZNtCTIY.wtGiK9b(ER8B1J.wtGiK9b(context, fragment), ZDPWXd.wtGiK9b(context, fragment));
    }

    public static Wg91SLQ eszJ2B0a(Context context, Fragment fragment) {
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        return Wg91SLQ.wtGiK9b(IMpOqqn.wtGiK9b(context, fragment), UvR31Td.wtGiK9b(context, fragment));
    }
}
