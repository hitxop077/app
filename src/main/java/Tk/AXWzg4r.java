package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import net.one97.paytm.postpaymentsdk.share.view.PaperCutReceiptView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AXWzg4r implements qxqs40.MY3jR {
    public final ImageView aunfN;
    public final ImageView bBHqyf;
    public final ConstraintLayout c7YX1WU9;
    public final PaperCutReceiptView cOkM2;
    public final TextView ca3iT;
    public final Guideline dNE3s;
    public final Guideline egwiL;
    public final TextView fdmP9GD;
    public final TextView gWHlGdCk;
    public final TextView gmzPK;
    public final TextView gzG2nSGx;
    public final Guideline hPPIn;
    public final Guideline i2VlO;
    public final View iAc5tE;
    public final View jac3rpKK;
    public final ImageView jjhZYMmG;
    public final TextView kEFka3;
    public final ImageView lw3QOa;
    public final TextView lxTJQA;
    public final TextView mmRtg;
    public final TextView nhkrxQ;
    public final ScrollView njNibPNp;
    public final View pz7TsV;
    public final TextView qLTwSRg;
    public final CardView rNBr2J6;
    public final TextView sRtu3PUY;
    public final Guideline tEbMphw;
    public final ConstraintLayout tsE7SX;
    public final ScrollView unpHX;
    public final Barrier vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ImageView vzUOf;
    public final RkdvoZ xINpNt2d;
    public final View xnFvJEz;
    public final TextView ytgMq;
    public final TextView zYD7SXW6;
    public final Guideline zigsCJW;

    public AXWzg4r(ScrollView scrollView, Barrier barrier, TextView textView, TextView textView2, RkdvoZ rkdvoZ, TextView textView3, TextView textView4, View view, Guideline guideline, Guideline guideline2, Guideline guideline3, TextView textView5, ImageView imageView, View view2, PaperCutReceiptView paperCutReceiptView, TextView textView6, TextView textView7, ImageView imageView2, TextView textView8, TextView textView9, TextView textView10, TextView textView11, ImageView imageView3, TextView textView12, ConstraintLayout constraintLayout, ScrollView scrollView2, View view3, Guideline guideline4, Guideline guideline5, Guideline guideline6, ImageView imageView4, ConstraintLayout constraintLayout2, CardView cardView, TextView textView13, TextView textView14, View view4, ImageView imageView5) {
        this.njNibPNp = scrollView;
        this.vo5p9AUA = barrier;
        this.gmzPK = textView;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = rkdvoZ;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = view;
        this.dNE3s = guideline;
        this.i2VlO = guideline2;
        this.zigsCJW = guideline3;
        this.ca3iT = textView5;
        this.bBHqyf = imageView;
        this.xnFvJEz = view2;
        this.cOkM2 = paperCutReceiptView;
        this.sRtu3PUY = textView6;
        this.ytgMq = textView7;
        this.lw3QOa = imageView2;
        this.qLTwSRg = textView8;
        this.kEFka3 = textView9;
        this.nhkrxQ = textView10;
        this.gzG2nSGx = textView11;
        this.aunfN = imageView3;
        this.lxTJQA = textView12;
        this.c7YX1WU9 = constraintLayout;
        this.unpHX = scrollView2;
        this.jac3rpKK = view3;
        this.egwiL = guideline4;
        this.hPPIn = guideline5;
        this.tEbMphw = guideline6;
        this.vzUOf = imageView4;
        this.tsE7SX = constraintLayout2;
        this.rNBr2J6 = cardView;
        this.gWHlGdCk = textView13;
        this.mmRtg = textView14;
        this.iAc5tE = view4;
        this.jjhZYMmG = imageView5;
    }

    public static AXWzg4r eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_success_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AXWzg4r eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        View viewEszJ2B0a4;
        int i10 = Sk.N1vNRFSd.amountBarrier;
        Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (barrier != null) {
            i10 = Sk.N1vNRFSd.amountInWordsTv;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = Sk.N1vNRFSd.amountTv;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.bottomLines))) != null) {
                    RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a);
                    i10 = Sk.N1vNRFSd.commentTv;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        i10 = Sk.N1vNRFSd.dateTimeTv;
                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.divider))) != null) {
                            i10 = Sk.N1vNRFSd.endFortyVerticalGl;
                            Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (guideline != null) {
                                i10 = Sk.N1vNRFSd.endTenPerGl;
                                Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (guideline2 != null) {
                                    i10 = Sk.N1vNRFSd.endVerticalGl;
                                    Guideline guideline3 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (guideline3 != null) {
                                        i10 = Sk.N1vNRFSd.fromTv;
                                        TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView5 != null) {
                                            i10 = Sk.N1vNRFSd.paytmLogoIv;
                                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (imageView != null && (viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.receiptOutletView))) != null) {
                                                i10 = Sk.N1vNRFSd.receiptView;
                                                PaperCutReceiptView paperCutReceiptView = (PaperCutReceiptView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (paperCutReceiptView != null) {
                                                    i10 = Sk.N1vNRFSd.receiverInitialsTv;
                                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView6 != null) {
                                                        i10 = Sk.N1vNRFSd.receiverInstrumentDesTv;
                                                        TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView7 != null) {
                                                            i10 = Sk.N1vNRFSd.receiverInstrumentLogoIv;
                                                            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (imageView2 != null) {
                                                                i10 = Sk.N1vNRFSd.receiverNameTv;
                                                                TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView8 != null) {
                                                                    i10 = Sk.N1vNRFSd.referenceIdTv;
                                                                    TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView9 != null) {
                                                                        i10 = Sk.N1vNRFSd.senderInitialsTv;
                                                                        TextView textView10 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (textView10 != null) {
                                                                            i10 = Sk.N1vNRFSd.senderInstrumentDesTv;
                                                                            TextView textView11 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (textView11 != null) {
                                                                                i10 = Sk.N1vNRFSd.senderInstrumentLogoIv;
                                                                                ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                if (imageView3 != null) {
                                                                                    i10 = Sk.N1vNRFSd.senderNameTv;
                                                                                    TextView textView12 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (textView12 != null) {
                                                                                        i10 = Sk.N1vNRFSd.shareableSuccessCl;
                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                        if (constraintLayout != null) {
                                                                                            ScrollView scrollView = (ScrollView) view;
                                                                                            i10 = Sk.N1vNRFSd.spacer;
                                                                                            View viewEszJ2B0a5 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                            if (viewEszJ2B0a5 != null) {
                                                                                                i10 = Sk.N1vNRFSd.startFortyVerticalGl;
                                                                                                Guideline guideline4 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                if (guideline4 != null) {
                                                                                                    i10 = Sk.N1vNRFSd.startTenPerGl;
                                                                                                    Guideline guideline5 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                    if (guideline5 != null) {
                                                                                                        i10 = Sk.N1vNRFSd.startVerticalGl;
                                                                                                        Guideline guideline6 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                        if (guideline6 != null) {
                                                                                                            i10 = Sk.N1vNRFSd.statusIv;
                                                                                                            ImageView imageView4 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                            if (imageView4 != null) {
                                                                                                                i10 = Sk.N1vNRFSd.successCVMain;
                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                if (constraintLayout2 != null) {
                                                                                                                    i10 = Sk.N1vNRFSd.successCv;
                                                                                                                    CardView cardView = (CardView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                    if (cardView != null) {
                                                                                                                        i10 = Sk.N1vNRFSd.successMsgTv;
                                                                                                                        TextView textView13 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                        if (textView13 != null) {
                                                                                                                            i10 = Sk.N1vNRFSd.toTv;
                                                                                                                            TextView textView14 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                            if (textView14 != null && (viewEszJ2B0a4 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.topView))) != null) {
                                                                                                                                i10 = Sk.N1vNRFSd.txtPoweredBylogo;
                                                                                                                                ImageView imageView5 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                                if (imageView5 != null) {
                                                                                                                                    return new AXWzg4r(scrollView, barrier, textView, textView2, rkdvoZEszJ2B0a, textView3, textView4, viewEszJ2B0a2, guideline, guideline2, guideline3, textView5, imageView, viewEszJ2B0a3, paperCutReceiptView, textView6, textView7, imageView2, textView8, textView9, textView10, textView11, imageView3, textView12, constraintLayout, scrollView, viewEszJ2B0a5, guideline4, guideline5, guideline6, imageView4, constraintLayout2, cardView, textView13, textView14, viewEszJ2B0a4, imageView5);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.njNibPNp;
    }
}
