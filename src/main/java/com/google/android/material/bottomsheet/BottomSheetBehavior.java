package com.google.android.material.bottomsheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements rsd3jae.AAnYcst {
    private static final int CORNER_ANIMATION_DURATION = 500;
    static final int DEFAULT_SIGNIFICANT_VEL_THRESHOLD = 500;
    private static final int DEF_STYLE_RES = Bv3FS.Widget_Design_BottomSheet_Modal;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    private static final int INVALID_POSITION = -1;
    private static final int NO_MAX_SIZE = -1;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    static final int VIEW_INDEX_ACCESSIBILITY_DELEGATE_VIEW = 1;
    private static final int VIEW_INDEX_BOTTOM_SHEET = 0;
    WeakReference<View> accessibilityDelegateViewRef;
    int activePointerId;
    private ColorStateList backgroundTint;
    rsd3jae.XbU7b bottomContainerBackHelper;
    private final ArrayList<W7Cnq5> callbacks;
    private int childHeight;
    int collapsedOffset;
    private final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 dragCallback;
    private boolean draggable;
    float elevation;
    final SparseIntArray expandHalfwayActionIds;
    private boolean expandedCornersRemoved;
    int expandedOffset;
    private boolean fitToContents;
    int fitToContentsOffset;
    private int gestureInsetBottom;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio;
    private float hideFriction;
    boolean hideable;
    private boolean ignoreEvents;
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialY;
    private int insetBottom;
    private int insetTop;
    private ValueAnimator interpolatorAnimator;
    private int lastNestedScrollDy;
    int lastStableState;
    private boolean marginLeftSystemWindowInsets;
    private boolean marginRightSystemWindowInsets;
    private boolean marginTopSystemWindowInsets;
    private HicDZW materialShapeDrawable;
    private int maxHeight;
    private int maxWidth;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference<View> nestedScrollingChildRef;
    private boolean paddingBottomSystemWindowInsets;
    private boolean paddingLeftSystemWindowInsets;
    private boolean paddingRightSystemWindowInsets;
    private boolean paddingTopSystemWindowInsets;
    int parentHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightGestureInsetBuffer;
    private int peekHeightMin;
    private int saveFlags;
    private SFMiYa shapeAppearanceModelDefault;
    private boolean shouldRemoveExpandedCorners;
    private int significantVelocityThreshold;
    private boolean skipCollapsed;
    int state;
    private final BottomSheetBehavior<V>.GU39Hcg stateSettlingTracker;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings;
    private VelocityTracker velocityTracker;
    l3ox0gl.RFQ3AA8 viewDragHelper;
    WeakReference<V> viewRef;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomSheetBehavior.this.setStateInternal(5);
            WeakReference<V> weakReference = BottomSheetBehavior.this.viewRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            BottomSheetBehavior.this.viewRef.get().requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class LNd998w implements ZKBAd.LNd998w {
        public final /* synthetic */ boolean eszJ2B0a;

        public LNd998w(boolean z10) {
            this.eszJ2B0a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.ZKBAd.LNd998w
        public HTDmd eszJ2B0a(View view, HTDmd hTDmd, ZKBAd.N1vNRFSd n1vNRFSd) {
            boolean z10;
            xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn());
            xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = hTDmd.osx7Pl0E(HTDmd.VI3TfJlk.ivfTYNl());
            BottomSheetBehavior.this.insetTop = n1vNRFSdOsx7Pl0E.aXYSYCVY;
            boolean zYxejkub = ZKBAd.yxejkub(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.paddingBottomSystemWindowInsets) {
                BottomSheetBehavior.this.insetBottom = hTDmd.zPJpxWz();
                paddingBottom = n1vNRFSd.zDWsfFRp + BottomSheetBehavior.this.insetBottom;
            }
            if (BottomSheetBehavior.this.paddingLeftSystemWindowInsets) {
                paddingLeft = (zYxejkub ? n1vNRFSd.eLbhX59K : n1vNRFSd.eszJ2B0a) + n1vNRFSdOsx7Pl0E.eszJ2B0a;
            }
            if (BottomSheetBehavior.this.paddingRightSystemWindowInsets) {
                paddingRight = (zYxejkub ? n1vNRFSd.eszJ2B0a : n1vNRFSd.eLbhX59K) + n1vNRFSdOsx7Pl0E.eLbhX59K;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.marginLeftSystemWindowInsets) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = n1vNRFSdOsx7Pl0E.eszJ2B0a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.marginRightSystemWindowInsets) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = n1vNRFSdOsx7Pl0E.eLbhX59K;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.marginTopSystemWindowInsets) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = n1vNRFSdOsx7Pl0E.aXYSYCVY;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.eszJ2B0a) {
                BottomSheetBehavior.this.gestureInsetBottom = n1vNRFSdOsx7Pl0E2.zDWsfFRp;
            }
            if (!BottomSheetBehavior.this.paddingBottomSystemWindowInsets && !this.eszJ2B0a) {
                return hTDmd;
            }
            BottomSheetBehavior.this.jdF33N(false);
            return hTDmd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(View view, int i10) {
            this.njNibPNp = view;
            this.vo5p9AUA = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.eImdmIyv(this.njNibPNp, this.vo5p9AUA, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public long eszJ2B0a;

        public N1vNRFSd() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            return znp7wap.MY3jR.eLbhX59K(i10, BottomSheetBehavior.this.getExpandedOffset(), ivfTYNl(view));
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int ivfTYNl(View view) {
            return BottomSheetBehavior.this.oZ7qYn() ? BottomSheetBehavior.this.parentHeight : BottomSheetBehavior.this.collapsedOffset;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.hideable && bottomSheetBehavior.shouldHide(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.significantVelocityThreshold) || uYRSwDm(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.fitToContents || Math.abs(view.getTop() - BottomSheetBehavior.this.getExpandedOffset()) < Math.abs(view.getTop() - BottomSheetBehavior.this.halfExpandedOffset)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.fitToContents) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.halfExpandedOffset;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.collapsedOffset)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.collapsedOffset) || BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.fitToContentsOffset) < Math.abs(top - BottomSheetBehavior.this.collapsedOffset)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.fitToContents) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.halfExpandedOffset) >= Math.abs(top2 - BottomSheetBehavior.this.collapsedOffset) || BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.fitToContents) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.eszJ2B0a;
                if (BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.shouldExpandOnUpwardDrag(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.parentHeight)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.halfExpandedOffset) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.eImdmIyv(view, i10, bottomSheetBehavior4.shouldSkipSmoothAnimation());
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.dispatchOnSlide(i11);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.state;
            if (i11 == 1 || bottomSheetBehavior.touchingScrollingChild) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.activePointerId == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.nestedScrollingChildRef;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.eszJ2B0a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.viewRef;
            return weakReference2 != null && weakReference2.get() == view;
        }

        public final boolean uYRSwDm(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.parentHeight + bottomSheetBehavior.getExpandedOffset()) / 2;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.draggable) {
                BottomSheetBehavior.this.setStateInternal(1);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ValueAnimator.AnimatorUpdateListener {
        public RFQ3AA8() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.materialShapeDrawable != null) {
                BottomSheetBehavior.this.materialShapeDrawable.htsFy(fFloatValue);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements PGzD6265 {
        public final /* synthetic */ int eszJ2B0a;

        public XbU7b(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // n61oxo9k.PGzD6265
        public boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
            BottomSheetBehavior.this.setState(this.eszJ2B0a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.maxWidth = -1;
        this.maxHeight = -1;
        this.stateSettlingTracker = new GU39Hcg(this, null);
        this.halfExpandedRatio = HIDE_THRESHOLD;
        this.elevation = -1.0f;
        this.draggable = true;
        this.state = 4;
        this.lastStableState = 4;
        this.hideFriction = HIDE_FRICTION;
        this.callbacks = new ArrayList<>();
        this.initialY = -1;
        this.expandHalfwayActionIds = new SparseIntArray();
        this.dragCallback = new N1vNRFSd();
    }

    public static <V extends View> BottomSheetBehavior<V> from(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private void oyaOvpOs() {
        this.activePointerId = -1;
        this.initialY = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    public final void aXYSYCVY() {
        int iOsx7Pl0E = osx7Pl0E();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - iOsx7Pl0E, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - iOsx7Pl0E;
        }
    }

    public void addBottomSheetCallback(W7Cnq5 w7Cnq5) {
        if (this.callbacks.contains(w7Cnq5)) {
            return;
        }
        this.callbacks.add(w7Cnq5);
    }

    public final void bsO5Vo(View view, Runnable runnable) {
        if (jAM6dcNA(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    public final boolean c1pvtY() {
        if (this.viewDragHelper != null) {
            return this.draggable || this.state == 1;
        }
        return false;
    }

    public float calculateSlideOffset() {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            return -1.0f;
        }
        return dUI84(this.viewRef.get().getTop());
    }

    @Override // rsd3jae.AAnYcst
    public void cancelBackProgress() {
        rsd3jae.XbU7b xbU7b = this.bottomContainerBackHelper;
        if (xbU7b == null) {
            return;
        }
        xbU7b.osx7Pl0E();
    }

    public final float dUI84(int i10) {
        float f10;
        float expandedOffset;
        int i11 = this.collapsedOffset;
        if (i10 > i11 || i11 == getExpandedOffset()) {
            int i12 = this.collapsedOffset;
            f10 = i12 - i10;
            expandedOffset = this.parentHeight - i12;
        } else {
            int i13 = this.collapsedOffset;
            f10 = i13 - i10;
            expandedOffset = i13 - getExpandedOffset();
        }
        return f10 / expandedOffset;
    }

    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    public void dispatchOnSlide(int i10) {
        V v10 = this.viewRef.get();
        if (v10 == null || this.callbacks.isEmpty()) {
            return;
        }
        float fDUI84 = dUI84(i10);
        for (int i11 = 0; i11 < this.callbacks.size(); i11++) {
            this.callbacks.get(i11).onSlide(v10, fDUI84);
        }
    }

    public final void eImdmIyv(View view, int i10, boolean z10) {
        int iUYRSwDm = uYRSwDm(i10);
        l3ox0gl.RFQ3AA8 rfq3aa8 = this.viewDragHelper;
        if (rfq3aa8 == null || (!z10 ? rfq3aa8.m7KrVcu(view, view.getLeft(), iUYRSwDm) : rfq3aa8.fIz14cTt(view.getLeft(), iUYRSwDm))) {
            setStateInternal(i10);
            return;
        }
        setStateInternal(2);
        nyeBEo(i10, true);
        this.stateSettlingTracker.eLbhX59K(i10);
    }

    public final float eLbhX59K(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    public final void eTQUrp(View view, int i10) {
        if (view == null) {
            return;
        }
        rjljd6i(view, i10);
        if (!this.fitToContents && this.state != 6) {
            this.expandHalfwayActionIds.put(i10, eszJ2B0a(view, Lx1jI.bottomsheet_action_expand_halfway, 6));
        }
        if (this.hideable && isHideableWhenDragging() && this.state != 5) {
            rtsRj(view, LksRT6.MY3jR.eImdmIyv, 5);
        }
        int i11 = this.state;
        if (i11 == 3) {
            rtsRj(view, LksRT6.MY3jR.c1pvtY, this.fitToContents ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            rtsRj(view, LksRT6.MY3jR.sMxPLer, this.fitToContents ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            rtsRj(view, LksRT6.MY3jR.c1pvtY, 4);
            rtsRj(view, LksRT6.MY3jR.sMxPLer, 3);
        }
    }

    public final int eszJ2B0a(View view, int i10, int i11) {
        return B7egvu.eLbhX59K(view, view.getResources().getString(i10), zPJpxWz(i11));
    }

    public View findScrollingChild(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (B7egvu.gOqrBax(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i10));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
        }
        return null;
    }

    public rsd3jae.XbU7b getBackHelper() {
        return this.bottomContainerBackHelper;
    }

    public int getExpandedOffset() {
        if (this.fitToContents) {
            return this.fitToContentsOffset;
        }
        return Math.max(this.expandedOffset, this.paddingTopSystemWindowInsets ? 0 : this.insetTop);
    }

    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    public float getHideFriction() {
        return this.hideFriction;
    }

    public int getLastStableState() {
        return this.lastStableState;
    }

    public HicDZW getMaterialShapeDrawable() {
        return this.materialShapeDrawable;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getPeekHeight() {
        if (this.peekHeightAuto) {
            return -1;
        }
        return this.peekHeight;
    }

    public int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    public int getSaveFlags() {
        return this.saveFlags;
    }

    public int getSignificantVelocityThreshold() {
        return this.significantVelocityThreshold;
    }

    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    public int getState() {
        return this.state;
    }

    @Override // rsd3jae.AAnYcst
    public void handleBackInvoked() {
        rsd3jae.XbU7b xbU7b = this.bottomContainerBackHelper;
        if (xbU7b == null) {
            return;
        }
        androidx.activity.AAnYcst aAnYcstELbhX59K = xbU7b.eLbhX59K();
        if (aAnYcstELbhX59K == null || Build.VERSION.SDK_INT < 34) {
            setState(this.hideable ? 5 : 4);
        } else if (this.hideable) {
            this.bottomContainerBackHelper.oZ7qYn(aAnYcstELbhX59K, new AAnYcst());
        } else {
            this.bottomContainerBackHelper.rjljd6i(aAnYcstELbhX59K, null);
            setState(4);
        }
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    public boolean isFitToContents() {
        return this.fitToContents;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    public boolean isHideable() {
        return this.hideable;
    }

    public boolean isHideableWhenDragging() {
        return true;
    }

    public boolean isNestedScrollingCheckEnabled() {
        return true;
    }

    public boolean isShouldRemoveExpandedCorners() {
        return this.shouldRemoveExpandedCorners;
    }

    public final float ivfTYNl() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        if (this.materialShapeDrawable == null || (weakReference = this.viewRef) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        V v10 = this.viewRef.get();
        if (!mTWLV() || (rootWindowInsets = v10.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(eLbhX59K(this.materialShapeDrawable.d3penA(), rootWindowInsets.getRoundedCorner(0)), eLbhX59K(this.materialShapeDrawable.f4bPf(), rootWindowInsets.getRoundedCorner(1)));
    }

    public final boolean jAM6dcNA(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && B7egvu.hOK23P5(view);
    }

    public final void jdF33N(boolean z10) {
        V v10;
        if (this.viewRef != null) {
            aXYSYCVY();
            if (this.state != 4 || (v10 = this.viewRef.get()) == null) {
                return;
            }
            if (z10) {
                setState(4);
            } else {
                v10.requestLayout();
            }
        }
    }

    public final void mK94T() {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null) {
            eTQUrp(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.accessibilityDelegateViewRef;
        if (weakReference2 != null) {
            eTQUrp(weakReference2.get(), 1);
        }
    }

    public final boolean mTWLV() {
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            this.viewRef.get().getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void n84TFkA9(SavedState savedState) {
        int i10 = this.saveFlags;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.peekHeight = savedState.vo5p9AUA;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.fitToContents = savedState.gmzPK;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.hideable = savedState.zYD7SXW6;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.skipCollapsed = savedState.xINpNt2d;
        }
    }

    public final void nyeBEo(int i10, boolean z10) {
        boolean zRJCQt16;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.expandedCornersRemoved == (zRJCQt16 = rJCQt16()) || this.materialShapeDrawable == null) {
            return;
        }
        this.expandedCornersRemoved = zRJCQt16;
        if (!z10 || (valueAnimator = this.interpolatorAnimator) == null) {
            ValueAnimator valueAnimator2 = this.interpolatorAnimator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.interpolatorAnimator.cancel();
            }
            this.materialShapeDrawable.htsFy(this.expandedCornersRemoved ? ivfTYNl() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.interpolatorAnimator.reverse();
        } else {
            this.interpolatorAnimator.setFloatValues(this.materialShapeDrawable.eImdmIyv(), zRJCQt16 ? ivfTYNl() : 1.0f);
            this.interpolatorAnimator.start();
        }
    }

    public final boolean oZ7qYn() {
        return isHideable() && isHideableWhenDragging();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.viewRef = null;
        this.viewDragHelper = null;
        this.bottomContainerBackHelper = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
        this.bottomContainerBackHelper = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        l3ox0gl.RFQ3AA8 rfq3aa8;
        if (!view.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            oyaOvpOs();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.initialY = (int) motionEvent.getY();
            if (this.state != 2) {
                WeakReference<View> weakReference = this.nestedScrollingChildRef;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.isPointInChildBounds(view2, x10, this.initialY)) {
                    this.activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !coordinatorLayout.isPointInChildBounds(view, x10, this.initialY);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (!this.ignoreEvents && (rfq3aa8 = this.viewDragHelper) != null && rfq3aa8.sVizei(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
        View view3 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.ignoreEvents || this.state == 1 || coordinatorLayout.isPointInChildBounds(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.viewDragHelper == null || (i10 = this.initialY) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.viewDragHelper.eTQUrp())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (B7egvu.sMxPLer(coordinatorLayout) && !B7egvu.sMxPLer(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.design_bottom_sheet_peek_height_min);
            sMxPLer(v10);
            B7egvu.oZuW0(v10, new com.google.android.material.bottomsheet.N1vNRFSd(v10));
            this.viewRef = new WeakReference<>(v10);
            this.bottomContainerBackHelper = new rsd3jae.XbU7b(v10);
            HicDZW hicDZW = this.materialShapeDrawable;
            if (hicDZW != null) {
                B7egvu.ax4dV(v10, hicDZW);
                HicDZW hicDZW2 = this.materialShapeDrawable;
                float fN84TFkA9 = this.elevation;
                if (fN84TFkA9 == -1.0f) {
                    fN84TFkA9 = B7egvu.n84TFkA9(v10);
                }
                hicDZW2.akPTh9t(fN84TFkA9);
            } else {
                ColorStateList colorStateList = this.backgroundTint;
                if (colorStateList != null) {
                    B7egvu.asrpyB(v10, colorStateList);
                }
            }
            mK94T();
            if (B7egvu.c1pvtY(v10) == 0) {
                B7egvu.aB0u11(v10, 1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = l3ox0gl.RFQ3AA8.mTWLV(coordinatorLayout, this.dragCallback);
        }
        int top = v10.getTop();
        coordinatorLayout.onLayoutChild(v10, i10);
        this.parentWidth = coordinatorLayout.getWidth();
        this.parentHeight = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.childHeight = height;
        int iMin = this.parentHeight;
        int i11 = iMin - height;
        int i12 = this.insetTop;
        if (i11 < i12) {
            if (this.paddingTopSystemWindowInsets) {
                int i13 = this.maxHeight;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.childHeight = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.maxHeight;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.childHeight = iMin2;
            }
        }
        this.fitToContentsOffset = Math.max(0, this.parentHeight - this.childHeight);
        zDWsfFRp();
        aXYSYCVY();
        int i15 = this.state;
        if (i15 == 3) {
            B7egvu.akPTh9t(v10, getExpandedOffset());
        } else if (i15 == 6) {
            B7egvu.akPTh9t(v10, this.halfExpandedOffset);
        } else if (this.hideable && i15 == 5) {
            B7egvu.akPTh9t(v10, this.parentHeight);
        } else if (i15 == 4) {
            B7egvu.akPTh9t(v10, this.collapsedOffset);
        } else if (i15 == 1 || i15 == 2) {
            B7egvu.akPTh9t(v10, top - v10.getTop());
        }
        nyeBEo(this.state, false);
        this.nestedScrollingChildRef = new WeakReference<>(findScrollingChild(v10));
        for (int i16 = 0; i16 < this.callbacks.size(); i16++) {
            this.callbacks.get(i16).onLayout(v10);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(uTIfLNK0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.maxWidth, marginLayoutParams.width), uTIfLNK0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.maxHeight, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference<View> weakReference;
        return isNestedScrollingCheckEnabled() && (weakReference = this.nestedScrollingChildRef) != null && view2 == weakReference.get() && (this.state != 3 || super.onNestedPreFling(coordinatorLayout, view, view2, f10, f11));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        View view3 = weakReference != null ? weakReference.get() : null;
        if (!isNestedScrollingCheckEnabled() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (i13 < getExpandedOffset()) {
                    int expandedOffset = top - getExpandedOffset();
                    iArr[1] = expandedOffset;
                    B7egvu.akPTh9t(view, -expandedOffset);
                    setStateInternal(3);
                } else {
                    if (!this.draggable) {
                        return;
                    }
                    iArr[1] = i11;
                    B7egvu.akPTh9t(view, -i11);
                    setStateInternal(1);
                }
            } else if (i11 < 0 && !view2.canScrollVertically(-1)) {
                if (i13 > this.collapsedOffset && !oZ7qYn()) {
                    int i14 = top - this.collapsedOffset;
                    iArr[1] = i14;
                    B7egvu.akPTh9t(view, -i14);
                    setStateInternal(4);
                } else {
                    if (!this.draggable) {
                        return;
                    }
                    iArr[1] = i11;
                    B7egvu.akPTh9t(view, -i11);
                    setStateInternal(1);
                }
            }
            dispatchOnSlide(view.getTop());
            this.lastNestedScrollDy = i11;
            this.nestedScrolled = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v10, savedState.getSuperState());
        n84TFkA9(savedState);
        int i10 = savedState.njNibPNp;
        if (i10 == 1 || i10 == 2) {
            this.state = 4;
            this.lastStableState = 4;
        } else {
            this.state = i10;
            this.lastStableState = i10;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v10), this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference<View> weakReference;
        int i11 = 3;
        if (view.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        if (!isNestedScrollingCheckEnabled() || ((weakReference = this.nestedScrollingChildRef) != null && view2 == weakReference.get() && this.nestedScrolled)) {
            if (this.lastNestedScrollDy > 0) {
                if (!this.fitToContents && view.getTop() > this.halfExpandedOffset) {
                    i11 = 6;
                }
            } else if (this.hideable && shouldHide(view, yxejkub())) {
                i11 = 5;
            } else if (this.lastNestedScrollDy == 0) {
                int top = view.getTop();
                if (!this.fitToContents) {
                    int i12 = this.halfExpandedOffset;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.collapsedOffset)) {
                            if (shouldSkipHalfExpandedStateWhenDragging()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.collapsedOffset)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.fitToContentsOffset) >= Math.abs(top - this.collapsedOffset)) {
                    i11 = 4;
                }
            } else {
                if (!this.fitToContents) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.halfExpandedOffset) < Math.abs(top2 - this.collapsedOffset)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            eImdmIyv(view, i11, false);
            this.nestedScrolled = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        if (c1pvtY()) {
            this.viewDragHelper.z3luKc(motionEvent);
        }
        if (actionMasked == 0) {
            oyaOvpOs();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (c1pvtY() && actionMasked == 2 && !this.ignoreEvents && Math.abs(this.initialY - motionEvent.getY()) > this.viewDragHelper.eTQUrp()) {
            this.viewDragHelper.eLbhX59K(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.ignoreEvents;
    }

    public final int osx7Pl0E() {
        int i10;
        if (this.peekHeightAuto) {
            return Math.min(Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16)), this.childHeight) + this.insetBottom;
        }
        return (this.gestureInsetBottomIgnored || this.paddingBottomSystemWindowInsets || (i10 = this.gestureInsetBottom) <= 0) ? this.peekHeight + this.insetBottom : Math.max(this.peekHeight, i10 + this.peekHeightGestureInsetBuffer);
    }

    public final void q1ORKN() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(ivfTYNl(), 1.0f);
        this.interpolatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new RFQ3AA8());
    }

    public final void qLLw0g(Context context) {
        if (this.shapeAppearanceModelDefault == null) {
            return;
        }
        HicDZW hicDZW = new HicDZW(this.shapeAppearanceModelDefault);
        this.materialShapeDrawable = hicDZW;
        hicDZW.sVizei(context);
        ColorStateList colorStateList = this.backgroundTint;
        if (colorStateList != null) {
            this.materialShapeDrawable.oqgjooY(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.materialShapeDrawable.setTint(typedValue.data);
    }

    public final boolean rJCQt16() {
        if (this.state == 3) {
            return this.shouldRemoveExpandedCorners || mTWLV();
        }
        return false;
    }

    public void removeBottomSheetCallback(W7Cnq5 w7Cnq5) {
        this.callbacks.remove(w7Cnq5);
    }

    public final void rjljd6i(View view, int i10) {
        if (view == null) {
            return;
        }
        B7egvu.supclA(view, 524288);
        B7egvu.supclA(view, 262144);
        B7egvu.supclA(view, 1048576);
        int i11 = this.expandHalfwayActionIds.get(i10, -1);
        if (i11 != -1) {
            B7egvu.supclA(view, i11);
            this.expandHalfwayActionIds.delete(i10);
        }
    }

    public final void rtsRj(View view, LksRT6.MY3jR mY3jR, int i10) {
        B7egvu.qCP0O(view, mY3jR, null, zPJpxWz(i10));
    }

    public final void sMxPLer(View view) {
        boolean z10 = (Build.VERSION.SDK_INT < 29 || isGestureInsetBottomIgnored() || this.peekHeightAuto) ? false : true;
        if (this.paddingBottomSystemWindowInsets || this.paddingLeftSystemWindowInsets || this.paddingRightSystemWindowInsets || this.marginLeftSystemWindowInsets || this.marginRightSystemWindowInsets || this.marginTopSystemWindowInsets || z10) {
            ZKBAd.osx7Pl0E(view, new LNd998w(z10));
        }
    }

    public void setAccessibilityDelegateView(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.accessibilityDelegateViewRef) == null) {
            this.accessibilityDelegateViewRef = new WeakReference<>(view);
            eTQUrp(view, 1);
        } else {
            rjljd6i(weakReference.get(), 1);
            this.accessibilityDelegateViewRef = null;
        }
    }

    @Deprecated
    public void setBottomSheetCallback(W7Cnq5 w7Cnq5) {
        this.callbacks.clear();
        if (w7Cnq5 != null) {
            this.callbacks.add(w7Cnq5);
        }
    }

    public void setDraggable(boolean z10) {
        this.draggable = z10;
    }

    public void setExpandedOffset(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.expandedOffset = i10;
        nyeBEo(this.state, true);
    }

    public void setFitToContents(boolean z10) {
        if (this.fitToContents == z10) {
            return;
        }
        this.fitToContents = z10;
        if (this.viewRef != null) {
            aXYSYCVY();
        }
        setStateInternal((this.fitToContents && this.state == 6) ? 3 : this.state);
        nyeBEo(this.state, true);
        mK94T();
    }

    public void setGestureInsetBottomIgnored(boolean z10) {
        this.gestureInsetBottomIgnored = z10;
    }

    public void setHalfExpandedRatio(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f10;
        if (this.viewRef != null) {
            zDWsfFRp();
        }
    }

    public void setHideFriction(float f10) {
        this.hideFriction = f10;
    }

    public void setHideable(boolean z10) {
        if (this.hideable != z10) {
            this.hideable = z10;
            if (!z10 && this.state == 5) {
                setState(4);
            }
            mK94T();
        }
    }

    public void setHideableInternal(boolean z10) {
        this.hideable = z10;
    }

    public void setMaxHeight(int i10) {
        this.maxHeight = i10;
    }

    public void setMaxWidth(int i10) {
        this.maxWidth = i10;
    }

    public void setPeekHeight(int i10) {
        setPeekHeight(i10, false);
    }

    public void setSaveFlags(int i10) {
        this.saveFlags = i10;
    }

    public void setShouldRemoveExpandedCorners(boolean z10) {
        if (this.shouldRemoveExpandedCorners != z10) {
            this.shouldRemoveExpandedCorners = z10;
            nyeBEo(getState(), true);
        }
    }

    public void setSignificantVelocityThreshold(int i10) {
        this.significantVelocityThreshold = i10;
    }

    public void setSkipCollapsed(boolean z10) {
        this.skipCollapsed = z10;
    }

    public void setState(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (this.hideable || i10 != 5) {
            int i11 = (i10 == 6 && this.fitToContents && uYRSwDm(i10) <= this.fitToContentsOffset) ? 3 : i10;
            WeakReference<V> weakReference = this.viewRef;
            if (weakReference == null || weakReference.get() == null) {
                setStateInternal(i10);
            } else {
                V v10 = this.viewRef.get();
                bsO5Vo(v10, new MY3jR(v10, i11));
            }
        }
    }

    public void setStateInternal(int i10) {
        V v10;
        if (this.state == i10) {
            return;
        }
        this.state = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.hideable && i10 == 5)) {
            this.lastStableState = i10;
        }
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            wtGiK9b(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            wtGiK9b(false);
        }
        nyeBEo(i10, true);
        for (int i11 = 0; i11 < this.callbacks.size(); i11++) {
            this.callbacks.get(i11).onStateChanged(v10, i10);
        }
        mK94T();
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z10) {
        this.updateImportantForAccessibilityOnSiblings = z10;
    }

    public boolean shouldExpandOnUpwardDrag(long j10, float f10) {
        return false;
    }

    public boolean shouldHide(View view, float f10) {
        if (this.skipCollapsed) {
            return true;
        }
        if (isHideableWhenDragging() && view.getTop() >= this.collapsedOffset) {
            return Math.abs((((float) view.getTop()) + (f10 * this.hideFriction)) - ((float) this.collapsedOffset)) / ((float) osx7Pl0E()) > HIDE_THRESHOLD;
        }
        return false;
    }

    public boolean shouldSkipHalfExpandedStateWhenDragging() {
        return false;
    }

    public boolean shouldSkipSmoothAnimation() {
        return true;
    }

    @Override // rsd3jae.AAnYcst
    public void startBackProgress(androidx.activity.AAnYcst aAnYcst) {
        rsd3jae.XbU7b xbU7b = this.bottomContainerBackHelper;
        if (xbU7b == null) {
            return;
        }
        xbU7b.zPJpxWz(aAnYcst);
    }

    public final int uTIfLNK0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    public final int uYRSwDm(int i10) {
        if (i10 == 3) {
            return getExpandedOffset();
        }
        if (i10 == 4) {
            return this.collapsedOffset;
        }
        if (i10 == 5) {
            return this.parentHeight;
        }
        if (i10 == 6) {
            return this.halfExpandedOffset;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    @Override // rsd3jae.AAnYcst
    public void updateBackProgress(androidx.activity.AAnYcst aAnYcst) {
        rsd3jae.XbU7b xbU7b = this.bottomContainerBackHelper;
        if (xbU7b == null) {
            return;
        }
        xbU7b.q1ORKN(aAnYcst);
    }

    public final void wtGiK9b(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.importantForAccessibilityMap != null) {
                    return;
                } else {
                    this.importantForAccessibilityMap = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.viewRef.get()) {
                    if (z10) {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.updateImportantForAccessibilityOnSiblings) {
                            B7egvu.aB0u11(childAt, 4);
                        }
                    } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                        B7egvu.aB0u11(childAt, this.importantForAccessibilityMap.get(childAt).intValue());
                    }
                }
            }
            if (!z10) {
                this.importantForAccessibilityMap = null;
            } else if (this.updateImportantForAccessibilityOnSiblings) {
                this.viewRef.get().sendAccessibilityEvent(8);
            }
        }
    }

    public final float yxejkub() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    public final void zDWsfFRp() {
        this.halfExpandedOffset = (int) (this.parentHeight * (1.0f - this.halfExpandedRatio));
    }

    public final PGzD6265 zPJpxWz(int i10) {
        return new XbU7b(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg {
        public boolean aXYSYCVY;
        public final Runnable eLbhX59K;
        public int eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GU39Hcg.this.aXYSYCVY = false;
                l3ox0gl.RFQ3AA8 rfq3aa8 = BottomSheetBehavior.this.viewDragHelper;
                if (rfq3aa8 != null && rfq3aa8.uYRSwDm(true)) {
                    GU39Hcg gU39Hcg = GU39Hcg.this;
                    gU39Hcg.eLbhX59K(gU39Hcg.eszJ2B0a);
                    return;
                }
                GU39Hcg gU39Hcg2 = GU39Hcg.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.state == 2) {
                    bottomSheetBehavior.setStateInternal(gU39Hcg2.eszJ2B0a);
                }
            }
        }

        public GU39Hcg() {
            this.eLbhX59K = new MY3jR();
        }

        public void eLbhX59K(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.viewRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.eszJ2B0a = i10;
            if (this.aXYSYCVY) {
                return;
            }
            B7egvu.oFBLnx7(BottomSheetBehavior.this.viewRef.get(), this.eLbhX59K);
            this.aXYSYCVY = true;
        }

        public /* synthetic */ GU39Hcg(BottomSheetBehavior bottomSheetBehavior, MY3jR mY3jR) {
            this();
        }
    }

    public final void setPeekHeight(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.peekHeightAuto) {
                return;
            } else {
                this.peekHeightAuto = true;
            }
        } else {
            if (!this.peekHeightAuto && this.peekHeight == i10) {
                return;
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i10);
        }
        jdF33N(z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean gmzPK;
        public final int njNibPNp;
        public int vo5p9AUA;
        public boolean xINpNt2d;
        public boolean zYD7SXW6;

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
                return new SavedState(parcel, (ClassLoader) null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
            this.gmzPK = parcel.readInt() == 1;
            this.zYD7SXW6 = parcel.readInt() == 1;
            this.xINpNt2d = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
            parcel.writeInt(this.gmzPK ? 1 : 0);
            parcel.writeInt(this.zYD7SXW6 ? 1 : 0);
            parcel.writeInt(this.xINpNt2d ? 1 : 0);
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.njNibPNp = bottomSheetBehavior.state;
            this.vo5p9AUA = bottomSheetBehavior.peekHeight;
            this.gmzPK = bottomSheetBehavior.fitToContents;
            this.zYD7SXW6 = bottomSheetBehavior.hideable;
            this.xINpNt2d = bottomSheetBehavior.skipCollapsed;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.maxWidth = -1;
        this.maxHeight = -1;
        this.stateSettlingTracker = new GU39Hcg(this, null);
        this.halfExpandedRatio = HIDE_THRESHOLD;
        this.elevation = -1.0f;
        this.draggable = true;
        this.state = 4;
        this.lastStableState = 4;
        this.hideFriction = HIDE_FRICTION;
        this.callbacks = new ArrayList<>();
        this.initialY = -1;
        this.expandHalfwayActionIds = new SparseIntArray();
        this.dragCallback = new N1vNRFSd();
        this.peekHeightGestureInsetBuffer = context.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.BottomSheetBehavior_Layout);
        int i11 = VVpVRy.BottomSheetBehavior_Layout_backgroundTint;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.backgroundTint = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, i11);
        }
        if (typedArrayObtainStyledAttributes.hasValue(VVpVRy.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.shapeAppearanceModelDefault = SFMiYa.ivfTYNl(context, attributeSet, g13xi.RFQ3AA8.bottomSheetStyle, DEF_STYLE_RES).uTIfLNK0();
        }
        qLLw0g(context);
        q1ORKN();
        this.elevation = typedArrayObtainStyledAttributes.getDimension(VVpVRy.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i12 = VVpVRy.BottomSheetBehavior_Layout_android_maxWidth;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, -1));
        }
        int i13 = VVpVRy.BottomSheetBehavior_Layout_android_maxHeight;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = VVpVRy.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i14);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i10);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, -1));
        }
        setHideable(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setSkipCollapsed(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(typedArrayObtainStyledAttributes.getInt(VVpVRy.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        setHalfExpandedRatio(typedArrayObtainStyledAttributes.getFloat(VVpVRy.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, HIDE_THRESHOLD));
        int i15 = VVpVRy.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i15);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            setExpandedOffset(typedValuePeekValue2.data);
        } else {
            setExpandedOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i15, 0));
        }
        setSignificantVelocityThreshold(typedArrayObtainStyledAttributes.getInt(VVpVRy.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.paddingBottomSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.paddingLeftSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.paddingRightSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.paddingTopSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.marginLeftSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.marginRightSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.marginTopSystemWindowInsets = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.shouldRemoveExpandedCorners = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArrayObtainStyledAttributes.recycle();
        this.maximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class W7Cnq5 {
        public abstract void onSlide(View view, float f10);

        public abstract void onStateChanged(View view, int i10);

        public void onLayout(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}
