package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.VI3TfJlk;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ZIAa4n;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.W7Cnq5;
import n61oxo9k.LksRT6;
import q2br1ibc.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetDialog extends VI3TfJlk {
    private rsd3jae.RFQ3AA8 backOrchestrator;
    private BottomSheetBehavior<FrameLayout> behavior;
    private FrameLayout bottomSheet;
    private BottomSheetBehavior.W7Cnq5 bottomSheetCallback;
    boolean cancelable;
    private boolean canceledOnTouchOutside;
    private boolean canceledOnTouchOutsideSet;
    private FrameLayout container;
    private CoordinatorLayout coordinator;
    boolean dismissWithAnimation;
    private XbU7b edgeToEdgeCallback;
    private boolean edgeToEdgeEnabled;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
            if (bottomSheetDialog.cancelable && bottomSheetDialog.isShowing() && BottomSheetDialog.this.shouldWindowCloseOnTouchOutside()) {
                BottomSheetDialog.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements View.OnTouchListener {
        public LNd998w() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            if (BottomSheetDialog.this.edgeToEdgeCallback != null) {
                BottomSheetDialog.this.behavior.removeBottomSheetCallback(BottomSheetDialog.this.edgeToEdgeCallback);
            }
            if (hTDmd != null) {
                BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
                bottomSheetDialog.edgeToEdgeCallback = new XbU7b(bottomSheetDialog.bottomSheet, hTDmd, null);
                BottomSheetDialog.this.edgeToEdgeCallback.aXYSYCVY(BottomSheetDialog.this.getWindow());
                BottomSheetDialog.this.behavior.addBottomSheetCallback(BottomSheetDialog.this.edgeToEdgeCallback);
            }
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.core.view.MY3jR {
        public RFQ3AA8() {
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            if (!BottomSheetDialog.this.cancelable) {
                lksRT6.rE2D9ww(false);
            } else {
                lksRT6.eszJ2B0a(1048576);
                lksRT6.rE2D9ww(true);
            }
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                BottomSheetDialog bottomSheetDialog = BottomSheetDialog.this;
                if (bottomSheetDialog.cancelable) {
                    bottomSheetDialog.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i10, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class XbU7b extends BottomSheetBehavior.W7Cnq5 {
        public final HTDmd aXYSYCVY;
        public Window eLbhX59K;
        public final Boolean eszJ2B0a;
        public boolean zDWsfFRp;

        public /* synthetic */ XbU7b(View view, HTDmd hTDmd, MY3jR mY3jR) {
            this(view, hTDmd);
        }

        public void aXYSYCVY(Window window) {
            if (this.eLbhX59K == window) {
                return;
            }
            this.eLbhX59K = window;
            if (window != null) {
                this.zDWsfFRp = ZIAa4n.aXYSYCVY(window, window.getDecorView()).eLbhX59K();
            }
        }

        public final void eszJ2B0a(View view) {
            if (view.getTop() < this.aXYSYCVY.uTIfLNK0()) {
                Window window = this.eLbhX59K;
                if (window != null) {
                    Boolean bool = this.eszJ2B0a;
                    com.google.android.material.internal.N1vNRFSd.osx7Pl0E(window, bool == null ? this.zDWsfFRp : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.aXYSYCVY.uTIfLNK0() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.eLbhX59K;
                if (window2 != null) {
                    com.google.android.material.internal.N1vNRFSd.osx7Pl0E(window2, this.zDWsfFRp);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onLayout(View view) {
            eszJ2B0a(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
            eszJ2B0a(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            eszJ2B0a(view);
        }

        public XbU7b(View view, HTDmd hTDmd) {
            this.aXYSYCVY = hTDmd;
            HicDZW materialShapeDrawable = BottomSheetBehavior.from(view).getMaterialShapeDrawable();
            ColorStateList colorStateListC1pvtY = materialShapeDrawable != null ? materialShapeDrawable.c1pvtY() : B7egvu.jAM6dcNA(view);
            if (colorStateListC1pvtY != null) {
                this.eszJ2B0a = Boolean.valueOf(rhrh7l5.MY3jR.oZ7qYn(colorStateListC1pvtY.getDefaultColor()));
                return;
            }
            Integer numOZ7qYn = ZKBAd.oZ7qYn(view);
            if (numOZ7qYn != null) {
                this.eszJ2B0a = Boolean.valueOf(rhrh7l5.MY3jR.oZ7qYn(numOZ7qYn.intValue()));
            } else {
                this.eszJ2B0a = null;
            }
        }
    }

    public BottomSheetDialog(Context context) {
        this(context, 0);
        this.edgeToEdgeEnabled = getContext().getTheme().obtainStyledAttributes(new int[]{g13xi.RFQ3AA8.enableEdgeToEdge}).getBoolean(0, false);
    }

    private FrameLayout ensureContainerAndBehavior() {
        if (this.container == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), g13xi.HicDZW.design_bottom_sheet_dialog, null);
            this.container = frameLayout;
            this.coordinator = (CoordinatorLayout) frameLayout.findViewById(W7Cnq5.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.container.findViewById(W7Cnq5.design_bottom_sheet);
            this.bottomSheet = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout2);
            this.behavior = bottomSheetBehaviorFrom;
            bottomSheetBehaviorFrom.addBottomSheetCallback(this.bottomSheetCallback);
            this.behavior.setHideable(this.cancelable);
            this.backOrchestrator = new rsd3jae.RFQ3AA8(this.behavior, this.bottomSheet);
        }
        return this.container;
    }

    private static int getThemeResId(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(g13xi.RFQ3AA8.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : Bv3FS.Theme_Design_Light_BottomSheetDialog;
    }

    @Deprecated
    public static void setLightStatusBar(View view, boolean z10) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    private void updateListeningForBackCallbacks() {
        rsd3jae.RFQ3AA8 rfq3aa8 = this.backOrchestrator;
        if (rfq3aa8 == null) {
            return;
        }
        if (this.cancelable) {
            rfq3aa8.eLbhX59K();
        } else {
            rfq3aa8.osx7Pl0E();
        }
    }

    private View wrapInBottomSheet(int i10, View view, ViewGroup.LayoutParams layoutParams) {
        ensureContainerAndBehavior();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.container.findViewById(W7Cnq5.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.edgeToEdgeEnabled) {
            B7egvu.oG3PNj(this.bottomSheet, new MY3jR());
        }
        this.bottomSheet.removeAllViews();
        if (layoutParams == null) {
            this.bottomSheet.addView(view);
        } else {
            this.bottomSheet.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(W7Cnq5.touch_outside).setOnClickListener(new AAnYcst());
        B7egvu.iQPti(this.bottomSheet, new RFQ3AA8());
        this.bottomSheet.setOnTouchListener(new LNd998w());
        return this.container;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (!this.dismissWithAnimation || behavior.getState() == 5) {
            super.cancel();
        } else {
            behavior.setState(5);
        }
    }

    public BottomSheetBehavior<FrameLayout> getBehavior() {
        if (this.behavior == null) {
            ensureContainerAndBehavior();
        }
        return this.behavior;
    }

    public boolean getDismissWithAnimation() {
        return this.dismissWithAnimation;
    }

    public boolean getEdgeToEdgeEnabled() {
        return this.edgeToEdgeEnabled;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.edgeToEdgeEnabled && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.container;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.coordinator;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            ZIAa4n.eLbhX59K(window, !z10);
            XbU7b xbU7b = this.edgeToEdgeCallback;
            if (xbU7b != null) {
                xbU7b.aXYSYCVY(window);
            }
        }
        updateListeningForBackCallbacks();
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        XbU7b xbU7b = this.edgeToEdgeCallback;
        if (xbU7b != null) {
            xbU7b.aXYSYCVY(null);
        }
        rsd3jae.RFQ3AA8 rfq3aa8 = this.backOrchestrator;
        if (rfq3aa8 != null) {
            rfq3aa8.osx7Pl0E();
        }
    }

    @Override // androidx.activity.Gyx10a, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 5) {
            return;
        }
        this.behavior.setState(4);
    }

    public void removeDefaultCallback() {
        this.behavior.removeBottomSheetCallback(this.bottomSheetCallback);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.cancelable != z10) {
            this.cancelable = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z10);
            }
            if (getWindow() != null) {
                updateListeningForBackCallbacks();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.cancelable) {
            this.cancelable = true;
        }
        this.canceledOnTouchOutside = z10;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(int i10) {
        super.setContentView(wrapInBottomSheet(i10, null, null));
    }

    public void setDismissWithAnimation(boolean z10) {
        this.dismissWithAnimation = z10;
    }

    public boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public BottomSheetDialog(Context context, int i10) {
        super(context, getThemeResId(context, i10));
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.bottomSheetCallback = new N1vNRFSd();
        supportRequestWindowFeature(1);
        this.edgeToEdgeEnabled = getContext().getTheme().obtainStyledAttributes(new int[]{g13xi.RFQ3AA8.enableEdgeToEdge}).getBoolean(0, false);
    }

    public BottomSheetDialog(Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z10, onCancelListener);
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.bottomSheetCallback = new N1vNRFSd();
        supportRequestWindowFeature(1);
        this.cancelable = z10;
        this.edgeToEdgeEnabled = getContext().getTheme().obtainStyledAttributes(new int[]{g13xi.RFQ3AA8.enableEdgeToEdge}).getBoolean(0, false);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends BottomSheetBehavior.W7Cnq5 {
        public N1vNRFSd() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View view, int i10) {
            if (i10 == 5) {
                BottomSheetDialog.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View view, float f10) {
        }
    }
}
