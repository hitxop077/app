package Li;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AXWzg4r implements qxqs40.MY3jR {
    public final ProgressBar fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final PaytmTextView pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final View vskcqLTQ;
    public final Toolbar xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public AXWzg4r(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, Toolbar toolbar, ProgressBar progressBar, View view, PaytmTextView paytmTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatImageView2;
        this.xINpNt2d = toolbar;
        this.fdmP9GD = progressBar;
        this.vskcqLTQ = view;
        this.pz7TsV = paytmTextView;
    }

    public static AXWzg4r eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.phoenix.AXWzg4r.merchantBackLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.merchantIvCrossButton;
            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.merchantIvDots;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView2 != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_toolbar_merchant;
                    Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (toolbar != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.progressBarBottomMerchant;
                        ProgressBar progressBar = (ProgressBar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (progressBar != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.phoenix.AXWzg4r.toolbar_separator))) != null) {
                            i10 = net.one97.paytm.phoenix.AXWzg4r.tv_toolbar_title_merchant;
                            PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (paytmTextView != null) {
                                return new AXWzg4r((ConstraintLayout) view, constraintLayout, appCompatImageView, appCompatImageView2, toolbar, progressBar, viewEszJ2B0a, paytmTextView);
                            }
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
