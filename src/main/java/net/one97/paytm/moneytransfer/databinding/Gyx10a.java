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
import net.one97.paytm.upi.databinding.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Gyx10a implements qxqs40.MY3jR {
    public final PaymentRequestsShimmerFragmentBinding bBHqyf;
    public final TextView cOkM2;
    public final RecyclerView ca3iT;
    public final ImageView dNE3s;
    public final Group fdmP9GD;
    public final Guideline gmzPK;
    public final O0DWnU i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final TextView sRtu3PUY;
    public final Guideline vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final Group xINpNt2d;
    public final TextView xnFvJEz;
    public final LottieAnimationView ytgMq;
    public final Guideline zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public Gyx10a(ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, Group group, Group group2, ImageView imageView, ImageView imageView2, ImageView imageView3, O0DWnU o0DWnU, ConstraintLayout constraintLayout2, RecyclerView recyclerView, PaymentRequestsShimmerFragmentBinding paymentRequestsShimmerFragmentBinding, TextView textView, TextView textView2, TextView textView3, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = guideline2;
        this.zYD7SXW6 = guideline3;
        this.xINpNt2d = group;
        this.fdmP9GD = group2;
        this.vskcqLTQ = imageView;
        this.pz7TsV = imageView2;
        this.dNE3s = imageView3;
        this.i2VlO = o0DWnU;
        this.zigsCJW = constraintLayout2;
        this.ca3iT = recyclerView;
        this.bBHqyf = paymentRequestsShimmerFragmentBinding;
        this.xnFvJEz = textView;
        this.cOkM2 = textView2;
        this.sRtu3PUY = textView3;
        this.ytgMq = lottieAnimationView;
    }

    public static Gyx10a eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static Gyx10a eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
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
                        if (group2 != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.iv_back;
                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivNoRequest;
                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (imageView2 != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.ivRefresh;
                                    ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (imageView3 != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.logo_container))) != null) {
                                        O0DWnU o0DWnUEszJ2B0a = O0DWnU.eszJ2B0a(viewEszJ2B0a);
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.rvPaymentRequest;
                                        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (recyclerView != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.shimmer_layout))) != null) {
                                            PaymentRequestsShimmerFragmentBinding paymentRequestsShimmerFragmentBindingBind = PaymentRequestsShimmerFragmentBinding.bind(viewEszJ2B0a2);
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_blockusers;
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
                                                            return new Gyx10a(constraintLayout, guideline, guideline2, guideline3, group, group2, imageView, imageView2, imageView3, o0DWnUEszJ2B0a, constraintLayout, recyclerView, paymentRequestsShimmerFragmentBindingBind, textView, textView2, textView3, lottieAnimationView);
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

    public static Gyx10a zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.payment_req_fragment, viewGroup, false);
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
