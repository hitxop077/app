package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import g13xi.HicDZW;
import g13xi.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Snackbar extends BaseTransientBottomBar {
    public static final int[] ceTXybVl;
    public static final int[] d3penA;
    public boolean egsKh;
    public final AccessibilityManager z3luKc;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context) {
            super(context);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static {
        int i10 = RFQ3AA8.snackbarButtonStyle;
        ceTXybVl = new int[]{i10};
        d3penA = new int[]{i10, RFQ3AA8.snackbarTextViewStyle};
    }

    public Snackbar(Context context, ViewGroup viewGroup, View view, k1aoke9.MY3jR mY3jR) {
        super(context, viewGroup, view, mY3jR);
        this.z3luKc = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    public static Snackbar ajI4U(Context context, View view, CharSequence charSequence, int i10) {
        ViewGroup viewGroupOFBLnx7 = oFBLnx7(view);
        if (viewGroupOFBLnx7 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupOFBLnx7.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(qCP0O(context) ? HicDZW.mtrl_layout_snackbar_include : HicDZW.design_layout_snackbar_include, viewGroupOFBLnx7, false);
        Snackbar snackbar = new Snackbar(context, viewGroupOFBLnx7, snackbarContentLayout, snackbarContentLayout);
        snackbar.pGHyP(charSequence);
        snackbar.yiLiUsMh(i10);
        return snackbar;
    }

    public static Snackbar e13FQ6(View view, CharSequence charSequence, int i10) {
        return ajI4U(null, view, charSequence, i10);
    }

    public static ViewGroup oFBLnx7(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public static boolean qCP0O(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d3penA);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    public static /* synthetic */ void zlPyDfl(Snackbar snackbar, View.OnClickListener onClickListener, View view) {
        snackbar.getClass();
        onClickListener.onClick(view);
        snackbar.mK94T(1);
    }

    public final TextView cn2fu() {
        return supclA().getMessageView();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void eImdmIyv() {
        super.eImdmIyv();
    }

    public final Button gbFHS2() {
        return supclA().getActionView();
    }

    public Snackbar iQPti(int i10) {
        return rCZ0V(ColorStateList.valueOf(i10));
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void kOOHmYh() {
        super.kOOHmYh();
    }

    public Snackbar pGHyP(CharSequence charSequence) {
        cn2fu().setText(charSequence);
        return this;
    }

    public Snackbar rCZ0V(ColorStateList colorStateList) {
        this.rjljd6i.setBackgroundTintList(colorStateList);
        return this;
    }

    public final SnackbarContentLayout supclA() {
        return (SnackbarContentLayout) this.rjljd6i.getChildAt(0);
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public int wtGiK9b() {
        int iWtGiK9b = super.wtGiK9b();
        if (iWtGiK9b == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.z3luKc.getRecommendedTimeoutMillis(iWtGiK9b, (this.egsKh ? 4 : 0) | 3);
        }
        if (this.egsKh && this.z3luKc.isTouchExplorationEnabled()) {
            return -2;
        }
        return iWtGiK9b;
    }

    public Snackbar yRhi0ouT(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button buttonGbFHS2 = gbFHS2();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            buttonGbFHS2.setVisibility(8);
            buttonGbFHS2.setOnClickListener(null);
            this.egsKh = false;
            return this;
        }
        this.egsKh = true;
        buttonGbFHS2.setVisibility(0);
        buttonGbFHS2.setText(charSequence);
        buttonGbFHS2.setOnClickListener(new View.OnClickListener() { // from class: k1aoke9.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Snackbar.zlPyDfl(this.njNibPNp, onClickListener, view);
            }
        });
        return this;
    }
}
