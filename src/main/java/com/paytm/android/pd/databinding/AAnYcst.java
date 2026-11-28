package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.paytm.android.pd.tomobile.widgets.CircularImageView;
import com.paytm.android.pd.tomobile.widgets.CircularTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements qxqs40.MY3jR {
    public final CircularTextView dNE3s;
    public final CircularImageView fdmP9GD;
    public final RelativeLayout gmzPK;
    public final CircularTextView i2VlO;
    public final LinearLayout njNibPNp;
    public final CircularTextView pz7TsV;
    public final RelativeLayout vo5p9AUA;
    public final CircularImageView vskcqLTQ;
    public final CircularImageView xINpNt2d;
    public final RelativeLayout zYD7SXW6;
    public final LinearLayout zigsCJW;

    public AAnYcst(LinearLayout linearLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, CircularImageView circularImageView, CircularImageView circularImageView2, CircularImageView circularImageView3, CircularTextView circularTextView, CircularTextView circularTextView2, CircularTextView circularTextView3, LinearLayout linearLayout2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = relativeLayout;
        this.gmzPK = relativeLayout2;
        this.zYD7SXW6 = relativeLayout3;
        this.xINpNt2d = circularImageView;
        this.fdmP9GD = circularImageView2;
        this.vskcqLTQ = circularImageView3;
        this.pz7TsV = circularTextView;
        this.dNE3s = circularTextView2;
        this.i2VlO = circularTextView3;
        this.zigsCJW = linearLayout2;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.layout_overlapping_recents_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static AAnYcst eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.item_container_1;
        RelativeLayout relativeLayout = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout != null) {
            i10 = p760z3.Bv3FS.item_container_2;
            RelativeLayout relativeLayout2 = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (relativeLayout2 != null) {
                i10 = p760z3.Bv3FS.item_container_3;
                RelativeLayout relativeLayout3 = (RelativeLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout3 != null) {
                    i10 = p760z3.Bv3FS.item_image_1;
                    CircularImageView circularImageView = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (circularImageView != null) {
                        i10 = p760z3.Bv3FS.item_image_2;
                        CircularImageView circularImageView2 = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (circularImageView2 != null) {
                            i10 = p760z3.Bv3FS.item_image_3;
                            CircularImageView circularImageView3 = (CircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (circularImageView3 != null) {
                                i10 = p760z3.Bv3FS.item_initials_1;
                                CircularTextView circularTextView = (CircularTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (circularTextView != null) {
                                    i10 = p760z3.Bv3FS.item_initials_2;
                                    CircularTextView circularTextView2 = (CircularTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (circularTextView2 != null) {
                                        i10 = p760z3.Bv3FS.item_initials_3;
                                        CircularTextView circularTextView3 = (CircularTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (circularTextView3 != null) {
                                            LinearLayout linearLayout = (LinearLayout) view;
                                            return new AAnYcst(linearLayout, relativeLayout, relativeLayout2, relativeLayout3, circularImageView, circularImageView2, circularImageView3, circularTextView, circularTextView2, circularTextView3, linearLayout);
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
