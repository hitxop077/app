package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class PGzD6265 implements qxqs40.MY3jR {
    public final TextView aunfN;
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final TextView ca3iT;
    public final ConstraintLayout dNE3s;
    public final Barrier fdmP9GD;
    public final TextView gmzPK;
    public final TextView gzG2nSGx;
    public final ConstraintLayout i2VlO;
    public final LottieAnimationView kEFka3;
    public final LinearLayout lw3QOa;
    public final TextView nhkrxQ;
    public final ConstraintLayout njNibPNp;
    public final LottieAnimationView pz7TsV;
    public final LinearLayout qLTwSRg;
    public final TextView sRtu3PUY;
    public final ConstraintLayout vo5p9AUA;
    public final ConstraintLayout vskcqLTQ;
    public final View xINpNt2d;
    public final TextView xnFvJEz;
    public final ImageView ytgMq;
    public final RkdvoZ zYD7SXW6;
    public final TextView zigsCJW;

    public PGzD6265(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, RkdvoZ rkdvoZ, View view, Barrier barrier, ConstraintLayout constraintLayout3, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView2, TextView textView8, TextView textView9, TextView textView10) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = textView;
        this.zYD7SXW6 = rkdvoZ;
        this.xINpNt2d = view;
        this.fdmP9GD = barrier;
        this.vskcqLTQ = constraintLayout3;
        this.pz7TsV = lottieAnimationView;
        this.dNE3s = constraintLayout4;
        this.i2VlO = constraintLayout5;
        this.zigsCJW = textView2;
        this.ca3iT = textView3;
        this.bBHqyf = textView4;
        this.xnFvJEz = textView5;
        this.cOkM2 = textView6;
        this.sRtu3PUY = textView7;
        this.ytgMq = imageView;
        this.lw3QOa = linearLayout;
        this.qLTwSRg = linearLayout2;
        this.kEFka3 = lottieAnimationView2;
        this.nhkrxQ = textView8;
        this.gzG2nSGx = textView9;
        this.aunfN = textView10;
    }

    public static PGzD6265 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.view_primary_card_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static PGzD6265 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = Sk.N1vNRFSd.amountLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = Sk.N1vNRFSd.amountTv;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.bottomLines))) != null) {
                RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a);
                i10 = Sk.N1vNRFSd.bottomSpacer;
                View viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a2 != null) {
                    i10 = Sk.N1vNRFSd.ctaBarrier;
                    Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (barrier != null) {
                        i10 = Sk.N1vNRFSd.ctaLayout;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (constraintLayout2 != null) {
                            i10 = Sk.N1vNRFSd.lottieSplash;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (lottieAnimationView != null) {
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                                i10 = Sk.N1vNRFSd.payeeDetails;
                                ConstraintLayout constraintLayout4 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (constraintLayout4 != null) {
                                    i10 = Sk.N1vNRFSd.primaryCenterCtaBtn;
                                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView2 != null) {
                                        i10 = Sk.N1vNRFSd.primaryLeftCtaBtn;
                                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView3 != null) {
                                            i10 = Sk.N1vNRFSd.primaryRightCtaBtn;
                                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView4 != null) {
                                                i10 = Sk.N1vNRFSd.receiverInstrumentDescTv;
                                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView5 != null) {
                                                    i10 = Sk.N1vNRFSd.receiverNameTv;
                                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView6 != null) {
                                                        i10 = Sk.N1vNRFSd.referenceID;
                                                        TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView7 != null) {
                                                            i10 = Sk.N1vNRFSd.referenceIDCopyIcon;
                                                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (imageView != null) {
                                                                i10 = Sk.N1vNRFSd.referenceIDLayout;
                                                                LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (linearLayout != null) {
                                                                    i10 = Sk.N1vNRFSd.referenceIdLayout;
                                                                    LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (linearLayout2 != null) {
                                                                        i10 = Sk.N1vNRFSd.successLv;
                                                                        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (lottieAnimationView2 != null) {
                                                                            i10 = Sk.N1vNRFSd.timestampTv;
                                                                            TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (textView8 != null) {
                                                                                i10 = Sk.N1vNRFSd.txnConvenienceFeeTV;
                                                                                TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                if (textView9 != null) {
                                                                                    i10 = Sk.N1vNRFSd.txtDotSeparator;
                                                                                    TextView textView10 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (textView10 != null) {
                                                                                        return new PGzD6265(constraintLayout3, constraintLayout, textView, rkdvoZEszJ2B0a, viewEszJ2B0a2, barrier, constraintLayout2, lottieAnimationView, constraintLayout3, constraintLayout4, textView2, textView3, textView4, textView5, textView6, textView7, imageView, linearLayout, linearLayout2, lottieAnimationView2, textView8, textView9, textView10);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
