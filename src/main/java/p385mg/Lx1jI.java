package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.oauth.view.ProgressViewButton;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Lx1jI implements MY3jR {
    public final AppCompatTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ProgressViewButton vo5p9AUA;
    public final AppCompatTextView zYD7SXW6;

    public Lx1jI(ConstraintLayout constraintLayout, ProgressViewButton progressViewButton, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = progressViewButton;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = appCompatTextView2;
    }

    public static Lx1jI eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_dialog_session_expired, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Lx1jI eszJ2B0a(View view) {
        int i10 = VI3TfJlk.btnOk;
        ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
        if (progressViewButton != null) {
            i10 = VI3TfJlk.lblMessage;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = VI3TfJlk.lblTitle;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView2 != null) {
                    return new Lx1jI((ConstraintLayout) view, progressViewButton, appCompatTextView, appCompatTextView2);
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
