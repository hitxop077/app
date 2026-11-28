package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmbank.contactDiscovery.p2pwrapper.CircularImageViewWrapper;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MNBnd implements MY3jR {
    public final AppCompatTextView bBHqyf;
    public final RelativeLayout cOkM2;
    public final AppCompatTextView ca3iT;
    public final LinearLayout dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final AppCompatTextView gmzPK;
    public final ImageView i2VlO;
    public final View kEFka3;
    public final TextView lw3QOa;
    public final RelativeLayout njNibPNp;
    public final LinearLayout pz7TsV;
    public final AppCompatTextView qLTwSRg;
    public final RelativeLayout sRtu3PUY;
    public final ConstraintLayout vo5p9AUA;
    public final AppCompatImageView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final CircularImageViewWrapper xnFvJEz;
    public final AppCompatTextView ytgMq;
    public final RelativeLayout zYD7SXW6;
    public final RelativeLayout zigsCJW;

    public MNBnd(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, RelativeLayout relativeLayout2, ImageView imageView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView2, RelativeLayout relativeLayout3, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, CircularImageViewWrapper circularImageViewWrapper, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, AppCompatTextView appCompatTextView4, TextView textView, AppCompatTextView appCompatTextView5, View view) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = constraintLayout;
        this.gmzPK = appCompatTextView;
        this.zYD7SXW6 = relativeLayout2;
        this.xINpNt2d = imageView;
        this.fdmP9GD = appCompatImageView;
        this.vskcqLTQ = appCompatImageView2;
        this.pz7TsV = linearLayout;
        this.dNE3s = linearLayout2;
        this.i2VlO = imageView2;
        this.zigsCJW = relativeLayout3;
        this.ca3iT = appCompatTextView2;
        this.bBHqyf = appCompatTextView3;
        this.xnFvJEz = circularImageViewWrapper;
        this.cOkM2 = relativeLayout4;
        this.sRtu3PUY = relativeLayout5;
        this.ytgMq = appCompatTextView4;
        this.lw3QOa = textView;
        this.qLTwSRg = appCompatTextView5;
        this.kEFka3 = view;
    }

    public static MNBnd aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.contact_list_row, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eLbhX59K(viewInflate);
    }

    public static MNBnd eLbhX59K(View view) {
        View viewEszJ2B0a;
        int i10 = QLaNltKD.cl_cta;
        ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null) {
            i10 = QLaNltKD.contact_item_initials;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView != null) {
                i10 = QLaNltKD.contact_item_logo_rl;
                RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout != null) {
                    i10 = QLaNltKD.group_tag_line;
                    ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = QLaNltKD.img_bank_logo;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = QLaNltKD.img_bank_logo_left;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView2 != null) {
                                i10 = QLaNltKD.img_container;
                                LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                                if (linearLayout != null) {
                                    i10 = QLaNltKD.info_layout;
                                    LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                                    if (linearLayout2 != null) {
                                        i10 = QLaNltKD.iv_rupee_tag;
                                        ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                                        if (imageView2 != null) {
                                            i10 = QLaNltKD.layer_contact_list_backgrnd;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                                            if (relativeLayout2 != null) {
                                                i10 = QLaNltKD.layer_contact_name;
                                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                if (appCompatTextView2 != null) {
                                                    i10 = QLaNltKD.layer_contact_number;
                                                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                    if (appCompatTextView3 != null) {
                                                        i10 = QLaNltKD.p2p_img_profile;
                                                        CircularImageViewWrapper circularImageViewWrapper = (CircularImageViewWrapper) AAnYcst.eszJ2B0a(view, i10);
                                                        if (circularImageViewWrapper != null) {
                                                            RelativeLayout relativeLayout3 = (RelativeLayout) view;
                                                            i10 = QLaNltKD.rlSubtitle;
                                                            RelativeLayout relativeLayout4 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                                                            if (relativeLayout4 != null) {
                                                                i10 = QLaNltKD.tvInvite;
                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                                if (appCompatTextView4 != null) {
                                                                    i10 = QLaNltKD.tv_last_txn;
                                                                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView != null) {
                                                                        i10 = QLaNltKD.tv_new_icon;
                                                                        AppCompatTextView appCompatTextView5 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                                                                        if (appCompatTextView5 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.viewBottomDivider))) != null) {
                                                                            return new MNBnd(relativeLayout3, constraintLayout, appCompatTextView, relativeLayout, imageView, appCompatImageView, appCompatImageView2, linearLayout, linearLayout2, imageView2, relativeLayout2, appCompatTextView2, appCompatTextView3, circularImageViewWrapper, relativeLayout3, relativeLayout4, appCompatTextView4, textView, appCompatTextView5, viewEszJ2B0a);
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
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
