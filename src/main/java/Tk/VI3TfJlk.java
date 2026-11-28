package Tk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import net.one97.paytm.postpaymentsdk.view.custom.PPSCountdownTimerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final ConstraintLayout bBHqyf;
    public final TextView cOkM2;
    public final PPSCountdownTimerView ca3iT;
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final Guideline gmzPK;
    public final TextView i2VlO;
    public final ImageView lw3QOa;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ConstraintLayout sRtu3PUY;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final ConstraintLayout ytgMq;
    public final GU39Hcg zYD7SXW6;
    public final TextView zigsCJW;

    public VI3TfJlk(ConstraintLayout constraintLayout, ImageView imageView, Guideline guideline, GU39Hcg gU39Hcg, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, PPSCountdownTimerView pPSCountdownTimerView, ConstraintLayout constraintLayout2, TextView textView8, TextView textView9, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ImageView imageView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = guideline;
        this.zYD7SXW6 = gU39Hcg;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = textView3;
        this.pz7TsV = textView4;
        this.dNE3s = textView5;
        this.i2VlO = textView6;
        this.zigsCJW = textView7;
        this.ca3iT = pPSCountdownTimerView;
        this.bBHqyf = constraintLayout2;
        this.xnFvJEz = textView8;
        this.cOkM2 = textView9;
        this.sRtu3PUY = constraintLayout3;
        this.ytgMq = constraintLayout4;
        this.lw3QOa = imageView2;
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = Sk.N1vNRFSd.back_arrow;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = Sk.N1vNRFSd.guideline_75;
            Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (guideline != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.lite_bottomlogos))) != null) {
                GU39Hcg gU39HcgEszJ2B0a = GU39Hcg.eszJ2B0a(viewEszJ2B0a);
                i10 = Sk.N1vNRFSd.msg_info;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = Sk.N1vNRFSd.payment_amount;
                    TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = Sk.N1vNRFSd.payment_amount_inr_equivalent;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = Sk.N1vNRFSd.payment_emi_chip;
                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null) {
                                i10 = Sk.N1vNRFSd.payment_status_title;
                                TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView5 != null) {
                                    i10 = Sk.N1vNRFSd.payment_time;
                                    TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView6 != null) {
                                        i10 = Sk.N1vNRFSd.payment_txn_status;
                                        TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (textView7 != null) {
                                            i10 = Sk.N1vNRFSd.pps_countdown_timer;
                                            PPSCountdownTimerView pPSCountdownTimerView = (PPSCountdownTimerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (pPSCountdownTimerView != null) {
                                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                                i10 = Sk.N1vNRFSd.receiver_name;
                                                TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView8 != null) {
                                                    i10 = Sk.N1vNRFSd.receiverPaymentDescTv;
                                                    TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView9 != null) {
                                                        i10 = Sk.N1vNRFSd.toolbar;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (constraintLayout2 != null) {
                                                            i10 = Sk.N1vNRFSd.upiInfoLayout;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (constraintLayout3 != null) {
                                                                i10 = Sk.N1vNRFSd.upi_lite_logo;
                                                                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (imageView2 != null) {
                                                                    return new VI3TfJlk(constraintLayout, imageView, guideline, gU39HcgEszJ2B0a, textView, textView2, textView3, textView4, textView5, textView6, textView7, pPSCountdownTimerView, constraintLayout, textView8, textView9, constraintLayout2, constraintLayout3, imageView2);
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
