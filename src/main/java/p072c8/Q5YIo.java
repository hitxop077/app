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
public final class Q5YIo implements MY3jR {
    public final TextView bBHqyf;
    public final TextView cOkM2;
    public final TextView ca3iT;
    public final ImageView dNE3s;
    public final ImageView fdmP9GD;
    public final PBAlphaNumericSearchView gmzPK;
    public final ImageView i2VlO;
    public final ConstraintLayout njNibPNp;
    public final ImageView pz7TsV;
    public final TextView sRtu3PUY;
    public final TextView vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final AppCompatImageView xINpNt2d;
    public final TextView xnFvJEz;
    public final ConstraintLayout zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public Q5YIo(ConstraintLayout constraintLayout, TextView textView, PBAlphaNumericSearchView pBAlphaNumericSearchView, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout3, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = pBAlphaNumericSearchView;
        this.zYD7SXW6 = constraintLayout2;
        this.xINpNt2d = appCompatImageView;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = imageView2;
        this.pz7TsV = imageView3;
        this.dNE3s = imageView4;
        this.i2VlO = imageView5;
        this.zigsCJW = constraintLayout3;
        this.ca3iT = textView2;
        this.bBHqyf = textView3;
        this.xnFvJEz = textView4;
        this.cOkM2 = textView5;
        this.sRtu3PUY = textView6;
    }

    public static Q5YIo aXYSYCVY(View view) {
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
                        i10 = QLaNltKD.iv_back_image;
                        ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (imageView2 != null) {
                            i10 = QLaNltKD.iv_blankImage;
                            ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (imageView3 != null) {
                                i10 = QLaNltKD.iv_contact_image;
                                ImageView imageView4 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (imageView4 != null) {
                                    i10 = QLaNltKD.ivPayImage;
                                    ImageView imageView5 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                    if (imageView5 != null) {
                                        i10 = QLaNltKD.lay_header;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                                        if (constraintLayout2 != null) {
                                            i10 = QLaNltKD.tv_errorMsg;
                                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView2 != null) {
                                                i10 = QLaNltKD.tvHeaderTop;
                                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (textView3 != null) {
                                                    i10 = QLaNltKD.tvHelp;
                                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (textView4 != null) {
                                                        i10 = QLaNltKD.tvSetting;
                                                        TextView textView5 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView5 != null) {
                                                            i10 = QLaNltKD.tvSubHeaderTop;
                                                            TextView textView6 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView6 != null) {
                                                                return new Q5YIo(constraintLayout, textView, pBAlphaNumericSearchView, constraintLayout, appCompatImageView, imageView, imageView2, imageView3, imageView4, imageView5, constraintLayout2, textView2, textView3, textView4, textView5, textView6);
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
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
