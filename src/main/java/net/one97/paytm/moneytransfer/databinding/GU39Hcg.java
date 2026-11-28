package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg implements qxqs40.MY3jR {
    public final Button bBHqyf;
    public final TextView ca3iT;
    public final FragmentContainerView dNE3s;
    public final ImageView fdmP9GD;
    public final View gmzPK;
    public final Barrier i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final FrameLayout vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final Button zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public GU39Hcg(ConstraintLayout constraintLayout, ImageView imageView, View view, Button button, ConstraintLayout constraintLayout2, ImageView imageView2, FrameLayout frameLayout, TextView textView, FragmentContainerView fragmentContainerView, Barrier barrier, ConstraintLayout constraintLayout3, TextView textView2, Button button2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = view;
        this.zYD7SXW6 = button;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = imageView2;
        this.vskcqLTQ = frameLayout;
        this.pz7TsV = textView;
        this.dNE3s = fragmentContainerView;
        this.i2VlO = barrier;
        this.zigsCJW = constraintLayout3;
        this.ca3iT = textView2;
        this.bBHqyf = button2;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.backButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.moneytransfer.O5Z56VT6.btmSheetBg))) != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.doneBtn;
            Button button = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (button != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.paytmLogoIv;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.postpayment_container;
                    FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (frameLayout != null) {
                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.shareTv;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.silent_deb_container;
                            FragmentContainerView fragmentContainerView = (FragmentContainerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (fragmentContainerView != null) {
                                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.toolbarBarrier;
                                Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (barrier != null) {
                                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.topBarPostTxn;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (constraintLayout2 != null) {
                                        i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_help_p;
                                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView2 != null) {
                                            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.tv_launch_pps;
                                            Button button2 = (Button) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (button2 != null) {
                                                return new GU39Hcg(constraintLayout, imageView, viewEszJ2B0a, button, constraintLayout, imageView2, frameLayout, textView, fragmentContainerView, barrier, constraintLayout2, textView2, button2);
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

    public static GU39Hcg zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.layout_mt_post_payment, viewGroup, false);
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
