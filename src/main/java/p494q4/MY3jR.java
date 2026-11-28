package p494q4;

import android.view.View;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements AppBarLayout.N1vNRFSd {
    public final float bBHqyf;
    public final float cOkM2;
    public final float ca3iT;
    public final float dNE3s;
    public final View fdmP9GD;
    public final View gmzPK;
    public final float i2VlO;
    public final View njNibPNp;
    public final float pz7TsV;
    public final View vo5p9AUA;
    public final String vskcqLTQ;
    public final View xINpNt2d;
    public final float xnFvJEz;
    public final View zYD7SXW6;
    public final float zigsCJW;

    public MY3jR(View backButton, View expandedTitle, View expandedSubtitle, View view, View view2, View view3) {
        Intrinsics.checkNotNullParameter(backButton, "backButton");
        Intrinsics.checkNotNullParameter(expandedTitle, "expandedTitle");
        Intrinsics.checkNotNullParameter(expandedSubtitle, "expandedSubtitle");
        this.njNibPNp = backButton;
        this.vo5p9AUA = expandedTitle;
        this.gmzPK = expandedSubtitle;
        this.zYD7SXW6 = view;
        this.xINpNt2d = view2;
        this.fdmP9GD = view3;
        this.vskcqLTQ = "CollapsingToolbarOffset";
        this.pz7TsV = 0.5f;
        this.dNE3s = 32.0f;
        this.i2VlO = 18.0f;
        this.zigsCJW = 4.0f;
        this.ca3iT = backButton.getContext().getResources().getDisplayMetrics().density;
        this.bBHqyf = expandedTitle.getTranslationX();
        this.xnFvJEz = expandedTitle.getTranslationY();
        this.cOkM2 = backButton.getWidth();
        backButton.getWidth();
    }

    public final float eszJ2B0a(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
    public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        float totalScrollRange = appBarLayout.getTotalScrollRange();
        float fAbs = Math.abs(i10) / totalScrollRange;
        float f10 = this.pz7TsV;
        float fAbs2 = Math.abs(i10) * f10;
        this.njNibPNp.setTranslationY(fAbs2);
        View view = this.zYD7SXW6;
        if (view != null) {
            view.setTranslationY(fAbs2);
        }
        View view2 = this.xINpNt2d;
        if (view2 != null) {
            view2.setTranslationY(fAbs2);
        }
        float f11 = this.i2VlO / this.dNE3s;
        float top = (((this.njNibPNp.getTop() + (this.njNibPNp.getHeight() / 2.0f)) + (totalScrollRange * f10)) - (this.vo5p9AUA.getTop() + (this.vo5p9AUA.getHeight() / 2.0f))) - this.zigsCJW;
        View view3 = this.vo5p9AUA;
        view3.setTranslationX(eszJ2B0a(this.bBHqyf, this.cOkM2, fAbs));
        view3.setTranslationY(eszJ2B0a(this.xnFvJEz, top, fAbs));
        view3.setPivotX(0.0f);
        view3.setPivotY(view3.getHeight() / 2.0f);
        float fEszJ2B0a = eszJ2B0a(1.0f, f11, fAbs);
        view3.setScaleX(fEszJ2B0a);
        view3.setScaleY(fEszJ2B0a);
        view3.getTranslationX();
        view3.getTranslationY();
        if (this.gmzPK.getVisibility() == 0) {
            float f12 = 1 - fAbs;
            this.gmzPK.setAlpha(f12);
            View view4 = this.fdmP9GD;
            if (view4 != null) {
                view4.setAlpha(f12);
            }
        }
        this.gmzPK.getVisibility();
        this.gmzPK.getAlpha();
    }

    public /* synthetic */ MY3jR(View view, View view2, View view3, View view4, View view5, View view6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, view2, view3, (i10 & 8) != 0 ? null : view4, (i10 & 16) != 0 ? null : view5, (i10 & 32) != 0 ? null : view6);
    }
}
