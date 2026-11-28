package p535rg;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import kotlin.jvm.internal.Intrinsics;
import p261ig.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public static final void aXYSYCVY(FragmentActivity host) {
        Fragment fragmentIQPti;
        Integer numELbhX59K;
        Intrinsics.checkNotNullParameter(host, "host");
        if (host.isFinishing() || host.isDestroyed()) {
            return;
        }
        FragmentManager supportFragmentManager = host.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.tV9jQB5() || (fragmentIQPti = supportFragmentManager.iQPti("oauth_native_login_screen")) == null || (fragmentIQPti instanceof net.one97.paytm.oauth.sprint.login.handoff.W7Cnq5) || (numELbhX59K = eszJ2B0a.eLbhX59K(host, fragmentIQPti)) == null) {
            return;
        }
        UvR31Td uvR31TdN84TFkA9 = supportFragmentManager.rtsRj().n84TFkA9(numELbhX59K.intValue(), net.one97.paytm.oauth.sprint.login.handoff.W7Cnq5.INSTANCE.eszJ2B0a(), "oauth_native_login_screen");
        Intrinsics.checkNotNullExpressionValue(uvR31TdN84TFkA9, "replace(...)");
        if (supportFragmentManager.ixFdeR()) {
            uvR31TdN84TFkA9.uTIfLNK0();
        } else {
            uvR31TdN84TFkA9.q1ORKN();
        }
    }

    public static final boolean eszJ2B0a(FragmentActivity host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return host.getSupportFragmentManager().iQPti("oauth_native_login_screen") instanceof net.one97.paytm.oauth.sprint.login.handoff.W7Cnq5;
    }

    public final Integer eLbhX59K(FragmentActivity fragmentActivity, Fragment fragment) {
        View view = fragment.getView();
        Object parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        Integer numValueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() != -1) {
            return numValueOf;
        }
        View viewFindViewById = fragmentActivity.findViewById(VI3TfJlk.oauth_login_screen_container);
        if (viewFindViewById != null) {
            Integer numValueOf2 = Integer.valueOf(viewFindViewById.getId());
            if (numValueOf2.intValue() != -1) {
                return numValueOf2;
            }
        }
        return null;
    }
}
