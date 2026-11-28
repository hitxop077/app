package Tk;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH implements qxqs40.MY3jR {
    public final ImageView ca3iT;
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final GU39Hcg gmzPK;
    public final ConstraintLayout i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public JQAVH(ConstraintLayout constraintLayout, ImageView imageView, GU39Hcg gU39Hcg, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = gU39Hcg;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = textView5;
        this.dNE3s = textView6;
        this.i2VlO = constraintLayout2;
        this.zigsCJW = constraintLayout3;
        this.ca3iT = imageView2;
    }

    public static JQAVH eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = Sk.N1vNRFSd.back_arrow;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.lite_bottomlogos))) != null) {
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
                        i10 = Sk.N1vNRFSd.payment_status_title;
                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null) {
                            i10 = Sk.N1vNRFSd.payment_time;
                            TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView5 != null) {
                                i10 = Sk.N1vNRFSd.receiver_name;
                                TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView6 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                    i10 = Sk.N1vNRFSd.toolbar;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (constraintLayout2 != null) {
                                        i10 = Sk.N1vNRFSd.upi_lite_logo;
                                        ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView2 != null) {
                                            return new JQAVH(constraintLayout, imageView, gU39HcgEszJ2B0a, textView, textView2, textView3, textView4, textView5, textView6, constraintLayout, constraintLayout2, imageView2);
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
