package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements MY3jR {
    public final AppCompatTextView bBHqyf;
    public final AppCompatTextView ca3iT;
    public final AppCompatTextView dNE3s;
    public final Group fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final AppCompatTextView i2VlO;
    public final FrameLayout njNibPNp;
    public final LottieAnimationView pz7TsV;
    public final View vo5p9AUA;
    public final AppCompatImageView vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final AppCompatTextView zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public AAnYcst(FrameLayout frameLayout, View view, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, ConstraintLayout constraintLayout, Group group, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, ConstraintLayout constraintLayout2, AppCompatTextView appCompatTextView5, AppCompatTextView appCompatTextView6) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = view;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = appCompatTextView2;
        this.xINpNt2d = constraintLayout;
        this.fdmP9GD = group;
        this.vskcqLTQ = appCompatImageView;
        this.pz7TsV = lottieAnimationView;
        this.dNE3s = appCompatTextView3;
        this.i2VlO = appCompatTextView4;
        this.zigsCJW = constraintLayout2;
        this.ca3iT = appCompatTextView5;
        this.bBHqyf = appCompatTextView6;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.item_cc_upi, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AAnYcst eszJ2B0a(View view) {
        int i10 = U080F.bgColoredView;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            i10 = U080F.bt_change_upi_pin;
            AppCompatTextView appCompatTextView = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = U080F.bt_check_dues;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    i10 = U080F.cardView;
                    ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout != null) {
                        i10 = U080F.group_balance_text;
                        Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (group != null) {
                            i10 = U080F.iv_cc_logo;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView != null) {
                                i10 = U080F.loaderCheckBalance;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (lottieAnimationView != null) {
                                    i10 = U080F.tv_cc_desc;
                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView3 != null) {
                                        i10 = U080F.tv_cc_name;
                                        AppCompatTextView appCompatTextView4 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (appCompatTextView4 != null) {
                                            i10 = U080F.tvCheckBalanceLayout;
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (constraintLayout2 != null) {
                                                i10 = U080F.tv_outstanding_balance;
                                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (appCompatTextView5 != null) {
                                                    i10 = U080F.tv_total_balance;
                                                    AppCompatTextView appCompatTextView6 = (AppCompatTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView6 != null) {
                                                        return new AAnYcst((FrameLayout) view, viewEszJ2B0a, appCompatTextView, appCompatTextView2, constraintLayout, group, appCompatImageView, lottieAnimationView, appCompatTextView3, appCompatTextView4, constraintLayout2, appCompatTextView5, appCompatTextView6);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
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
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
