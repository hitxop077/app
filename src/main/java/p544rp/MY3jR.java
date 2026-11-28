package p544rp;

import android.app.Activity;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.ZIAa4n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static final void aXYSYCVY(TextView textView, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setCompoundDrawablesWithIntrinsicBounds(i10, 0, 0, 0);
    }

    public static final void eLbhX59K(Activity activity, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        ZIAa4n.aXYSYCVY(activity.getWindow(), activity.getWindow().getDecorView()).ivfTYNl(z10);
    }

    public static final void eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(9216);
        window.setStatusBarColor(0);
    }
}
