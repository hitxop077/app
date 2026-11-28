package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class Gyx10a implements MY3jR {
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final Jg4Z0Io9 pz7TsV;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final ImageView zYD7SXW6;

    public Gyx10a(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4, Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = imageView;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = jg4Z0Io9;
    }

    public static Gyx10a eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p261ig.Gyx10a.fragment_sim_changed_bottom, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Gyx10a eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = VI3TfJlk.btnProceed;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = VI3TfJlk.imgCross;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = VI3TfJlk.imgSim;
                ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = VI3TfJlk.lblSimChanged;
                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = VI3TfJlk.lblUpdateLater;
                        TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = VI3TfJlk.lblWeRecommend;
                            TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = VI3TfJlk.paytm_bttom_strip))) != null) {
                                return new Gyx10a((ConstraintLayout) view, textView, imageView, imageView2, textView2, textView3, textView4, Jg4Z0Io9.eszJ2B0a(viewEszJ2B0a));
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
