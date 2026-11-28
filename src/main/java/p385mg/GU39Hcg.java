package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import net.one97.paytm.common.widgets.CirclePageIndicator;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg implements MY3jR {
    public final CirclePageIndicator fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView vo5p9AUA;
    public final ViewPager xINpNt2d;
    public final AppCompatTextView zYD7SXW6;

    public GU39Hcg(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, ViewPager viewPager, CirclePageIndicator circlePageIndicator) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatTextView2;
        this.zYD7SXW6 = appCompatTextView3;
        this.xINpNt2d = viewPager;
        this.fdmP9GD = circlePageIndicator;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_dialog_bottom_sign_up, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        int i10 = VI3TfJlk.btnCreateAccount;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = VI3TfJlk.contentTextView;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView2 != null) {
                i10 = VI3TfJlk.txtDoItLater;
                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView3 != null) {
                    i10 = VI3TfJlk.viewPager;
                    ViewPager viewPager = (ViewPager) AAnYcst.eszJ2B0a(view, i10);
                    if (viewPager != null) {
                        i10 = VI3TfJlk.viewPagerIndicator;
                        CirclePageIndicator circlePageIndicator = (CirclePageIndicator) AAnYcst.eszJ2B0a(view, i10);
                        if (circlePageIndicator != null) {
                            return new GU39Hcg((ConstraintLayout) view, appCompatTextView, appCompatTextView2, appCompatTextView3, viewPager, circlePageIndicator);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
