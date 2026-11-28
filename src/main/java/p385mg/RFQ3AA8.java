package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final FragmentContainerView vo5p9AUA;

    public RFQ3AA8(ConstraintLayout constraintLayout, FragmentContainerView fragmentContainerView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = fragmentContainerView;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        int i10 = VI3TfJlk.navHostFragment;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) AAnYcst.eszJ2B0a(view, i10);
        if (fragmentContainerView != null) {
            return new RFQ3AA8((ConstraintLayout) view, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static RFQ3AA8 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.activity_forgot_password_container, viewGroup, false);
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
