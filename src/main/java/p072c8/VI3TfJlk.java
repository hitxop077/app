package p072c8;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VI3TfJlk implements MY3jR {
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final ImageView fdmP9GD;
    public final PBAlphaNumericSearchView gmzPK;
    public final TextView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final ConstraintLayout zYD7SXW6;
    public final TextView zigsCJW;

    public VI3TfJlk(ConstraintLayout constraintLayout, TextView textView, PBAlphaNumericSearchView pBAlphaNumericSearchView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, ImageView imageView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = pBAlphaNumericSearchView;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = appCompatImageView;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = imageView2;
        this.pz7TsV = textView2;
        this.dNE3s = textView3;
        this.i2VlO = textView4;
        this.zigsCJW = textView5;
        this.ca3iT = textView6;
    }

    public static VI3TfJlk aXYSYCVY(View view) {
        int i10 = QLaNltKD.errorMsgTv1;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = QLaNltKD.et_search;
            PBAlphaNumericSearchView pBAlphaNumericSearchView = (PBAlphaNumericSearchView) AAnYcst.eszJ2B0a(view, i10);
            if (pBAlphaNumericSearchView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = QLaNltKD.header_line;
                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                if (appCompatImageView != null) {
                    i10 = QLaNltKD.iv_back;
                    ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = QLaNltKD.iv_blankImage;
                        ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null) {
                            i10 = QLaNltKD.tv_errorMsg;
                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = QLaNltKD.tvHeader;
                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = QLaNltKD.tvHelp;
                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        i10 = QLaNltKD.tvSetting;
                                        TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView5 != null) {
                                            i10 = QLaNltKD.tvSubHeader;
                                            TextView textView6 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView6 != null) {
                                                return new VI3TfJlk(constraintLayout, textView, pBAlphaNumericSearchView, constraintLayout, appCompatImageView, imageView, imageView2, textView2, textView3, textView4, textView5, textView6);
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
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
