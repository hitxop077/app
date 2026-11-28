package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b implements MY3jR {
    public final ImageView bBHqyf;
    public final TextView cOkM2;
    public final ScrollView ca3iT;
    public final LottieAnimationView dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ImageView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final TextView sRtu3PUY;
    public final ImageView vo5p9AUA;
    public final RelativeLayout vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final ImageView zYD7SXW6;
    public final TextView zigsCJW;

    public XbU7b(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView, TextView textView2, RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, ImageView imageView3, TextView textView3, ScrollView scrollView, ImageView imageView4, TextView textView4, TextView textView5, TextView textView6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = relativeLayout;
        this.pz7TsV = appCompatImageView;
        this.dNE3s = lottieAnimationView;
        this.i2VlO = imageView3;
        this.zigsCJW = textView3;
        this.ca3iT = scrollView;
        this.bBHqyf = imageView4;
        this.xnFvJEz = textView4;
        this.cOkM2 = textView5;
        this.sRtu3PUY = textView6;
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = N1vNRFSd.back;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.cardView;
            ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = N1vNRFSd.checkBalanceImage;
                ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = N1vNRFSd.checkBalanceMessage;
                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = N1vNRFSd.linkAccount;
                        TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = N1vNRFSd.loader_container;
                            RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                            if (relativeLayout != null) {
                                i10 = N1vNRFSd.logoUpiPowered;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView != null) {
                                    i10 = N1vNRFSd.progress_loader;
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                    if (lottieAnimationView != null) {
                                        i10 = N1vNRFSd.scanImage;
                                        ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView3 != null) {
                                            i10 = N1vNRFSd.scanMessage;
                                            TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView3 != null) {
                                                i10 = N1vNRFSd.scrollView;
                                                ScrollView scrollView = (ScrollView) AAnYcst.eszJ2B0a(view, i10);
                                                if (scrollView != null) {
                                                    i10 = N1vNRFSd.sendMoneyImage;
                                                    ImageView imageView4 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (imageView4 != null) {
                                                        i10 = N1vNRFSd.sendMoneyMessage;
                                                        TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView4 != null) {
                                                            i10 = N1vNRFSd.skip;
                                                            TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView5 != null) {
                                                                i10 = N1vNRFSd.title;
                                                                TextView textView6 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView6 != null) {
                                                                    return new XbU7b((ConstraintLayout) view, imageView, constraintLayout, imageView2, textView, textView2, relativeLayout, appCompatImageView, lottieAnimationView, imageView3, textView3, scrollView, imageView4, textView4, textView5, textView6);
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
