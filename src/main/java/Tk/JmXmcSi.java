package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.postpaymentsdk.share.view.DottedDividerTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JmXmcSi implements qxqs40.MY3jR {
    public final DottedDividerTextView aunfN;
    public final TextView bBHqyf;
    public final ImageView cOkM2;
    public final ConstraintLayout ca3iT;
    public final ConstraintLayout dNE3s;
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final TextView gzG2nSGx;
    public final TextView i2VlO;
    public final TextView kEFka3;
    public final TextView lw3QOa;
    public final ImageView lxTJQA;
    public final ConstraintLayout nhkrxQ;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout pz7TsV;
    public final ImageView qLTwSRg;
    public final TextView sRtu3PUY;
    public final TextView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final Barrier xINpNt2d;
    public final ImageView xnFvJEz;
    public final ConstraintLayout ytgMq;
    public final TextView zYD7SXW6;
    public final ImageView zigsCJW;

    public JmXmcSi(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, Barrier barrier, TextView textView3, TextView textView4, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView5, ImageView imageView, ConstraintLayout constraintLayout5, TextView textView6, ImageView imageView2, ImageView imageView3, TextView textView7, ConstraintLayout constraintLayout6, TextView textView8, ImageView imageView4, TextView textView9, ConstraintLayout constraintLayout7, TextView textView10, DottedDividerTextView dottedDividerTextView, ImageView imageView5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = barrier;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = constraintLayout3;
        this.dNE3s = constraintLayout4;
        this.i2VlO = textView5;
        this.zigsCJW = imageView;
        this.ca3iT = constraintLayout5;
        this.bBHqyf = textView6;
        this.xnFvJEz = imageView2;
        this.cOkM2 = imageView3;
        this.sRtu3PUY = textView7;
        this.ytgMq = constraintLayout6;
        this.lw3QOa = textView8;
        this.qLTwSRg = imageView4;
        this.kEFka3 = textView9;
        this.nhkrxQ = constraintLayout7;
        this.gzG2nSGx = textView10;
        this.aunfN = dottedDividerTextView;
        this.lxTJQA = imageView5;
    }

    public static JmXmcSi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_success_share_v2, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = Sk.N1vNRFSd.amountInWordsFirstLineTv;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = Sk.N1vNRFSd.amountLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = Sk.N1vNRFSd.amountTv;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = Sk.N1vNRFSd.belowAmountAndNotesBarrier;
                    Barrier barrier = (Barrier) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (barrier != null) {
                        i10 = Sk.N1vNRFSd.dateTimeTv;
                        TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView3 != null) {
                            i10 = Sk.N1vNRFSd.fromSenderLabel;
                            TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView4 != null) {
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                                i10 = Sk.N1vNRFSd.layoutItems;
                                ConstraintLayout constraintLayout3 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (constraintLayout3 != null) {
                                    i10 = Sk.N1vNRFSd.notesTv;
                                    TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView5 != null) {
                                        i10 = Sk.N1vNRFSd.paidSuccessfullyIconIv;
                                        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView != null) {
                                            i10 = Sk.N1vNRFSd.paidSuccessfullyLayout;
                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (constraintLayout4 != null) {
                                                i10 = Sk.N1vNRFSd.paidSuccessfullyTv;
                                                TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (textView6 != null) {
                                                    i10 = Sk.N1vNRFSd.paytmLogoIv;
                                                    ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (imageView2 != null) {
                                                        i10 = Sk.N1vNRFSd.receiverBankIcon;
                                                        ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (imageView3 != null) {
                                                            i10 = Sk.N1vNRFSd.receiverInstrumentDesTv;
                                                            TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView7 != null) {
                                                                i10 = Sk.N1vNRFSd.receiverInstrumentLayout;
                                                                ConstraintLayout constraintLayout5 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (constraintLayout5 != null) {
                                                                    i10 = Sk.N1vNRFSd.receiverName;
                                                                    TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView8 != null) {
                                                                        i10 = Sk.N1vNRFSd.senderBankIcon;
                                                                        ImageView imageView4 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (imageView4 != null) {
                                                                            i10 = Sk.N1vNRFSd.senderInstrumentDesTv;
                                                                            TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (textView9 != null) {
                                                                                i10 = Sk.N1vNRFSd.senderInstrumentLayout;
                                                                                ConstraintLayout constraintLayout6 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                if (constraintLayout6 != null) {
                                                                                    i10 = Sk.N1vNRFSd.shareReceiptAmountRupeeTv;
                                                                                    TextView textView10 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                    if (textView10 != null) {
                                                                                        i10 = Sk.N1vNRFSd.shareReceiptFromLabel;
                                                                                        DottedDividerTextView dottedDividerTextView = (DottedDividerTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                        if (dottedDividerTextView != null) {
                                                                                            i10 = Sk.N1vNRFSd.txtPoweredBylogo;
                                                                                            ImageView imageView5 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                                            if (imageView5 != null) {
                                                                                                return new JmXmcSi(constraintLayout2, textView, constraintLayout, textView2, barrier, textView3, textView4, constraintLayout2, constraintLayout3, textView5, imageView, constraintLayout4, textView6, imageView2, imageView3, textView7, constraintLayout5, textView8, imageView4, textView9, constraintLayout6, textView10, dottedDividerTextView, imageView5);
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
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
