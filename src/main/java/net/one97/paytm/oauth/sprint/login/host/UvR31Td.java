package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class UvR31Td {
    public static final UvR31Td eszJ2B0a = new UvR31Td();

    public final void aXYSYCVY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iZDWsfFRp = zDWsfFRp(activity);
        activity.getWindow().setBackgroundDrawable(new ColorDrawable(iZDWsfFRp));
        activity.getWindow().getDecorView().setBackgroundColor(iZDWsfFRp);
    }

    public final void eLbhX59K(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iZDWsfFRp = zDWsfFRp(activity);
        boolean zEszJ2B0a = p714xg.AAnYcst.eszJ2B0a.eszJ2B0a(activity);
        activity.getWindow().setStatusBarColor(iZDWsfFRp);
        if (Build.VERSION.SDK_INT >= 26) {
            activity.getWindow().setNavigationBarColor(iZDWsfFRp);
        }
        PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(activity.getWindow(), activity.getWindow().getDecorView());
        pxxW8Q1AXYSYCVY.ivfTYNl(!zEszJ2B0a);
        pxxW8Q1AXYSYCVY.zDWsfFRp(!zEszJ2B0a);
    }

    public final void eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        eLbhX59K(activity);
        aXYSYCVY(activity);
    }

    public final void ivfTYNl(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        activity.getWindow().getDecorView().setBackgroundColor(0);
    }

    public final int zDWsfFRp(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p714xg.AAnYcst aAnYcst = p714xg.AAnYcst.eszJ2B0a;
        boolean zEszJ2B0a = aAnYcst.eszJ2B0a(activity);
        Integer numZDWsfFRp = aAnYcst.zDWsfFRp(activity, "background.surface4");
        if (numZDWsfFRp != null) {
            return numZDWsfFRp.intValue();
        }
        return zEszJ2B0a ? -15724528 : -657931;
    }
}
