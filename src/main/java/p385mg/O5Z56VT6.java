package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class O5Z56VT6 implements MY3jR {
    public final View fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final View pz7TsV;
    public final ImageView vo5p9AUA;
    public final Group vskcqLTQ;
    public final Group xINpNt2d;
    public final LottieAnimationView zYD7SXW6;

    public O5Z56VT6(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView, LottieAnimationView lottieAnimationView, Group group, View view, Group group2, View view2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = lottieAnimationView;
        this.xINpNt2d = group;
        this.fdmP9GD = view;
        this.vskcqLTQ = group2;
        this.pz7TsV = view2;
    }

    public static O5Z56VT6 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static O5Z56VT6 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = VI3TfJlk.imgLeft;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = VI3TfJlk.lblProceed;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = VI3TfJlk.loader;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                if (lottieAnimationView != null) {
                    i10 = VI3TfJlk.proceedClickGroup;
                    Group group = (Group) AAnYcst.eszJ2B0a(view, i10);
                    if (group != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = VI3TfJlk.progressBgView))) != null) {
                        i10 = VI3TfJlk.progressGroup;
                        Group group2 = (Group) AAnYcst.eszJ2B0a(view, i10);
                        if (group2 != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = VI3TfJlk.viewProceedClick))) != null) {
                            return new O5Z56VT6((ConstraintLayout) view, imageView, appCompatTextView, lottieAnimationView, group, viewEszJ2B0a, group2, viewEszJ2B0a2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static O5Z56VT6 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.layout_progress_button, viewGroup, false);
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
