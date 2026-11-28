package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements qxqs40.MY3jR {
    public final AppBarLayout bBHqyf;
    public final ComposeView ca3iT;
    public final FragmentContainerView dNE3s;
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final LinearLayout i2VlO;
    public final CoordinatorLayout njNibPNp;
    public final FragmentContainerView pz7TsV;
    public final AppBarLayout vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final CollapsingToolbarLayout zYD7SXW6;
    public final ImageView zigsCJW;

    public N1vNRFSd(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ImageView imageView, CollapsingToolbarLayout collapsingToolbarLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, LinearLayout linearLayout, ImageView imageView2, ComposeView composeView, AppBarLayout appBarLayout2) {
        this.njNibPNp = coordinatorLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = imageView;
        this.zYD7SXW6 = collapsingToolbarLayout;
        this.xINpNt2d = constraintLayout;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
        this.pz7TsV = fragmentContainerView;
        this.dNE3s = fragmentContainerView2;
        this.i2VlO = linearLayout;
        this.zigsCJW = imageView2;
        this.ca3iT = composeView;
        this.bBHqyf = appBarLayout2;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = p760z3.Bv3FS.backButton;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = p760z3.Bv3FS.collapsingToolbarLayout;
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (collapsingToolbarLayout != null) {
                    i10 = p760z3.Bv3FS.constraintLayout;
                    ConstraintLayout constraintLayout = (ConstraintLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout != null) {
                        i10 = p760z3.Bv3FS.expandedSubtitle;
                        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = p760z3.Bv3FS.expandedTitle;
                            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                i10 = p760z3.Bv3FS.fragRecent;
                                FragmentContainerView fragmentContainerView = (FragmentContainerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (fragmentContainerView != null) {
                                    i10 = p760z3.Bv3FS.fragSF;
                                    FragmentContainerView fragmentContainerView2 = (FragmentContainerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (fragmentContainerView2 != null) {
                                        i10 = p760z3.Bv3FS.poweredByUpiFooter;
                                        LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (linearLayout != null) {
                                            i10 = p760z3.Bv3FS.poweredByUpiLogo;
                                            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                            if (imageView2 != null) {
                                                i10 = p760z3.Bv3FS.searchBarCompose;
                                                ComposeView composeView = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                if (composeView != null) {
                                                    i10 = p760z3.Bv3FS.sfAppBarLayout;
                                                    AppBarLayout appBarLayout2 = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                                    if (appBarLayout2 != null) {
                                                        return new N1vNRFSd((CoordinatorLayout) view, appBarLayout, imageView, collapsingToolbarLayout, constraintLayout, textView, textView2, fragmentContainerView, fragmentContainerView2, linearLayout, imageView2, composeView, appBarLayout2);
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

    public static N1vNRFSd zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_fragment_recents_container, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.njNibPNp;
    }
}
