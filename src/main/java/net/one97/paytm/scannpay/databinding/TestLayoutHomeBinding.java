package net.one97.paytm.scannpay.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.scannpay.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class TestLayoutHomeBinding implements MY3jR {
    public final AppBarLayout appBar;
    public final FrameLayout frameContainer;
    public final CoordinatorLayout njNibPNp;
    public final CollapsingToolbarLayout toolbarLayout;

    public TestLayoutHomeBinding(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FrameLayout frameLayout, CollapsingToolbarLayout collapsingToolbarLayout) {
        this.njNibPNp = coordinatorLayout;
        this.appBar = appBarLayout;
        this.frameContainer = frameLayout;
        this.toolbarLayout = collapsingToolbarLayout;
    }

    public static TestLayoutHomeBinding bind(View view) {
        int i10 = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) AAnYcst.eszJ2B0a(view, i10);
        if (appBarLayout != null) {
            i10 = R.id.frame_container;
            FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
            if (frameLayout != null) {
                i10 = R.id.toolbar_layout;
                CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) AAnYcst.eszJ2B0a(view, i10);
                if (collapsingToolbarLayout != null) {
                    return new TestLayoutHomeBinding((CoordinatorLayout) view, appBarLayout, frameLayout, collapsingToolbarLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static TestLayoutHomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TestLayoutHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.test_layout_home, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public CoordinatorLayout getRoot() {
        return this.njNibPNp;
    }
}
