package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    public static final int i2VlO = Bv3FS.Widget_Material3_BottomSheet_DragHandle;
    public final BottomSheetBehavior.W7Cnq5 dNE3s;
    public final String fdmP9GD;
    public boolean gmzPK;
    public final AccessibilityManager njNibPNp;
    public final String pz7TsV;
    public BottomSheetBehavior vo5p9AUA;
    public final String vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.core.view.MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.core.view.MY3jR
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.rjljd6i();
            }
        }
    }

    public BottomSheetDragHandleView(Context context) {
        this(context, null);
    }

    public static View qLLw0g(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.vo5p9AUA;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.removeBottomSheetCallback(this.dNE3s);
            this.vo5p9AUA.setAccessibilityDelegateView(null);
        }
        this.vo5p9AUA = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setAccessibilityDelegateView(this);
            q1ORKN(this.vo5p9AUA.getState());
            this.vo5p9AUA.addBottomSheetCallback(this.dNE3s);
        }
        uTIfLNK0();
    }

    public final void oZ7qYn(String str) {
        if (this.njNibPNp == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        accessibilityEventObtain.getText().add(str);
        this.njNibPNp.sendAccessibilityEvent(accessibilityEventObtain);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z10) {
        this.gmzPK = z10;
        uTIfLNK0();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(zPJpxWz());
        AccessibilityManager accessibilityManager = this.njNibPNp;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.njNibPNp.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.njNibPNp;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public final void q1ORKN(int i10) {
        if (i10 == 4) {
            this.xINpNt2d = true;
        } else if (i10 == 3) {
            this.xINpNt2d = false;
        }
        B7egvu.qCP0O(this, LksRT6.MY3jR.rjljd6i, this.xINpNt2d ? this.fdmP9GD : this.vskcqLTQ, new PGzD6265() { // from class: com.google.android.material.bottomsheet.LNd998w
            @Override // n61oxo9k.PGzD6265
            public final boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
                return this.eszJ2B0a.rjljd6i();
            }
        });
    }

    public final boolean rjljd6i() {
        boolean z10 = false;
        if (!this.zYD7SXW6) {
            return false;
        }
        oZ7qYn(this.pz7TsV);
        if (!this.vo5p9AUA.isFitToContents() && !this.vo5p9AUA.shouldSkipHalfExpandedStateWhenDragging()) {
            z10 = true;
        }
        int state = this.vo5p9AUA.getState();
        int i10 = 6;
        int i11 = 3;
        if (state == 4) {
            if (!z10) {
                i10 = i11;
            }
        } else if (state != 3) {
            if (!this.xINpNt2d) {
                i11 = 4;
            }
            i10 = i11;
        } else if (!z10) {
            i10 = 4;
        }
        this.vo5p9AUA.setState(i10);
        return true;
    }

    public final void uTIfLNK0() {
        this.zYD7SXW6 = this.gmzPK && this.vo5p9AUA != null;
        B7egvu.aB0u11(this, this.vo5p9AUA == null ? 2 : 1);
        setClickable(this.zYD7SXW6);
    }

    public final BottomSheetBehavior zPJpxWz() {
        View viewQLLw0g = this;
        while (true) {
            viewQLLw0g = qLLw0g(viewQLLw0g);
            if (viewQLLw0g == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = viewQLLw0g.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
                if (behavior instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) behavior;
                }
            }
        }
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(Context context, AttributeSet attributeSet, int i10) {
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i2VlO), attributeSet, i10);
        this.fdmP9GD = getResources().getString(Lx1jI.bottomsheet_action_expand);
        this.vskcqLTQ = getResources().getString(Lx1jI.bottomsheet_action_collapse);
        this.pz7TsV = getResources().getString(Lx1jI.bottomsheet_drag_handle_clicked);
        this.dNE3s = new MY3jR();
        this.njNibPNp = (AccessibilityManager) getContext().getSystemService("accessibility");
        uTIfLNK0();
        B7egvu.iQPti(this, new AAnYcst());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BottomSheetBehavior.W7Cnq5 {
        public MY3jR() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            BottomSheetDragHandleView.this.q1ORKN(i10);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
        }
    }
}
