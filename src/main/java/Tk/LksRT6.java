package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LksRT6 implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final LinearLayoutCompat ca3iT;
    public final ConstraintLayout dNE3s;
    public final TextView fdmP9GD;
    public final TextView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout pz7TsV;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final Guideline xnFvJEz;
    public final Guideline zYD7SXW6;
    public final ImageView zigsCJW;

    public LksRT6(ConstraintLayout constraintLayout, TextView textView, TextView textView2, Guideline guideline, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView6, ImageView imageView, LinearLayoutCompat linearLayoutCompat, TextView textView7, Guideline guideline2, TextView textView8) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = textView2;
        this.zYD7SXW6 = guideline;
        this.xINpNt2d = textView3;
        this.fdmP9GD = textView4;
        this.vskcqLTQ = textView5;
        this.pz7TsV = constraintLayout2;
        this.dNE3s = constraintLayout3;
        this.i2VlO = textView6;
        this.zigsCJW = imageView;
        this.ca3iT = linearLayoutCompat;
        this.bBHqyf = textView7;
        this.xnFvJEz = guideline2;
        this.cOkM2 = textView8;
    }

    public static LksRT6 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.view_minimalistic_pc, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static LksRT6 eszJ2B0a(View view) {
        int i10 = Sk.N1vNRFSd.TxnNumber;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = Sk.N1vNRFSd.amountTv;
            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView2 != null) {
                i10 = Sk.N1vNRFSd.endGl;
                Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (guideline != null) {
                    i10 = Sk.N1vNRFSd.header;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        i10 = Sk.N1vNRFSd.inrOnIntlCurrency;
                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null) {
                            i10 = Sk.N1vNRFSd.nameInitialsTv;
                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView5 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i10 = Sk.N1vNRFSd.payeeDetails;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (constraintLayout2 != null) {
                                    i10 = Sk.N1vNRFSd.receiverInstrumentDescTv;
                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView6 != null) {
                                        i10 = Sk.N1vNRFSd.receiverIv;
                                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView != null) {
                                            i10 = Sk.N1vNRFSd.receiverNameLayout;
                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (linearLayoutCompat != null) {
                                                i10 = Sk.N1vNRFSd.receiverNameTv;
                                                TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView7 != null) {
                                                    i10 = Sk.N1vNRFSd.startGl;
                                                    Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (guideline2 != null) {
                                                        i10 = Sk.N1vNRFSd.upiRefNumberNe;
                                                        TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView8 != null) {
                                                            return new LksRT6(constraintLayout, textView, textView2, guideline, textView3, textView4, textView5, constraintLayout, constraintLayout2, textView6, imageView, linearLayoutCompat, textView7, guideline2, textView8);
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
