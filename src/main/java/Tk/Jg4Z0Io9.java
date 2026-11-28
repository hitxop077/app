package Tk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import hby71.NwCF.cGjUweLtXwkulA;
import net.one97.paytm.postpaymentsdk.util.LottiePlayer;
import net.one97.paytm.postpaymentsdk.view.custom.PostPaymentShimmerTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Jg4Z0Io9 implements qxqs40.MY3jR {
    public final PostPaymentShimmerTextView bBHqyf;
    public final LottiePlayer cOkM2;
    public final LinearLayoutCompat ca3iT;
    public final LottiePlayer dNE3s;
    public final ImageView fdmP9GD;
    public final TextView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final Guideline pz7TsV;
    public final ConstraintLayout sRtu3PUY;
    public final ConstraintLayout vo5p9AUA;
    public final ConstraintLayout vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final TextView xnFvJEz;
    public final TextView zYD7SXW6;
    public final ImageView zigsCJW;

    public Jg4Z0Io9(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, ConstraintLayout constraintLayout3, ImageView imageView, ConstraintLayout constraintLayout4, Guideline guideline, LottiePlayer lottiePlayer, TextView textView3, ImageView imageView2, LinearLayoutCompat linearLayoutCompat, PostPaymentShimmerTextView postPaymentShimmerTextView, TextView textView4, LottiePlayer lottiePlayer2, ConstraintLayout constraintLayout5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = textView;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = constraintLayout3;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = constraintLayout4;
        this.pz7TsV = guideline;
        this.dNE3s = lottiePlayer;
        this.i2VlO = textView3;
        this.zigsCJW = imageView2;
        this.ca3iT = linearLayoutCompat;
        this.bBHqyf = postPaymentShimmerTextView;
        this.xnFvJEz = textView4;
        this.cOkM2 = lottiePlayer2;
        this.sRtu3PUY = constraintLayout5;
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        int i10 = Sk.N1vNRFSd.amount_lyt;
        ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = Sk.N1vNRFSd.msg_first;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = Sk.N1vNRFSd.msg_sec;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = Sk.N1vNRFSd.payeeDetails_1;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout2 != null) {
                        i10 = Sk.N1vNRFSd.paytmLogoIv_1;
                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (imageView != null) {
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                            i10 = Sk.N1vNRFSd.process_guideline;
                            Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (guideline != null) {
                                i10 = Sk.N1vNRFSd.process_lottieView;
                                LottiePlayer lottiePlayer = (LottiePlayer) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (lottiePlayer != null) {
                                    i10 = Sk.N1vNRFSd.processing_amt_tv;
                                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView3 != null) {
                                        i10 = Sk.N1vNRFSd.processing_backButton;
                                        ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView2 != null) {
                                            i10 = Sk.N1vNRFSd.receiverNameLayout_1;
                                            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (linearLayoutCompat != null) {
                                                i10 = Sk.N1vNRFSd.receiverNameTv_1;
                                                PostPaymentShimmerTextView postPaymentShimmerTextView = (PostPaymentShimmerTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (postPaymentShimmerTextView != null) {
                                                    i10 = Sk.N1vNRFSd.rupee_prefix_tv;
                                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView4 != null) {
                                                        i10 = Sk.N1vNRFSd.success_lottieView;
                                                        LottiePlayer lottiePlayer2 = (LottiePlayer) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (lottiePlayer2 != null) {
                                                            i10 = Sk.N1vNRFSd.toolbarPostTxn_1;
                                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (constraintLayout4 != null) {
                                                                return new Jg4Z0Io9(constraintLayout3, constraintLayout, textView, textView2, constraintLayout2, imageView, constraintLayout3, guideline, lottiePlayer, textView3, imageView2, linearLayoutCompat, postPaymentShimmerTextView, textView4, lottiePlayer2, constraintLayout4);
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
        throw new NullPointerException(cGjUweLtXwkulA.VAubmIvNvaDL.concat(view.getResources().getResourceName(i10)));
    }
}
