package T4;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public static void aXYSYCVY(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).eImdmIyv(p497q7.SFMiYa.IS_CLONE_ENV_FOUND, z10, false);
    }

    public static void eLbhX59K(Activity activity) {
        View decorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Window window = activity.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.setFilterTouchesWhenObscured(true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eszJ2B0a(Activity activity) {
        Window window;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            eLbhX59K(activity);
            if (Build.VERSION.SDK_INT < 31 || (window = activity.getWindow()) == null) {
                return;
            }
            window.setHideOverlayWindows(true);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
