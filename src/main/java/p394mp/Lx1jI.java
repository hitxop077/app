package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Lx1jI implements MY3jR {
    public final View bBHqyf;
    public final TextView ca3iT;
    public final ConstraintLayout dNE3s;
    public final ImageView fdmP9GD;
    public final ImageView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final ImageView zigsCJW;

    public Lx1jI(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView3, TextView textView2, ImageView imageView4, ConstraintLayout constraintLayout3, TextView textView3, ImageView imageView5, TextView textView4, View view, TextView textView5) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = imageView2;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = textView;
        this.fdmP9GD = imageView3;
        this.vskcqLTQ = textView2;
        this.pz7TsV = imageView4;
        this.dNE3s = constraintLayout3;
        this.i2VlO = textView3;
        this.zigsCJW = imageView5;
        this.ca3iT = textView4;
        this.bBHqyf = view;
        this.xnFvJEz = textView5;
    }

    public static Lx1jI eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.cross;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.loginArrow;
            ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = N1vNRFSd.loginContainer;
                ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                if (constraintLayout != null) {
                    i10 = N1vNRFSd.loginDescription;
                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = N1vNRFSd.loginImage;
                        ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (imageView3 != null) {
                            i10 = N1vNRFSd.loginTitle;
                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = N1vNRFSd.replaceArrow;
                                ImageView imageView4 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (imageView4 != null) {
                                    i10 = N1vNRFSd.replaceContainer;
                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                                    if (constraintLayout2 != null) {
                                        i10 = N1vNRFSd.replaceDescription;
                                        TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView3 != null) {
                                            i10 = N1vNRFSd.replaceImage;
                                            ImageView imageView5 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                            if (imageView5 != null) {
                                                i10 = N1vNRFSd.replaceTitle;
                                                TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (textView4 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.separator))) != null) {
                                                    i10 = N1vNRFSd.title;
                                                    TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView5 != null) {
                                                        return new Lx1jI((ConstraintLayout) view, imageView, imageView2, constraintLayout, textView, imageView3, textView2, imageView4, constraintLayout2, textView3, imageView5, textView4, viewEszJ2B0a, textView5);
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
