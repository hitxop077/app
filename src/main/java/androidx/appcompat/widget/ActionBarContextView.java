package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.core.view.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ActionBarContextView extends androidx.appcompat.widget.MY3jR {
    public View bBHqyf;
    public TextView cOkM2;
    public View ca3iT;
    public CharSequence dNE3s;
    public CharSequence i2VlO;
    public int kEFka3;
    public int lw3QOa;
    public boolean qLTwSRg;
    public TextView sRtu3PUY;
    public LinearLayout xnFvJEz;
    public int ytgMq;
    public View zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ nozcevf.AAnYcst njNibPNp;

        public MY3jR(nozcevf.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.eLbhX59K();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public void dUI84() {
        if (this.zigsCJW == null) {
            qLLw0g();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.MY3jR
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.MY3jR
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.i2VlO;
    }

    public CharSequence getTitle() {
        return this.dNE3s;
    }

    public void oZ7qYn(nozcevf.AAnYcst aAnYcst) {
        View view = this.zigsCJW;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.kEFka3, (ViewGroup) this, false);
            this.zigsCJW = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.zigsCJW);
        }
        View viewFindViewById = this.zigsCJW.findViewById(phbrmr.XbU7b.action_mode_close_button);
        this.ca3iT = viewFindViewById;
        viewFindViewById.setOnClickListener(new MY3jR(aAnYcst));
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = (androidx.appcompat.view.menu.N1vNRFSd) aAnYcst.ivfTYNl();
        ActionMenuPresenter actionMenuPresenter = this.zYD7SXW6;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.nyeBEo();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.zYD7SXW6 = actionMenuPresenter2;
        actionMenuPresenter2.sgXstV(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        n1vNRFSd.eLbhX59K(this.zYD7SXW6, this.vo5p9AUA);
        ActionMenuView actionMenuView = (ActionMenuView) this.zYD7SXW6.jAM6dcNA(this);
        this.gmzPK = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.gmzPK, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.zYD7SXW6;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.gA0EO();
            this.zYD7SXW6.fk0tr();
        }
    }

    @Override // androidx.appcompat.widget.MY3jR, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zAXYSYCVY = AL02fFI.aXYSYCVY(this);
        int paddingRight = zAXYSYCVY ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.zigsCJW;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.zigsCJW.getLayoutParams();
            int i14 = zAXYSYCVY ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zAXYSYCVY ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iZDWsfFRp = androidx.appcompat.widget.MY3jR.zDWsfFRp(paddingRight, i14, zAXYSYCVY);
            paddingRight = androidx.appcompat.widget.MY3jR.zDWsfFRp(iZDWsfFRp + ivfTYNl(this.zigsCJW, iZDWsfFRp, paddingTop, paddingTop2, zAXYSYCVY), i15, zAXYSYCVY);
        }
        int iIvfTYNl = paddingRight;
        LinearLayout linearLayout = this.xnFvJEz;
        if (linearLayout != null && this.bBHqyf == null && linearLayout.getVisibility() != 8) {
            iIvfTYNl += ivfTYNl(this.xnFvJEz, iIvfTYNl, paddingTop, paddingTop2, zAXYSYCVY);
        }
        View view2 = this.bBHqyf;
        if (view2 != null) {
            ivfTYNl(view2, iIvfTYNl, paddingTop, paddingTop2, zAXYSYCVY);
        }
        int paddingLeft = zAXYSYCVY ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.gmzPK;
        if (actionMenuView != null) {
            ivfTYNl(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zAXYSYCVY);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.xINpNt2d;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.zigsCJW;
        if (view != null) {
            int iELbhX59K = eLbhX59K(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.zigsCJW.getLayoutParams();
            paddingLeft = iELbhX59K - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.gmzPK;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = eLbhX59K(this.gmzPK, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.xnFvJEz;
        if (linearLayout != null && this.bBHqyf == null) {
            if (this.qLTwSRg) {
                this.xnFvJEz.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.xnFvJEz.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.xnFvJEz.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = eLbhX59K(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.bBHqyf;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.bBHqyf.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.xINpNt2d > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.MY3jR, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.MY3jR
    public /* bridge */ /* synthetic */ ROakya osx7Pl0E(int i10, long j10) {
        return super.osx7Pl0E(i10, j10);
    }

    public boolean q1ORKN() {
        ActionMenuPresenter actionMenuPresenter = this.zYD7SXW6;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.ydGaB1bU();
        }
        return false;
    }

    public void qLLw0g() {
        removeAllViews();
        this.bBHqyf = null;
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        View view = this.ca3iT;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public final void rjljd6i() {
        if (this.xnFvJEz == null) {
            LayoutInflater.from(getContext()).inflate(phbrmr.W7Cnq5.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.xnFvJEz = linearLayout;
            this.cOkM2 = (TextView) linearLayout.findViewById(phbrmr.XbU7b.action_bar_title);
            this.sRtu3PUY = (TextView) this.xnFvJEz.findViewById(phbrmr.XbU7b.action_bar_subtitle);
            if (this.ytgMq != 0) {
                this.cOkM2.setTextAppearance(getContext(), this.ytgMq);
            }
            if (this.lw3QOa != 0) {
                this.sRtu3PUY.setTextAppearance(getContext(), this.lw3QOa);
            }
        }
        this.cOkM2.setText(this.dNE3s);
        this.sRtu3PUY.setText(this.i2VlO);
        boolean zIsEmpty = TextUtils.isEmpty(this.dNE3s);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.i2VlO);
        this.sRtu3PUY.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.xnFvJEz.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.xnFvJEz.getParent() == null) {
            addView(this.xnFvJEz);
        }
    }

    @Override // androidx.appcompat.widget.MY3jR
    public void setContentHeight(int i10) {
        this.xINpNt2d = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.bBHqyf;
        if (view2 != null) {
            removeView(view2);
        }
        this.bBHqyf = view;
        if (view != null && (linearLayout = this.xnFvJEz) != null) {
            removeView(linearLayout);
            this.xnFvJEz = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.i2VlO = charSequence;
        rjljd6i();
    }

    public void setTitle(CharSequence charSequence) {
        this.dNE3s = charSequence;
        rjljd6i();
        B7egvu.zgyCN88q(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.qLTwSRg) {
            requestLayout();
        }
        this.qLTwSRg = z10;
    }

    @Override // androidx.appcompat.widget.MY3jR, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public boolean zPJpxWz() {
        return this.qLTwSRg;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, attributeSet, phbrmr.JQAVH.ActionMode, i10, 0);
        setBackground(uvR31TdBsO5Vo.dUI84(phbrmr.JQAVH.ActionMode_background));
        this.ytgMq = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionMode_titleTextStyle, 0);
        this.lw3QOa = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionMode_subtitleTextStyle, 0);
        this.xINpNt2d = uvR31TdBsO5Vo.uTIfLNK0(phbrmr.JQAVH.ActionMode_height, 0);
        this.kEFka3 = uvR31TdBsO5Vo.uYRSwDm(phbrmr.JQAVH.ActionMode_closeItemLayout, phbrmr.W7Cnq5.abc_action_mode_close_item_material);
        uvR31TdBsO5Vo.c1pvtY();
    }
}
