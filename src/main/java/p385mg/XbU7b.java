package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import net.one97.paytm.oauth.view.ProgressViewButton;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b implements MY3jR {
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final ImageView fdmP9GD;
    public final Guideline gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final Guideline pz7TsV;
    public final ConstraintLayout vo5p9AUA;
    public final Guideline vskcqLTQ;
    public final Guideline xINpNt2d;
    public final ProgressViewButton zYD7SXW6;
    public final TextView zigsCJW;

    public XbU7b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Guideline guideline, ProgressViewButton progressViewButton, Guideline guideline2, ImageView imageView, Guideline guideline3, Guideline guideline4, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = guideline;
        this.zYD7SXW6 = progressViewButton;
        this.xINpNt2d = guideline2;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = guideline3;
        this.pz7TsV = guideline4;
        this.dNE3s = textView;
        this.i2VlO = textView2;
        this.zigsCJW = textView3;
        this.ca3iT = textView4;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.fragment_app_lock, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XbU7b eszJ2B0a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = VI3TfJlk.bottomGuide;
        Guideline guideline = (Guideline) AAnYcst.eszJ2B0a(view, i10);
        if (guideline != null) {
            i10 = VI3TfJlk.btnActivate;
            ProgressViewButton progressViewButton = (ProgressViewButton) AAnYcst.eszJ2B0a(view, i10);
            if (progressViewButton != null) {
                i10 = VI3TfJlk.endGuide;
                Guideline guideline2 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                if (guideline2 != null) {
                    i10 = VI3TfJlk.iv_phone_icon;
                    ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = VI3TfJlk.startGuide;
                        Guideline guideline3 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                        if (guideline3 != null) {
                            i10 = VI3TfJlk.topGuide;
                            Guideline guideline4 = (Guideline) AAnYcst.eszJ2B0a(view, i10);
                            if (guideline4 != null) {
                                i10 = VI3TfJlk.tv_description1;
                                TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView != null) {
                                    i10 = VI3TfJlk.tv_header;
                                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView2 != null) {
                                        i10 = VI3TfJlk.tvReadMore;
                                        TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView3 != null) {
                                            i10 = VI3TfJlk.tvSkip;
                                            TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView4 != null) {
                                                return new XbU7b(constraintLayout, constraintLayout, guideline, progressViewButton, guideline2, imageView, guideline3, guideline4, textView, textView2, textView3, textView4);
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
