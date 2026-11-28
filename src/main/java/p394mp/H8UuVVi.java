package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class H8UuVVi implements MY3jR {
    public final TextView dNE3s;
    public final LinearLayout fdmP9GD;
    public final ImageView gmzPK;
    public final LinearLayout i2VlO;
    public final LinearLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView vo5p9AUA;
    public final LinearLayout vskcqLTQ;
    public final TextView xINpNt2d;
    public final RelativeLayout zYD7SXW6;
    public final Jg4Z0Io9 zigsCJW;

    public H8UuVVi(LinearLayout linearLayout, TextView textView, ImageView imageView, RelativeLayout relativeLayout, TextView textView2, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView3, TextView textView4, LinearLayout linearLayout4, Jg4Z0Io9 jg4Z0Io9) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = imageView;
        this.zYD7SXW6 = relativeLayout;
        this.xINpNt2d = textView2;
        this.fdmP9GD = linearLayout2;
        this.vskcqLTQ = linearLayout3;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
        this.i2VlO = linearLayout4;
        this.zigsCJW = jg4Z0Io9;
    }

    public static H8UuVVi eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.ifscBankAddress;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = N1vNRFSd.ifscBankIcon;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = N1vNRFSd.ifscBankIconContainer;
                RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout != null) {
                    i10 = N1vNRFSd.ifscCode;
                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        i10 = N1vNRFSd.ifscFoundContainer;
                        LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                        if (linearLayout != null) {
                            i10 = N1vNRFSd.ifscItemRow;
                            LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                            if (linearLayout2 != null) {
                                i10 = N1vNRFSd.ifscSearchHighlightText;
                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = N1vNRFSd.ifscTitle;
                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = N1vNRFSd.llIfscItemRow;
                                        LinearLayout linearLayout3 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                                        if (linearLayout3 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.simmerIfsc))) != null) {
                                            return new H8UuVVi((LinearLayout) view, textView, imageView, relativeLayout, textView2, linearLayout, linearLayout2, textView3, textView4, linearLayout3, Jg4Z0Io9.eszJ2B0a(viewEszJ2B0a));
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
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
