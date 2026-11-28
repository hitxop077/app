package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b implements qxqs40.MY3jR {
    public final AppBarLayout dNE3s;
    public final LinearLayout fdmP9GD;
    public final CollapsingToolbarLayout gmzPK;
    public final ComposeView i2VlO;
    public final CoordinatorLayout njNibPNp;
    public final ComposeView pz7TsV;
    public final AppBarLayout vo5p9AUA;
    public final ImageView vskcqLTQ;
    public final FragmentContainerView xINpNt2d;
    public final FragmentContainerView zYD7SXW6;

    public XbU7b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2, LinearLayout linearLayout, ImageView imageView, ComposeView composeView, AppBarLayout appBarLayout2, ComposeView composeView2) {
        this.njNibPNp = coordinatorLayout;
        this.vo5p9AUA = appBarLayout;
        this.gmzPK = collapsingToolbarLayout;
        this.zYD7SXW6 = fragmentContainerView;
        this.xINpNt2d = fragmentContainerView2;
        this.fdmP9GD = linearLayout;
        this.vskcqLTQ = imageView;
        this.pz7TsV = composeView;
        this.dNE3s = appBarLayout2;
        this.i2VlO = composeView2;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = p760z3.Bv3FS.appBarLayout;
        AppBarLayout appBarLayout = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = p760z3.Bv3FS.collapsingToolbarLayout;
            CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (collapsingToolbarLayout != null) {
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
                            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (imageView != null) {
                                i10 = p760z3.Bv3FS.searchBarCompose;
                                ComposeView composeView = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (composeView != null) {
                                    i10 = p760z3.Bv3FS.sfAppBarLayout;
                                    AppBarLayout appBarLayout2 = (AppBarLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (appBarLayout2 != null) {
                                        i10 = p760z3.Bv3FS.toolbarCompose;
                                        ComposeView composeView2 = (ComposeView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                        if (composeView2 != null) {
                                            return new XbU7b((CoordinatorLayout) view, appBarLayout, collapsingToolbarLayout, fragmentContainerView, fragmentContainerView2, linearLayout, imageView, composeView, appBarLayout2, composeView2);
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

    public static XbU7b zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(p760z3.VVpVRy.mt_new_fragment_search_sheet, viewGroup, false);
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
