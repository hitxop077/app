package net.one97.paytm.oauth.sprint.login.host;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class CWlPQz9u {
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();

    public static final void ivfTYNl(View view) {
        B7egvu.e13FQ6(view);
    }

    public static final HTDmd zDWsfFRp(View view, HTDmd windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        int i10 = windowInsets.osx7Pl0E(HTDmd.VI3TfJlk.osx7Pl0E()).zDWsfFRp;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i10;
        view.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public final void dUI84(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.bottomMargin == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.bottomMargin = 0;
        view.setLayoutParams(marginLayoutParams2);
        view.requestLayout();
    }

    public final void eLbhX59K(Activity activity, final View container) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        ViewGroup viewGroup = container instanceof ViewGroup ? (ViewGroup) container : null;
        if (viewGroup != null) {
            viewGroup.setClipToPadding(true);
        }
        osx7Pl0E(container);
        if (Build.VERSION.SDK_INT >= 35) {
            B7egvu.oG3PNj(container, null);
            dUI84(container);
        } else {
            container.setTag(p261ig.VI3TfJlk.login_sprint_host_container_insets, Boolean.TRUE);
            B7egvu.oG3PNj(container, new androidx.core.view.RNKsLmd() { // from class: net.one97.paytm.oauth.sprint.login.host.QLaNltKD
                @Override // androidx.core.view.RNKsLmd
                public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                    return CWlPQz9u.zDWsfFRp(view, hTDmd);
                }
            });
            B7egvu.e13FQ6(container);
            activity.getWindow().getDecorView().post(new Runnable() { // from class: net.one97.paytm.oauth.sprint.login.host.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    CWlPQz9u.ivfTYNl(container);
                }
            });
        }
    }

    public final void oZ7qYn(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        B7egvu.oG3PNj(container, null);
        container.setTag(p261ig.VI3TfJlk.login_sprint_host_container_insets, null);
        osx7Pl0E(container);
        dUI84(container);
    }

    public final void osx7Pl0E(View view) {
        if (view.getPaddingTop() == 0 && view.getPaddingBottom() == 0) {
            return;
        }
        view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), 0);
        view.requestLayout();
    }

    public final void qLLw0g(Activity activity, View composeRoot) {
        Intrinsics.checkNotNullParameter(composeRoot, "composeRoot");
        View viewZPJpxWz = zPJpxWz(activity, composeRoot);
        if (viewZPJpxWz == null || activity == null) {
            return;
        }
        eLbhX59K(activity, viewZPJpxWz);
    }

    public final void rjljd6i(Activity activity, View composeRoot) {
        Intrinsics.checkNotNullParameter(composeRoot, "composeRoot");
        View viewZPJpxWz = zPJpxWz(activity, composeRoot);
        if (viewZPJpxWz != null) {
            eszJ2B0a.oZ7qYn(viewZPJpxWz);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zPJpxWz(Activity activity, View composeRoot) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(composeRoot, "composeRoot");
        if (activity != 0) {
            O0DWnU o0DWnU = activity instanceof O0DWnU ? (O0DWnU) activity : null;
            Integer numValueOf = o0DWnU != null ? Integer.valueOf(o0DWnU.xaBTL6e()) : null;
            if (numValueOf != null && numValueOf.intValue() != -1 && (viewFindViewById = activity.findViewById(numValueOf.intValue())) != null) {
                return viewFindViewById;
            }
            View viewFindViewById2 = activity.findViewById(p261ig.VI3TfJlk.oauth_login_screen_container);
            if (viewFindViewById2 != null) {
                return viewFindViewById2;
            }
        }
        while (composeRoot != null) {
            if (composeRoot.getId() == p261ig.VI3TfJlk.oauth_login_screen_container) {
                return composeRoot;
            }
            Object parent = composeRoot.getParent();
            composeRoot = parent instanceof View ? (View) parent : null;
        }
        return null;
    }
}
