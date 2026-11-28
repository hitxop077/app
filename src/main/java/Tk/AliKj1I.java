package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AliKj1I implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final Guideline cOkM2;
    public final TextView ca3iT;
    public final ConstraintLayout dNE3s;
    public final View fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final LinearLayout pz7TsV;
    public final TextView sRtu3PUY;
    public final TextView vo5p9AUA;
    public final ConstraintLayout vskcqLTQ;
    public final View xINpNt2d;
    public final LinearLayout xnFvJEz;
    public final TextView ytgMq;
    public final TextView zYD7SXW6;
    public final TextView zigsCJW;

    public AliKj1I(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, View view, View view2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, ConstraintLayout constraintLayout4, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout2, Guideline guideline, TextView textView7, TextView textView8) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = view;
        this.fdmP9GD = view2;
        this.vskcqLTQ = constraintLayout3;
        this.pz7TsV = linearLayout;
        this.dNE3s = constraintLayout4;
        this.i2VlO = textView3;
        this.zigsCJW = textView4;
        this.ca3iT = textView5;
        this.bBHqyf = textView6;
        this.xnFvJEz = linearLayout2;
        this.cOkM2 = guideline;
        this.sRtu3PUY = textView7;
        this.ytgMq = textView8;
    }

    public static AliKj1I eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.view_secondary_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AliKj1I eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = Sk.N1vNRFSd.cardTitleTv;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = Sk.N1vNRFSd.conRefId;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = Sk.N1vNRFSd.copyTv;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.divider1))) != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.divider2))) != null) {
                    i10 = Sk.N1vNRFSd.layoutRefNum;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = Sk.N1vNRFSd.meta_info_list;
                        LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (linearLayout != null) {
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                            i10 = Sk.N1vNRFSd.refIdLabel;
                            TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null) {
                                i10 = Sk.N1vNRFSd.refIdNumber;
                                TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView4 != null) {
                                    i10 = Sk.N1vNRFSd.referenceDescTv;
                                    TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView5 != null) {
                                        i10 = Sk.N1vNRFSd.timeAndDateTv;
                                        TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView6 != null) {
                                            i10 = Sk.N1vNRFSd.timelineLl;
                                            LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (linearLayout2 != null) {
                                                i10 = Sk.N1vNRFSd.topGl;
                                                Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (guideline != null) {
                                                    i10 = Sk.N1vNRFSd.tvUmn;
                                                    TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView7 != null) {
                                                        i10 = Sk.N1vNRFSd.tvUmnCopy;
                                                        TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView8 != null) {
                                                            return new AliKj1I(constraintLayout3, textView, constraintLayout, textView2, viewEszJ2B0a, viewEszJ2B0a2, constraintLayout2, linearLayout, constraintLayout3, textView3, textView4, textView5, textView6, linearLayout2, guideline, textView7, textView8);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
