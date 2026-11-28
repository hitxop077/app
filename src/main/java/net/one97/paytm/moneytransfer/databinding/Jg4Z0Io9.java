package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Jg4Z0Io9 implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final ImageView cOkM2;
    public final ImageView ca3iT;
    public final Barrier dNE3s;
    public final TextView fdmP9GD;
    public final TextView gmzPK;
    public final Barrier i2VlO;
    public final TextView kEFka3;
    public final ImageView lw3QOa;
    public final View nhkrxQ;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView qLTwSRg;
    public final LottieAnimationView sRtu3PUY;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final ConstraintLayout xnFvJEz;
    public final VVpVRy ytgMq;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public Jg4Z0Io9(ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Barrier barrier, Barrier barrier2, TextView textView7, ImageView imageView2, TextView textView8, ConstraintLayout constraintLayout2, ImageView imageView3, LottieAnimationView lottieAnimationView, VVpVRy vVpVRy, ImageView imageView4, TextView textView9, TextView textView10, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = textView2;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView3;
        this.fdmP9GD = textView4;
        this.vskcqLTQ = textView5;
        this.pz7TsV = textView6;
        this.dNE3s = barrier;
        this.i2VlO = barrier2;
        this.zigsCJW = textView7;
        this.ca3iT = imageView2;
        this.bBHqyf = textView8;
        this.xnFvJEz = constraintLayout2;
        this.cOkM2 = imageView3;
        this.sRtu3PUY = lottieAnimationView;
        this.ytgMq = vVpVRy;
        this.lw3QOa = imageView4;
        this.qLTwSRg = textView9;
        this.kEFka3 = textView10;
        this.nhkrxQ = view;
    }

    public static Jg4Z0Io9 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.self_account_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.availableBalance;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.balanceTag;
            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView2 != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bankImage;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bank_location;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bankName;
                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bank_type;
                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView5 != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bank_verified_name_tv;
                                TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView6 != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.barrier1;
                                    Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (barrier != null) {
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.barrier_bottom;
                                        Barrier barrier2 = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (barrier2 != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.checkBalance;
                                            TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView7 != null) {
                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.downArrowBal;
                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (imageView2 != null) {
                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.fixedDepositBalTextView;
                                                    TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView8 != null) {
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.iv_verified_tick;
                                                        ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (imageView3 != null) {
                                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.lottieLoader;
                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (lottieAnimationView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ppbl_info_layout))) != null) {
                                                                VVpVRy vVpVRyEszJ2B0a = VVpVRy.eszJ2B0a(viewEszJ2B0a);
                                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.rightArrow;
                                                                ImageView imageView4 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (imageView4 != null) {
                                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.savingAcBalTextView;
                                                                    TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView9 != null) {
                                                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.setMpin;
                                                                        TextView textView10 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (textView10 != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.view_view))) != null) {
                                                                            return new Jg4Z0Io9(constraintLayout, textView, textView2, imageView, textView3, textView4, textView5, textView6, barrier, barrier2, textView7, imageView2, textView8, constraintLayout, imageView3, lottieAnimationView, vVpVRyEszJ2B0a, imageView4, textView9, textView10, viewEszJ2B0a2);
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
