package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AXWzg4r implements qxqs40.MY3jR {
    public final Group bBHqyf;
    public final TextView cOkM2;
    public final Group ca3iT;
    public final AppCompatImageView dNE3s;
    public final TextView fdmP9GD;
    public final View gmzPK;
    public final AppCompatImageView i2VlO;
    public final Group kEFka3;
    public final TextView lw3QOa;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView pz7TsV;
    public final TextView qLTwSRg;
    public final TextView sRtu3PUY;
    public final RelativeLayout vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final RecyclerView xnFvJEz;
    public final TextView ytgMq;
    public final TextView zYD7SXW6;
    public final LottieAnimationView zigsCJW;

    public AXWzg4r(ConstraintLayout constraintLayout, RelativeLayout relativeLayout, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, LottieAnimationView lottieAnimationView, Group group, Group group2, RecyclerView recyclerView, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, Group group3) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = relativeLayout;
        this.gmzPK = view;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
        this.pz7TsV = appCompatImageView;
        this.dNE3s = appCompatImageView2;
        this.i2VlO = appCompatImageView3;
        this.zigsCJW = lottieAnimationView;
        this.ca3iT = group;
        this.bBHqyf = group2;
        this.xnFvJEz = recyclerView;
        this.cOkM2 = textView5;
        this.sRtu3PUY = textView6;
        this.ytgMq = textView7;
        this.lw3QOa = textView8;
        this.qLTwSRg = textView9;
        this.kEFka3 = group3;
    }

    public static AXWzg4r eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.bottom_sheet_upi_set_primary_bank, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AXWzg4r eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = net.one97.paytm.upi.Bv3FS.bankUpdateLoader;
        RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout != null && (viewEszJ2B0a = qxqs40.AAnYcst.eszJ2B0a(view, (i10 = net.one97.paytm.upi.Bv3FS.bankUpdateView))) != null) {
            i10 = net.one97.paytm.upi.Bv3FS.bt_confirm;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.bt_error;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.bt_no_internet_error;
                    TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.bt_okay;
                        TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.closeIcon;
                            AppCompatImageView appCompatImageView = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (appCompatImageView != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.iv_error_icon;
                                AppCompatImageView appCompatImageView2 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView2 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.iv_no_internet_error_icon;
                                    AppCompatImageView appCompatImageView3 = (AppCompatImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appCompatImageView3 != null) {
                                        i10 = net.one97.paytm.upi.Bv3FS.loader;
                                        LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (lottieAnimationView != null) {
                                            i10 = net.one97.paytm.upi.Bv3FS.no_internet_error_group;
                                            Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (group != null) {
                                                i10 = net.one97.paytm.upi.Bv3FS.profile_error_group;
                                                Group group2 = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (group2 != null) {
                                                    i10 = net.one97.paytm.upi.Bv3FS.rv_bank_account;
                                                    RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (recyclerView != null) {
                                                        i10 = net.one97.paytm.upi.Bv3FS.tv_description_message;
                                                        TextView textView5 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                        if (textView5 != null) {
                                                            i10 = net.one97.paytm.upi.Bv3FS.tv_error_message;
                                                            TextView textView6 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                            if (textView6 != null) {
                                                                i10 = net.one97.paytm.upi.Bv3FS.tv_header;
                                                                TextView textView7 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                if (textView7 != null) {
                                                                    i10 = net.one97.paytm.upi.Bv3FS.tv_no_internet_error_message;
                                                                    TextView textView8 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                    if (textView8 != null) {
                                                                        i10 = net.one97.paytm.upi.Bv3FS.tv_subHeader;
                                                                        TextView textView9 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                        if (textView9 != null) {
                                                                            i10 = net.one97.paytm.upi.Bv3FS.update_bank_group;
                                                                            Group group3 = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                                            if (group3 != null) {
                                                                                return new AXWzg4r((ConstraintLayout) view, relativeLayout, viewEszJ2B0a, textView, textView2, textView3, textView4, appCompatImageView, appCompatImageView2, appCompatImageView3, lottieAnimationView, group, group2, recyclerView, textView5, textView6, textView7, textView8, textView9, group3);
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
