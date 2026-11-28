package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.phoenix.ui.PhoenixWebView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy implements qxqs40.MY3jR {
    public final AXWzg4r fdmP9GD;
    public final FrameLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PhoenixWebView pz7TsV;
    public final ComposeView vo5p9AUA;
    public final JmXmcSi vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final RelativeLayout zYD7SXW6;

    public VVpVRy(ConstraintLayout constraintLayout, ComposeView composeView, FrameLayout frameLayout, RelativeLayout relativeLayout, ConstraintLayout constraintLayout2, AXWzg4r aXWzg4r, JmXmcSi jmXmcSi, PhoenixWebView phoenixWebView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = composeView;
        this.gmzPK = frameLayout;
        this.zYD7SXW6 = relativeLayout;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = aXWzg4r;
        this.vskcqLTQ = jmXmcSi;
        this.pz7TsV = phoenixWebView;
    }

    public static VVpVRy eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static VVpVRy eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.errorComposeView;
        ComposeView composeView = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (composeView != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.errorFragment;
            FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (frameLayout != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.ph5_loader_layout;
                RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_toolbar_holder_merchant;
                    View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (viewEszJ2B0a != null) {
                        AXWzg4r aXWzg4rEszJ2B0a = AXWzg4r.eszJ2B0a(viewEszJ2B0a);
                        i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_vertical_toolbar_holder;
                        View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (viewEszJ2B0a2 != null) {
                            JmXmcSi jmXmcSiEszJ2B0a = JmXmcSi.eszJ2B0a(viewEszJ2B0a2);
                            i10 = net.one97.paytm.phoenix.AXWzg4r.phoenixWebView;
                            PhoenixWebView phoenixWebView = (PhoenixWebView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (phoenixWebView != null) {
                                return new VVpVRy(constraintLayout, composeView, frameLayout, relativeLayout, constraintLayout, aXWzg4rEszJ2B0a, jmXmcSiEszJ2B0a, phoenixWebView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static VVpVRy zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_activity, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
