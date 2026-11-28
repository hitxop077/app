package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class NUIvmoc implements qxqs40.MY3jR {
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final RecyclerView ca3iT;
    public final ImageView dNE3s;
    public final Group fdmP9GD;
    public final Guideline gmzPK;
    public final ImageView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final LottieAnimationView sRtu3PUY;
    public final Guideline vo5p9AUA;
    public final HicDZW vskcqLTQ;
    public final Group xINpNt2d;
    public final TextView xnFvJEz;
    public final Guideline zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public NUIvmoc(ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, Group group, Group group2, HicDZW hicDZW, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = guideline2;
        this.zYD7SXW6 = guideline3;
        this.xINpNt2d = group;
        this.fdmP9GD = group2;
        this.vskcqLTQ = hicDZW;
        this.pz7TsV = imageView;
        this.dNE3s = imageView2;
        this.i2VlO = imageView3;
        this.zigsCJW = constraintLayout2;
        this.ca3iT = recyclerView;
        this.bBHqyf = textView;
        this.xnFvJEz = textView2;
        this.cOkM2 = textView3;
        this.sRtu3PUY = lottieAnimationView;
    }

    public static NUIvmoc eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static NUIvmoc eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.gl_left;
        Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.gl_right;
            Guideline guideline2 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (guideline2 != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.gl_top;
                Guideline guideline3 = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (guideline3 != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.groupNoRequestFound;
                    Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (group != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.groupRequestFound;
                        Group group2 = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (group2 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.i_options))) != null) {
                            HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a(viewEszJ2B0a);
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.iv_back;
                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivNoRequest;
                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (imageView2 != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivRefresh;
                                    ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (imageView3 != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.rvPaymentTransaction;
                                        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (recyclerView != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_date_header;
                                            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (textView != null) {
                                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvHeader;
                                                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView2 != null) {
                                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tvNoRequest;
                                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView3 != null) {
                                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.upi_progressBar;
                                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (lottieAnimationView != null) {
                                                            return new NUIvmoc(constraintLayout, guideline, guideline2, guideline3, group, group2, hicDZWEszJ2B0a, imageView, imageView2, imageView3, constraintLayout, recyclerView, textView, textView2, textView3, lottieAnimationView);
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

    public static NUIvmoc zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.payment_req_transactions_fragment, viewGroup, false);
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
