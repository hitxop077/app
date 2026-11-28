package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.upi.onboarding.profile.UpiProfileImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI implements qxqs40.MY3jR {
    public final FrameLayout aunfN;
    public final Barrier bBHqyf;
    public final LottieAnimationView c7YX1WU9;
    public final UpiProfileImageView cOkM2;
    public final TextView ca3iT;
    public final View dNE3s;
    public final TextView egwiL;
    public final View fdmP9GD;
    public final Barrier gmzPK;
    public final LottieAnimationView gzG2nSGx;
    public final Guideline hPPIn;
    public final Guideline i2VlO;
    public final TextView jac3rpKK;
    public final TextView kEFka3;
    public final TextView lw3QOa;
    public final TextView lxTJQA;
    public final TextView nhkrxQ;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView qLTwSRg;
    public final TextView sRtu3PUY;
    public final TextView tEbMphw;
    public final FrameLayout unpHX;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final TextView ytgMq;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public Lx1jI(ConstraintLayout constraintLayout, TextView textView, Barrier barrier, ImageView imageView, TextView textView2, View view, TextView textView3, TextView textView4, View view2, Guideline guideline, TextView textView5, TextView textView6, Barrier barrier2, TextView textView7, UpiProfileImageView upiProfileImageView, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, LottieAnimationView lottieAnimationView, FrameLayout frameLayout, TextView textView14, LottieAnimationView lottieAnimationView2, FrameLayout frameLayout2, TextView textView15, TextView textView16, Guideline guideline2, TextView textView17) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = barrier;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = view;
        this.vskcqLTQ = textView3;
        this.pz7TsV = textView4;
        this.dNE3s = view2;
        this.i2VlO = guideline;
        this.zigsCJW = textView5;
        this.ca3iT = textView6;
        this.bBHqyf = barrier2;
        this.xnFvJEz = textView7;
        this.cOkM2 = upiProfileImageView;
        this.sRtu3PUY = textView8;
        this.ytgMq = textView9;
        this.lw3QOa = textView10;
        this.qLTwSRg = textView11;
        this.kEFka3 = textView12;
        this.nhkrxQ = textView13;
        this.gzG2nSGx = lottieAnimationView;
        this.aunfN = frameLayout;
        this.lxTJQA = textView14;
        this.c7YX1WU9 = lottieAnimationView2;
        this.unpHX = frameLayout2;
        this.jac3rpKK = textView15;
        this.egwiL = textView16;
        this.hPPIn = guideline2;
        this.tEbMphw = textView17;
    }

    public static Lx1jI eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.automatic_payment_btm_sheet_fragment, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Lx1jI eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = net.one97.paytm.upi.Bv3FS.amount;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.barrier;
            Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (barrier != null) {
                i10 = net.one97.paytm.upi.Bv3FS.close_iv;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.dateError;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.durationContainer))) != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.endDate;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.endDateLabel;
                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.endDateUnderLine))) != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.end_gl;
                                Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (guideline != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.freq;
                                    TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView5 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.freqLabel;
                                        TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView6 != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.frequencyEndLabel;
                                            Barrier barrier2 = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (barrier2 != null) {
                                                i10 = net.one97.paytm.upi.Bv3FS.f4058id;
                                                TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView7 != null) {
                                                    i10 = net.one97.paytm.upi.Bv3FS.image;
                                                    UpiProfileImageView upiProfileImageView = (UpiProfileImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (upiProfileImageView != null) {
                                                        i10 = net.one97.paytm.upi.Bv3FS.importantLabel;
                                                        TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView8 != null) {
                                                            i10 = net.one97.paytm.upi.Bv3FS.importantMessage;
                                                            TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView9 != null) {
                                                                i10 = net.one97.paytm.upi.Bv3FS.name;
                                                                TextView textView10 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView10 != null) {
                                                                    i10 = net.one97.paytm.upi.Bv3FS.pauseDate;
                                                                    TextView textView11 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView11 != null) {
                                                                        i10 = net.one97.paytm.upi.Bv3FS.pauseDateTitle;
                                                                        TextView textView12 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (textView12 != null) {
                                                                            i10 = net.one97.paytm.upi.Bv3FS.primaryButton;
                                                                            TextView textView13 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (textView13 != null) {
                                                                                i10 = net.one97.paytm.upi.Bv3FS.proceedButtonLoader;
                                                                                LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                if (lottieAnimationView != null) {
                                                                                    i10 = net.one97.paytm.upi.Bv3FS.proceedButtonLoaderParent;
                                                                                    FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (frameLayout != null) {
                                                                                        i10 = net.one97.paytm.upi.Bv3FS.secondaryButton;
                                                                                        TextView textView14 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                        if (textView14 != null) {
                                                                                            i10 = net.one97.paytm.upi.Bv3FS.secondaryButtonLoader;
                                                                                            LottieAnimationView lottieAnimationView2 = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                            if (lottieAnimationView2 != null) {
                                                                                                i10 = net.one97.paytm.upi.Bv3FS.secondaryButtonLoaderParent;
                                                                                                FrameLayout frameLayout2 = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                if (frameLayout2 != null) {
                                                                                                    i10 = net.one97.paytm.upi.Bv3FS.startDate;
                                                                                                    TextView textView15 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                    if (textView15 != null) {
                                                                                                        i10 = net.one97.paytm.upi.Bv3FS.startDateLabel;
                                                                                                        TextView textView16 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                        if (textView16 != null) {
                                                                                                            i10 = net.one97.paytm.upi.Bv3FS.start_gl;
                                                                                                            Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                            if (guideline2 != null) {
                                                                                                                i10 = net.one97.paytm.upi.Bv3FS.title;
                                                                                                                TextView textView17 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                                if (textView17 != null) {
                                                                                                                    return new Lx1jI((ConstraintLayout) view, textView, barrier, imageView, textView2, viewEszJ2B0a, textView3, textView4, viewEszJ2B0a2, guideline, textView5, textView6, barrier2, textView7, upiProfileImageView, textView8, textView9, textView10, textView11, textView12, textView13, lottieAnimationView, frameLayout, textView14, lottieAnimationView2, frameLayout2, textView15, textView16, guideline2, textView17);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
