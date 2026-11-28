package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final AppCompatTextView dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final LinearLayoutCompat i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView pz7TsV;
    public final AppCompatTextView vo5p9AUA;
    public final LottieAnimationView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final AppCompatImageView zYD7SXW6;

    public MY3jR(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LottieAnimationView lottieAnimationView, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, LinearLayoutCompat linearLayoutCompat) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = appCompatTextView2;
        this.zYD7SXW6 = appCompatImageView;
        this.xINpNt2d = appCompatImageView2;
        this.fdmP9GD = appCompatImageView3;
        this.vskcqLTQ = lottieAnimationView;
        this.pz7TsV = appCompatTextView3;
        this.dNE3s = appCompatTextView4;
        this.i2VlO = linearLayoutCompat;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        int i10 = U080F.bt_setup_later;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = U080F.bt_verify;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView2 != null) {
                i10 = U080F.im_centre_icon;
                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView != null) {
                    i10 = U080F.img_back;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatImageView2 != null) {
                        i10 = U080F.iv_uth_footer;
                        AppCompatImageView appCompatImageView3 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView3 != null) {
                            i10 = U080F.loader_verify_button;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                            if (lottieAnimationView != null) {
                                i10 = U080F.tvMsg;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatTextView3 != null) {
                                    i10 = U080F.tvTitle;
                                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatTextView4 != null) {
                                        i10 = U080F.uth_footer;
                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) AAnYcst.eszJ2B0a(view, i10);
                                        if (linearLayoutCompat != null) {
                                            return new MY3jR((ConstraintLayout) view, appCompatTextView, appCompatTextView2, appCompatImageView, appCompatImageView2, appCompatImageView3, lottieAnimationView, appCompatTextView3, appCompatTextView4, linearLayoutCompat);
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

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.activity_auth_screen, viewGroup, false);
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
