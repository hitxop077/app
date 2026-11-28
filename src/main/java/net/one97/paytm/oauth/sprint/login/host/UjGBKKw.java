package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class UjGBKKw {
    public static Function1 aXYSYCVY;
    public static final UjGBKKw eszJ2B0a = new UjGBKKw();
    public static final int eLbhX59K = 8;

    public static final void dUI84(View view) {
        B7egvu.e13FQ6(view);
    }

    public static final HTDmd osx7Pl0E(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        int i10 = insets.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K()).zDWsfFRp;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
        boolean z10 = insets.jAM6dcNA(HTDmd.VI3TfJlk.eLbhX59K()) || i10 > 0;
        Function1 function1 = aXYSYCVY;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!z10));
        }
        return insets;
    }

    public final void ivfTYNl(final View root, Function0 activityProvider) {
        Window window;
        View decorView;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(activityProvider, "activityProvider");
        zDWsfFRp(root);
        root.setTag(p261ig.VI3TfJlk.login_sprint_view_insets_controller, Boolean.TRUE);
        B7egvu.oG3PNj(root, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.oauth.sprint.login.host.RNKsLmd
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return UjGBKKw.osx7Pl0E(view, hTDmd);
            }
        });
        B7egvu.e13FQ6(root);
        Activity activity = (Activity) activityProvider.invoke();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: net.one97.paytm.oauth.sprint.login.host.I1KGSb0S
            @Override // java.lang.Runnable
            public final void run() {
                UjGBKKw.dUI84(root);
            }
        });
    }

    public final void oZ7qYn(Function1 function1) {
        aXYSYCVY = function1;
    }

    public final void rjljd6i(View root, final Activity activity) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (Intrinsics.areEqual(root.getTag(p261ig.VI3TfJlk.login_sprint_view_insets_controller), Boolean.TRUE)) {
            B7egvu.e13FQ6(root);
        } else {
            ivfTYNl(root, new Function0() { // from class: net.one97.paytm.oauth.sprint.login.host.AfGFIA
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UjGBKKw.zPJpxWz(activity);
                }
            });
        }
    }

    public final void zDWsfFRp(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        root.setTag(p261ig.VI3TfJlk.login_sprint_view_insets_controller, null);
        B7egvu.oG3PNj(root, null);
        root.setPadding(root.getPaddingLeft(), 0, root.getPaddingRight(), 0);
        Function1 function1 = aXYSYCVY;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public static final Activity zPJpxWz(Activity activity) {
        return activity;
    }
}
