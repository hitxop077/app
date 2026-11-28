package Tk;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b implements qxqs40.MY3jR {
    public final View fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final Guideline vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final TextView xINpNt2d;
    public final LinearLayout zYD7SXW6;

    public XbU7b(ConstraintLayout constraintLayout, Guideline guideline, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, View view, ImageView imageView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = guideline;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = linearLayout;
        this.xINpNt2d = textView;
        this.fdmP9GD = view;
        this.vskcqLTQ = imageView;
        this.pz7TsV = textView2;
    }

    public static XbU7b eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = Sk.N1vNRFSd.bottomGl;
        Guideline guideline = (Guideline) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = Sk.N1vNRFSd.ctasLl;
            LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = Sk.N1vNRFSd.descTv;
                TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = Sk.N1vNRFSd.progressLine))) != null) {
                    i10 = Sk.N1vNRFSd.statusIv;
                    ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = Sk.N1vNRFSd.titleTv;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            return new XbU7b(constraintLayout, guideline, constraintLayout, linearLayout, textView, viewEszJ2B0a, imageView, textView2);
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
