package Y7;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.paytmbank.commontools.modulesmanager.ui.BankModulesManagerActivity;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class B7egvu {
    public static void aXYSYCVY(Window window, Activity activity, int i10) {
        androidx.core.view.ZIAa4n.eLbhX59K(window, false);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        final ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return;
        }
        View viewFindViewWithTag = viewGroup.findViewWithTag("status_bar_overlay");
        if (viewFindViewWithTag != null) {
            viewGroup.removeView(viewFindViewWithTag);
        }
        final View view = new View(activity);
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0);
        layoutParams.gravity = 48;
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(i10);
        view.setTag("status_bar_overlay");
        view.setClickable(false);
        viewGroup.post(new Runnable() { // from class: Y7.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                B7egvu.eszJ2B0a(viewGroup, view);
            }
        });
    }

    public static void eLbhX59K(BankModulesManagerActivity activity, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        Window window = activity.getWindow();
        try {
            Intrinsics.checkNotNull(window);
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            aXYSYCVY(window, activity, i10);
        } catch (Exception e10) {
            PBLogs.INSTANCE.d("StatusBarUtils", "setStatusBarColor exception: " + e10.getMessage());
        }
    }

    public static final void eszJ2B0a(ViewGroup viewGroup, View view) {
        viewGroup.addView(view);
    }
}
