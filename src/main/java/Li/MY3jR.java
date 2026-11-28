package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final ConstraintLayout njNibPNp;
    public final FragmentContainerView vo5p9AUA;

    public MY3jR(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = fragmentContainerView;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.container;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (fragmentContainerView != null) {
            return new MY3jR((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.activity_camera, viewGroup, false);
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
