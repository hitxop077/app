package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.postpaymentsdk.share.view.PostPaymentShareView;
import net.one97.paytm.postpaymentsdk.share.view.PostPaymentShareViewV2;
import net.one97.paytm.postpaymentsdk.util.LottiePlayer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final ConstraintLayout aunfN;
    public final ImageView bBHqyf;
    public final TextView c7YX1WU9;
    public final FrameLayout cOkM2;
    public final LottiePlayer ca3iT;
    public final Guideline dNE3s;
    public final TextView egwiL;
    public final LottiePlayer fdmP9GD;
    public final RecyclerView gmzPK;
    public final TextView gzG2nSGx;
    public final Jg4Z0Io9 hPPIn;
    public final FrameLayout i2VlO;
    public final View jac3rpKK;
    public final PostPaymentShareView kEFka3;
    public final ImageView lw3QOa;
    public final LottieAnimationView lxTJQA;
    public final PostPaymentShareViewV2 nhkrxQ;
    public final FrameLayout njNibPNp;
    public final ImageView pz7TsV;
    public final FrameLayout qLTwSRg;
    public final ConstraintLayout sRtu3PUY;
    public final JQAVH tEbMphw;
    public final ConstraintLayout unpHX;
    public final ImageView vo5p9AUA;
    public final View vskcqLTQ;
    public final VI3TfJlk vzUOf;
    public final GU39Hcg xINpNt2d;
    public final View xnFvJEz;
    public final FrameLayout ytgMq;
    public final RkdvoZ zYD7SXW6;
    public final View zigsCJW;

    public MY3jR(FrameLayout frameLayout, ImageView imageView, RecyclerView recyclerView, RkdvoZ rkdvoZ, GU39Hcg gU39Hcg, LottiePlayer lottiePlayer, View view, ImageView imageView2, Guideline guideline, FrameLayout frameLayout2, View view2, LottiePlayer lottiePlayer2, ImageView imageView3, View view3, FrameLayout frameLayout3, ConstraintLayout constraintLayout, FrameLayout frameLayout4, ImageView imageView4, FrameLayout frameLayout5, PostPaymentShareView postPaymentShareView, PostPaymentShareViewV2 postPaymentShareViewV2, TextView textView, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView, TextView textView2, ConstraintLayout constraintLayout3, View view4, TextView textView3, Jg4Z0Io9 jg4Z0Io9, JQAVH jqavh, VI3TfJlk vI3TfJlk) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = rkdvoZ;
        this.xINpNt2d = gU39Hcg;
        this.fdmP9GD = lottiePlayer;
        this.vskcqLTQ = view;
        this.pz7TsV = imageView2;
        this.dNE3s = guideline;
        this.i2VlO = frameLayout2;
        this.zigsCJW = view2;
        this.ca3iT = lottiePlayer2;
        this.bBHqyf = imageView3;
        this.xnFvJEz = view3;
        this.cOkM2 = frameLayout3;
        this.sRtu3PUY = constraintLayout;
        this.ytgMq = frameLayout4;
        this.lw3QOa = imageView4;
        this.qLTwSRg = frameLayout5;
        this.kEFka3 = postPaymentShareView;
        this.nhkrxQ = postPaymentShareViewV2;
        this.gzG2nSGx = textView;
        this.aunfN = constraintLayout2;
        this.lxTJQA = lottieAnimationView;
        this.c7YX1WU9 = textView2;
        this.unpHX = constraintLayout3;
        this.jac3rpKK = view4;
        this.egwiL = textView3;
        this.hPPIn = jg4Z0Io9;
        this.tEbMphw = jqavh;
        this.vzUOf = vI3TfJlk;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.content_post_transaction, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static MY3jR eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        View viewEszJ2B0a4;
        View viewEszJ2B0a5;
        View viewEszJ2B0a6;
        int i10 = Sk.N1vNRFSd.backButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = Sk.N1vNRFSd.bannerRv;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.bottomLines_toolbar))) != null) {
                RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a);
                i10 = Sk.N1vNRFSd.bottom_logos;
                View viewEszJ2B0a7 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a7 != null) {
                    GU39Hcg gU39HcgEszJ2B0a = GU39Hcg.eszJ2B0a(viewEszJ2B0a7);
                    i10 = Sk.N1vNRFSd.bottomthemeView;
                    LottiePlayer lottiePlayer = (LottiePlayer) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (lottiePlayer != null && (viewEszJ2B0a2 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.contentScrollFadeOverlay))) != null) {
                        i10 = Sk.N1vNRFSd.downArrowImgView;
                        ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null) {
                            i10 = Sk.N1vNRFSd.guideline;
                            Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (guideline != null) {
                                i10 = Sk.N1vNRFSd.ll_sf_floating_nav_bottom_layout;
                                FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (frameLayout != null && (viewEszJ2B0a3 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.lottieBg))) != null) {
                                    i10 = Sk.N1vNRFSd.lottieView;
                                    LottiePlayer lottiePlayer2 = (LottiePlayer) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (lottiePlayer2 != null) {
                                        i10 = Sk.N1vNRFSd.menuButton;
                                        ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView3 != null && (viewEszJ2B0a4 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.navBarBackground))) != null) {
                                            i10 = Sk.N1vNRFSd.navigationBarChildV1;
                                            FrameLayout frameLayout2 = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (frameLayout2 != null) {
                                                i10 = Sk.N1vNRFSd.parentContainer;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (constraintLayout != null) {
                                                    FrameLayout frameLayout3 = (FrameLayout) view;
                                                    i10 = Sk.N1vNRFSd.paytmLogoIv;
                                                    ImageView imageView4 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (imageView4 != null) {
                                                        i10 = Sk.N1vNRFSd.rv_framelayout;
                                                        FrameLayout frameLayout4 = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (frameLayout4 != null) {
                                                            i10 = Sk.N1vNRFSd.shareView;
                                                            PostPaymentShareView postPaymentShareView = (PostPaymentShareView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (postPaymentShareView != null) {
                                                                i10 = Sk.N1vNRFSd.shareViewV2;
                                                                PostPaymentShareViewV2 postPaymentShareViewV2 = (PostPaymentShareViewV2) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (postPaymentShareViewV2 != null) {
                                                                    i10 = Sk.N1vNRFSd.stickyAmountLabel;
                                                                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView != null) {
                                                                        i10 = Sk.N1vNRFSd.stickyElementsContainer;
                                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (constraintLayout2 != null) {
                                                                            i10 = Sk.N1vNRFSd.stickyImgView;
                                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (lottieAnimationView != null) {
                                                                                i10 = Sk.N1vNRFSd.stickyNameLabel;
                                                                                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                if (textView2 != null) {
                                                                                    i10 = Sk.N1vNRFSd.toolbarPostTxn;
                                                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (constraintLayout3 != null && (viewEszJ2B0a5 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.toolbarScrollScrim))) != null) {
                                                                                        i10 = Sk.N1vNRFSd.tv_help_p;
                                                                                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                        if (textView3 != null && (viewEszJ2B0a6 = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.upi_liteProcess))) != null) {
                                                                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a = Jg4Z0Io9.eszJ2B0a(viewEszJ2B0a6);
                                                                                            i10 = Sk.N1vNRFSd.upi_liteRiveProcess;
                                                                                            View viewEszJ2B0a8 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                            if (viewEszJ2B0a8 != null) {
                                                                                                JQAVH jqavhEszJ2B0a = JQAVH.eszJ2B0a(viewEszJ2B0a8);
                                                                                                i10 = Sk.N1vNRFSd.upi_RiveProcess;
                                                                                                View viewEszJ2B0a9 = qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                                if (viewEszJ2B0a9 != null) {
                                                                                                    return new MY3jR(frameLayout3, imageView, recyclerView, rkdvoZEszJ2B0a, gU39HcgEszJ2B0a, lottiePlayer, viewEszJ2B0a2, imageView2, guideline, frameLayout, viewEszJ2B0a3, lottiePlayer2, imageView3, viewEszJ2B0a4, frameLayout2, constraintLayout, frameLayout3, imageView4, frameLayout4, postPaymentShareView, postPaymentShareViewV2, textView, constraintLayout2, lottieAnimationView, textView2, constraintLayout3, viewEszJ2B0a5, textView3, jg4Z0Io9EszJ2B0a, jqavhEszJ2B0a, VI3TfJlk.eszJ2B0a(viewEszJ2B0a9));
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
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
