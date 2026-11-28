package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final FrameLayout vo5p9AUA;
    public final JmXmcSi xINpNt2d;
    public final AXWzg4r zYD7SXW6;

    public VI3TfJlk(ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, AXWzg4r aXWzg4r, JmXmcSi jmXmcSi) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = frameLayout;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = aXWzg4r;
        this.xINpNt2d = jmXmcSi;
    }

    public static VI3TfJlk eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.phoenixFragment;
        FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_toolbar_holder_merchant;
            View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (viewEszJ2B0a != null) {
                AXWzg4r aXWzg4rEszJ2B0a = AXWzg4r.eszJ2B0a(viewEszJ2B0a);
                i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_vertical_toolbar_holder;
                View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a2 != null) {
                    return new VI3TfJlk(constraintLayout, frameLayout, constraintLayout, aXWzg4rEszJ2B0a, JmXmcSi.eszJ2B0a(viewEszJ2B0a2));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static VI3TfJlk zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_container_activity, viewGroup, false);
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
