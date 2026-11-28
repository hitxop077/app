package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class R4Fn7SA {
    public static final R4Fn7SA eszJ2B0a = new R4Fn7SA();

    public static final void eLbhX59K(ViewGroup viewGroup, View view) {
        viewGroup.addView(view);
    }

    public final void aXYSYCVY(Activity activity, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT < 35) {
            return;
        }
        Window window = activity.getWindow();
        try {
            Intrinsics.checkNotNull(window);
            zDWsfFRp(window);
            if (z10) {
                osx7Pl0E(window, activity, i10);
            } else {
                ivfTYNl(window, i10);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final int eszJ2B0a(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void ivfTYNl(Window window, int i10) {
        androidx.core.view.ZIAa4n.eLbhX59K(window, true);
        window.setStatusBarColor(i10);
        androidx.core.view.B7egvu.e13FQ6(window.getDecorView());
    }

    public final void osx7Pl0E(Window window, Context context, int i10) {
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
        final View view = new View(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, eszJ2B0a.eszJ2B0a(context));
        layoutParams.gravity = 48;
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(i10);
        view.setTag("status_bar_overlay");
        view.setClickable(false);
        viewGroup.post(new Runnable() { // from class: com.paytmbank.walletnew.Y0MqPil
            @Override // java.lang.Runnable
            public final void run() {
                R4Fn7SA.eLbhX59K(viewGroup, view);
            }
        });
    }

    public final void zDWsfFRp(Window window) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
    }
}
