package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.core.view.B7egvu;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class QChIE25g {
    public static Integer aXYSYCVY;
    public static final QChIE25g eszJ2B0a = new QChIE25g();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UvR31Td.eszJ2B0a.eszJ2B0a(activity);
        if (eLbhX59K()) {
            ComponentActivity componentActivity = activity instanceof ComponentActivity ? (ComponentActivity) activity : null;
            if (componentActivity != null) {
                androidx.activity.NUIvmoc.eLbhX59K(componentActivity, null, null, 3, null);
            }
            ZIAa4n.eLbhX59K(activity.getWindow(), false);
        }
        Window window = activity.getWindow();
        if (aXYSYCVY == null) {
            aXYSYCVY = Integer.valueOf(window.getAttributes().softInputMode);
        }
        window.setSoftInputMode(48);
        B7egvu.e13FQ6(activity.getWindow().getDecorView());
    }

    public final boolean eLbhX59K() {
        return Build.VERSION.SDK_INT < 35;
    }

    public final void eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Integer num = aXYSYCVY;
        if (num != null) {
            activity.getWindow().setSoftInputMode(num.intValue());
            aXYSYCVY = null;
        }
        ZIAa4n.eLbhX59K(activity.getWindow(), true);
        UvR31Td.eszJ2B0a.ivfTYNl(activity);
    }
}
