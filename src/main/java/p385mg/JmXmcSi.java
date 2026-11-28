package p385mg;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class JmXmcSi implements MY3jR {
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Group vo5p9AUA;
    public final AppCompatTextView xINpNt2d;
    public final AppCompatTextView zYD7SXW6;

    public JmXmcSi(ConstraintLayout constraintLayout, Group group, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = group;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = appCompatTextView;
        this.xINpNt2d = appCompatTextView2;
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = VI3TfJlk.groupResetPwd;
        Group group = (Group) AAnYcst.eszJ2B0a(view, i10);
        if (group != null) {
            i10 = VI3TfJlk.imgCall;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = VI3TfJlk.lblResetPwd;
                AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatTextView != null) {
                    i10 = VI3TfJlk.lblUnableOtp;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView2 != null) {
                        return new JmXmcSi((ConstraintLayout) view, group, appCompatImageView, appCompatTextView, appCompatTextView2);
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
