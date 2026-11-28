package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.PGzD6265;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import q2br1ibc.HicDZW;
import q2br1ibc.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialToolbar extends Toolbar {
    public static final int fdmP9GD = Bv3FS.Widget_MaterialComponents_Toolbar;
    public static final ImageView.ScaleType[] vskcqLTQ = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public boolean gmzPK;
    public Integer njNibPNp;
    public boolean vo5p9AUA;
    public Boolean xINpNt2d;
    public ImageView.ScaleType zYD7SXW6;

    public MaterialToolbar(Context context) {
        this(context, null);
    }

    private Drawable ivfTYNl(Drawable drawable) {
        if (drawable == null || this.njNibPNp == null) {
            return drawable;
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
        kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, this.njNibPNp.intValue());
        return drawableJAM6dcNA;
    }

    public final void aXYSYCVY(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : ojf0p.LNd998w.dUI84(background);
        if (colorStateListValueOf != null) {
            HicDZW hicDZW = new HicDZW();
            hicDZW.oqgjooY(colorStateListValueOf);
            hicDZW.sVizei(context);
            hicDZW.akPTh9t(B7egvu.n84TFkA9(this));
            B7egvu.ax4dV(this, hicDZW);
        }
    }

    public final void eLbhX59K(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i10 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i11 = measuredWidth2 + i10;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i10, 0), Math.max(i11 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i10 += iMax;
            i11 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i11 - i10, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i10, view.getTop(), i11, view.getBottom());
    }

    public final Pair eszJ2B0a(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i10 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i10 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i10 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.zYD7SXW6;
    }

    public Integer getNavigationIconTint() {
        return this.njNibPNp;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof androidx.appcompat.view.menu.N1vNRFSd;
        if (z10) {
            ((androidx.appcompat.view.menu.N1vNRFSd) menu).gbFHS2();
        }
        super.inflateMenu(i10);
        if (z10) {
            ((androidx.appcompat.view.menu.N1vNRFSd) menu).oFBLnx7();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        JQAVH.ivfTYNl(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        zDWsfFRp();
        osx7Pl0E();
    }

    public final void osx7Pl0E() {
        ImageView imageViewELbhX59K = PGzD6265.eLbhX59K(this);
        if (imageViewELbhX59K != null) {
            Boolean bool = this.xINpNt2d;
            if (bool != null) {
                imageViewELbhX59K.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.zYD7SXW6;
            if (scaleType != null) {
                imageViewELbhX59K.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        JQAVH.zDWsfFRp(this, f10);
    }

    public void setLogoAdjustViewBounds(boolean z10) {
        Boolean bool = this.xINpNt2d;
        if (bool == null || bool.booleanValue() != z10) {
            this.xINpNt2d = Boolean.valueOf(z10);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.zYD7SXW6 != scaleType) {
            this.zYD7SXW6 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(ivfTYNl(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.njNibPNp = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z10) {
        if (this.gmzPK != z10) {
            this.gmzPK = z10;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z10) {
        if (this.vo5p9AUA != z10) {
            this.vo5p9AUA = z10;
            requestLayout();
        }
    }

    public final void zDWsfFRp() {
        if (this.vo5p9AUA || this.gmzPK) {
            TextView textViewDUI84 = PGzD6265.dUI84(this);
            TextView textViewIvfTYNl = PGzD6265.ivfTYNl(this);
            if (textViewDUI84 == null && textViewIvfTYNl == null) {
                return;
            }
            Pair pairEszJ2B0a = eszJ2B0a(textViewDUI84, textViewIvfTYNl);
            if (this.vo5p9AUA && textViewDUI84 != null) {
                eLbhX59K(textViewDUI84, pairEszJ2B0a);
            }
            if (!this.gmzPK || textViewIvfTYNl == null) {
                return;
            }
            eLbhX59K(textViewIvfTYNl, pairEszJ2B0a);
        }
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.toolbarStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = fdmP9GD;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.MaterialToolbar, i10, i11, new int[0]);
        int i12 = VVpVRy.MaterialToolbar_navigationIconTint;
        if (typedArrayRjljd6i.hasValue(i12)) {
            setNavigationIconTint(typedArrayRjljd6i.getColor(i12, -1));
        }
        this.vo5p9AUA = typedArrayRjljd6i.getBoolean(VVpVRy.MaterialToolbar_titleCentered, false);
        this.gmzPK = typedArrayRjljd6i.getBoolean(VVpVRy.MaterialToolbar_subtitleCentered, false);
        int i13 = typedArrayRjljd6i.getInt(VVpVRy.MaterialToolbar_logoScaleType, -1);
        if (i13 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = vskcqLTQ;
            if (i13 < scaleTypeArr.length) {
                this.zYD7SXW6 = scaleTypeArr[i13];
            }
        }
        int i14 = VVpVRy.MaterialToolbar_logoAdjustViewBounds;
        if (typedArrayRjljd6i.hasValue(i14)) {
            this.xINpNt2d = Boolean.valueOf(typedArrayRjljd6i.getBoolean(i14, false));
        }
        typedArrayRjljd6i.recycle();
        aXYSYCVY(context2);
    }
}
