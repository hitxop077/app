package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class H8UuVVi implements qxqs40.MY3jR {
    public final ConstraintLayout ca3iT;
    public final Guideline dNE3s;
    public final TextView fdmP9GD;
    public final LinearLayout gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final RkdvoZ vo5p9AUA;
    public final TextView vskcqLTQ;
    public final Guideline xINpNt2d;
    public final Barrier zYD7SXW6;
    public final TextView zigsCJW;

    public H8UuVVi(ConstraintLayout constraintLayout, RkdvoZ rkdvoZ, LinearLayout linearLayout, Barrier barrier, Guideline guideline, TextView textView, TextView textView2, TextView textView3, Guideline guideline2, TextView textView4, TextView textView5, ConstraintLayout constraintLayout2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = rkdvoZ;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = barrier;
        this.xINpNt2d = guideline;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = textView3;
        this.dNE3s = guideline2;
        this.i2VlO = textView4;
        this.zigsCJW = textView5;
        this.ca3iT = constraintLayout2;
    }

    public static H8UuVVi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.view_mandate_pc, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static H8UuVVi eszJ2B0a(View view) {
        int i10 = Sk.N1vNRFSd.bottomLines;
        View viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a);
            i10 = Sk.N1vNRFSd.clMandateInfoContainer;
            LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = Sk.N1vNRFSd.ctaBarrier;
                Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (barrier != null) {
                    i10 = Sk.N1vNRFSd.endGl;
                    Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (guideline != null) {
                        i10 = Sk.N1vNRFSd.primaryCenterCtaBtn;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = Sk.N1vNRFSd.primaryLeftCtaBtn;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = Sk.N1vNRFSd.primaryRightCtaBtn;
                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = Sk.N1vNRFSd.startGl;
                                    Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (guideline2 != null) {
                                        i10 = Sk.N1vNRFSd.tvMandateStatusTitle;
                                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView4 != null) {
                                            i10 = Sk.N1vNRFSd.tvMandateSubtitle;
                                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView5 != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                return new H8UuVVi(constraintLayout, rkdvoZEszJ2B0a, linearLayout, barrier, guideline, textView, textView2, textView3, guideline2, textView4, textView5, constraintLayout);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
