package androidx.recyclerview.widget;

import Z1.RXa.UMYqOM;
import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.B7egvu;
import androidx.core.view.Q5YIo;
import androidx.core.view.ZKBAd;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.GMtmhHQ {
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled = false;
    static final PGzD6265 sDefaultEdgeEffectFactory;
    static final Interpolator sQuinticInterpolator;
    static boolean sVerboseLoggingEnabled = false;
    androidx.recyclerview.widget.XR9Xco mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    GU39Hcg mAdapter;
    androidx.recyclerview.widget.MY3jR mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private Lx1jI mChildDrawingOrderCallback;
    androidx.recyclerview.widget.XbU7b mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private Bv3FS mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    androidx.recyclerview.widget.VVpVRy mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private O5Z56VT6 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    VVpVRy mItemAnimator;
    private VVpVRy.MY3jR mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<U080F> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    VI3TfJlk mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final H8UuVVi mObserver;
    private List<Gyx10a> mOnChildAttachStateListeners;
    private NUIvmoc mOnFlingListener;
    private final ArrayList<O5Z56VT6> mOnItemTouchListeners;
    final List<GMtmhHQ> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    androidx.recyclerview.widget.VVpVRy.AAnYcst mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final Jg4Z0Io9 mRecycler;
    XR9Xco mRecyclerListener;
    final List<XR9Xco> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private AXWzg4r mScrollListener;
    private List<AXWzg4r> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private ZKBAd mScrollingChildHelper;
    final IMpOqqn mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final ItX6BnZf mViewFlinger;
    private final androidx.recyclerview.widget.AliKj1I.AAnYcst mViewInfoProcessCallback;
    final androidx.recyclerview.widget.AliKj1I mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VVpVRy vVpVRy = RecyclerView.this.mItemAnimator;
            if (vVpVRy != null) {
                vVpVRy.n84TFkA9();
            }
            RecyclerView.this.mPostedAnimatorRunner = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class AliKj1I {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS {
        public abstract EdgeEffect eszJ2B0a(RecyclerView recyclerView, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg {
        private final HicDZW mObservable = new HicDZW();
        private boolean mHasStableIds = false;
        private MY3jR mStateRestorationPolicy = MY3jR.ALLOW;

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void bindViewHolder(GMtmhHQ gMtmhHQ, int i10) {
            boolean z10 = gMtmhHQ.mBindingAdapter == null;
            if (z10) {
                gMtmhHQ.mPosition = i10;
                if (hasStableIds()) {
                    gMtmhHQ.mItemId = getItemId(i10);
                }
                gMtmhHQ.setFlags(1, 519);
                p4g65ppv.VI3TfJlk.eszJ2B0a(RecyclerView.TRACE_BIND_VIEW_TAG);
            }
            gMtmhHQ.mBindingAdapter = this;
            if (RecyclerView.sDebugAssertionsEnabled) {
                if (gMtmhHQ.itemView.getParent() == null && B7egvu.hOK23P5(gMtmhHQ.itemView) != gMtmhHQ.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + gMtmhHQ.isTmpDetached() + ", attached to window: " + B7egvu.hOK23P5(gMtmhHQ.itemView) + ", holder: " + gMtmhHQ);
                }
                if (gMtmhHQ.itemView.getParent() == null && B7egvu.hOK23P5(gMtmhHQ.itemView)) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + gMtmhHQ);
                }
            }
            onBindViewHolder(gMtmhHQ, i10, gMtmhHQ.getUnmodifiedPayloads());
            if (z10) {
                gMtmhHQ.clearPayload();
                ViewGroup.LayoutParams layoutParams = gMtmhHQ.itemView.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).gmzPK = true;
                }
                p4g65ppv.VI3TfJlk.aXYSYCVY();
            }
        }

        public boolean canRestoreState() {
            int i10 = W7Cnq5.eszJ2B0a[this.mStateRestorationPolicy.ordinal()];
            return i10 != 1 && (i10 != 2 || getItemCount() > 0);
        }

        public final GMtmhHQ createViewHolder(ViewGroup viewGroup, int i10) {
            try {
                p4g65ppv.VI3TfJlk.eszJ2B0a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                GMtmhHQ gMtmhHQOnCreateViewHolder = onCreateViewHolder(viewGroup, i10);
                if (gMtmhHQOnCreateViewHolder.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                gMtmhHQOnCreateViewHolder.mItemViewType = i10;
                p4g65ppv.VI3TfJlk.aXYSYCVY();
                return gMtmhHQOnCreateViewHolder;
            } catch (Throwable th2) {
                p4g65ppv.VI3TfJlk.aXYSYCVY();
                throw th2;
            }
        }

        public int findRelativeAdapterPositionIn(GU39Hcg gU39Hcg, GMtmhHQ gMtmhHQ, int i10) {
            if (gU39Hcg == this) {
                return i10;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i10) {
            return -1L;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public final MY3jR getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.eszJ2B0a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.aXYSYCVY();
        }

        public final void notifyItemChanged(int i10) {
            this.mObservable.zDWsfFRp(i10, 1);
        }

        public final void notifyItemInserted(int i10) {
            this.mObservable.osx7Pl0E(i10, 1);
        }

        public final void notifyItemMoved(int i10, int i11) {
            this.mObservable.eLbhX59K(i10, i11);
        }

        public final void notifyItemRangeChanged(int i10, int i11) {
            this.mObservable.zDWsfFRp(i10, i11);
        }

        public final void notifyItemRangeInserted(int i10, int i11) {
            this.mObservable.osx7Pl0E(i10, i11);
        }

        public final void notifyItemRangeRemoved(int i10, int i11) {
            this.mObservable.dUI84(i10, i11);
        }

        public final void notifyItemRemoved(int i10) {
            this.mObservable.dUI84(i10, 1);
        }

        public abstract void onBindViewHolder(GMtmhHQ gMtmhHQ, int i10);

        public void onBindViewHolder(GMtmhHQ gMtmhHQ, int i10, List<Object> list) {
            onBindViewHolder(gMtmhHQ, i10);
        }

        public abstract GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10);

        public boolean onFailedToRecycleView(GMtmhHQ gMtmhHQ) {
            return false;
        }

        public void registerAdapterDataObserver(JQAVH jqavh) {
            this.mObservable.registerObserver(jqavh);
        }

        public void setHasStableIds(boolean z10) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z10;
        }

        public void setStateRestorationPolicy(MY3jR mY3jR) {
            this.mStateRestorationPolicy = mY3jR;
            this.mObservable.oZ7qYn();
        }

        public void unregisterAdapterDataObserver(JQAVH jqavh) {
            this.mObservable.unregisterObserver(jqavh);
        }

        public final void notifyItemChanged(int i10, Object obj) {
            this.mObservable.ivfTYNl(i10, 1, obj);
        }

        public final void notifyItemRangeChanged(int i10, int i11, Object obj) {
            this.mObservable.ivfTYNl(i10, i11, obj);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(GMtmhHQ gMtmhHQ) {
        }

        public void onViewDetachedFromWindow(GMtmhHQ gMtmhHQ) {
        }

        public void onViewRecycled(GMtmhHQ gMtmhHQ) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Gyx10a {
        void aXYSYCVY(View view);

        void eszJ2B0a(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class H8UuVVi extends JQAVH {
        public H8UuVVi() {
        }

        public void eszJ2B0a() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                    B7egvu.oFBLnx7(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.mAdapterUpdateDuringMeasure = true;
            recyclerView2.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mState.dUI84 = true;
            recyclerView.processDataSetCompletelyChanged(true);
            if (RecyclerView.this.mAdapterHelper.mTWLV()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.jAM6dcNA(i10, i11, obj)) {
                eszJ2B0a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.rtsRj(i10, i11)) {
                eszJ2B0a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeMoved(int i10, int i11, int i12) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.oyaOvpOs(i10, i11, i12)) {
                eszJ2B0a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeRemoved(int i10, int i11) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.n84TFkA9(i10, i11)) {
                eszJ2B0a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onStateRestorationPolicyChanged() {
            GU39Hcg gU39Hcg;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mPendingSavedState == null || (gU39Hcg = recyclerView.mAdapter) == null || !gU39Hcg.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW extends Observable {
        public void aXYSYCVY() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        public void dUI84(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i10, i11);
            }
        }

        public void eLbhX59K(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i10, i11, 1);
            }
        }

        public boolean eszJ2B0a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void ivfTYNl(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i10, i11, obj);
            }
        }

        public void oZ7qYn() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
            }
        }

        public void osx7Pl0E(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((JQAVH) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i10, i11);
            }
        }

        public void zDWsfFRp(int i10, int i11) {
            ivfTYNl(i10, i11, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class IMpOqqn {
        public SparseArray aXYSYCVY;
        public int mTWLV;
        public int rJCQt16;
        public int uTIfLNK0;
        public long uYRSwDm;
        public int yxejkub;
        public int eszJ2B0a = -1;
        public int eLbhX59K = 0;
        public int zDWsfFRp = 0;
        public int ivfTYNl = 1;
        public int osx7Pl0E = 0;
        public boolean dUI84 = false;
        public boolean oZ7qYn = false;
        public boolean rjljd6i = false;
        public boolean zPJpxWz = false;
        public boolean qLLw0g = false;
        public boolean q1ORKN = false;

        public int aXYSYCVY() {
            return this.oZ7qYn ? this.eLbhX59K - this.zDWsfFRp : this.osx7Pl0E;
        }

        public void dUI84(GU39Hcg gU39Hcg) {
            this.ivfTYNl = 1;
            this.osx7Pl0E = gU39Hcg.getItemCount();
            this.oZ7qYn = false;
            this.rjljd6i = false;
            this.zPJpxWz = false;
        }

        public int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public void eszJ2B0a(int i10) {
            if ((this.ivfTYNl & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.ivfTYNl));
        }

        public boolean ivfTYNl() {
            return this.zPJpxWz;
        }

        public boolean oZ7qYn() {
            return this.q1ORKN;
        }

        public boolean osx7Pl0E() {
            return this.oZ7qYn;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.eszJ2B0a + ", mData=" + this.aXYSYCVY + ", mItemCount=" + this.osx7Pl0E + ", mIsMeasuring=" + this.zPJpxWz + ", mPreviousLayoutItemCount=" + this.eLbhX59K + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.zDWsfFRp + ", mStructureChanged=" + this.dUI84 + ", mInPreLayout=" + this.oZ7qYn + ", mRunSimpleAnimations=" + this.qLLw0g + ", mRunPredictiveAnimations=" + this.q1ORKN + '}';
        }

        public boolean zDWsfFRp() {
            return this.eszJ2B0a != -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class ItX6BnZf implements Runnable {
        public boolean fdmP9GD;
        public OverScroller gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;
        public boolean xINpNt2d;
        public Interpolator zYD7SXW6;

        public ItX6BnZf() {
            Interpolator interpolator = RecyclerView.sQuinticInterpolator;
            this.zYD7SXW6 = interpolator;
            this.xINpNt2d = false;
            this.fdmP9GD = false;
            this.gmzPK = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        public void aXYSYCVY(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.vo5p9AUA = 0;
            this.njNibPNp = 0;
            Interpolator interpolator = this.zYD7SXW6;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.zYD7SXW6 = interpolator2;
                this.gmzPK = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.gmzPK.fling(0, 0, i10, i11, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
            zDWsfFRp();
        }

        public final void eLbhX59K() {
            RecyclerView.this.removeCallbacks(this);
            B7egvu.oFBLnx7(RecyclerView.this, this);
        }

        public final int eszJ2B0a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        public void ivfTYNl(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = eszJ2B0a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.zYD7SXW6 != interpolator) {
                this.zYD7SXW6 = interpolator;
                this.gmzPK = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.vo5p9AUA = 0;
            this.njNibPNp = 0;
            RecyclerView.this.setScrollState(2);
            this.gmzPK.startScroll(0, 0, i10, i11, i13);
            zDWsfFRp();
        }

        public void osx7Pl0E() {
            RecyclerView.this.removeCallbacks(this);
            this.gmzPK.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mLayout == null) {
                osx7Pl0E();
                return;
            }
            this.fdmP9GD = false;
            this.xINpNt2d = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.gmzPK;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.njNibPNp;
                int i14 = currY - this.vo5p9AUA;
                this.njNibPNp = currX;
                this.vo5p9AUA = currY;
                int iConsumeFlingInHorizontalStretch = RecyclerView.this.consumeFlingInHorizontalStretch(i13);
                int iConsumeFlingInVerticalStretch = RecyclerView.this.consumeFlingInVerticalStretch(i14);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.dispatchNestedPreScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.mReusableIntPair;
                    iConsumeFlingInHorizontalStretch -= iArr2[0];
                    iConsumeFlingInVerticalStretch -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.mAdapter != null) {
                    int[] iArr3 = recyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.scrollStep(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.mReusableIntPair;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    iConsumeFlingInHorizontalStretch -= i15;
                    iConsumeFlingInVerticalStretch -= i16;
                    RkdvoZ rkdvoZ = recyclerView4.mLayout.mSmoothScroller;
                    if (rkdvoZ != null && !rkdvoZ.isPendingInitialRun() && rkdvoZ.isRunning()) {
                        int iAXYSYCVY = RecyclerView.this.mState.aXYSYCVY();
                        if (iAXYSYCVY == 0) {
                            rkdvoZ.stop();
                        } else if (rkdvoZ.getTargetPosition() >= iAXYSYCVY) {
                            rkdvoZ.setTargetPosition(iAXYSYCVY - 1);
                            rkdvoZ.onAnimation(i15, i16);
                        } else {
                            rkdvoZ.onAnimation(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = iConsumeFlingInHorizontalStretch;
                int i18 = iConsumeFlingInVerticalStretch;
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.dispatchNestedScroll(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.mReusableIntPair;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.dispatchOnScrolled(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                RkdvoZ rkdvoZ2 = RecyclerView.this.mLayout.mSmoothScroller;
                if ((rkdvoZ2 == null || !rkdvoZ2.isPendingInitialRun()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i12, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.aXYSYCVY();
                    }
                } else {
                    zDWsfFRp();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.VVpVRy vVpVRy = recyclerView7.mGapWorker;
                    if (vVpVRy != null) {
                        vVpVRy.osx7Pl0E(recyclerView7, i10, i11);
                    }
                }
            }
            RkdvoZ rkdvoZ3 = RecyclerView.this.mLayout.mSmoothScroller;
            if (rkdvoZ3 != null && rkdvoZ3.isPendingInitialRun()) {
                rkdvoZ3.onAnimation(0, 0);
            }
            this.xINpNt2d = false;
            if (this.fdmP9GD) {
                eLbhX59K();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.stopNestedScroll(1);
            }
        }

        public void zDWsfFRp() {
            if (this.xINpNt2d) {
                this.fdmP9GD = true;
            } else {
                eLbhX59K();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class JQAVH {
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            onItemRangeChanged(i10, i11);
        }

        public void onChanged() {
        }

        public void onStateRestorationPolicyChanged() {
        }

        public void onItemRangeChanged(int i10, int i11) {
        }

        public void onItemRangeInserted(int i10, int i11) {
        }

        public void onItemRangeRemoved(int i10, int i11) {
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class JmXmcSi {
        public SparseArray eszJ2B0a = new SparseArray();
        public int aXYSYCVY = 0;
        public Set eLbhX59K = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public final ArrayList eszJ2B0a = new ArrayList();
            public int aXYSYCVY = 5;
            public long eLbhX59K = 0;
            public long zDWsfFRp = 0;
        }

        public void aXYSYCVY(GU39Hcg gU39Hcg) {
            this.eLbhX59K.add(gU39Hcg);
        }

        public void dUI84(int i10, long j10) {
            MY3jR mY3jRZPJpxWz = zPJpxWz(i10);
            mY3jRZPJpxWz.eLbhX59K = uTIfLNK0(mY3jRZPJpxWz.eLbhX59K, j10);
        }

        public void eLbhX59K() {
            for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
                MY3jR mY3jR = (MY3jR) this.eszJ2B0a.valueAt(i10);
                Iterator it2 = mY3jR.eszJ2B0a.iterator();
                while (it2.hasNext()) {
                    mz672.MY3jR.aXYSYCVY(((GMtmhHQ) it2.next()).itemView);
                }
                mY3jR.eszJ2B0a.clear();
            }
        }

        public void eszJ2B0a() {
            this.aXYSYCVY++;
        }

        public void ivfTYNl(GU39Hcg gU39Hcg, boolean z10) {
            this.eLbhX59K.remove(gU39Hcg);
            if (this.eLbhX59K.size() != 0 || z10) {
                return;
            }
            for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
                SparseArray sparseArray = this.eszJ2B0a;
                ArrayList arrayList = ((MY3jR) sparseArray.get(sparseArray.keyAt(i10))).eszJ2B0a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    mz672.MY3jR.aXYSYCVY(((GMtmhHQ) arrayList.get(i11)).itemView);
                }
            }
        }

        public boolean mTWLV(int i10, long j10, long j11) {
            long j12 = zPJpxWz(i10).eLbhX59K;
            return j12 == 0 || j10 + j12 < j11;
        }

        public GMtmhHQ oZ7qYn(int i10) {
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(i10);
            if (mY3jR == null || mY3jR.eszJ2B0a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = mY3jR.eszJ2B0a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((GMtmhHQ) arrayList.get(size)).isAttachedToTransitionOverlay()) {
                    return (GMtmhHQ) arrayList.remove(size);
                }
            }
            return null;
        }

        public void osx7Pl0E(int i10, long j10) {
            MY3jR mY3jRZPJpxWz = zPJpxWz(i10);
            mY3jRZPJpxWz.zDWsfFRp = uTIfLNK0(mY3jRZPJpxWz.zDWsfFRp, j10);
        }

        public void q1ORKN(GMtmhHQ gMtmhHQ) {
            int itemViewType = gMtmhHQ.getItemViewType();
            ArrayList arrayList = zPJpxWz(itemViewType).eszJ2B0a;
            if (((MY3jR) this.eszJ2B0a.get(itemViewType)).aXYSYCVY <= arrayList.size()) {
                mz672.MY3jR.aXYSYCVY(gMtmhHQ.itemView);
            } else {
                if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(gMtmhHQ)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                gMtmhHQ.resetInternal();
                arrayList.add(gMtmhHQ);
            }
        }

        public void qLLw0g(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2, boolean z10) {
            if (gU39Hcg != null) {
                zDWsfFRp();
            }
            if (!z10 && this.aXYSYCVY == 0) {
                eLbhX59K();
            }
            if (gU39Hcg2 != null) {
                eszJ2B0a();
            }
        }

        public int rjljd6i(int i10) {
            return zPJpxWz(i10).eszJ2B0a.size();
        }

        public long uTIfLNK0(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        public void uYRSwDm(int i10, int i11) {
            MY3jR mY3jRZPJpxWz = zPJpxWz(i10);
            mY3jRZPJpxWz.aXYSYCVY = i11;
            ArrayList arrayList = mY3jRZPJpxWz.eszJ2B0a;
            while (arrayList.size() > i11) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        public boolean yxejkub(int i10, long j10, long j11) {
            long j12 = zPJpxWz(i10).zDWsfFRp;
            return j12 == 0 || j10 + j12 < j11;
        }

        public void zDWsfFRp() {
            this.aXYSYCVY--;
        }

        public final MY3jR zPJpxWz(int i10) {
            MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(i10);
            if (mY3jR != null) {
                return mY3jR;
            }
            MY3jR mY3jR2 = new MY3jR();
            this.eszJ2B0a.put(i10, mY3jR2);
            return mY3jR2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements androidx.recyclerview.widget.AliKj1I.AAnYcst {
        public LNd998w() {
        }

        @Override // androidx.recyclerview.widget.AliKj1I.AAnYcst
        public void aXYSYCVY(GMtmhHQ gMtmhHQ) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mLayout.removeAndRecycleView(gMtmhHQ.itemView, recyclerView.mRecycler);
        }

        @Override // androidx.recyclerview.widget.AliKj1I.AAnYcst
        public void eLbhX59K(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2) {
            RecyclerView.this.mRecycler.aNB31q(gMtmhHQ);
            RecyclerView.this.animateDisappearance(gMtmhHQ, aAnYcst, aAnYcst2);
        }

        @Override // androidx.recyclerview.widget.AliKj1I.AAnYcst
        public void eszJ2B0a(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2) {
            RecyclerView.this.animateAppearance(gMtmhHQ, aAnYcst, aAnYcst2);
        }

        @Override // androidx.recyclerview.widget.AliKj1I.AAnYcst
        public void zDWsfFRp(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2) {
            gMtmhHQ.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mDataSetHasChangedAfterLayout) {
                if (recyclerView.mItemAnimator.aXYSYCVY(gMtmhHQ, gMtmhHQ, aAnYcst, aAnYcst2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            } else if (recyclerView.mItemAnimator.zDWsfFRp(gMtmhHQ, aAnYcst, aAnYcst2)) {
                RecyclerView.this.postAnimationRunner();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface Lx1jI {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.mIsAttached) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.mLayoutSuppressed) {
                recyclerView2.mLayoutWasDefered = true;
            } else {
                recyclerView2.consumePendingUpdateOperations();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements androidx.recyclerview.widget.XbU7b.AAnYcst {
        public N1vNRFSd() {
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void aXYSYCVY(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void dUI84(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                childViewHolderInt.clearTmpDetachFlag();
            } else if (RecyclerView.sDebugAssertionsEnabled) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i10 + RecyclerView.this.exceptionLabel());
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public int eLbhX59K() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public View eszJ2B0a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void ivfTYNl(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.dispatchChildAttached(view);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void oZ7qYn(int i10) {
            View viewEszJ2B0a = eszJ2B0a(i10);
            if (viewEszJ2B0a != null) {
                GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(viewEszJ2B0a);
                if (childViewHolderInt != null) {
                    if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.addFlags(256);
                }
            } else if (RecyclerView.sDebugAssertionsEnabled) {
                throw new IllegalArgumentException("No view at offset " + i10 + RecyclerView.this.exceptionLabel());
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void osx7Pl0E() {
            int iELbhX59K = eLbhX59K();
            for (int i10 = 0; i10 < iELbhX59K; i10++) {
                View viewEszJ2B0a = eszJ2B0a(i10);
                RecyclerView.this.dispatchChildDetached(viewEszJ2B0a);
                viewEszJ2B0a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void qLLw0g(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public int rjljd6i(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public GMtmhHQ zDWsfFRp(View view) {
            return RecyclerView.getChildViewHolderInt(view);
        }

        @Override // androidx.recyclerview.widget.XbU7b.AAnYcst
        public void zPJpxWz(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(RecyclerView.this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class NUIvmoc {
        public abstract boolean onFling(int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface O5Z56VT6 {
        boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

        void onRequestDisallowInterceptTouchEvent(boolean z10);

        void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class PGzD6265 extends Bv3FS {
        @Override // androidx.recyclerview.widget.RecyclerView.Bv3FS
        public EdgeEffect eszJ2B0a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RkdvoZ {
        private VI3TfJlk mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final MY3jR mRecyclingAction = new MY3jR(0, 0);

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public interface AAnYcst {
            PointF computeScrollVectorForPosition(int i10);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public int aXYSYCVY;
            public int dUI84;
            public int eLbhX59K;
            public int eszJ2B0a;
            public Interpolator ivfTYNl;
            public boolean osx7Pl0E;
            public int zDWsfFRp;

            public MY3jR(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            public void aXYSYCVY(int i10) {
                this.zDWsfFRp = i10;
            }

            public void eLbhX59K(RecyclerView recyclerView) {
                int i10 = this.zDWsfFRp;
                if (i10 >= 0) {
                    this.zDWsfFRp = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i10);
                    this.osx7Pl0E = false;
                } else {
                    if (!this.osx7Pl0E) {
                        this.dUI84 = 0;
                        return;
                    }
                    ivfTYNl();
                    recyclerView.mViewFlinger.ivfTYNl(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl);
                    this.dUI84++;
                    this.osx7Pl0E = false;
                }
            }

            public boolean eszJ2B0a() {
                return this.zDWsfFRp >= 0;
            }

            public final void ivfTYNl() {
                if (this.ivfTYNl != null && this.eLbhX59K < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.eLbhX59K < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void zDWsfFRp(int i10, int i11, int i12, Interpolator interpolator) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
                this.eLbhX59K = i12;
                this.ivfTYNl = interpolator;
                this.osx7Pl0E = true;
            }

            public MY3jR(int i10, int i11, int i12, Interpolator interpolator) {
                this.zDWsfFRp = -1;
                this.osx7Pl0E = false;
                this.dUI84 = 0;
                this.eszJ2B0a = i10;
                this.aXYSYCVY = i11;
                this.eLbhX59K = i12;
                this.ivfTYNl = interpolator;
            }
        }

        public PointF computeScrollVectorForPosition(int i10) {
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof AAnYcst) {
                return ((AAnYcst) layoutManager).computeScrollVectorForPosition(i10);
            }
            return null;
        }

        public View findViewByPosition(int i10) {
            return this.mRecyclerView.mLayout.findViewByPosition(i10);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.getChildLayoutPosition(view);
        }

        public VI3TfJlk getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int i10) {
            this.mRecyclerView.scrollToPosition(i10);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        public void normalize(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void onAnimation(int i10, int i11) {
            PointF pointFComputeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
                float f10 = pointFComputeScrollVectorForPosition.x;
                if (f10 != 0.0f || pointFComputeScrollVectorForPosition.y != 0.0f) {
                    recyclerView.scrollStep((int) Math.signum(f10), (int) Math.signum(pointFComputeScrollVectorForPosition.y), null);
                }
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                    this.mRecyclingAction.eLbhX59K(recyclerView);
                    stop();
                } else {
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i10, i11, recyclerView.mState, this.mRecyclingAction);
                boolean zEszJ2B0a = this.mRecyclingAction.eszJ2B0a();
                this.mRecyclingAction.eLbhX59K(recyclerView);
                if (zEszJ2B0a && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.mViewFlinger.zDWsfFRp();
                }
            }
        }

        public void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
                int i10 = RecyclerView.HORIZONTAL;
            }
        }

        public abstract void onSeekTargetStep(int i10, int i11, IMpOqqn iMpOqqn, MY3jR mY3jR);

        public abstract void onStart();

        public abstract void onStop();

        public abstract void onTargetFound(View view, IMpOqqn iMpOqqn, MY3jR mY3jR);

        public void setTargetPosition(int i10) {
            this.mTargetPosition = i10;
        }

        public void start(RecyclerView recyclerView, VI3TfJlk vI3TfJlk) {
            recyclerView.mViewFlinger.osx7Pl0E();
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = vI3TfJlk;
            int i10 = this.mTargetPosition;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.mState.eszJ2B0a = i10;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.zDWsfFRp();
            this.mStarted = true;
        }

        public final void stop() {
            if (this.mRunning) {
                this.mRunning = false;
                onStop();
                this.mRecyclerView.mState.eszJ2B0a = -1;
                this.mTargetView = null;
                this.mTargetPosition = -1;
                this.mPendingInitialRun = false;
                this.mLayoutManager.onSmoothScrollerStopped(this);
                this.mLayoutManager = null;
                this.mRecyclerView = null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa implements VVpVRy.MY3jR {
        public SFMiYa() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VVpVRy.MY3jR
        public void eszJ2B0a(GMtmhHQ gMtmhHQ) {
            gMtmhHQ.setIsRecyclable(true);
            if (gMtmhHQ.mShadowedHolder != null && gMtmhHQ.mShadowingHolder == null) {
                gMtmhHQ.mShadowedHolder = null;
            }
            gMtmhHQ.mShadowingHolder = null;
            if (gMtmhHQ.shouldBeKeptAsChild() || RecyclerView.this.removeAnimatingView(gMtmhHQ.itemView) || !gMtmhHQ.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(gMtmhHQ.itemView, false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class U080F {
        @Deprecated
        public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, IMpOqqn iMpOqqn) {
            getItemOffsets(rect, ((LayoutParams) view.getLayoutParams()).eszJ2B0a(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, IMpOqqn iMpOqqn) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, IMpOqqn iMpOqqn) {
            onDrawOver(canvas, recyclerView);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class VI3TfJlk {
        boolean mAutoMeasure;
        androidx.recyclerview.widget.XbU7b mChildHelper;
        private int mHeight;
        private int mHeightMode;
        androidx.recyclerview.widget.PGzD6265 mHorizontalBoundCheck;
        private final androidx.recyclerview.widget.PGzD6265.AAnYcst mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;
        RkdvoZ mSmoothScroller;
        androidx.recyclerview.widget.PGzD6265 mVerticalBoundCheck;
        private final androidx.recyclerview.widget.PGzD6265.AAnYcst mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public class AAnYcst implements androidx.recyclerview.widget.PGzD6265.AAnYcst {
            public AAnYcst() {
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int aXYSYCVY() {
                return VI3TfJlk.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int eLbhX59K() {
                return VI3TfJlk.this.getHeight() - VI3TfJlk.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public View eszJ2B0a(int i10) {
                return VI3TfJlk.this.getChildAt(i10);
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int ivfTYNl(View view) {
                return VI3TfJlk.this.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int zDWsfFRp(View view) {
                return VI3TfJlk.this.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public static class LNd998w {
            public int aXYSYCVY;
            public boolean eLbhX59K;
            public int eszJ2B0a;
            public boolean zDWsfFRp;
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public class MY3jR implements androidx.recyclerview.widget.PGzD6265.AAnYcst {
            public MY3jR() {
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int aXYSYCVY() {
                return VI3TfJlk.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int eLbhX59K() {
                return VI3TfJlk.this.getWidth() - VI3TfJlk.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public View eszJ2B0a(int i10) {
                return VI3TfJlk.this.getChildAt(i10);
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int ivfTYNl(View view) {
                return VI3TfJlk.this.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.PGzD6265.AAnYcst
            public int zDWsfFRp(View view) {
                return VI3TfJlk.this.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes.dex */
        public interface RFQ3AA8 {
            void eszJ2B0a(int i10, int i11);
        }

        public VI3TfJlk() {
            MY3jR mY3jR = new MY3jR();
            this.mHorizontalBoundCheckCallback = mY3jR;
            AAnYcst aAnYcst = new AAnYcst();
            this.mVerticalBoundCheckCallback = aAnYcst;
            this.mHorizontalBoundCheck = new androidx.recyclerview.widget.PGzD6265(mY3jR);
            this.mVerticalBoundCheck = new androidx.recyclerview.widget.PGzD6265(aAnYcst);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        public static int chooseSize(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000c A[PHI: r3
  0x000c: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:7:0x0010, B:11:0x0016, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:6:0x000e  */
        @Deprecated
        public static int getChildMeasureSpec(int i10, int i11, int i12, boolean z10) {
            int i13 = i10 - i11;
            int i14 = 0;
            int iMax = Math.max(0, i13);
            if (z10) {
                if (i12 >= 0) {
                    i14 = 1073741824;
                } else {
                    i12 = 0;
                }
            } else if (i12 >= 0) {
                i14 = 1073741824;
            } else if (i12 == -1) {
                i12 = iMax;
                i14 = 1073741824;
            } else if (i12 == -2) {
                i14 = Integer.MIN_VALUE;
                i12 = iMax;
            } else {
                i12 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i12, i14);
        }

        public static LNd998w getProperties(Context context, AttributeSet attributeSet, int i10, int i11) {
            LNd998w lNd998w = new LNd998w();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pk2gd7f.RFQ3AA8.RecyclerView, i10, i11);
            lNd998w.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(pk2gd7f.RFQ3AA8.RecyclerView_android_orientation, 1);
            lNd998w.aXYSYCVY = typedArrayObtainStyledAttributes.getInt(pk2gd7f.RFQ3AA8.RecyclerView_spanCount, 1);
            lNd998w.eLbhX59K = typedArrayObtainStyledAttributes.getBoolean(pk2gd7f.RFQ3AA8.RecyclerView_reverseLayout, false);
            lNd998w.zDWsfFRp = typedArrayObtainStyledAttributes.getBoolean(pk2gd7f.RFQ3AA8.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return lNd998w;
        }

        private static boolean rtsRj(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertInLayoutOrScroll(str);
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public void attachView(View view, int i10, LayoutParams layoutParams) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.aXYSYCVY(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.mTWLV(childViewHolderInt);
            }
            this.mChildHelper.eLbhX59K(view, i10, layoutParams, childViewHolderInt.isRemoved());
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public abstract boolean canScrollHorizontally();

        public abstract boolean canScrollVertically();

        public boolean checkLayoutParams(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        public abstract int computeHorizontalScrollExtent(IMpOqqn iMpOqqn);

        public abstract int computeHorizontalScrollOffset(IMpOqqn iMpOqqn);

        public abstract int computeHorizontalScrollRange(IMpOqqn iMpOqqn);

        public abstract int computeVerticalScrollExtent(IMpOqqn iMpOqqn);

        public abstract int computeVerticalScrollOffset(IMpOqqn iMpOqqn);

        public abstract int computeVerticalScrollRange(IMpOqqn iMpOqqn);

        public void detachAndScrapAttachedViews(Jg4Z0Io9 jg4Z0Io9) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                oyaOvpOs(jg4Z0Io9, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(View view, Jg4Z0Io9 jg4Z0Io9) {
            oyaOvpOs(jg4Z0Io9, this.mChildHelper.uTIfLNK0(view), view);
        }

        public void detachAndScrapViewAt(int i10, Jg4Z0Io9 jg4Z0Io9) {
            oyaOvpOs(jg4Z0Io9, i10, getChildAt(i10));
        }

        public void detachView(View view) {
            int iUTIfLNK0 = this.mChildHelper.uTIfLNK0(view);
            if (iUTIfLNK0 >= 0) {
                mTWLV(iUTIfLNK0, view);
            }
        }

        public void detachViewAt(int i10) {
            mTWLV(i10, getChildAt(i10));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, Jg4Z0Io9 jg4Z0Io9) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, jg4Z0Io9);
        }

        public void endAnimation(View view) {
            VVpVRy vVpVRy = this.mRecyclerView.mItemAnimator;
            if (vVpVRy != null) {
                vVpVRy.zPJpxWz(RecyclerView.getChildViewHolderInt(view));
            }
        }

        public View findContainingItemView(View view) {
            View viewFindContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.uYRSwDm(viewFindContainingItemView)) {
                return null;
            }
            return viewFindContainingItemView;
        }

        public View findViewByPosition(int i10) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i10 && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.osx7Pl0E() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract LayoutParams generateDefaultLayoutParams();

        public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).vo5p9AUA.bottom;
        }

        public View getChildAt(int i10) {
            androidx.recyclerview.widget.XbU7b xbU7b = this.mChildHelper;
            if (xbU7b != null) {
                return xbU7b.osx7Pl0E(i10);
            }
            return null;
        }

        public int getChildCount() {
            androidx.recyclerview.widget.XbU7b xbU7b = this.mChildHelper;
            if (xbU7b != null) {
                return xbU7b.dUI84();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public int getColumnCountForAccessibility(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn) {
            return -1;
        }

        public int getDecoratedBottom(View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).vo5p9AUA;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).vo5p9AUA;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.uYRSwDm(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public int getItemViewType(View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        public int getLayoutDirection() {
            return B7egvu.mK94T(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).vo5p9AUA.left;
        }

        public int getMinimumHeight() {
            return B7egvu.eTQUrp(this.mRecyclerView);
        }

        public int getMinimumWidth() {
            return B7egvu.nyeBEo(this.mRecyclerView);
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return B7egvu.jdF33N(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return B7egvu.gA0EO(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(View view) {
            return ((LayoutParams) view.getLayoutParams()).eszJ2B0a();
        }

        public int getRightDecorationWidth(View view) {
            return ((LayoutParams) view.getLayoutParams()).vo5p9AUA.right;
        }

        public int getRowCountForAccessibility(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn) {
            return -1;
        }

        public int getSelectionModeForAccessibility(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn) {
            return 0;
        }

        public int getTopDecorationHeight(View view) {
            return ((LayoutParams) view.getLayoutParams()).vo5p9AUA.top;
        }

        public void getTransformedBoundingBox(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).vo5p9AUA;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
            }
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.rJCQt16(childViewHolderInt);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public abstract boolean isAutoMeasureEnabled();

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            RkdvoZ rkdvoZ = this.mSmoothScroller;
            return rkdvoZ != null && rkdvoZ.isRunning();
        }

        public boolean isViewPartiallyVisible(View view, boolean z10, boolean z11) {
            boolean z12 = this.mHorizontalBoundCheck.aXYSYCVY(view, 24579) && this.mVerticalBoundCheck.aXYSYCVY(view, 24579);
            return z10 ? z12 : !z12;
        }

        public final boolean jAM6dcNA(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i10 < width && rect.right - i10 > paddingLeft && rect.top - i11 < height && rect.bottom - i11 > paddingTop;
        }

        public void layoutDecorated(View view, int i10, int i11, int i12, int i13) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).vo5p9AUA;
            view.layout(i10 + rect.left, i11 + rect.top, i12 - rect.right, i13 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i10, int i11, int i12, int i13) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.vo5p9AUA;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        public final void mTWLV(int i10, View view) {
            this.mChildHelper.zDWsfFRp(i10);
        }

        public void measureChild(View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i12 = i10 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i13 = i11 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i13, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i12 = i10 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i13 = i11 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, layoutParams)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void offsetChildrenHorizontal(int i10) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i10);
            }
        }

        public void offsetChildrenVertical(int i10) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i10);
            }
        }

        public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        public View onFocusSearchFailed(View view, int i10, Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn) {
            return null;
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(n61oxo9k.LksRT6 lksRT6) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, lksRT6);
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, n61oxo9k.LksRT6 lksRT6) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.isRemoved() || this.mChildHelper.uYRSwDm(childViewHolderInt.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, lksRT6);
        }

        public View onInterceptFocusSearch(View view, int i10) {
            return null;
        }

        public abstract void onLayoutChildren(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn);

        public void onMeasure(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, int i10, int i11) {
            this.mRecyclerView.defaultOnMeasure(i10, i11);
        }

        @Deprecated
        public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onSmoothScrollerStopped(RkdvoZ rkdvoZ) {
            if (this.mSmoothScroller == rkdvoZ) {
                this.mSmoothScroller = null;
            }
        }

        public final void oyaOvpOs(Jg4Z0Io9 jg4Z0Io9, int i10, View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.shouldIgnore()) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
            } else if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.hasStableIds()) {
                removeViewAt(i10);
                jg4Z0Io9.egsKh(childViewHolderInt);
            } else {
                detachViewAt(i10);
                jg4Z0Io9.ceTXybVl(view);
                this.mRecyclerView.mViewInfoStore.qLLw0g(childViewHolderInt);
            }
        }

        public boolean performAccessibilityAction(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i10, bundle);
        }

        public boolean performAccessibilityActionForItem(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, View view, int i10, Bundle bundle) {
            return false;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                B7egvu.oFBLnx7(recyclerView, runnable);
            }
        }

        public final int[] rJCQt16(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - paddingLeft;
            int iMin = Math.min(0, i10);
            int i11 = top - paddingTop;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - width;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.rJCQt16(childCount);
            }
        }

        public void removeAndRecycleAllViews(Jg4Z0Io9 jg4Z0Io9) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, jg4Z0Io9);
                }
            }
        }

        public void removeAndRecycleScrapInt(Jg4Z0Io9 jg4Z0Io9) {
            int iZPJpxWz = jg4Z0Io9.zPJpxWz();
            for (int i10 = iZPJpxWz - 1; i10 >= 0; i10--) {
                View viewUYRSwDm = jg4Z0Io9.uYRSwDm(i10);
                GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(viewUYRSwDm);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(viewUYRSwDm, false);
                    }
                    VVpVRy vVpVRy = this.mRecyclerView.mItemAnimator;
                    if (vVpVRy != null) {
                        vVpVRy.zPJpxWz(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    jg4Z0Io9.jdF33N(viewUYRSwDm);
                }
            }
            jg4Z0Io9.ivfTYNl();
            if (iZPJpxWz > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(View view, Jg4Z0Io9 jg4Z0Io9) {
            removeView(view);
            jg4Z0Io9.z3luKc(view);
        }

        public void removeAndRecycleViewAt(int i10, Jg4Z0Io9 jg4Z0Io9) {
            View childAt = getChildAt(i10);
            removeViewAt(i10);
            jg4Z0Io9.z3luKc(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            this.mChildHelper.mTWLV(view);
        }

        public void removeViewAt(int i10) {
            if (getChildAt(i10) != null) {
                this.mChildHelper.rJCQt16(i10);
            }
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z10, false);
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public abstract int scrollHorizontallyBy(int i10, Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn);

        public abstract void scrollToPosition(int i10);

        public abstract int scrollVerticallyBy(int i10, Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn);

        @Deprecated
        public void setAutoMeasureEnabled(boolean z10) {
            this.mAutoMeasure = z10;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void setItemPrefetchEnabled(boolean z10) {
            if (z10 != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z10;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.mRecycler.fIz14cTt();
                }
            }
        }

        public void setMeasureSpecs(int i10, int i11) {
            this.mWidth = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.mWidthMode = mode;
            if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.mHeightMode = mode2;
            if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                return;
            }
            this.mHeight = 0;
        }

        public void setMeasuredDimension(Rect rect, int i10, int i11) {
            setMeasuredDimension(chooseSize(i10, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i11, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i10, int i11) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.mRecyclerView.mTempRect.set(i15, i13, i12, i14);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i10, i11);
        }

        public void setMeasurementCacheEnabled(boolean z10) {
            this.mMeasurementCacheEnabled = z10;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
        }

        public boolean shouldMeasureChild(View view, int i10, int i11, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && rtsRj(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width) && rtsRj(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i10, int i11, LayoutParams layoutParams) {
            return (this.mMeasurementCacheEnabled && rtsRj(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width) && rtsRj(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        public abstract void smoothScrollToPosition(RecyclerView recyclerView, IMpOqqn iMpOqqn, int i10);

        public void startSmoothScroll(RkdvoZ rkdvoZ) {
            RkdvoZ rkdvoZ2 = this.mSmoothScroller;
            if (rkdvoZ2 != null && rkdvoZ != rkdvoZ2 && rkdvoZ2.isRunning()) {
                this.mSmoothScroller.stop();
            }
            this.mSmoothScroller = rkdvoZ;
            rkdvoZ.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void stopSmoothScroller() {
            RkdvoZ rkdvoZ = this.mSmoothScroller;
            if (rkdvoZ != null) {
                rkdvoZ.stop();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        public final void yxejkub(View view, int i10, boolean z10) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z10 || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.aXYSYCVY(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.mTWLV(childViewHolderInt);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.eLbhX59K(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int iUTIfLNK0 = this.mChildHelper.uTIfLNK0(view);
                if (i10 == -1) {
                    i10 = this.mChildHelper.dUI84();
                }
                if (iUTIfLNK0 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                }
                if (iUTIfLNK0 != i10) {
                    this.mRecyclerView.mLayout.moveView(iUTIfLNK0, i10);
                }
            } else {
                this.mChildHelper.eszJ2B0a(view, i10, false);
                layoutParams.gmzPK = true;
                RkdvoZ rkdvoZ = this.mSmoothScroller;
                if (rkdvoZ != null && rkdvoZ.isRunning()) {
                    this.mSmoothScroller.onChildAttachedToWindow(view);
                }
            }
            if (layoutParams.zYD7SXW6) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Objects.toString(layoutParams.njNibPNp);
                }
                childViewHolderInt.itemView.invalidate();
                layoutParams.zYD7SXW6 = false;
            }
        }

        public void addDisappearingView(View view, int i10) {
            yxejkub(view, i10, true);
        }

        public void addView(View view, int i10) {
            yxejkub(view, i10, false);
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, Jg4Z0Io9 jg4Z0Io9) {
            onDetachedFromWindow(recyclerView);
        }

        public void onInitializeAccessibilityEvent(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            GU39Hcg gU39Hcg = this.mRecyclerView.mAdapter;
            if (gU39Hcg != null) {
                accessibilityEvent.setItemCount(gU39Hcg.getItemCount());
            }
        }

        public void onInitializeAccessibilityNodeInfo(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, n61oxo9k.LksRT6 lksRT6) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                lksRT6.eszJ2B0a(8192);
                lksRT6.ixFdeR(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                lksRT6.eszJ2B0a(4096);
                lksRT6.ixFdeR(true);
            }
            lksRT6.aB0u11(n61oxo9k.LksRT6.XbU7b.zDWsfFRp(getRowCountForAccessibility(jg4Z0Io9, iMpOqqn), getColumnCountForAccessibility(jg4Z0Io9, iMpOqqn), isLayoutHierarchical(jg4Z0Io9, iMpOqqn), getSelectionModeForAccessibility(jg4Z0Io9, iMpOqqn)));
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
            onItemsUpdated(recyclerView, i10, i11);
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, IMpOqqn iMpOqqn, View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0067 A[PHI: r9
  0x0067: PHI (r9v8 int) = (r9v5 int), (r9v11 int) binds: [B:29:0x0084, B:20:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean performAccessibilityAction(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, int i10, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            int i11;
            int i12;
            if (this.mRecyclerView == null) {
                return false;
            }
            int height = getHeight();
            int width = getWidth();
            Rect rect = new Rect();
            if (this.mRecyclerView.getMatrix().isIdentity() && this.mRecyclerView.getGlobalVisibleRect(rect)) {
                height = rect.height();
                width = rect.width();
            }
            if (i10 == 4096) {
                paddingTop = this.mRecyclerView.canScrollVertically(1) ? (height - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
                    i11 = paddingTop;
                    i12 = paddingLeft;
                } else {
                    i11 = paddingTop;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                paddingTop = this.mRecyclerView.canScrollVertically(-1) ? -((height - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    paddingLeft = -((width - getPaddingLeft()) - getPaddingRight());
                    i11 = paddingTop;
                    i12 = paddingLeft;
                } else {
                    i11 = paddingTop;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public boolean performAccessibilityActionForItem(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i10, bundle);
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrRJCQt16 = rJCQt16(view, rect);
            int i10 = iArrRJCQt16[0];
            int i11 = iArrRJCQt16[1];
            if ((z11 && !jAM6dcNA(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.smoothScrollBy(i10, i11);
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int getChildMeasureSpec(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        public void moveView(int i10, int i11) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                detachViewAt(i10);
                attachView(childAt, i11);
            } else {
                throw new IllegalArgumentException(gVZkz.vAwutJmIAgfvYC + i10 + this.mRecyclerView.toString());
            }
        }

        public void onInitializeAccessibilityNodeInfoForItem(Jg4Z0Io9 jg4Z0Io9, IMpOqqn iMpOqqn, View view, n61oxo9k.LksRT6 lksRT6) {
        }

        public void attachView(View view, int i10) {
            attachView(view, i10, (LayoutParams) view.getLayoutParams());
        }

        public LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        public void setMeasuredDimension(int i10, int i11) {
            this.mRecyclerView.setMeasuredDimension(i10, i11);
        }

        public void attachView(View view) {
            attachView(view, -1);
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onLayoutCompleted(IMpOqqn iMpOqqn) {
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public void onScrollStateChanged(int i10) {
        }

        public void collectInitialPrefetchPositions(int i10, RFQ3AA8 rfq3aa8) {
        }

        public void onAdapterChanged(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
        }

        public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11) {
        }

        public void collectAdjacentPrefetchPositions(int i10, int i11, IMpOqqn iMpOqqn, RFQ3AA8 rfq3aa8) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class W7Cnq5 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[GU39Hcg.MY3jR.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[GU39Hcg.MY3jR.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface XR9Xco {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR {
        public XbU7b() {
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void aXYSYCVY(androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst) {
            rjljd6i(aAnYcst);
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void dUI84(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForRemove(i10, i11, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void eLbhX59K(androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst) {
            rjljd6i(aAnYcst);
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void eszJ2B0a(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForMove(i10, i11);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void ivfTYNl(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForInsert(i10, i11);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void oZ7qYn(int i10, int i11, Object obj) {
            RecyclerView.this.viewRangeUpdate(i10, i11, obj);
            RecyclerView.this.mItemsChanged = true;
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public void osx7Pl0E(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForRemove(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.zDWsfFRp += i11;
        }

        public void rjljd6i(androidx.recyclerview.widget.MY3jR.AAnYcst aAnYcst) {
            int i10 = aAnYcst.eszJ2B0a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mLayout.onItemsAdded(recyclerView, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.mLayout.onItemsRemoved(recyclerView2, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.mLayout.onItemsUpdated(recyclerView3, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp, aAnYcst.eLbhX59K);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.mLayout.onItemsMoved(recyclerView4, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp, 1);
            }
        }

        @Override // androidx.recyclerview.widget.MY3jR.InterfaceC0683MY3jR
        public GMtmhHQ zDWsfFRp(int i10) {
            GMtmhHQ gMtmhHQFindViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i10, true);
            if (gMtmhHQFindViewHolderForPosition == null) {
                return null;
            }
            if (!RecyclerView.this.mChildHelper.uYRSwDm(gMtmhHQFindViewHolderForPosition.itemView)) {
                return gMtmhHQFindViewHolderForPosition;
            }
            int i11 = RecyclerView.HORIZONTAL;
            return null;
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new RFQ3AA8();
        sDefaultEdgeEffectFactory = new PGzD6265();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void addAnimatingView(GMtmhHQ gMtmhHQ) {
        View view = gMtmhHQ.itemView;
        boolean z10 = view.getParent() == this;
        this.mRecycler.aNB31q(getChildViewHolder(view));
        if (gMtmhHQ.isTmpDetached()) {
            this.mChildHelper.eLbhX59K(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.mChildHelper.qLLw0g(view);
        } else {
            this.mChildHelper.aXYSYCVY(view, true);
        }
    }

    private void animateChange(GMtmhHQ gMtmhHQ, GMtmhHQ gMtmhHQ2, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2, boolean z10, boolean z11) {
        gMtmhHQ.setIsRecyclable(false);
        if (z10) {
            addAnimatingView(gMtmhHQ);
        }
        if (gMtmhHQ != gMtmhHQ2) {
            if (z11) {
                addAnimatingView(gMtmhHQ2);
            }
            gMtmhHQ.mShadowedHolder = gMtmhHQ2;
            addAnimatingView(gMtmhHQ);
            this.mRecycler.aNB31q(gMtmhHQ);
            gMtmhHQ2.setIsRecyclable(false);
            gMtmhHQ2.mShadowingHolder = gMtmhHQ;
        }
        if (this.mItemAnimator.aXYSYCVY(gMtmhHQ, gMtmhHQ2, aAnYcst, aAnYcst2)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(GMtmhHQ gMtmhHQ) {
        WeakReference<RecyclerView> weakReference = gMtmhHQ.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == gMtmhHQ.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            gMtmhHQ.mNestedRecyclerView = null;
        }
    }

    private int consumeFlingInStretch(int i10, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i11) {
        if (i10 > 0 && edgeEffect != null && androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i11) / FLING_DESTRETCH_FACTOR) * androidx.core.widget.XbU7b.oZ7qYn(edgeEffect, ((-i10) * FLING_DESTRETCH_FACTOR) / i11, 0.5f));
            if (iRound != i10) {
                edgeEffect.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || edgeEffect2 == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect2) == 0.0f) {
            return i10;
        }
        float f10 = i11;
        int iRound2 = Math.round((f10 / FLING_DESTRETCH_FACTOR) * androidx.core.widget.XbU7b.oZ7qYn(edgeEffect2, (i10 * FLING_DESTRETCH_FACTOR) / f10, 0.5f));
        if (iRound2 != i10) {
            edgeEffect2.finish();
        }
        return i10 - iRound2;
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(VI3TfJlk.class);
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((VI3TfJlk) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e16);
            }
        }
    }

    private boolean didChildRangeChange(int i10, int i11) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i10 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i10 == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(EmiUtil.EMI_PLAN_REQUEST_CODE);
        n61oxo9k.AAnYcst.aXYSYCVY(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        this.mState.eszJ2B0a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.zPJpxWz = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.osx7Pl0E();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        IMpOqqn iMpOqqn = this.mState;
        iMpOqqn.rjljd6i = iMpOqqn.qLLw0g && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        iMpOqqn.oZ7qYn = iMpOqqn.q1ORKN;
        iMpOqqn.osx7Pl0E = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.qLLw0g) {
            int iDUI84 = this.mChildHelper.dUI84();
            for (int i10 = 0; i10 < iDUI84; i10++) {
                GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(i10));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.ivfTYNl(childViewHolderInt, this.mItemAnimator.oyaOvpOs(this.mState, childViewHolderInt, VVpVRy.ivfTYNl(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.rjljd6i && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.eLbhX59K(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.q1ORKN) {
            saveOldPositions();
            IMpOqqn iMpOqqn2 = this.mState;
            boolean z10 = iMpOqqn2.dUI84;
            iMpOqqn2.dUI84 = false;
            this.mLayout.onLayoutChildren(this.mRecycler, iMpOqqn2);
            this.mState.dUI84 = z10;
            for (int i11 = 0; i11 < this.mChildHelper.dUI84(); i11++) {
                GMtmhHQ childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(i11));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.rjljd6i(childViewHolderInt2)) {
                    int iIvfTYNl = VVpVRy.ivfTYNl(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iIvfTYNl |= 4096;
                    }
                    VVpVRy.AAnYcst aAnYcstOyaOvpOs = this.mItemAnimator.oyaOvpOs(this.mState, childViewHolderInt2, iIvfTYNl, childViewHolderInt2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, aAnYcstOyaOvpOs);
                    } else {
                        this.mViewInfoStore.eszJ2B0a(childViewHolderInt2, aAnYcstOyaOvpOs);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.ivfTYNl = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.eszJ2B0a(6);
        this.mAdapterHelper.zPJpxWz();
        this.mState.osx7Pl0E = this.mAdapter.getItemCount();
        this.mState.zDWsfFRp = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.njNibPNp;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        IMpOqqn iMpOqqn = this.mState;
        iMpOqqn.oZ7qYn = false;
        this.mLayout.onLayoutChildren(this.mRecycler, iMpOqqn);
        IMpOqqn iMpOqqn2 = this.mState;
        iMpOqqn2.dUI84 = false;
        iMpOqqn2.qLLw0g = iMpOqqn2.qLLw0g && this.mItemAnimator != null;
        iMpOqqn2.ivfTYNl = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        RecyclerView recyclerView;
        this.mState.eszJ2B0a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        IMpOqqn iMpOqqn = this.mState;
        iMpOqqn.ivfTYNl = 1;
        if (iMpOqqn.qLLw0g) {
            for (int iDUI84 = this.mChildHelper.dUI84() - 1; iDUI84 >= 0; iDUI84--) {
                GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(iDUI84));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    VVpVRy.AAnYcst aAnYcstRtsRj = this.mItemAnimator.rtsRj(this.mState, childViewHolderInt);
                    GMtmhHQ gMtmhHQDUI84 = this.mViewInfoStore.dUI84(changedHolderKey);
                    if (gMtmhHQDUI84 == null || gMtmhHQDUI84.shouldIgnore()) {
                        this.mViewInfoStore.zDWsfFRp(childViewHolderInt, aAnYcstRtsRj);
                    } else {
                        boolean zOZ7qYn = this.mViewInfoStore.oZ7qYn(gMtmhHQDUI84);
                        boolean zOZ7qYn2 = this.mViewInfoStore.oZ7qYn(childViewHolderInt);
                        if (zOZ7qYn && gMtmhHQDUI84 == childViewHolderInt) {
                            this.mViewInfoStore.zDWsfFRp(childViewHolderInt, aAnYcstRtsRj);
                        } else {
                            VVpVRy.AAnYcst aAnYcstUYRSwDm = this.mViewInfoStore.uYRSwDm(gMtmhHQDUI84);
                            this.mViewInfoStore.zDWsfFRp(childViewHolderInt, aAnYcstRtsRj);
                            VVpVRy.AAnYcst aAnYcstUTIfLNK0 = this.mViewInfoStore.uTIfLNK0(childViewHolderInt);
                            if (aAnYcstUYRSwDm == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, gMtmhHQDUI84);
                            } else {
                                animateChange(gMtmhHQDUI84, childViewHolderInt, aAnYcstUYRSwDm, aAnYcstUTIfLNK0, zOZ7qYn, zOZ7qYn2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.mViewInfoStore.yxejkub(recyclerView.mViewInfoProcessCallback);
        } else {
            recyclerView = this;
        }
        recyclerView.mLayout.removeAndRecycleScrapInt(recyclerView.mRecycler);
        IMpOqqn iMpOqqn2 = recyclerView.mState;
        iMpOqqn2.eLbhX59K = iMpOqqn2.osx7Pl0E;
        recyclerView.mDataSetHasChangedAfterLayout = false;
        recyclerView.mDispatchItemsChangedEvent = false;
        iMpOqqn2.qLLw0g = false;
        iMpOqqn2.q1ORKN = false;
        recyclerView.mLayout.mRequestedSimpleAnimations = false;
        ArrayList arrayList = recyclerView.mRecycler.aXYSYCVY;
        if (arrayList != null) {
            arrayList.clear();
        }
        VI3TfJlk vI3TfJlk = recyclerView.mLayout;
        if (vI3TfJlk.mPrefetchMaxObservedInInitialPrefetch) {
            vI3TfJlk.mPrefetchMaxCountObserved = 0;
            vI3TfJlk.mPrefetchMaxObservedInInitialPrefetch = false;
            recyclerView.mRecycler.fIz14cTt();
        }
        recyclerView.mLayout.onLayoutCompleted(recyclerView.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        recyclerView.mViewInfoStore.osx7Pl0E();
        int[] iArr = recyclerView.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        O5Z56VT6 o5z56vt6 = this.mInterceptingOnItemTouchListener;
        if (o5z56vt6 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        o5z56vt6.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            O5Z56VT6 o5z56vt6 = this.mOnItemTouchListeners.get(i10);
            if (o5z56vt6.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = o5z56vt6;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iDUI84 = this.mChildHelper.dUI84();
        if (iDUI84 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = IntCompanionObject.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iDUI84; i12++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(i12));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i10));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition;
        IMpOqqn iMpOqqn = this.mState;
        int i10 = iMpOqqn.uTIfLNK0;
        if (i10 == -1) {
            i10 = 0;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        for (int i11 = i10; i11 < iAXYSYCVY; i11++) {
            GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i11);
            if (gMtmhHQFindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (gMtmhHQFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return gMtmhHQFindViewHolderForAdapterPosition2.itemView;
            }
        }
        int iMin = Math.min(iAXYSYCVY, i10);
        do {
            iMin--;
            if (iMin < 0 || (gMtmhHQFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!gMtmhHQFindViewHolderForAdapterPosition.itemView.hasFocusable());
        return gMtmhHQFindViewHolderForAdapterPosition.itemView;
    }

    public static GMtmhHQ getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).njNibPNp;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.vo5p9AUA;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private ZKBAd getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new ZKBAd(this);
        }
        return this.mScrollingChildHelper;
    }

    private float getSplineFlingDistance(int i10) {
        double dLog = Math.log((Math.abs(i10) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION));
        float f10 = DECELERATION_RATE;
        return (float) (((double) (this.mPhysicalCoef * SCROLL_FRICTION)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    private void handleMissingPreInfoForChangeError(long j10, GMtmhHQ gMtmhHQ, GMtmhHQ gMtmhHQ2) {
        int iDUI84 = this.mChildHelper.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(i10));
            if (childViewHolderInt != gMtmhHQ && getChangedHolderKey(childViewHolderInt) == j10) {
                GU39Hcg gU39Hcg = this.mAdapter;
                if (gU39Hcg == null || !gU39Hcg.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + gMtmhHQ + exceptionLabel());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + gMtmhHQ + exceptionLabel());
            }
        }
        Objects.toString(gMtmhHQ2);
        Objects.toString(gMtmhHQ);
        exceptionLabel();
    }

    private boolean hasUpdatedView() {
        int iDUI84 = this.mChildHelper.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.osx7Pl0E(i10));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    private void initAutofill() {
        if (B7egvu.eImdmIyv(this) == 0) {
            B7egvu.pv6OM(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new androidx.recyclerview.widget.XbU7b(new N1vNRFSd());
    }

    private boolean isPreferredNextFocus(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        byte b10 = -1;
        int i12 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i13 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + exceptionLabel());
    }

    private void nestedScrollByInternal(int i10, int i11, MotionEvent motionEvent, int i12) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null || this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zCanScrollHorizontally = vI3TfJlk.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        int i13 = zCanScrollVertically ? (zCanScrollHorizontally ? 1 : 0) | 2 : zCanScrollHorizontally ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iReleaseHorizontalGlow = i10 - releaseHorizontalGlow(i10, height);
        int iReleaseVerticalGlow = i11 - releaseVerticalGlow(i11, width);
        startNestedScroll(i13, i12);
        if (dispatchNestedPreScroll(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, i12)) {
            int[] iArr2 = this.mReusableIntPair;
            iReleaseHorizontalGlow -= iArr2[0];
            iReleaseVerticalGlow -= iArr2[1];
        }
        scrollByInternal(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, motionEvent, i12);
        androidx.recyclerview.widget.VVpVRy vVpVRy = this.mGapWorker;
        if (vVpVRy != null && (iReleaseHorizontalGlow != 0 || iReleaseVerticalGlow != 0)) {
            vVpVRy.osx7Pl0E(this, iReleaseHorizontalGlow, iReleaseVerticalGlow);
        }
        stopNestedScroll(i12);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.mLastTouchX = x10;
            this.mInitialTouchX = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.mLastTouchY = y10;
            this.mInitialTouchY = y10;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z10;
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.eImdmIyv();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.sMxPLer();
        } else {
            this.mAdapterHelper.zPJpxWz();
        }
        boolean z11 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.qLLw0g = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z10 = this.mDataSetHasChangedAfterLayout) || z11 || this.mLayout.mRequestedSimpleAnimations) && (!z10 || this.mAdapter.hasStableIds());
        IMpOqqn iMpOqqn = this.mState;
        iMpOqqn.q1ORKN = iMpOqqn.qLLw0g && z11 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void pullGlows(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                ensureRightGlow();
                androidx.core.widget.XbU7b.oZ7qYn(this.mRightGlow, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                ensureTopGlow();
                androidx.core.widget.XbU7b.oZ7qYn(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                ensureBottomGlow();
                androidx.core.widget.XbU7b.oZ7qYn(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            B7egvu.zlPyDfl(this);
        }
        ensureLeftGlow();
        androidx.core.widget.XbU7b.oZ7qYn(this.mLeftGlow, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            ensureTopGlow();
            androidx.core.widget.XbU7b.oZ7qYn(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            ensureBottomGlow();
            androidx.core.widget.XbU7b.oZ7qYn(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        B7egvu.zlPyDfl(this);
    }

    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mChildHelper.uYRSwDm(focusedChild)) {
                    return;
                }
            } else if (this.mChildHelper.dUI84() == 0) {
                requestFocus();
                return;
            }
        }
        View viewFindNextViewToFocus = null;
        GMtmhHQ gMtmhHQFindViewHolderForItemId = (this.mState.uYRSwDm == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.uYRSwDm);
        if (gMtmhHQFindViewHolderForItemId != null && !this.mChildHelper.uYRSwDm(gMtmhHQFindViewHolderForItemId.itemView) && gMtmhHQFindViewHolderForItemId.itemView.hasFocusable()) {
            viewFindNextViewToFocus = gMtmhHQFindViewHolderForItemId.itemView;
        } else if (this.mChildHelper.dUI84() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i10 = this.mState.yxejkub;
            if (i10 != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            B7egvu.zlPyDfl(this);
        }
    }

    private int releaseHorizontalGlow(int i10, float f10) {
        float height = f10 / getHeight();
        float width = i10 / getWidth();
        EdgeEffect edgeEffect = this.mLeftGlow;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mRightGlow;
            if (edgeEffect2 != null && androidx.core.widget.XbU7b.eLbhX59K(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.mRightGlow.onRelease();
                } else {
                    float fOZ7qYn = androidx.core.widget.XbU7b.oZ7qYn(this.mRightGlow, width, height);
                    if (androidx.core.widget.XbU7b.eLbhX59K(this.mRightGlow) == 0.0f) {
                        this.mRightGlow.onRelease();
                    }
                    f11 = fOZ7qYn;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            } else {
                float f12 = -androidx.core.widget.XbU7b.oZ7qYn(this.mLeftGlow, -width, 1.0f - height);
                if (androidx.core.widget.XbU7b.eLbhX59K(this.mLeftGlow) == 0.0f) {
                    this.mLeftGlow.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private int releaseVerticalGlow(int i10, float f10) {
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        EdgeEffect edgeEffect = this.mTopGlow;
        float f11 = 0.0f;
        if (edgeEffect == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mBottomGlow;
            if (edgeEffect2 != null && androidx.core.widget.XbU7b.eLbhX59K(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.mBottomGlow.onRelease();
                } else {
                    float fOZ7qYn = androidx.core.widget.XbU7b.oZ7qYn(this.mBottomGlow, height, 1.0f - width);
                    if (androidx.core.widget.XbU7b.eLbhX59K(this.mBottomGlow) == 0.0f) {
                        this.mBottomGlow.onRelease();
                    }
                    f11 = fOZ7qYn;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            } else {
                float f12 = -androidx.core.widget.XbU7b.oZ7qYn(this.mTopGlow, -height, width);
                if (androidx.core.widget.XbU7b.eLbhX59K(this.mTopGlow) == 0.0f) {
                    this.mTopGlow.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.gmzPK) {
                Rect rect = layoutParams2.vo5p9AUA;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        IMpOqqn iMpOqqn = this.mState;
        iMpOqqn.uYRSwDm = -1L;
        iMpOqqn.uTIfLNK0 = -1;
        iMpOqqn.yxejkub = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        int absoluteAdapterPosition;
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        GMtmhHQ gMtmhHQFindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (gMtmhHQFindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.uYRSwDm = this.mAdapter.hasStableIds() ? gMtmhHQFindContainingViewHolder.getItemId() : -1L;
        IMpOqqn iMpOqqn = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = gMtmhHQFindContainingViewHolder.isRemoved() ? gMtmhHQFindContainingViewHolder.mOldPosition : gMtmhHQFindContainingViewHolder.getAbsoluteAdapterPosition();
        }
        iMpOqqn.uTIfLNK0 = absoluteAdapterPosition;
        this.mState.yxejkub = getDeepestFocusedViewWithId(gMtmhHQFindContainingViewHolder.itemView);
    }

    private void setAdapterInternal(GU39Hcg gU39Hcg, boolean z10, boolean z11) {
        GU39Hcg gU39Hcg2 = this.mAdapter;
        if (gU39Hcg2 != null) {
            gU39Hcg2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.eImdmIyv();
        GU39Hcg gU39Hcg3 = this.mAdapter;
        this.mAdapter = gU39Hcg;
        if (gU39Hcg != null) {
            gU39Hcg.registerAdapterDataObserver(this.mObserver);
            gU39Hcg.onAttachedToRecyclerView(this);
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.onAdapterChanged(gU39Hcg3, this.mAdapter);
        }
        this.mRecycler.eImdmIyv(gU39Hcg3, this.mAdapter, z10);
        this.mState.dUI84 = true;
    }

    public static void setDebugAssertionsEnabled(boolean z10) {
        sDebugAssertionsEnabled = z10;
    }

    public static void setVerboseLoggingEnabled(boolean z10) {
        sVerboseLoggingEnabled = z10;
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int i10, int i11) {
        if (i10 > 0) {
            return true;
        }
        return getSplineFlingDistance(-i10) < androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) * ((float) i11);
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            androidx.core.widget.XbU7b.oZ7qYn(this.mLeftGlow, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && androidx.core.widget.XbU7b.eLbhX59K(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            androidx.core.widget.XbU7b.oZ7qYn(this.mRightGlow, 0.0f, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && androidx.core.widget.XbU7b.eLbhX59K(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            androidx.core.widget.XbU7b.oZ7qYn(this.mTopGlow, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z10;
        }
        androidx.core.widget.XbU7b.oZ7qYn(this.mBottomGlow, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.osx7Pl0E();
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i10, int i11) {
        if (i10 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        B7egvu.zlPyDfl(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null || !vI3TfJlk.onAddFocusables(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    public void addItemDecoration(U080F u080f, int i10) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.mItemDecorations.add(u080f);
        } else {
            this.mItemDecorations.add(i10, u080f);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(Gyx10a gyx10a) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(gyx10a);
    }

    public void addOnItemTouchListener(O5Z56VT6 o5z56vt6) {
        this.mOnItemTouchListeners.add(o5z56vt6);
    }

    public void addOnScrollListener(AXWzg4r aXWzg4r) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(aXWzg4r);
    }

    public void addRecyclerListener(XR9Xco xR9Xco) {
        wodoxfe.HicDZW.aXYSYCVY(xR9Xco != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(xR9Xco);
    }

    public void animateAppearance(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2) {
        gMtmhHQ.setIsRecyclable(false);
        if (this.mItemAnimator.eszJ2B0a(gMtmhHQ, aAnYcst, aAnYcst2)) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst, VVpVRy.AAnYcst aAnYcst2) {
        addAnimatingView(gMtmhHQ);
        gMtmhHQ.setIsRecyclable(false);
        if (this.mItemAnimator.eLbhX59K(gMtmhHQ, aAnYcst, aAnYcst2)) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        throw new IllegalStateException(str + exceptionLabel());
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        if (this.mDispatchScrollCounter > 0) {
            new IllegalStateException("" + exceptionLabel());
        }
    }

    public boolean canReuseUpdatedViewHolder(GMtmhHQ gMtmhHQ) {
        VVpVRy vVpVRy = this.mItemAnimator;
        return vVpVRy == null || vVpVRy.dUI84(gMtmhHQ, gMtmhHQ.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.mLayout.checkLayoutParams((LayoutParams) layoutParams);
    }

    public void clearOldPositions() {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i10 = 0; i10 < iZPJpxWz; i10++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i10));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.zDWsfFRp();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<Gyx10a> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<AXWzg4r> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null && vI3TfJlk.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            B7egvu.zlPyDfl(this);
        }
    }

    public int consumeFlingInHorizontalStretch(int i10) {
        return consumeFlingInStretch(i10, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i10) {
        return consumeFlingInStretch(i10, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            p4g65ppv.VI3TfJlk.eszJ2B0a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            p4g65ppv.VI3TfJlk.aXYSYCVY();
            return;
        }
        if (this.mAdapterHelper.mTWLV()) {
            if (!this.mAdapterHelper.yxejkub(4) || this.mAdapterHelper.yxejkub(11)) {
                if (this.mAdapterHelper.mTWLV()) {
                    p4g65ppv.VI3TfJlk.eszJ2B0a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    p4g65ppv.VI3TfJlk.aXYSYCVY();
                    return;
                }
                return;
            }
            p4g65ppv.VI3TfJlk.eszJ2B0a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.sMxPLer();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.rjljd6i();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            p4g65ppv.VI3TfJlk.aXYSYCVY();
        }
    }

    public void defaultOnMeasure(int i10, int i11) {
        setMeasuredDimension(VI3TfJlk.chooseSize(i10, getPaddingLeft() + getPaddingRight(), B7egvu.nyeBEo(this)), VI3TfJlk.chooseSize(i11, getPaddingTop() + getPaddingBottom(), B7egvu.eTQUrp(this)));
    }

    public void dispatchChildAttached(View view) {
        GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg != null && childViewHolderInt != null) {
            gU39Hcg.onViewAttachedToWindow(childViewHolderInt);
        }
        List<Gyx10a> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).aXYSYCVY(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg != null && childViewHolderInt != null) {
            gU39Hcg.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<Gyx10a> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).eszJ2B0a(view);
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null || this.mLayout == null) {
            return;
        }
        this.mState.zPJpxWz = false;
        boolean z10 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.ivfTYNl == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else if (this.mAdapterHelper.rJCQt16() || z10 || this.mLayout.getWidth() != getWidth() || this.mLayout.getHeight() != getHeight()) {
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else {
            this.mLayout.setExactMeasureSpecsFrom(this);
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().eszJ2B0a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().aXYSYCVY(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().eLbhX59K(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().osx7Pl0E(i10, i11, i12, i13, iArr);
    }

    public void dispatchOnScrollStateChanged(int i10) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.onScrollStateChanged(i10);
        }
        onScrollStateChanged(i10);
        AXWzg4r aXWzg4r = this.mScrollListener;
        if (aXWzg4r != null) {
            aXWzg4r.onScrollStateChanged(this, i10);
        }
        List<AXWzg4r> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i10);
            }
        }
    }

    public void dispatchOnScrolled(int i10, int i11) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        onScrolled(i10, i11);
        AXWzg4r aXWzg4r = this.mScrollListener;
        if (aXWzg4r != null) {
            aXWzg4r.onScrolled(this, i10, i11);
        }
        List<AXWzg4r> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i10, i11);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i10;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            GMtmhHQ gMtmhHQ = this.mPendingAccessibilityImportanceChange.get(size);
            if (gMtmhHQ.itemView.getParent() == this && !gMtmhHQ.shouldIgnore() && (i10 = gMtmhHQ.mPendingAccessibilityState) != -1) {
                B7egvu.aB0u11(gMtmhHQ.itemView, i10);
                gMtmhHQ.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.mItemDecorations.get(i10).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.mTWLV()) ? z10 : true) {
            B7egvu.zlPyDfl(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffectEszJ2B0a = this.mEdgeEffectFactory.eszJ2B0a(this, 3);
        this.mBottomGlow = edgeEffectEszJ2B0a;
        if (this.mClipToPadding) {
            edgeEffectEszJ2B0a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectEszJ2B0a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffectEszJ2B0a = this.mEdgeEffectFactory.eszJ2B0a(this, 0);
        this.mLeftGlow = edgeEffectEszJ2B0a;
        if (this.mClipToPadding) {
            edgeEffectEszJ2B0a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectEszJ2B0a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffectEszJ2B0a = this.mEdgeEffectFactory.eszJ2B0a(this, 2);
        this.mRightGlow = edgeEffectEszJ2B0a;
        if (this.mClipToPadding) {
            edgeEffectEszJ2B0a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectEszJ2B0a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffectEszJ2B0a = this.mEdgeEffectFactory.eszJ2B0a(this, 1);
        this.mTopGlow = edgeEffectEszJ2B0a;
        if (this.mClipToPadding) {
            edgeEffectEszJ2B0a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectEszJ2B0a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(IMpOqqn iMpOqqn) {
        if (getScrollState() != 2) {
            iMpOqqn.mTWLV = 0;
            iMpOqqn.rJCQt16 = 0;
        } else {
            OverScroller overScroller = this.mViewFlinger.gmzPK;
            iMpOqqn.mTWLV = overScroller.getFinalX() - overScroller.getCurrX();
            iMpOqqn.rJCQt16 = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View findChildViewUnder(float f10, float f11) {
        for (int iDUI84 = this.mChildHelper.dUI84() - 1; iDUI84 >= 0; iDUI84--) {
            View viewOsx7Pl0E = this.mChildHelper.osx7Pl0E(iDUI84);
            float translationX = viewOsx7Pl0E.getTranslationX();
            float translationY = viewOsx7Pl0E.getTranslationY();
            if (f10 >= viewOsx7Pl0E.getLeft() + translationX && f10 <= viewOsx7Pl0E.getRight() + translationX && f11 >= viewOsx7Pl0E.getTop() + translationY && f11 <= viewOsx7Pl0E.getBottom() + translationY) {
                return viewOsx7Pl0E;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public GMtmhHQ findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public GMtmhHQ findViewHolderForAdapterPosition(int i10) {
        GMtmhHQ gMtmhHQ = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i11 = 0; i11 < iZPJpxWz; i11++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i11));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i10) {
                if (!this.mChildHelper.uYRSwDm(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                gMtmhHQ = childViewHolderInt;
            }
        }
        return gMtmhHQ;
    }

    public GMtmhHQ findViewHolderForItemId(long j10) {
        GU39Hcg gU39Hcg = this.mAdapter;
        GMtmhHQ gMtmhHQ = null;
        if (gU39Hcg != null && gU39Hcg.hasStableIds()) {
            int iZPJpxWz = this.mChildHelper.zPJpxWz();
            for (int i10 = 0; i10 < iZPJpxWz; i10++) {
                GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i10));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j10) {
                    if (!this.mChildHelper.uYRSwDm(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    gMtmhHQ = childViewHolderInt;
                }
            }
        }
        return gMtmhHQ;
    }

    public GMtmhHQ findViewHolderForLayoutPosition(int i10) {
        return findViewHolderForPosition(i10, false);
    }

    @Deprecated
    public GMtmhHQ findViewHolderForPosition(int i10) {
        return findViewHolderForPosition(i10, false);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean fling(int i10, int i11) {
        int iMax;
        int i12;
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null || this.mLayoutSuppressed) {
            return false;
        }
        int iCanScrollHorizontally = vI3TfJlk.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (iCanScrollHorizontally == 0 || Math.abs(i10) < this.mMinFlingVelocity) {
            i10 = 0;
        }
        if (!zCanScrollVertically || Math.abs(i11) < this.mMinFlingVelocity) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        if (i10 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.mLeftGlow;
            if (edgeEffect == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.mRightGlow;
                if (edgeEffect2 == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (shouldAbsorb(this.mRightGlow, i10, getWidth())) {
                    this.mRightGlow.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i13 = -i10;
                if (shouldAbsorb(this.mLeftGlow, i13, getWidth())) {
                    this.mLeftGlow.onAbsorb(i13);
                    i10 = 0;
                }
            }
            iMax = i10;
            i10 = 0;
        }
        if (i11 == 0) {
            i12 = i11;
            i11 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.mTopGlow;
            if (edgeEffect3 == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.mBottomGlow;
                if (edgeEffect4 == null || androidx.core.widget.XbU7b.eLbhX59K(edgeEffect4) == 0.0f) {
                    i12 = i11;
                    i11 = 0;
                } else if (shouldAbsorb(this.mBottomGlow, i11, getHeight())) {
                    this.mBottomGlow.onAbsorb(i11);
                    i11 = 0;
                }
            } else {
                int i14 = -i11;
                if (shouldAbsorb(this.mTopGlow, i14, getHeight())) {
                    this.mTopGlow.onAbsorb(i14);
                    i11 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i11 != 0) {
            int i15 = this.mMaxFlingVelocity;
            iMax = Math.max(-i15, Math.min(iMax, i15));
            int i16 = this.mMaxFlingVelocity;
            i11 = Math.max(-i16, Math.min(i11, i16));
            this.mViewFlinger.aXYSYCVY(iMax, i11);
        }
        if (i10 == 0 && i12 == 0) {
            return (iMax == 0 && i11 == 0) ? false : true;
        }
        float f10 = i10;
        float f11 = i12;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iCanScrollHorizontally != 0 || zCanScrollVertically;
            dispatchNestedFling(f10, f11, z10);
            NUIvmoc nUIvmoc = this.mOnFlingListener;
            if (nUIvmoc != null && nUIvmoc.onFling(i10, i12)) {
                return true;
            }
            if (z10) {
                if (zCanScrollVertically) {
                    iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                }
                startNestedScroll(iCanScrollHorizontally, 1);
                int i17 = this.mMaxFlingVelocity;
                int iMax2 = Math.max(-i17, Math.min(i10, i17));
                int i18 = this.mMaxFlingVelocity;
                this.mViewFlinger.aXYSYCVY(iMax2, Math.max(-i18, Math.min(i12, i18)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewOnFocusSearchFailed;
        boolean z10;
        View viewOnInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i10);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z11 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.mLayout.canScrollVertically()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.mLayout.canScrollHorizontally()) {
                int i12 = (this.mLayout.getLayoutDirection() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i10, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewOnFocusSearchFailed = this.mLayout.onFocusSearchFailed(view, i10, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return isPreferredNextFocus(view, viewOnFocusSearchFailed, i10) ? viewOnFocusSearchFailed : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        requestChildOnScreen(viewOnFocusSearchFailed, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            return vI3TfJlk.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            return vI3TfJlk.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public GU39Hcg getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(GMtmhHQ gMtmhHQ) {
        if (gMtmhHQ.hasAnyOfTheFlags(524) || !gMtmhHQ.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.ivfTYNl(gMtmhHQ.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        VI3TfJlk vI3TfJlk = this.mLayout;
        return vI3TfJlk != null ? vI3TfJlk.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(GMtmhHQ gMtmhHQ) {
        return this.mAdapter.hasStableIds() ? gMtmhHQ.getItemId() : gMtmhHQ.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    public long getChildItemId(View view) {
        GMtmhHQ childViewHolderInt;
        GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg == null || !gU39Hcg.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public GMtmhHQ getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public androidx.recyclerview.widget.XR9Xco getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public Bv3FS getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public VVpVRy getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.gmzPK) {
            return layoutParams.vo5p9AUA;
        }
        if (this.mState.osx7Pl0E() && (layoutParams.aXYSYCVY() || layoutParams.zDWsfFRp())) {
            return layoutParams.vo5p9AUA;
        }
        Rect rect = layoutParams.vo5p9AUA;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i10).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i11 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.gmzPK = false;
        return rect;
    }

    public U080F getItemDecorationAt(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            return this.mItemDecorations.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public VI3TfJlk getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public NUIvmoc getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public JmXmcSi getRecycledViewPool() {
        return this.mRecycler.rjljd6i();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().qLLw0g();
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.mTWLV();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new androidx.recyclerview.widget.MY3jR(new XbU7b());
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.Bv3FS(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(pk2gd7f.AAnYcst.fastscroll_default_thickness), resources.getDimensionPixelSize(pk2gd7f.AAnYcst.fastscroll_minimum_range), resources.getDimensionPixelOffset(pk2gd7f.AAnYcst.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
        }
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        VVpVRy vVpVRy = this.mItemAnimator;
        return vVpVRy != null && vVpVRy.mTWLV();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().uTIfLNK0();
    }

    public void jumpToPositionForSmoothScroller(int i10) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i10);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i10 = 0; i10 < iZPJpxWz; i10++) {
            ((LayoutParams) this.mChildHelper.rjljd6i(i10).getLayoutParams()).gmzPK = true;
        }
        this.mRecycler.rtsRj();
    }

    public void markKnownViewsInvalid() {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i10 = 0; i10 < iZPJpxWz; i10++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i10));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.oyaOvpOs();
    }

    public void nestedScrollBy(int i10, int i11) {
        nestedScrollByInternal(i10, i11, null, 1);
    }

    public void offsetChildrenHorizontal(int i10) {
        int iDUI84 = this.mChildHelper.dUI84();
        for (int i11 = 0; i11 < iDUI84; i11++) {
            this.mChildHelper.osx7Pl0E(i11).offsetLeftAndRight(i10);
        }
    }

    public void offsetChildrenVertical(int i10) {
        int iDUI84 = this.mChildHelper.dUI84();
        for (int i11 = 0; i11 < iDUI84; i11++) {
            this.mChildHelper.osx7Pl0E(i11).offsetTopAndBottom(i10);
        }
    }

    public void offsetPositionRecordsForInsert(int i10, int i11) {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i12 = 0; i12 < iZPJpxWz; i12++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i12));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i10) {
                if (sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                childViewHolderInt.offsetPosition(i11, false);
                this.mState.dUI84 = true;
            }
        }
        this.mRecycler.bsO5Vo(i10, i11);
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iZPJpxWz; i16++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i16));
            if (childViewHolderInt != null && (i15 = childViewHolderInt.mPosition) >= i13 && i15 <= i12) {
                if (sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                if (childViewHolderInt.mPosition == i10) {
                    childViewHolderInt.offsetPosition(i11 - i10, false);
                } else {
                    childViewHolderInt.offsetPosition(i14, false);
                }
                this.mState.dUI84 = true;
            }
        }
        this.mRecycler.sMxPLer(i10, i11);
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i13 = 0; i13 < iZPJpxWz; i13++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i13));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i14 = childViewHolderInt.mPosition;
                if (i14 >= i12) {
                    if (sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.offsetPosition(-i11, z10);
                    this.mState.dUI84 = true;
                } else if (i14 >= i10) {
                    if (sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i10 - 1, -i11, z10);
                    this.mState.dUI84 = true;
                }
            }
        }
        this.mRecycler.c1pvtY(i10, i11, z10);
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        this.mRecycler.mK94T();
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal = androidx.recyclerview.widget.VVpVRy.xINpNt2d;
            androidx.recyclerview.widget.VVpVRy vVpVRy = (androidx.recyclerview.widget.VVpVRy) threadLocal.get();
            this.mGapWorker = vVpVRy;
            if (vVpVRy == null) {
                this.mGapWorker = new androidx.recyclerview.widget.VVpVRy();
                Display displayOyaOvpOs = B7egvu.oyaOvpOs(this);
                if (isInEditMode() || displayOyaOvpOs == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayOyaOvpOs.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                androidx.recyclerview.widget.VVpVRy vVpVRy2 = this.mGapWorker;
                vVpVRy2.gmzPK = (long) (1.0E9f / refreshRate);
                threadLocal.set(vVpVRy2);
            }
            this.mGapWorker.eszJ2B0a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        androidx.recyclerview.widget.VVpVRy vVpVRy;
        super.onDetachedFromWindow();
        VVpVRy vVpVRy2 = this.mItemAnimator;
        if (vVpVRy2 != null) {
            vVpVRy2.qLLw0g();
        }
        stopScroll();
        this.mIsAttached = false;
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.zPJpxWz();
        this.mRecycler.eTQUrp();
        mz672.MY3jR.eLbhX59K(this);
        if (!ALLOW_THREAD_GAP_WORK || (vVpVRy = this.mGapWorker) == null) {
            return;
        }
        vVpVRy.zPJpxWz(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mItemDecorations.get(i10).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.mLayout.canScrollHorizontally() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    f10 = -axisValue2;
                } else if (this.mLayout.canScrollHorizontally()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                nestedScrollByInternal((int) (axisValue * this.mScaledHorizontalScrollFactor), (int) (f10 * this.mScaledVerticalScrollFactor), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null) {
            return false;
        }
        boolean zCanScrollHorizontally = vI3TfJlk.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x10;
            this.mInitialTouchX = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y10;
            this.mInitialTouchY = y10;
            if (stopGlowAnimations(motionEvent) || this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zCanScrollHorizontally;
            if (zCanScrollVertically) {
                i10 = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            startNestedScroll(i10, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i11 = x11 - this.mInitialTouchX;
                int i12 = y11 - this.mInitialTouchY;
                if (!zCanScrollHorizontally || Math.abs(i11) <= this.mTouchSlop) {
                    z10 = false;
                } else {
                    this.mLastTouchX = x11;
                    z10 = true;
                }
                if (zCanScrollVertically && Math.abs(i12) > this.mTouchSlop) {
                    this.mLastTouchY = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x12;
            this.mInitialTouchX = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y12;
            this.mInitialTouchY = y12;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        p4g65ppv.VI3TfJlk.eszJ2B0a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        p4g65ppv.VI3TfJlk.aXYSYCVY();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null) {
            defaultOnMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        if (vI3TfJlk.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z10;
            if (z10 || this.mAdapter == null) {
                return;
            }
            if (this.mState.ivfTYNl == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.setMeasureSpecs(i10, i11);
            this.mState.zPJpxWz = true;
            dispatchLayoutStep2();
            this.mLayout.setMeasuredDimensionFromChildren(i10, i11);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.zPJpxWz = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i10, i11);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            IMpOqqn iMpOqqn = this.mState;
            if (iMpOqqn.q1ORKN) {
                iMpOqqn.oZ7qYn = true;
            } else {
                this.mAdapterHelper.zPJpxWz();
                this.mState.oZ7qYn = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.q1ORKN) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg != null) {
            this.mState.osx7Pl0E = gU39Hcg.getItemCount();
        } else {
            this.mState.osx7Pl0E = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
        stopInterceptRequestLayout(false);
        this.mState.oZ7qYn = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.getSuperState());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.eszJ2B0a(savedState2);
            return savedState;
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            savedState.njNibPNp = vI3TfJlk.onSaveInstanceState();
            return savedState;
        }
        savedState.njNibPNp = null;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c2 A[PHI: r1
  0x00c2: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:40:0x00ab, B:44:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        if (dispatchToOnItemTouchListeners(motionEvent)) {
            cancelScroll();
            return true;
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null) {
            return false;
        }
        boolean zCanScrollHorizontally = vI3TfJlk.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.mNestedOffsets;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.mVelocityTracker.addMovement(motionEventObtain);
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f10 = zCanScrollHorizontally ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f11 = zCanScrollVertically ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !fling((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                resetScroll();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.mLastTouchX - x10;
                int iMax2 = this.mLastTouchY - y10;
                if (this.mScrollState != 1) {
                    if (zCanScrollHorizontally) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.mTouchSlop) : Math.min(0, iMax + this.mTouchSlop);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zCanScrollVertically) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.mTouchSlop) : Math.min(0, iMax2 + this.mTouchSlop);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.mScrollState == 1) {
                    int[] iArr3 = this.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iReleaseHorizontalGlow = iMax - releaseHorizontalGlow(iMax, motionEvent.getY());
                    int iReleaseVerticalGlow = iMax2 - releaseVerticalGlow(iMax2, motionEvent.getX());
                    if (dispatchNestedPreScroll(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, 0)) {
                        int[] iArr4 = this.mReusableIntPair;
                        iReleaseHorizontalGlow -= iArr4[0];
                        iReleaseVerticalGlow -= iArr4[1];
                        int[] iArr5 = this.mNestedOffsets;
                        int i10 = iArr5[0];
                        int[] iArr6 = this.mScrollOffset;
                        iArr5[0] = i10 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.mScrollOffset;
                    this.mLastTouchX = x10 - iArr7[0];
                    this.mLastTouchY = y10 - iArr7[1];
                    if (scrollByInternal(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.VVpVRy vVpVRy = this.mGapWorker;
                    if (vVpVRy != null && (iReleaseHorizontalGlow != 0 || iReleaseVerticalGlow != 0)) {
                        vVpVRy.osx7Pl0E(this, iReleaseHorizontalGlow, iReleaseVerticalGlow);
                    }
                }
            } else if (actionMasked == 3) {
                cancelScroll();
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x11;
                this.mInitialTouchX = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y11;
                this.mInitialTouchY = y11;
            } else if (actionMasked == 6) {
                onPointerUp(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.mScrollPointerId = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.mLastTouchX = x12;
        this.mInitialTouchX = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.mLastTouchY = y12;
        this.mInitialTouchY = y12;
        int i11 = zCanScrollHorizontally;
        if (zCanScrollVertically) {
            i11 = (zCanScrollHorizontally ? 1 : 0) | 2;
        }
        startNestedScroll(i11, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        B7egvu.oFBLnx7(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z10) {
        this.mDispatchItemsChangedEvent = z10 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(GMtmhHQ gMtmhHQ, VVpVRy.AAnYcst aAnYcst) {
        gMtmhHQ.setFlags(0, 8192);
        if (this.mState.rjljd6i && gMtmhHQ.isUpdated() && !gMtmhHQ.isRemoved() && !gMtmhHQ.shouldIgnore()) {
            this.mViewInfoStore.eLbhX59K(getChangedHolderKey(gMtmhHQ), gMtmhHQ);
        }
        this.mViewInfoStore.ivfTYNl(gMtmhHQ, aAnYcst);
    }

    public void removeAndRecycleViews() {
        VVpVRy vVpVRy = this.mItemAnimator;
        if (vVpVRy != null) {
            vVpVRy.qLLw0g();
        }
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.eLbhX59K();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean zJAM6dcNA = this.mChildHelper.jAM6dcNA(view);
        if (zJAM6dcNA) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.aNB31q(childViewHolderInt);
            this.mRecycler.egsKh(childViewHolderInt);
            if (sVerboseLoggingEnabled) {
                Objects.toString(view);
                toString();
            }
        }
        stopInterceptRequestLayout(!zJAM6dcNA);
        return zJAM6dcNA;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        GMtmhHQ childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + childViewHolderInt + exceptionLabel());
            }
        } else if (sDebugAssertionsEnabled) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + exceptionLabel());
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z10);
    }

    public void removeItemDecoration(U080F u080f) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            vI3TfJlk.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(u080f);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i10));
            return;
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(Gyx10a gyx10a) {
        List<Gyx10a> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(gyx10a);
    }

    public void removeOnItemTouchListener(O5Z56VT6 o5z56vt6) {
        this.mOnItemTouchListeners.remove(o5z56vt6);
        if (this.mInterceptingOnItemTouchListener == o5z56vt6) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(AXWzg4r aXWzg4r) {
        List<AXWzg4r> list = this.mScrollListeners;
        if (list != null) {
            list.remove(aXWzg4r);
        }
    }

    public void removeRecyclerListener(XR9Xco xR9Xco) {
        this.mRecyclerListeners.remove(xR9Xco);
    }

    public void repositionShadowingViews() {
        GMtmhHQ gMtmhHQ;
        int iDUI84 = this.mChildHelper.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            View viewOsx7Pl0E = this.mChildHelper.osx7Pl0E(i10);
            GMtmhHQ childViewHolder = getChildViewHolder(viewOsx7Pl0E);
            if (childViewHolder != null && (gMtmhHQ = childViewHolder.mShadowingHolder) != null) {
                View view = gMtmhHQ.itemView;
                int left = viewOsx7Pl0E.getLeft();
                int top = viewOsx7Pl0E.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mOnItemTouchListeners.get(i10).onRequestDisallowInterceptTouchEvent(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        for (int i10 = 0; i10 < iZPJpxWz; i10++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i10));
            if (sDebugAssertionsEnabled && childViewHolderInt.mPosition == -1 && !childViewHolderInt.isRemoved()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + exceptionLabel());
            }
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null || this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = vI3TfJlk.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i10 = 0;
            }
            if (!zCanScrollVertically) {
                i11 = 0;
            }
            scrollByInternal(i10, i11, null, 0);
        }
    }

    public boolean scrollByInternal(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i10, i11, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i13, i14, i15, i16, this.mScrollOffset, i12, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i24 = iArr5[0];
        this.mLastTouchX = i23 - i24;
        int i25 = this.mLastTouchY;
        int i26 = iArr5[1];
        this.mLastTouchY = i25 - i26;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.ItX6BnZf.osx7Pl0E(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            considerReleasingGlowsOnScroll(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            dispatchOnScrolled(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    public void scrollStep(int i10, int i11, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        p4g65ppv.VI3TfJlk.eszJ2B0a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iScrollHorizontallyBy = i10 != 0 ? this.mLayout.scrollHorizontallyBy(i10, this.mRecycler, this.mState) : 0;
        int iScrollVerticallyBy = i11 != 0 ? this.mLayout.scrollVerticallyBy(i11, this.mRecycler, this.mState) : 0;
        p4g65ppv.VI3TfJlk.aXYSYCVY();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    public void scrollToPosition(int i10) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null) {
            return;
        }
        vI3TfJlk.scrollToPosition(i10);
        awakenScrollBars();
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.XR9Xco xR9Xco) {
        this.mAccessibilityDelegate = xR9Xco;
        B7egvu.iQPti(this, xR9Xco);
    }

    public void setAdapter(GU39Hcg gU39Hcg) {
        setLayoutFrozen(false);
        setAdapterInternal(gU39Hcg, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(Lx1jI lx1jI) {
        if (lx1jI == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(GMtmhHQ gMtmhHQ, int i10) {
        if (!isComputingLayout()) {
            B7egvu.aB0u11(gMtmhHQ.itemView, i10);
            return true;
        }
        gMtmhHQ.mPendingAccessibilityState = i10;
        this.mPendingAccessibilityImportanceChange.add(gMtmhHQ);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z10;
        super.setClipToPadding(z10);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(Bv3FS bv3FS) {
        wodoxfe.HicDZW.dUI84(bv3FS);
        this.mEdgeEffectFactory = bv3FS;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z10) {
        this.mHasFixedSize = z10;
    }

    public void setItemAnimator(VVpVRy vVpVRy) {
        VVpVRy vVpVRy2 = this.mItemAnimator;
        if (vVpVRy2 != null) {
            vVpVRy2.qLLw0g();
            this.mItemAnimator.c1pvtY(null);
        }
        this.mItemAnimator = vVpVRy;
        if (vVpVRy != null) {
            vVpVRy.c1pvtY(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.mRecycler.myMyVU(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            VVpVRy vVpVRy = this.mItemAnimator;
            if (vVpVRy != null) {
                vVpVRy.qLLw0g();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            this.mRecycler.eLbhX59K();
            if (this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            this.mRecycler.eLbhX59K();
        }
        this.mChildHelper.yxejkub();
        this.mLayout = vI3TfJlk;
        if (vI3TfJlk != null) {
            if (vI3TfJlk.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + vI3TfJlk + " is already attached to a RecyclerView:" + vI3TfJlk.mRecyclerView.exceptionLabel());
            }
            vI3TfJlk.setRecyclerView(this);
            if (this.mIsAttached) {
                this.mLayout.dispatchAttachedToWindow(this);
            }
        }
        this.mRecycler.fIz14cTt();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().uYRSwDm(z10);
    }

    public void setOnFlingListener(NUIvmoc nUIvmoc) {
        this.mOnFlingListener = nUIvmoc;
    }

    @Deprecated
    public void setOnScrollListener(AXWzg4r aXWzg4r) {
        this.mScrollListener = aXWzg4r;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.mPreserveFocusAfterLayout = z10;
    }

    public void setRecycledViewPool(JmXmcSi jmXmcSi) {
        this.mRecycler.d3penA(jmXmcSi);
    }

    public void setScrollState(int i10) {
        if (i10 == this.mScrollState) {
            return;
        }
        if (sVerboseLoggingEnabled) {
            new Exception();
        }
        this.mScrollState = i10;
        if (i10 != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 == 0 || i10 != 1) {
            this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(AliKj1I aliKj1I) {
        this.mRecycler.f4bPf(aliKj1I);
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int iEszJ2B0a = accessibilityEvent != null ? n61oxo9k.AAnYcst.eszJ2B0a(accessibilityEvent) : 0;
        this.mEatenAccessibilityChangeFlags |= iEszJ2B0a != 0 ? iEszJ2B0a : 0;
        return true;
    }

    public void smoothScrollBy(int i10, int i11) {
        smoothScrollBy(i10, i11, null);
    }

    public void smoothScrollToPosition(int i10) {
        VI3TfJlk vI3TfJlk;
        if (this.mLayoutSuppressed || (vI3TfJlk = this.mLayout) == null) {
            return;
        }
        vI3TfJlk.smoothScrollToPosition(this, this.mState, i10);
    }

    public void startInterceptRequestLayout() {
        int i10 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i10;
        if (i10 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().mTWLV(i10);
    }

    public void stopInterceptRequestLayout(boolean z10) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (sDebugAssertionsEnabled) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + exceptionLabel());
            }
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z10 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z10 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().jAM6dcNA();
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(GU39Hcg gU39Hcg, boolean z10) {
        setLayoutFrozen(false);
        setAdapterInternal(gU39Hcg, true, z10);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i10, int i11, Object obj) {
        int i12;
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iZPJpxWz; i14++) {
            View viewRjljd6i = this.mChildHelper.rjljd6i(i14);
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(viewRjljd6i);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i10 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((LayoutParams) viewRjljd6i.getLayoutParams()).gmzPK = true;
            }
        }
        this.mRecycler.m7KrVcu(i10, i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class GMtmhHQ {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        GU39Hcg mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        GMtmhHQ mShadowedHolder = null;
        GMtmhHQ mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        Jg4Z0Io9 mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public GMtmhHQ(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                oyaOvpOs();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && B7egvu.m7KrVcu(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i10, int i11, boolean z10) {
            addFlags(8);
            offsetPosition(i11, z10);
            this.mPosition = i10;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionInRecyclerView(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final GU39Hcg getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            GU39Hcg adapter;
            int adapterPositionInRecyclerView;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (adapterPositionInRecyclerView = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, adapterPositionInRecyclerView);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i10) {
            return (i10 & this.mFlags) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !B7egvu.m7KrVcu(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & FLAG_TMP_DETACHED) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i10, boolean z10) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z10) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).gmzPK = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i10 = this.mPendingAccessibilityState;
            if (i10 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i10;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = B7egvu.c1pvtY(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public final void oyaOvpOs() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        public void resetInternal() {
            if (RecyclerView.sDebugAssertionsEnabled && isTmpDetached()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public final void setIsRecyclable(boolean z10) {
            int i10 = this.mIsRecyclableCount;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.mIsRecyclableCount = i11;
            if (i11 < 0) {
                this.mIsRecyclableCount = 0;
                if (RecyclerView.sDebugAssertionsEnabled) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                toString();
            } else if (!z10 && i11 == 1) {
                this.mFlags |= 16;
            } else if (z10 && i11 == 0) {
                this.mFlags &= -17;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                toString();
            }
        }

        public void setScrapContainer(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
            this.mScrapContainer = jg4Z0Io9;
            this.mInChangeScrap = z10;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= -129;
        }

        public void unScrap() {
            this.mScrapContainer.aNB31q(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }

        public String toString() {
            String simpleName;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder sb2 = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb2.append(" scrap ");
                sb2.append(this.mInChangeScrap ? "[changeScrap]" : UMYqOM.TURLeDcm);
            }
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb2.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, pk2gd7f.MY3jR.recyclerViewStyle);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().zDWsfFRp(i10, i11, iArr, iArr2, i12);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return getScrollingChildHelper().dUI84(i10, i11, i12, i13, iArr, i14);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public GMtmhHQ findViewHolderForPosition(int i10, boolean z10) {
        int iZPJpxWz = this.mChildHelper.zPJpxWz();
        GMtmhHQ gMtmhHQ = null;
        for (int i11 = 0; i11 < iZPJpxWz; i11++) {
            GMtmhHQ childViewHolderInt = getChildViewHolderInt(this.mChildHelper.rjljd6i(i11));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z10) {
                    if (childViewHolderInt.mPosition != i10) {
                        continue;
                    } else {
                        if (this.mChildHelper.uYRSwDm(childViewHolderInt.itemView)) {
                            return childViewHolderInt;
                        }
                        gMtmhHQ = childViewHolderInt;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i10) {
                    continue;
                } else {
                    if (this.mChildHelper.uYRSwDm(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    gMtmhHQ = childViewHolderInt;
                }
            }
        }
        return gMtmhHQ;
    }

    public boolean hasNestedScrollingParent(int i10) {
        return getScrollingChildHelper().q1ORKN(i10);
    }

    public void onExitLayoutOrScroll(boolean z10) {
        int i10 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i10;
        if (i10 < 1) {
            if (sDebugAssertionsEnabled && i10 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + exceptionLabel());
            }
            this.mLayoutOrScrollCounter = 0;
            if (z10) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator) {
        smoothScrollBy(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public boolean startNestedScroll(int i10, int i11) {
        return getScrollingChildHelper().rJCQt16(i10, i11);
    }

    public void stopNestedScroll(int i10) {
        getScrollingChildHelper().rtsRj(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public Parcelable njNibPNp;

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
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readParcelable(classLoader == null ? VI3TfJlk.class.getClassLoader() : classLoader);
        }

        public void eszJ2B0a(SavedState savedState) {
            this.njNibPNp = savedState.njNibPNp;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.njNibPNp, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mObserver = new H8UuVVi();
        this.mRecycler = new Jg4Z0Io9();
        this.mViewInfoStore = new androidx.recyclerview.widget.AliKj1I();
        this.mUpdateChildViewsRunnable = new MY3jR();
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = sDefaultEdgeEffectFactory;
        this.mItemAnimator = new androidx.recyclerview.widget.HicDZW();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new ItX6BnZf();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new androidx.recyclerview.widget.VVpVRy.AAnYcst() : null;
        this.mState = new IMpOqqn();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new SFMiYa();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new AAnYcst();
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new LNd998w();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = Q5YIo.osx7Pl0E(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = Q5YIo.qLLw0g(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.c1pvtY(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (B7egvu.c1pvtY(this) == 0) {
            B7egvu.aB0u11(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.XR9Xco(this));
        int[] iArr = pk2gd7f.RFQ3AA8.RecyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        B7egvu.ajI4U(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(pk2gd7f.RFQ3AA8.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(pk2gd7f.RFQ3AA8.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(pk2gd7f.RFQ3AA8.RecyclerView_android_clipToPadding, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(pk2gd7f.RFQ3AA8.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z10;
        if (z10) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(pk2gd7f.RFQ3AA8.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(pk2gd7f.RFQ3AA8.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(pk2gd7f.RFQ3AA8.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(pk2gd7f.RFQ3AA8.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i10, 0);
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        B7egvu.ajI4U(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        mz672.MY3jR.oZ7qYn(this, true);
    }

    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().ivfTYNl(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator, int i12) {
        smoothScrollBy(i10, i11, interpolator, i12, false);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public boolean gmzPK;
        public GMtmhHQ njNibPNp;
        public final Rect vo5p9AUA;
        public boolean zYD7SXW6;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.vo5p9AUA = new Rect();
            this.gmzPK = true;
            this.zYD7SXW6 = false;
        }

        public boolean aXYSYCVY() {
            return this.njNibPNp.isUpdated();
        }

        public boolean eLbhX59K() {
            return this.njNibPNp.isRemoved();
        }

        public int eszJ2B0a() {
            return this.njNibPNp.getLayoutPosition();
        }

        public boolean zDWsfFRp() {
            return this.njNibPNp.isInvalid();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.vo5p9AUA = new Rect();
            this.gmzPK = true;
            this.zYD7SXW6 = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.vo5p9AUA = new Rect();
            this.gmzPK = true;
            this.zYD7SXW6 = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.vo5p9AUA = new Rect();
            this.gmzPK = true;
            this.zYD7SXW6 = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.vo5p9AUA = new Rect();
            this.gmzPK = true;
            this.zYD7SXW6 = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk != null) {
            return vI3TfJlk.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        VI3TfJlk vI3TfJlk = this.mLayout;
        if (vI3TfJlk == null || this.mLayoutSuppressed) {
            return;
        }
        if (!vI3TfJlk.canScrollHorizontally()) {
            i10 = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            startNestedScroll(i13, 1);
        }
        this.mViewFlinger.ivfTYNl(i10, i11, i12, interpolator);
    }

    public void addItemDecoration(U080F u080f) {
        addItemDecoration(u080f, -1);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LksRT6 implements O5Z56VT6 {
        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onRequestDisallowInterceptTouchEvent(boolean z10) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.O5Z56VT6
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Jg4Z0Io9 {
        public ArrayList aXYSYCVY;
        public JmXmcSi dUI84;
        public final ArrayList eLbhX59K;
        public final ArrayList eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public final List zDWsfFRp;

        public Jg4Z0Io9() {
            ArrayList arrayList = new ArrayList();
            this.eszJ2B0a = arrayList;
            this.aXYSYCVY = null;
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = Collections.unmodifiableList(arrayList);
            this.ivfTYNl = 2;
            this.osx7Pl0E = 2;
        }

        public void aNB31q(GMtmhHQ gMtmhHQ) {
            if (gMtmhHQ.mInChangeScrap) {
                this.aXYSYCVY.remove(gMtmhHQ);
            } else {
                this.eszJ2B0a.remove(gMtmhHQ);
            }
            gMtmhHQ.mScrapContainer = null;
            gMtmhHQ.mInChangeScrap = false;
            gMtmhHQ.clearReturnedFromScrapFlag();
        }

        public final void aXYSYCVY(GMtmhHQ gMtmhHQ) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = gMtmhHQ.itemView;
                if (B7egvu.c1pvtY(view) == 0) {
                    B7egvu.aB0u11(view, 1);
                }
                androidx.recyclerview.widget.XR9Xco xR9Xco = RecyclerView.this.mAccessibilityDelegate;
                if (xR9Xco == null) {
                    return;
                }
                androidx.core.view.MY3jR itemDelegate = xR9Xco.getItemDelegate();
                if (itemDelegate instanceof androidx.recyclerview.widget.XR9Xco.MY3jR) {
                    ((androidx.recyclerview.widget.XR9Xco.MY3jR) itemDelegate).saveOriginalDelegate(view);
                }
                B7egvu.iQPti(view, itemDelegate);
            }
        }

        public void bsO5Vo(int i10, int i11) {
            int size = this.eLbhX59K.size();
            for (int i12 = 0; i12 < size; i12++) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(i12);
                if (gMtmhHQ != null && gMtmhHQ.mPosition >= i10) {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        gMtmhHQ.toString();
                    }
                    gMtmhHQ.offsetPosition(i11, false);
                }
            }
        }

        public void c1pvtY(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(size);
                if (gMtmhHQ != null) {
                    int i13 = gMtmhHQ.mPosition;
                    if (i13 >= i12) {
                        if (RecyclerView.sVerboseLoggingEnabled) {
                            gMtmhHQ.toString();
                        }
                        gMtmhHQ.offsetPosition(-i11, z10);
                    } else if (i13 >= i10) {
                        gMtmhHQ.addFlags(8);
                        fk0tr(size);
                    }
                }
            }
        }

        public void ceTXybVl(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new ArrayList();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.aXYSYCVY.add(childViewHolderInt);
                return;
            }
            if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || RecyclerView.this.mAdapter.hasStableIds()) {
                childViewHolderInt.setScrapContainer(this, false);
                this.eszJ2B0a.add(childViewHolderInt);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.exceptionLabel());
            }
        }

        public void d3penA(JmXmcSi jmXmcSi) {
            nyeBEo(RecyclerView.this.mAdapter);
            JmXmcSi jmXmcSi2 = this.dUI84;
            if (jmXmcSi2 != null) {
                jmXmcSi2.zDWsfFRp();
            }
            this.dUI84 = jmXmcSi;
            if (jmXmcSi != null && RecyclerView.this.getAdapter() != null) {
                this.dUI84.eszJ2B0a();
            }
            n84TFkA9();
        }

        public void dUI84(GMtmhHQ gMtmhHQ) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.mRecyclerListeners.size() > 0) {
                android.support.v4.media.MY3jR.eszJ2B0a(RecyclerView.this.mRecyclerListeners.get(0));
                throw null;
            }
            GU39Hcg gU39Hcg = RecyclerView.this.mAdapter;
            if (gU39Hcg != null) {
                gU39Hcg.onViewRecycled(gMtmhHQ);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.rJCQt16(gMtmhHQ);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Objects.toString(gMtmhHQ);
            }
        }

        public void eImdmIyv(GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2, boolean z10) {
            eLbhX59K();
            wtGiK9b(gU39Hcg, true);
            rjljd6i().qLLw0g(gU39Hcg, gU39Hcg2, z10);
            n84TFkA9();
        }

        public void eLbhX59K() {
            this.eszJ2B0a.clear();
            gA0EO();
        }

        public void eTQUrp() {
            for (int i10 = 0; i10 < this.eLbhX59K.size(); i10++) {
                mz672.MY3jR.aXYSYCVY(((GMtmhHQ) this.eLbhX59K.get(i10)).itemView);
            }
            nyeBEo(RecyclerView.this.mAdapter);
        }

        public void egsKh(GMtmhHQ gMtmhHQ) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (gMtmhHQ.isScrap() || gMtmhHQ.itemView.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(gMtmhHQ.isScrap());
                sb2.append(" isAttached:");
                sb2.append(gMtmhHQ.itemView.getParent() != null);
                sb2.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (gMtmhHQ.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + gMtmhHQ + RecyclerView.this.exceptionLabel());
            }
            if (gMtmhHQ.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
            }
            boolean zDoesTransientStatePreventRecycling = gMtmhHQ.doesTransientStatePreventRecycling();
            GU39Hcg gU39Hcg = RecyclerView.this.mAdapter;
            boolean z13 = gU39Hcg != null && zDoesTransientStatePreventRecycling && gU39Hcg.onFailedToRecycleView(gMtmhHQ);
            if (RecyclerView.sDebugAssertionsEnabled && this.eLbhX59K.contains(gMtmhHQ)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + gMtmhHQ + RecyclerView.this.exceptionLabel());
            }
            if (z13 || gMtmhHQ.isRecyclable()) {
                if (this.osx7Pl0E <= 0 || gMtmhHQ.hasAnyOfTheFlags(526)) {
                    z10 = false;
                } else {
                    int size = this.eLbhX59K.size();
                    if (size >= this.osx7Pl0E && size > 0) {
                        fk0tr(0);
                        size--;
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.zDWsfFRp(gMtmhHQ.mPosition)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.mPrefetchRegistry.zDWsfFRp(((GMtmhHQ) this.eLbhX59K.get(i10)).mPosition)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.eLbhX59K.add(size, gMtmhHQ);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    eszJ2B0a(gMtmhHQ, true);
                }
                z11 = z10;
            } else {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    RecyclerView.this.exceptionLabel();
                }
                z12 = false;
            }
            RecyclerView.this.mViewInfoStore.rJCQt16(gMtmhHQ);
            if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            mz672.MY3jR.aXYSYCVY(gMtmhHQ.itemView);
            gMtmhHQ.mBindingAdapter = null;
            gMtmhHQ.mOwnerRecyclerView = null;
        }

        public void eszJ2B0a(GMtmhHQ gMtmhHQ, boolean z10) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(gMtmhHQ);
            View view = gMtmhHQ.itemView;
            androidx.recyclerview.widget.XR9Xco xR9Xco = RecyclerView.this.mAccessibilityDelegate;
            if (xR9Xco != null) {
                androidx.core.view.MY3jR itemDelegate = xR9Xco.getItemDelegate();
                B7egvu.iQPti(view, itemDelegate instanceof androidx.recyclerview.widget.XR9Xco.MY3jR ? ((androidx.recyclerview.widget.XR9Xco.MY3jR) itemDelegate).getAndRemoveOriginalDelegateForItem(view) : null);
            }
            if (z10) {
                dUI84(gMtmhHQ);
            }
            gMtmhHQ.mBindingAdapter = null;
            gMtmhHQ.mOwnerRecyclerView = null;
            rjljd6i().q1ORKN(gMtmhHQ);
        }

        public void fIz14cTt() {
            VI3TfJlk vI3TfJlk = RecyclerView.this.mLayout;
            this.osx7Pl0E = this.ivfTYNl + (vI3TfJlk != null ? vI3TfJlk.mPrefetchMaxCountObserved : 0);
            for (int size = this.eLbhX59K.size() - 1; size >= 0 && this.eLbhX59K.size() > this.osx7Pl0E; size--) {
                fk0tr(size);
            }
        }

        public void fk0tr(int i10) {
            int i11 = RecyclerView.HORIZONTAL;
            GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(i10);
            if (RecyclerView.sVerboseLoggingEnabled) {
                Objects.toString(gMtmhHQ);
            }
            eszJ2B0a(gMtmhHQ, true);
            this.eLbhX59K.remove(i10);
        }

        public void gA0EO() {
            for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
                fk0tr(size);
            }
            this.eLbhX59K.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.aXYSYCVY();
            }
        }

        public void ivfTYNl() {
            this.eszJ2B0a.clear();
            ArrayList arrayList = this.aXYSYCVY;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public final void jAM6dcNA(GMtmhHQ gMtmhHQ) {
            View view = gMtmhHQ.itemView;
            if (view instanceof ViewGroup) {
                rJCQt16((ViewGroup) view, false);
            }
        }

        public void jdF33N(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            egsKh(childViewHolderInt);
        }

        public void m7KrVcu(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(size);
                if (gMtmhHQ != null && (i12 = gMtmhHQ.mPosition) >= i10 && i12 < i13) {
                    gMtmhHQ.addFlags(2);
                    fk0tr(size);
                }
            }
        }

        public void mK94T() {
            n84TFkA9();
        }

        public View mTWLV(int i10, boolean z10) {
            return ydGaB1bU(i10, z10, Long.MAX_VALUE).itemView;
        }

        public void myMyVU(int i10) {
            this.ivfTYNl = i10;
            fIz14cTt();
        }

        public final void n84TFkA9() {
            if (this.dUI84 != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.dUI84.aXYSYCVY(RecyclerView.this.mAdapter);
            }
        }

        public final void nyeBEo(GU39Hcg gU39Hcg) {
            wtGiK9b(gU39Hcg, false);
        }

        public GMtmhHQ oZ7qYn(int i10) {
            int size;
            int iUTIfLNK0;
            ArrayList arrayList = this.aXYSYCVY;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    GMtmhHQ gMtmhHQ = (GMtmhHQ) this.aXYSYCVY.get(i11);
                    if (!gMtmhHQ.wasReturnedFromScrap() && gMtmhHQ.getLayoutPosition() == i10) {
                        gMtmhHQ.addFlags(32);
                        return gMtmhHQ;
                    }
                }
                if (RecyclerView.this.mAdapter.hasStableIds() && (iUTIfLNK0 = RecyclerView.this.mAdapterHelper.uTIfLNK0(i10)) > 0 && iUTIfLNK0 < RecyclerView.this.mAdapter.getItemCount()) {
                    long itemId = RecyclerView.this.mAdapter.getItemId(iUTIfLNK0);
                    for (int i12 = 0; i12 < size; i12++) {
                        GMtmhHQ gMtmhHQ2 = (GMtmhHQ) this.aXYSYCVY.get(i12);
                        if (!gMtmhHQ2.wasReturnedFromScrap() && gMtmhHQ2.getItemId() == itemId) {
                            gMtmhHQ2.addFlags(32);
                            return gMtmhHQ2;
                        }
                    }
                }
            }
            return null;
        }

        public int osx7Pl0E(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.mState.aXYSYCVY()) {
                return !RecyclerView.this.mState.osx7Pl0E() ? i10 : RecyclerView.this.mAdapterHelper.uTIfLNK0(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.mState.aXYSYCVY() + RecyclerView.this.exceptionLabel());
        }

        public void oyaOvpOs() {
            int size = this.eLbhX59K.size();
            for (int i10 = 0; i10 < size; i10++) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(i10);
                if (gMtmhHQ != null) {
                    gMtmhHQ.addFlags(6);
                    gMtmhHQ.addChangePayload(null);
                }
            }
            GU39Hcg gU39Hcg = RecyclerView.this.mAdapter;
            if (gU39Hcg == null || !gU39Hcg.hasStableIds()) {
                gA0EO();
            }
        }

        public GMtmhHQ q1ORKN(long j10, int i10, boolean z10) {
            for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eszJ2B0a.get(size);
                if (gMtmhHQ.getItemId() == j10 && !gMtmhHQ.wasReturnedFromScrap()) {
                    if (i10 == gMtmhHQ.getItemViewType()) {
                        gMtmhHQ.addFlags(32);
                        if (gMtmhHQ.isRemoved() && !RecyclerView.this.mState.osx7Pl0E()) {
                            gMtmhHQ.setFlags(2, 14);
                        }
                        return gMtmhHQ;
                    }
                    if (!z10) {
                        this.eszJ2B0a.remove(size);
                        RecyclerView.this.removeDetachedView(gMtmhHQ.itemView, false);
                        jdF33N(gMtmhHQ.itemView);
                    }
                }
            }
            int size2 = this.eLbhX59K.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                GMtmhHQ gMtmhHQ2 = (GMtmhHQ) this.eLbhX59K.get(size2);
                if (gMtmhHQ2.getItemId() == j10 && !gMtmhHQ2.isAttachedToTransitionOverlay()) {
                    if (i10 == gMtmhHQ2.getItemViewType()) {
                        if (!z10) {
                            this.eLbhX59K.remove(size2);
                        }
                        return gMtmhHQ2;
                    }
                    if (!z10) {
                        fk0tr(size2);
                        return null;
                    }
                }
            }
        }

        public List qLLw0g() {
            return this.zDWsfFRp;
        }

        public final void rJCQt16(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    rJCQt16((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public JmXmcSi rjljd6i() {
            if (this.dUI84 == null) {
                this.dUI84 = new JmXmcSi();
                n84TFkA9();
            }
            return this.dUI84;
        }

        public void rtsRj() {
            int size = this.eLbhX59K.size();
            for (int i10 = 0; i10 < size; i10++) {
                LayoutParams layoutParams = (LayoutParams) ((GMtmhHQ) this.eLbhX59K.get(i10)).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.gmzPK = true;
                }
            }
        }

        public void sMxPLer(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.eLbhX59K.size();
            for (int i16 = 0; i16 < size; i16++) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eLbhX59K.get(i16);
                if (gMtmhHQ != null && (i15 = gMtmhHQ.mPosition) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        gMtmhHQ.offsetPosition(i11 - i10, false);
                    } else {
                        gMtmhHQ.offsetPosition(i12, false);
                    }
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        gMtmhHQ.toString();
                    }
                }
            }
        }

        public boolean sVizei(GMtmhHQ gMtmhHQ) {
            if (gMtmhHQ.isRemoved()) {
                if (!RecyclerView.sDebugAssertionsEnabled || RecyclerView.this.mState.osx7Pl0E()) {
                    return RecyclerView.this.mState.osx7Pl0E();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.exceptionLabel());
            }
            int i10 = gMtmhHQ.mPosition;
            if (i10 >= 0 && i10 < RecyclerView.this.mAdapter.getItemCount()) {
                if (RecyclerView.this.mState.osx7Pl0E() || RecyclerView.this.mAdapter.getItemViewType(gMtmhHQ.mPosition) == gMtmhHQ.getItemViewType()) {
                    return !RecyclerView.this.mAdapter.hasStableIds() || gMtmhHQ.getItemId() == RecyclerView.this.mAdapter.getItemId(gMtmhHQ.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + gMtmhHQ + RecyclerView.this.exceptionLabel());
        }

        public final boolean sgXstV(GMtmhHQ gMtmhHQ, int i10, int i11, long j10) {
            gMtmhHQ.mBindingAdapter = null;
            gMtmhHQ.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = gMtmhHQ.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z10 = false;
            if (j10 != Long.MAX_VALUE && !this.dUI84.yxejkub(itemViewType, nanoTime, j10)) {
                return false;
            }
            if (gMtmhHQ.isTmpDetached()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(gMtmhHQ.itemView, recyclerView.getChildCount(), gMtmhHQ.itemView.getLayoutParams());
                z10 = true;
            }
            RecyclerView.this.mAdapter.bindViewHolder(gMtmhHQ, i10);
            if (z10) {
                RecyclerView.this.detachViewFromParent(gMtmhHQ.itemView);
            }
            this.dUI84.osx7Pl0E(gMtmhHQ.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            aXYSYCVY(gMtmhHQ);
            if (RecyclerView.this.mState.osx7Pl0E()) {
                gMtmhHQ.mPreLayoutPosition = i11;
            }
            return true;
        }

        public GMtmhHQ uTIfLNK0(int i10, boolean z10) {
            View viewIvfTYNl;
            int size = this.eszJ2B0a.size();
            for (int i11 = 0; i11 < size; i11++) {
                GMtmhHQ gMtmhHQ = (GMtmhHQ) this.eszJ2B0a.get(i11);
                if (!gMtmhHQ.wasReturnedFromScrap() && gMtmhHQ.getLayoutPosition() == i10 && !gMtmhHQ.isInvalid() && (RecyclerView.this.mState.oZ7qYn || !gMtmhHQ.isRemoved())) {
                    gMtmhHQ.addFlags(32);
                    return gMtmhHQ;
                }
            }
            if (z10 || (viewIvfTYNl = RecyclerView.this.mChildHelper.ivfTYNl(i10)) == null) {
                int size2 = this.eLbhX59K.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    GMtmhHQ gMtmhHQ2 = (GMtmhHQ) this.eLbhX59K.get(i12);
                    if (!gMtmhHQ2.isInvalid() && gMtmhHQ2.getLayoutPosition() == i10 && !gMtmhHQ2.isAttachedToTransitionOverlay()) {
                        if (!z10) {
                            this.eLbhX59K.remove(i12);
                        }
                        if (RecyclerView.sVerboseLoggingEnabled) {
                            gMtmhHQ2.toString();
                        }
                        return gMtmhHQ2;
                    }
                }
                return null;
            }
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(viewIvfTYNl);
            RecyclerView.this.mChildHelper.rtsRj(viewIvfTYNl);
            int iUTIfLNK0 = RecyclerView.this.mChildHelper.uTIfLNK0(viewIvfTYNl);
            if (iUTIfLNK0 != -1) {
                RecyclerView.this.mChildHelper.zDWsfFRp(iUTIfLNK0);
                ceTXybVl(viewIvfTYNl);
                childViewHolderInt.addFlags(8224);
                return childViewHolderInt;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt + RecyclerView.this.exceptionLabel());
        }

        public View uYRSwDm(int i10) {
            return ((GMtmhHQ) this.eszJ2B0a.get(i10)).itemView;
        }

        public final void wtGiK9b(GU39Hcg gU39Hcg, boolean z10) {
            JmXmcSi jmXmcSi = this.dUI84;
            if (jmXmcSi != null) {
                jmXmcSi.ivfTYNl(gU39Hcg, z10);
            }
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x014e  */
        /* JADX WARN: Code duplicated, block: B:73:0x017a  */
        /* JADX WARN: Code duplicated, block: B:75:0x0180  */
        /* JADX WARN: Code duplicated, block: B:83:0x0193  */
        /* JADX WARN: Code duplicated, block: B:91:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:92:0x01de  */
        /* JADX WARN: Code duplicated, block: B:94:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:95:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:98:0x01fa A[ADDED_TO_REGION] */
        public GMtmhHQ ydGaB1bU(int i10, boolean z10, long j10) {
            GMtmhHQ gMtmhHQCreateViewHolder;
            boolean z11;
            GMtmhHQ gMtmhHQ;
            boolean z12;
            boolean zSgXstV;
            ViewGroup.LayoutParams layoutParams;
            LayoutParams layoutParams2;
            int iUTIfLNK0;
            RecyclerView recyclerViewFindNestedRecyclerView;
            if (i10 < 0 || i10 >= RecyclerView.this.mState.aXYSYCVY()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.mState.aXYSYCVY() + RecyclerView.this.exceptionLabel());
            }
            if (RecyclerView.this.mState.osx7Pl0E()) {
                gMtmhHQCreateViewHolder = oZ7qYn(i10);
                if (gMtmhHQCreateViewHolder != null) {
                    z11 = true;
                }
                if (gMtmhHQCreateViewHolder == null && (gMtmhHQCreateViewHolder = uTIfLNK0(i10, z10)) != null) {
                    if (sVizei(gMtmhHQCreateViewHolder)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            gMtmhHQCreateViewHolder.addFlags(4);
                            if (gMtmhHQCreateViewHolder.isScrap()) {
                                RecyclerView.this.removeDetachedView(gMtmhHQCreateViewHolder.itemView, false);
                                gMtmhHQCreateViewHolder.unScrap();
                            } else if (gMtmhHQCreateViewHolder.wasReturnedFromScrap()) {
                                gMtmhHQCreateViewHolder.clearReturnedFromScrapFlag();
                            }
                            egsKh(gMtmhHQCreateViewHolder);
                        }
                        gMtmhHQCreateViewHolder = null;
                    }
                }
                if (gMtmhHQCreateViewHolder == null) {
                    iUTIfLNK0 = RecyclerView.this.mAdapterHelper.uTIfLNK0(i10);
                    if (iUTIfLNK0 >= 0 || iUTIfLNK0 >= RecyclerView.this.mAdapter.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iUTIfLNK0 + ").state:" + RecyclerView.this.mState.aXYSYCVY() + RecyclerView.this.exceptionLabel());
                    }
                    int itemViewType = RecyclerView.this.mAdapter.getItemViewType(iUTIfLNK0);
                    if (RecyclerView.this.mAdapter.hasStableIds() && (gMtmhHQCreateViewHolder = q1ORKN(RecyclerView.this.mAdapter.getItemId(iUTIfLNK0), itemViewType, z10)) != null) {
                        gMtmhHQCreateViewHolder.mPosition = iUTIfLNK0;
                        z11 = true;
                    }
                    if (gMtmhHQCreateViewHolder == null) {
                        int i11 = RecyclerView.HORIZONTAL;
                        GMtmhHQ gMtmhHQOZ7qYn = rjljd6i().oZ7qYn(itemViewType);
                        if (gMtmhHQOZ7qYn != null) {
                            gMtmhHQOZ7qYn.resetInternal();
                            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                jAM6dcNA(gMtmhHQOZ7qYn);
                            }
                        }
                        gMtmhHQCreateViewHolder = gMtmhHQOZ7qYn;
                    }
                    if (gMtmhHQCreateViewHolder == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.dUI84.mTWLV(itemViewType, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        gMtmhHQCreateViewHolder = recyclerView.mAdapter.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(gMtmhHQCreateViewHolder.itemView)) != null) {
                            gMtmhHQCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                        }
                        this.dUI84.dUI84(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                        int i12 = RecyclerView.HORIZONTAL;
                    }
                }
                gMtmhHQ = gMtmhHQCreateViewHolder;
                z12 = z11;
                if (z12 && !RecyclerView.this.mState.osx7Pl0E() && gMtmhHQ.hasAnyOfTheFlags(8192)) {
                    gMtmhHQ.setFlags(0, 8192);
                    if (RecyclerView.this.mState.qLLw0g) {
                        int iIvfTYNl = VVpVRy.ivfTYNl(gMtmhHQ) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(gMtmhHQ, recyclerView2.mItemAnimator.oyaOvpOs(recyclerView2.mState, gMtmhHQ, iIvfTYNl, gMtmhHQ.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.mState.osx7Pl0E() || !gMtmhHQ.isBound()) {
                    if (gMtmhHQ.isBound() || gMtmhHQ.needsUpdate() || gMtmhHQ.isInvalid()) {
                        if (!RecyclerView.sDebugAssertionsEnabled && gMtmhHQ.isRemoved()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + gMtmhHQ + RecyclerView.this.exceptionLabel());
                        }
                        zSgXstV = sgXstV(gMtmhHQ, RecyclerView.this.mAdapterHelper.uTIfLNK0(i10), i10, j10);
                    }
                    layoutParams = gMtmhHQ.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                        gMtmhHQ.itemView.setLayoutParams(layoutParams2);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        layoutParams2 = (LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                        gMtmhHQ.itemView.setLayoutParams(layoutParams2);
                    }
                    layoutParams2.njNibPNp = gMtmhHQ;
                    layoutParams2.zYD7SXW6 = !z12 && zSgXstV;
                    return gMtmhHQ;
                }
                gMtmhHQ.mPreLayoutPosition = i10;
                zSgXstV = false;
                layoutParams = gMtmhHQ.itemView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                    gMtmhHQ.itemView.setLayoutParams(layoutParams2);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                    gMtmhHQ.itemView.setLayoutParams(layoutParams2);
                } else {
                    layoutParams2 = (LayoutParams) layoutParams;
                }
                layoutParams2.njNibPNp = gMtmhHQ;
                layoutParams2.zYD7SXW6 = !z12 && zSgXstV;
                return gMtmhHQ;
            }
            gMtmhHQCreateViewHolder = null;
            z11 = false;
            if (gMtmhHQCreateViewHolder == null) {
                if (sVizei(gMtmhHQCreateViewHolder)) {
                    if (!z10) {
                        gMtmhHQCreateViewHolder.addFlags(4);
                        if (gMtmhHQCreateViewHolder.isScrap()) {
                            RecyclerView.this.removeDetachedView(gMtmhHQCreateViewHolder.itemView, false);
                            gMtmhHQCreateViewHolder.unScrap();
                        } else if (gMtmhHQCreateViewHolder.wasReturnedFromScrap()) {
                            gMtmhHQCreateViewHolder.clearReturnedFromScrapFlag();
                        }
                        egsKh(gMtmhHQCreateViewHolder);
                    }
                    gMtmhHQCreateViewHolder = null;
                } else {
                    z11 = true;
                }
            }
            if (gMtmhHQCreateViewHolder == null) {
                iUTIfLNK0 = RecyclerView.this.mAdapterHelper.uTIfLNK0(i10);
                if (iUTIfLNK0 >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iUTIfLNK0 + ").state:" + RecyclerView.this.mState.aXYSYCVY() + RecyclerView.this.exceptionLabel());
            }
            gMtmhHQ = gMtmhHQCreateViewHolder;
            z12 = z11;
            if (z12) {
                gMtmhHQ.setFlags(0, 8192);
                if (RecyclerView.this.mState.qLLw0g) {
                    int iIvfTYNl2 = VVpVRy.ivfTYNl(gMtmhHQ) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(gMtmhHQ, recyclerView3.mItemAnimator.oyaOvpOs(recyclerView3.mState, gMtmhHQ, iIvfTYNl2, gMtmhHQ.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.mState.osx7Pl0E()) {
                if (gMtmhHQ.isBound()) {
                }
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                zSgXstV = sgXstV(gMtmhHQ, RecyclerView.this.mAdapterHelper.uTIfLNK0(i10), i10, j10);
            } else {
                if (gMtmhHQ.isBound()) {
                }
                if (!RecyclerView.sDebugAssertionsEnabled) {
                }
                zSgXstV = sgXstV(gMtmhHQ, RecyclerView.this.mAdapterHelper.uTIfLNK0(i10), i10, j10);
            }
            layoutParams = gMtmhHQ.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                gMtmhHQ.itemView.setLayoutParams(layoutParams2);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                gMtmhHQ.itemView.setLayoutParams(layoutParams2);
            } else {
                layoutParams2 = (LayoutParams) layoutParams;
            }
            layoutParams2.njNibPNp = gMtmhHQ;
            layoutParams2.zYD7SXW6 = !z12 && zSgXstV;
            return gMtmhHQ;
        }

        public View yxejkub(int i10) {
            return mTWLV(i10, false);
        }

        public void z3luKc(View view) {
            GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            egsKh(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
                return;
            }
            RecyclerView.this.mItemAnimator.zPJpxWz(childViewHolderInt);
        }

        public void zDWsfFRp() {
            int size = this.eLbhX59K.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((GMtmhHQ) this.eLbhX59K.get(i10)).clearOldPosition();
            }
            int size2 = this.eszJ2B0a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((GMtmhHQ) this.eszJ2B0a.get(i11)).clearOldPosition();
            }
            ArrayList arrayList = this.aXYSYCVY;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((GMtmhHQ) this.aXYSYCVY.get(i12)).clearOldPosition();
                }
            }
        }

        public int zPJpxWz() {
            return this.eszJ2B0a.size();
        }

        public void f4bPf(AliKj1I aliKj1I) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class VVpVRy {
        public MY3jR eszJ2B0a = null;
        public ArrayList aXYSYCVY = new ArrayList();
        public long eLbhX59K = 120;
        public long zDWsfFRp = 120;
        public long ivfTYNl = 250;
        public long osx7Pl0E = 250;

        /* JADX INFO: compiled from: Obfuscated */
        public static class AAnYcst {
            public int aXYSYCVY;
            public int eLbhX59K;
            public int eszJ2B0a;
            public int zDWsfFRp;

            public AAnYcst aXYSYCVY(GMtmhHQ gMtmhHQ, int i10) {
                View view = gMtmhHQ.itemView;
                this.eszJ2B0a = view.getLeft();
                this.aXYSYCVY = view.getTop();
                this.eLbhX59K = view.getRight();
                this.zDWsfFRp = view.getBottom();
                return this;
            }

            public AAnYcst eszJ2B0a(GMtmhHQ gMtmhHQ) {
                return aXYSYCVY(gMtmhHQ, 0);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public interface MY3jR {
            void eszJ2B0a(GMtmhHQ gMtmhHQ);
        }

        public static int ivfTYNl(GMtmhHQ gMtmhHQ) {
            int i10 = gMtmhHQ.mFlags;
            int i11 = i10 & 14;
            if (gMtmhHQ.isInvalid()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int oldPosition = gMtmhHQ.getOldPosition();
                int absoluteAdapterPosition = gMtmhHQ.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i11 | EmiUtil.EMI_PLAN_REQUEST_CODE;
                }
            }
            return i11;
        }

        public abstract boolean aXYSYCVY(GMtmhHQ gMtmhHQ, GMtmhHQ gMtmhHQ2, AAnYcst aAnYcst, AAnYcst aAnYcst2);

        public void bsO5Vo(long j10) {
            this.eLbhX59K = j10;
        }

        public void c1pvtY(MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public boolean dUI84(GMtmhHQ gMtmhHQ, List list) {
            return osx7Pl0E(gMtmhHQ);
        }

        public void eImdmIyv(long j10) {
            this.ivfTYNl = j10;
        }

        public abstract boolean eLbhX59K(GMtmhHQ gMtmhHQ, AAnYcst aAnYcst, AAnYcst aAnYcst2);

        public abstract boolean eszJ2B0a(GMtmhHQ gMtmhHQ, AAnYcst aAnYcst, AAnYcst aAnYcst2);

        public void mK94T(long j10) {
            this.zDWsfFRp = j10;
        }

        public abstract boolean mTWLV();

        public abstract void n84TFkA9();

        public final void oZ7qYn(GMtmhHQ gMtmhHQ) {
            jAM6dcNA(gMtmhHQ);
            MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(gMtmhHQ);
            }
        }

        public abstract boolean osx7Pl0E(GMtmhHQ gMtmhHQ);

        public AAnYcst oyaOvpOs(IMpOqqn iMpOqqn, GMtmhHQ gMtmhHQ, int i10, List list) {
            return rJCQt16().eszJ2B0a(gMtmhHQ);
        }

        public long q1ORKN() {
            return this.eLbhX59K;
        }

        public abstract void qLLw0g();

        public AAnYcst rJCQt16() {
            return new AAnYcst();
        }

        public final void rjljd6i() {
            if (this.aXYSYCVY.size() <= 0) {
                this.aXYSYCVY.clear();
            } else {
                android.support.v4.media.MY3jR.eszJ2B0a(this.aXYSYCVY.get(0));
                throw null;
            }
        }

        public AAnYcst rtsRj(IMpOqqn iMpOqqn, GMtmhHQ gMtmhHQ) {
            return rJCQt16().eszJ2B0a(gMtmhHQ);
        }

        public void sMxPLer(long j10) {
            this.osx7Pl0E = j10;
        }

        public long uTIfLNK0() {
            return this.osx7Pl0E;
        }

        public long uYRSwDm() {
            return this.ivfTYNl;
        }

        public long yxejkub() {
            return this.zDWsfFRp;
        }

        public abstract boolean zDWsfFRp(GMtmhHQ gMtmhHQ, AAnYcst aAnYcst, AAnYcst aAnYcst2);

        public abstract void zPJpxWz(GMtmhHQ gMtmhHQ);

        public void jAM6dcNA(GMtmhHQ gMtmhHQ) {
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public void onScrollStateChanged(int i10) {
    }

    @Deprecated
    public void setRecyclerListener(XR9Xco xR9Xco) {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AXWzg4r {
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        }

        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    public void onScrolled(int i10, int i11) {
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
    }
}
