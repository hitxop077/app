package Li;

import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JmXmcSi implements qxqs40.MY3jR {
    public final AppCompatImageView fdmP9GD;
    public final ProgressBar gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Toolbar vo5p9AUA;
    public final PaytmTextView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public JmXmcSi(ConstraintLayout constraintLayout, Toolbar toolbar, ProgressBar progressBar, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, PaytmTextView paytmTextView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = toolbar;
        this.gmzPK = progressBar;
        this.zYD7SXW6 = appCompatImageView;
        this.xINpNt2d = appCompatImageView2;
        this.fdmP9GD = appCompatImageView3;
        this.vskcqLTQ = paytmTextView;
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.phoenix_toolbar_vertical;
        Toolbar toolbar = (Toolbar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (toolbar != null) {
            i10 = net.one97.paytm.phoenix.AXWzg4r.progressBarBottom;
            ProgressBar progressBar = (ProgressBar) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (progressBar != null) {
                i10 = net.one97.paytm.phoenix.AXWzg4r.vertical_iv_toolbar_cross;
                AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView != null) {
                    i10 = net.one97.paytm.phoenix.AXWzg4r.vertical_iv_toolbar_logo;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView2 != null) {
                        i10 = net.one97.paytm.phoenix.AXWzg4r.vertical_iv_toolbar_overflow;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView3 != null) {
                            i10 = net.one97.paytm.phoenix.AXWzg4r.vertical_tv_toolbar_title;
                            PaytmTextView paytmTextView = (PaytmTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (paytmTextView != null) {
                                return new JmXmcSi((ConstraintLayout) view, toolbar, progressBar, appCompatImageView, appCompatImageView2, appCompatImageView3, paytmTextView);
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
