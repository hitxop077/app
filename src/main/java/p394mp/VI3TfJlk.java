package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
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
public final class VI3TfJlk implements MY3jR {
    public final View bBHqyf;
    public final TextView cOkM2;
    public final ConstraintLayout ca3iT;
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final TextView i2VlO;
    public final UpiPluginSwipeRevealLayout njNibPNp;
    public final AppCompatRadioButton pz7TsV;
    public final UpiPluginSwipeRevealLayout sRtu3PUY;
    public final View vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final Group xnFvJEz;
    public final ImageView zYD7SXW6;
    public final LottieAnimationView zigsCJW;

    public VI3TfJlk(UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout, View view, ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, AppCompatRadioButton appCompatRadioButton, TextView textView4, TextView textView5, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout2, View view2, Group group, TextView textView6, UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout2) {
        this.njNibPNp = upiPluginSwipeRevealLayout;
        this.vo5p9AUA = view;
        this.gmzPK = constraintLayout;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = textView3;
        this.pz7TsV = appCompatRadioButton;
        this.dNE3s = textView4;
        this.i2VlO = textView5;
        this.zigsCJW = lottieAnimationView;
        this.ca3iT = constraintLayout2;
        this.bBHqyf = view2;
        this.xnFvJEz = group;
        this.cOkM2 = textView6;
        this.sRtu3PUY = upiPluginSwipeRevealLayout2;
    }

    public static VI3TfJlk eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.item_upi_plugin_defaultbank, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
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
                    i10 = N1vNRFSd.bankNameTV;
                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = N1vNRFSd.bankVerifiedNameTV;
                        TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = N1vNRFSd.defaultBankAccountTV;
                            TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView3 != null) {
                                i10 = N1vNRFSd.defaultBankRB;
                                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatRadioButton != null) {
                                    i10 = N1vNRFSd.deleteTV;
                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = N1vNRFSd.pinNotSetTV;
                                        TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView5 != null) {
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
                                                        TextView textView6 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView6 != null) {
                                                            UpiPluginSwipeRevealLayout upiPluginSwipeRevealLayout = (UpiPluginSwipeRevealLayout) view;
                                                            return new VI3TfJlk(upiPluginSwipeRevealLayout, viewEszJ2B0a2, constraintLayout, imageView, textView, textView2, textView3, appCompatRadioButton, textView4, textView5, lottieAnimationView, constraintLayout2, viewEszJ2B0a, group, textView6, upiPluginSwipeRevealLayout);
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
    public UpiPluginSwipeRevealLayout getRoot() {
        return this.njNibPNp;
    }
}
