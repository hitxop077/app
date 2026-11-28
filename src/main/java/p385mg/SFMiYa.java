package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.oauth.view.ProgressViewButton;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class SFMiYa implements MY3jR {
    public final AppCompatTextView fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ProgressViewButton vo5p9AUA;
    public final AppCompatTextView vskcqLTQ;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatTextView zYD7SXW6;

    public SFMiYa(ConstraintLayout constraintLayout, ProgressViewButton progressViewButton, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = progressViewButton;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatTextView;
        this.xINpNt2d = appCompatTextView2;
        this.fdmP9GD = appCompatTextView3;
        this.vskcqLTQ = appCompatTextView4;
    }

    public static SFMiYa eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_ivr_bottom, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static SFMiYa eszJ2B0a(View view) {
        int i10 = VI3TfJlk.btnCall;
        ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
        if (progressViewButton != null) {
            i10 = VI3TfJlk.imgCross;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = VI3TfJlk.lblImportant;
                AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView != null) {
                    i10 = VI3TfJlk.lblIvrDesc;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView2 != null) {
                        i10 = VI3TfJlk.lblNoOnePaytm;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatTextView3 != null) {
                            i10 = VI3TfJlk.lblResetPwd;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatTextView4 != null) {
                                return new SFMiYa((ConstraintLayout) view, progressViewButton, appCompatImageView, appCompatTextView, appCompatTextView2, appCompatTextView3, appCompatTextView4);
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
