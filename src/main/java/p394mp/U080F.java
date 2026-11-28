package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.pluginupi.common.utils.UpiPluginSwipeRevealLayout;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class U080F implements MY3jR {
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final UpiPluginSwipeRevealLayout ca3iT;
    public final View dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final Group i2VlO;
    public final UpiPluginSwipeRevealLayout njNibPNp;
    public final ConstraintLayout pz7TsV;
    public final View vo5p9AUA;
    public final LottieAnimationView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public U080F(UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout, View view, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, View view2, Group group, TextView textView3, UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout2, TextView textView4, TextView textView5, TextView textView6) {
        this.njNibPNp = upiPluginSwipeRevealLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = lottieAnimationView;
        this.pz7TsV = constraintLayout2;
        this.dNE3s = view2;
        this.i2VlO = group;
        this.zigsCJW = textView3;
        this.ca3iT = upiPluginSwipeRevealLayout2;
        this.bBHqyf = textView4;
        this.xnFvJEz = textView5;
        this.cOkM2 = textView6;
    }

    public static U080F eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.item_upi_plugin_default_creditcard_smart_transfer, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static U080F eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.background;
        View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 != null) {
            i10 = N1vNRFSd.bankInfoCL;
            ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = N1vNRFSd.bankLogoIV;
                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = N1vNRFSd.deleteTV;
                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = N1vNRFSd.pinNotSetTV;
                        TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = N1vNRFSd.progress;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                            if (lottieAnimationView != null) {
                                i10 = N1vNRFSd.rootCL;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                                if (constraintLayout2 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.seperator))) != null) {
                                    i10 = N1vNRFSd.setPINGroup;
                                    Group group = (Group) AAnYcst.eszJ2B0a(view, i10);
                                    if (group != null) {
                                        i10 = N1vNRFSd.setPinTV;
                                        TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView3 != null) {
                                            UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout = (UpiPluginSwipeRevealLayout) view;
                                            i10 = N1vNRFSd.tvCCHolderName;
                                            TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView4 != null) {
                                                i10 = N1vNRFSd.tvCCName;
                                                TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (textView5 != null) {
                                                    i10 = N1vNRFSd.tvCCNote;
                                                    TextView textView6 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView6 != null) {
                                                        return new U080F(upiPluginSwipeRevealLayout, viewEszJ2B0a2, constraintLayout, imageView, textView, textView2, lottieAnimationView, constraintLayout2, viewEszJ2B0a, group, textView3, upiPluginSwipeRevealLayout, textView4, textView5, textView6);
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
    public UpiPluginSwipeRevealLayout getRoot() {
        return this.njNibPNp;
    }
}
