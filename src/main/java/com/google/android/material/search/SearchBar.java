package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SearchBar extends Toolbar {
    public static final int sRtu3PUY = g13xi.Bv3FS.Widget_Material3_SearchBar;
    public q2br1ibc.HicDZW bBHqyf;
    public final n61oxo9k.RFQ3AA8.MY3jR cOkM2;
    public boolean ca3iT;
    public Integer dNE3s;
    public final boolean fdmP9GD;
    public final boolean gmzPK;
    public Drawable i2VlO;
    public final TextView njNibPNp;
    public View pz7TsV;
    public final boolean vo5p9AUA;
    public final boolean vskcqLTQ;
    public final Drawable xINpNt2d;
    public final AccessibilityManager xnFvJEz;
    public final RFQ3AA8 zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnAttachStateChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            n61oxo9k.RFQ3AA8.eszJ2B0a(SearchBar.this.xnFvJEz, SearchBar.this.cOkM2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            n61oxo9k.RFQ3AA8.aXYSYCVY(SearchBar.this.xnFvJEz, SearchBar.this.cOkM2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public String njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.njNibPNp);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchBar(Context context) {
        this(context, null);
    }

    private void rJCQt16(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonZDWsfFRp = PGzD6265.zDWsfFRp(this);
        if (imageButtonZDWsfFRp == null) {
            return;
        }
        imageButtonZDWsfFRp.setClickable(!z10);
        imageButtonZDWsfFRp.setFocusable(!z10);
        Drawable background = imageButtonZDWsfFRp.getBackground();
        if (background != null) {
            this.i2VlO = background;
        }
        imageButtonZDWsfFRp.setBackgroundDrawable(z10 ? null : this.i2VlO);
        uTIfLNK0();
    }

    private Drawable zPJpxWz(Drawable drawable) {
        int iZDWsfFRp;
        if (!this.fdmP9GD || drawable == null) {
            return drawable;
        }
        Integer num = this.dNE3s;
        if (num != null) {
            iZDWsfFRp = num.intValue();
        } else {
            iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this, drawable == this.xINpNt2d ? g13xi.RFQ3AA8.colorOnSurfaceVariant : g13xi.RFQ3AA8.colorOnSurface);
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawable.mutate());
        kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, iZDWsfFRp);
        return drawableJAM6dcNA;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.vo5p9AUA && this.pz7TsV == null && !(view instanceof ActionMenuView)) {
            this.pz7TsV = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public final void dUI84(int i10, String str, String str2) {
        if (i10 != -1) {
            androidx.core.widget.Lx1jI.mTWLV(this.njNibPNp, i10);
        }
        setText(str);
        setHint(str2);
        if (getNavigationIcon() == null) {
            androidx.core.view.XR9Xco.zDWsfFRp((ViewGroup.MarginLayoutParams) this.njNibPNp.getLayoutParams(), getResources().getDimensionPixelSize(g13xi.N1vNRFSd.m3_searchbar_text_margin_start_no_navigation_icon));
        }
    }

    public View getCenterView() {
        return this.pz7TsV;
    }

    public float getCompatElevation() {
        q2br1ibc.HicDZW hicDZW = this.bBHqyf;
        return hicDZW != null ? hicDZW.sMxPLer() : B7egvu.n84TFkA9(this);
    }

    public float getCornerSize() {
        return this.bBHqyf.d3penA();
    }

    public int getDefaultMarginVerticalResource() {
        return g13xi.N1vNRFSd.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return g13xi.XbU7b.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.njNibPNp.getHint();
    }

    public int getMenuResId() {
        return this.zigsCJW;
    }

    public int getStrokeColor() {
        return this.bBHqyf.fk0tr().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.bBHqyf.egsKh();
    }

    public CharSequence getText() {
        return this.njNibPNp.getText();
    }

    public TextView getTextView() {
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
        this.zigsCJW = i10;
        if (z10) {
            ((androidx.appcompat.view.menu.N1vNRFSd) menu).oFBLnx7();
        }
    }

    public final void ivfTYNl(q2br1ibc.SFMiYa sFMiYa, int i10, float f10, float f11, int i11) {
        q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(sFMiYa);
        this.bBHqyf = hicDZW;
        hicDZW.sVizei(getContext());
        this.bBHqyf.akPTh9t(f10);
        if (f11 >= 0.0f) {
            this.bBHqyf.supclA(f11, i11);
        }
        int iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorControlHighlight);
        this.bBHqyf.oqgjooY(ColorStateList.valueOf(i10));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iZDWsfFRp);
        q2br1ibc.HicDZW hicDZW2 = this.bBHqyf;
        B7egvu.ax4dV(this, new RippleDrawable(colorStateListValueOf, hicDZW2, hicDZW2));
    }

    public void mTWLV() {
        this.zYD7SXW6.aXYSYCVY(this);
    }

    public final void oZ7qYn() {
        View view = this.pz7TsV;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.pz7TsV.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        rjljd6i(this.pz7TsV, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q2br1ibc.JQAVH.osx7Pl0E(this, this.bBHqyf);
        q1ORKN();
        uYRSwDm();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i10 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i10 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        oZ7qYn();
        uTIfLNK0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        qLLw0g(i10, i11);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.njNibPNp);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.njNibPNp = text == null ? null : text.toString();
        return savedState;
    }

    public final void osx7Pl0E() {
        setNavigationIcon(getNavigationIcon() == null ? this.xINpNt2d : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    public final void q1ORKN() {
        if (this.gmzPK && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(g13xi.N1vNRFSd.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = zDWsfFRp(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = zDWsfFRp(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = zDWsfFRp(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = zDWsfFRp(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    public final void qLLw0g(int i10, int i11) {
        View view = this.pz7TsV;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    public final void rjljd6i(View view, int i10, int i11, int i12, int i13) {
        if (B7egvu.mK94T(this) == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    public void setCenterView(View view) {
        View view2 = this.pz7TsV;
        if (view2 != null) {
            removeView(view2);
            this.pz7TsV = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.ca3iT = z10;
        uYRSwDm();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        q2br1ibc.HicDZW hicDZW = this.bBHqyf;
        if (hicDZW != null) {
            hicDZW.akPTh9t(f10);
        }
    }

    public void setHint(CharSequence charSequence) {
        this.njNibPNp.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(zPJpxWz(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.vskcqLTQ) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.zYD7SXW6.eszJ2B0a(z10);
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.bBHqyf.qCP0O(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            this.bBHqyf.e13FQ6(f10);
        }
    }

    public void setText(CharSequence charSequence) {
        this.njNibPNp.setText(charSequence);
    }

    public final void uTIfLNK0() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonZDWsfFRp = PGzD6265.zDWsfFRp(this);
        if (imageButtonZDWsfFRp == null || !imageButtonZDWsfFRp.isClickable()) {
            width = 0;
        } else {
            width = z10 ? getWidth() - imageButtonZDWsfFRp.getLeft() : imageButtonZDWsfFRp.getRight();
        }
        ActionMenuView actionMenuViewEszJ2B0a = PGzD6265.eszJ2B0a(this);
        if (actionMenuViewEszJ2B0a != null) {
            right = z10 ? actionMenuViewEszJ2B0a.getRight() : getWidth() - actionMenuViewEszJ2B0a.getLeft();
        }
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    public final void uYRSwDm() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.ca3iT) {
                if (layoutParams.eLbhX59K() == 0) {
                    layoutParams.dUI84(53);
                }
            } else if (layoutParams.eLbhX59K() == 53) {
                layoutParams.dUI84(0);
            }
        }
    }

    public final void yxejkub() {
        AccessibilityManager accessibilityManager = this.xnFvJEz;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.xnFvJEz.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new MY3jR());
        }
    }

    public final int zDWsfFRp(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean pz7TsV;

        public ScrollingViewBehavior() {
            this.pz7TsV = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
            if (!this.pz7TsV && (view2 instanceof AppBarLayout)) {
                this.pz7TsV = true;
                rJCQt16((AppBarLayout) view2);
            }
            return zOnDependentViewChanged;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public boolean q1ORKN() {
            return true;
        }

        public final void rJCQt16(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.pz7TsV = false;
        }
    }

    public SearchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialSearchBarStyle);
    }

    public void setHint(int i10) {
        this.njNibPNp.setHint(i10);
    }

    public void setText(int i10) {
        this.njNibPNp.setText(i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(Context context, AttributeSet attributeSet, int i10) {
        int i11 = sRtu3PUY;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.zigsCJW = -1;
        this.cOkM2 = new n61oxo9k.RFQ3AA8.MY3jR() { // from class: com.google.android.material.search.AAnYcst
            @Override // n61oxo9k.RFQ3AA8.MY3jR
            public final void onTouchExplorationStateChanged(boolean z10) {
                this.eszJ2B0a.setFocusableInTouchMode(z10);
            }
        };
        Context context2 = getContext();
        rJCQt16(attributeSet);
        this.xINpNt2d = epklhjf.MY3jR.aXYSYCVY(context2, getDefaultNavigationIconResource());
        this.zYD7SXW6 = new RFQ3AA8();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, g13xi.VVpVRy.SearchBar, i10, i11, new int[0]);
        q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.ivfTYNl(context2, attributeSet, i10, i11).uTIfLNK0();
        int color = typedArrayRjljd6i.getColor(g13xi.VVpVRy.SearchBar_backgroundTint, 0);
        float dimension = typedArrayRjljd6i.getDimension(g13xi.VVpVRy.SearchBar_elevation, 0.0f);
        this.gmzPK = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchBar_defaultMarginsEnabled, true);
        this.ca3iT = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchBar_defaultScrollFlagsEnabled, true);
        boolean z10 = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchBar_hideNavigationIcon, false);
        this.vskcqLTQ = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchBar_forceDefaultNavigationOnClickListener, false);
        this.fdmP9GD = typedArrayRjljd6i.getBoolean(g13xi.VVpVRy.SearchBar_tintNavigationIcon, true);
        int i12 = g13xi.VVpVRy.SearchBar_navigationIconTint;
        if (typedArrayRjljd6i.hasValue(i12)) {
            this.dNE3s = Integer.valueOf(typedArrayRjljd6i.getColor(i12, -1));
        }
        int resourceId = typedArrayRjljd6i.getResourceId(g13xi.VVpVRy.SearchBar_android_textAppearance, -1);
        String string = typedArrayRjljd6i.getString(g13xi.VVpVRy.SearchBar_android_text);
        String string2 = typedArrayRjljd6i.getString(g13xi.VVpVRy.SearchBar_android_hint);
        float dimension2 = typedArrayRjljd6i.getDimension(g13xi.VVpVRy.SearchBar_strokeWidth, -1.0f);
        int color2 = typedArrayRjljd6i.getColor(g13xi.VVpVRy.SearchBar_strokeColor, 0);
        typedArrayRjljd6i.recycle();
        if (!z10) {
            osx7Pl0E();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(g13xi.HicDZW.mtrl_search_bar, this);
        this.vo5p9AUA = true;
        this.njNibPNp = (TextView) findViewById(g13xi.W7Cnq5.open_search_bar_text_view);
        B7egvu.cNOKsX(this, dimension);
        dUI84(resourceId, string, string2);
        ivfTYNl(sFMiYaUTIfLNK0, color, dimension, dimension2, color2);
        this.xnFvJEz = (AccessibilityManager) getContext().getSystemService("accessibility");
        yxejkub();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
