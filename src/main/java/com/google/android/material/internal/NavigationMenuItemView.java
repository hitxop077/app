package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.BgOcqi;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.B7egvu;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements androidx.appcompat.view.menu.JQAVH.MY3jR {
    public static final int[] lw3QOa = {R.attr.state_checked};
    public androidx.appcompat.view.menu.W7Cnq5 bBHqyf;
    public boolean cOkM2;
    public FrameLayout ca3iT;
    public boolean dNE3s;
    public boolean i2VlO;
    public boolean pz7TsV;
    public Drawable sRtu3PUY;
    public int vskcqLTQ;
    public ColorStateList xnFvJEz;
    public final androidx.core.view.MY3jR ytgMq;
    public final CheckedTextView zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.core.view.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.k1RnCK1W(NavigationMenuItemView.this.dNE3s);
        }
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.ca3iT == null) {
                this.ca3iT = (FrameLayout) ((ViewStub) findViewById(g13xi.W7Cnq5.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.ca3iT.removeAllViews();
            this.ca3iT.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public boolean eLbhX59K() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public androidx.appcompat.view.menu.W7Cnq5 getItemData() {
        return this.bBHqyf;
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public void ivfTYNl(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5, int i10) {
        this.bBHqyf = w7Cnq5;
        if (w7Cnq5.getItemId() > 0) {
            setId(w7Cnq5.getItemId());
        }
        setVisibility(w7Cnq5.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            B7egvu.ax4dV(this, qLLw0g());
        }
        setCheckable(w7Cnq5.isCheckable());
        setChecked(w7Cnq5.isChecked());
        setEnabled(w7Cnq5.isEnabled());
        setTitle(w7Cnq5.getTitle());
        setIcon(w7Cnq5.getIcon());
        setActionView(w7Cnq5.getActionView());
        setContentDescription(w7Cnq5.getContentDescription());
        BgOcqi.eszJ2B0a(this, w7Cnq5.getTooltipText());
        zPJpxWz();
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = this.bBHqyf;
        if (w7Cnq5 != null && w7Cnq5.isCheckable() && this.bBHqyf.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, lw3QOa);
        }
        return iArrOnCreateDrawableState;
    }

    public void q1ORKN(androidx.appcompat.view.menu.W7Cnq5 w7Cnq5, boolean z10) {
        this.i2VlO = z10;
        ivfTYNl(w7Cnq5, 0);
    }

    public final StateListDrawable qLLw0g() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(phbrmr.MY3jR.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(lw3QOa, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.dNE3s != z10) {
            this.dNE3s = z10;
            this.ytgMq.sendAccessibilityEvent(this.zigsCJW, EmiUtil.EMI_PLAN_REQUEST_CODE);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.zigsCJW.setChecked(z10);
        CheckedTextView checkedTextView = this.zigsCJW;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.i2VlO) ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.cOkM2) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
                kvnq9ju.MY3jR.yxejkub(drawable, this.xnFvJEz);
            }
            int i10 = this.vskcqLTQ;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.pz7TsV) {
            if (this.sRtu3PUY == null) {
                Drawable drawableIvfTYNl = z6zhp7pd.GU39Hcg.ivfTYNl(getResources(), g13xi.XbU7b.navigation_empty_icon, getContext().getTheme());
                this.sRtu3PUY = drawableIvfTYNl;
                if (drawableIvfTYNl != null) {
                    int i11 = this.vskcqLTQ;
                    drawableIvfTYNl.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.sRtu3PUY;
        }
        androidx.core.widget.Lx1jI.zPJpxWz(this.zigsCJW, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.zigsCJW.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.vskcqLTQ = i10;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.xnFvJEz = colorStateList;
        this.cOkM2 = colorStateList != null;
        androidx.appcompat.view.menu.W7Cnq5 w7Cnq5 = this.bBHqyf;
        if (w7Cnq5 != null) {
            setIcon(w7Cnq5.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.zigsCJW.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.pz7TsV = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.Lx1jI.mTWLV(this.zigsCJW, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.zigsCJW.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.zigsCJW.setText(charSequence);
    }

    public void uTIfLNK0() {
        FrameLayout frameLayout = this.ca3iT;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.zigsCJW.setCompoundDrawables(null, null, null, null);
    }

    public final boolean uYRSwDm() {
        return this.bBHqyf.getTitle() == null && this.bBHqyf.getIcon() == null && this.bBHqyf.getActionView() != null;
    }

    public final void zPJpxWz() {
        if (uYRSwDm()) {
            this.zigsCJW.setVisibility(8);
            FrameLayout frameLayout = this.ca3iT;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.ca3iT.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.zigsCJW.setVisibility(0);
        FrameLayout frameLayout2 = this.ca3iT;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.ca3iT.setLayoutParams(layoutParams2);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.i2VlO = true;
        MY3jR mY3jR = new MY3jR();
        this.ytgMq = mY3jR;
        setOrientation(0);
        LayoutInflater.from(context).inflate(g13xi.HicDZW.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(g13xi.W7Cnq5.design_menu_item_text);
        this.zigsCJW = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        B7egvu.iQPti(checkedTextView, mY3jR);
    }

    public void setShortcut(boolean z10, char c10) {
    }
}
