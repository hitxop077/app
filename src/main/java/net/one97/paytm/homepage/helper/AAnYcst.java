package net.one97.paytm.homepage.helper;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.landingpage.databinding.SfToolBarLytBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements AppBarLayout.N1vNRFSd {
    public static final MY3jR cOkM2 = new MY3jR(null);
    public static final int sRtu3PUY = 8;
    public float bBHqyf;
    public float ca3iT;
    public int dNE3s;
    public boolean fdmP9GD;
    public View gmzPK;
    public int i2VlO;
    public final SfToolBarLytBinding njNibPNp;
    public int pz7TsV;
    public AppBarLayout vo5p9AUA;
    public int vskcqLTQ;
    public Function1 xINpNt2d;
    public int xnFvJEz;
    public boolean zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float aXYSYCVY(float f10) {
            return RangesKt.coerceIn(1.0f - (f10 / 0.5f), 0.0f, 1.0f);
        }

        public final int eLbhX59K(float f10, int i10, int i11) {
            return (int) (i10 + (f10 * (i11 - i10)));
        }

        public final float eszJ2B0a(int i10, int i11) {
            if (i11 <= 0) {
                return 0.0f;
            }
            return RangesKt.coerceIn(Math.abs(i10) / i11, 0.0f, 1.0f);
        }

        public final float zDWsfFRp(float f10, int i10, float f11, float f12) {
            return f10 * ((i10 + f11) - f12);
        }

        public MY3jR() {
        }
    }

    public AAnYcst(SfToolBarLytBinding toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.njNibPNp = toolbar;
        this.xnFvJEz = -1;
    }

    public static final void dUI84(AppBarLayout appBarLayout) {
        appBarLayout.requestLayout();
        appBarLayout.setExpanded(true, false);
        appBarLayout.getTotalScrollRange();
        appBarLayout.getHeight();
    }

    public final void aXYSYCVY(View view, float f10, int i10) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null && view2.getWidth() != this.vskcqLTQ && view2.getWidth() > 0) {
            this.fdmP9GD = false;
            if (!zDWsfFRp(view)) {
                return;
            }
        }
        MY3jR mY3jR = cOkM2;
        float fAXYSYCVY = mY3jR.aXYSYCVY(f10);
        this.njNibPNp.homeLogo.setAlpha(fAXYSYCVY);
        this.njNibPNp.searchIcon.setAlpha(fAXYSYCVY);
        this.njNibPNp.updateIconHome.setAlpha(fAXYSYCVY);
        this.njNibPNp.updateLottie.setAlpha(fAXYSYCVY);
        this.njNibPNp.notiCircle.setAlpha(fAXYSYCVY);
        this.njNibPNp.llHeaderPill.setAlpha(fAXYSYCVY);
        this.njNibPNp.toolbarStaticRow.setTranslationY(i10 * f10);
        int iELbhX59K = mY3jR.eLbhX59K(f10, this.pz7TsV, this.i2VlO);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.zigsCJW - iELbhX59K, 0);
        view.getVisibility();
        view.getAlpha();
        view.setTranslationX(iELbhX59K - this.pz7TsV);
        view.setTranslationY(mY3jR.zDWsfFRp(f10, i10, this.ca3iT, this.bBHqyf));
        if (iCoerceAtLeast != this.xnFvJEz) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iCoerceAtLeast;
                view.setLayoutParams(layoutParams);
            }
            this.xnFvJEz = iCoerceAtLeast;
        }
    }

    public final void eLbhX59K(AppBarLayout appBar) {
        Intrinsics.checkNotNullParameter(appBar, "appBar");
        this.vo5p9AUA = appBar;
        appBar.zDWsfFRp(this);
    }

    public final void ivfTYNl() {
        AppBarLayout appBarLayout = this.vo5p9AUA;
        if (appBarLayout != null) {
            appBarLayout.bsO5Vo(this);
        }
        this.vo5p9AUA = null;
        this.gmzPK = null;
        this.zYD7SXW6 = false;
        this.fdmP9GD = false;
        this.xINpNt2d = null;
    }

    public final void oZ7qYn() {
        this.njNibPNp.homeLogo.setAlpha(1.0f);
        this.njNibPNp.searchIcon.setAlpha(1.0f);
        this.njNibPNp.updateIconHome.setAlpha(1.0f);
        this.njNibPNp.updateLottie.setAlpha(1.0f);
        this.njNibPNp.notiCircle.setAlpha(1.0f);
        this.njNibPNp.llHeaderPill.setAlpha(1.0f);
        this.njNibPNp.toolbarStaticRow.setTranslationY(0.0f);
        View view = this.gmzPK;
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
        if (appBarLayout == null) {
            return;
        }
        View view = this.gmzPK;
        if (!this.zYD7SXW6 || view == null) {
            Objects.toString(view);
            return;
        }
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        if (totalScrollRange <= 0) {
            return;
        }
        if (this.fdmP9GD || zDWsfFRp(view)) {
            float fEszJ2B0a = cOkM2.eszJ2B0a(i10, totalScrollRange);
            aXYSYCVY(view, fEszJ2B0a, totalScrollRange);
            Function1 function1 = this.xINpNt2d;
            if (function1 != null) {
                function1.invoke(Float.valueOf(fEszJ2B0a));
            }
        }
    }

    public final void osx7Pl0E(View view) {
        this.gmzPK = view;
        this.zYD7SXW6 = view != null;
        this.fdmP9GD = false;
        this.xnFvJEz = -1;
        Objects.toString(view);
        if (!this.zYD7SXW6) {
            oZ7qYn();
            return;
        }
        final AppBarLayout appBarLayout = this.vo5p9AUA;
        if (appBarLayout != null) {
            appBarLayout.post(new Runnable() { // from class: net.one97.paytm.homepage.helper.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.dUI84(appBarLayout);
                }
            });
        }
    }

    public final void rjljd6i(Function1 function1) {
        this.xINpNt2d = function1;
    }

    public final boolean zDWsfFRp(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return false;
        }
        int width = view2.getWidth();
        ConstraintLayout toolbarStaticRow = this.njNibPNp.toolbarStaticRow;
        Intrinsics.checkNotNullExpressionValue(toolbarStaticRow, "toolbarStaticRow");
        AppCompatImageView icUserImg = this.njNibPNp.icUserImg;
        Intrinsics.checkNotNullExpressionValue(icUserImg, "icUserImg");
        if (width <= 0 || toolbarStaticRow.getHeight() <= 0 || view.getWidth() <= 0 || icUserImg.getHeight() <= 0) {
            toolbarStaticRow.getHeight();
            view.getWidth();
            view.getHeight();
            icUserImg.getHeight();
            return false;
        }
        this.pz7TsV = view.getLeft();
        int width2 = view.getWidth();
        this.dNE3s = width2;
        this.zigsCJW = this.pz7TsV + width2;
        this.i2VlO = icUserImg.getRight() + view.getResources().getDimensionPixelSize(p229he.N1vNRFSd.home_header_search_collapsed_gap);
        this.ca3iT = toolbarStaticRow.getTop() + icUserImg.getTop() + (icUserImg.getHeight() / 2.0f);
        this.bBHqyf = view.getTop() + (view.getHeight() / 2.0f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bsO5Vo = -1;
            layoutParams2.n84TFkA9 = -1;
            layoutParams2.oyaOvpOs = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.dNE3s;
            view.setLayoutParams(layoutParams2);
        }
        this.vskcqLTQ = width;
        this.xnFvJEz = this.dNE3s;
        this.fdmP9GD = true;
        return true;
    }
}
