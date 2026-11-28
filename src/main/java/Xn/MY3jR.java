package Xn;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.upi.W7Cnq5;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static final int aXYSYCVY(Context context, int i10) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    public static final void eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        int iAXYSYCVY = aXYSYCVY(activity, W7Cnq5.surface1);
        activity.getWindow().setStatusBarColor(iAXYSYCVY);
        activity.getWindow().setNavigationBarColor(iAXYSYCVY);
        PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(activity.getWindow(), activity.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(pxxW8Q1AXYSYCVY, "getInsetsController(...)");
        Boolean boolAkPTh9t = LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        pxxW8Q1AXYSYCVY.ivfTYNl(!zBooleanValue);
        pxxW8Q1AXYSYCVY.zDWsfFRp(!zBooleanValue);
    }
}
