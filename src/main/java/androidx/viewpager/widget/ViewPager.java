package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private int mActivePointerId;
    androidx.viewpager.widget.MY3jR mAdapter;
    private List<GU39Hcg> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private HicDZW mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<XbU7b> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private Lx1jI mObserver;
    private int mOffscreenPageLimit;
    private HicDZW mOnPageChangeListener;
    private List<HicDZW> mOnPageChangeListeners;
    private int mPageMargin;
    private JQAVH mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final XbU7b mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<XbU7b> COMPARATOR = new MY3jR();
    private static final Interpolator sInterpolator = new AAnYcst();
    private static final Bv3FS sPositionComparator = new Bv3FS();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z10 = layoutParams.eszJ2B0a;
            if (z10 != layoutParams2.eszJ2B0a) {
                return z10 ? 1 : -1;
            }
            return layoutParams.ivfTYNl - layoutParams2.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface GU39Hcg {
        void eszJ2B0a(ViewPager viewPager, androidx.viewpager.widget.MY3jR mY3jR, androidx.viewpager.widget.MY3jR mY3jR2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface HicDZW {
        void onPageScrollStateChanged(int i10);

        void onPageScrolled(int i10, float f10, int i11);

        void onPageSelected(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface JQAVH {
        void transformPage(View view, float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements RNKsLmd {
        public final Rect njNibPNp = new Rect();

        public LNd998w() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            HTDmd hTDmdOqgjooY = B7egvu.oqgjooY(view, hTDmd);
            if (hTDmdOqgjooY.rJCQt16()) {
                return hTDmdOqgjooY;
            }
            Rect rect = this.njNibPNp;
            rect.left = hTDmdOqgjooY.qLLw0g();
            rect.top = hTDmdOqgjooY.uTIfLNK0();
            rect.right = hTDmdOqgjooY.q1ORKN();
            rect.bottom = hTDmdOqgjooY.zPJpxWz();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                HTDmd hTDmdDUI84 = B7egvu.dUI84(ViewPager.this.getChildAt(i10), hTDmdOqgjooY);
                rect.left = Math.min(hTDmdDUI84.qLLw0g(), rect.left);
                rect.top = Math.min(hTDmdDUI84.uTIfLNK0(), rect.top);
                rect.right = Math.min(hTDmdDUI84.q1ORKN(), rect.right);
                rect.bottom = Math.min(hTDmdDUI84.zPJpxWz(), rect.bottom);
            }
            return hTDmdOqgjooY.rtsRj(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends DataSetObserver {
        public Lx1jI() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.dataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(XbU7b xbU7b, XbU7b xbU7b2) {
            return xbU7b.aXYSYCVY - xbU7b2.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.populate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public ClassLoader gmzPK;
        public int njNibPNp;
        public Parcelable vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements Parcelable.ClassLoaderCreator {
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.njNibPNp + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
            parcel.writeParcelable(this.vo5p9AUA, i10);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readParcelable(classLoader);
            this.gmzPK = classLoader;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends androidx.core.view.MY3jR {
        public W7Cnq5() {
        }

        public final boolean eLbhX59K() {
            androidx.viewpager.widget.MY3jR mY3jR = ViewPager.this.mAdapter;
            return mY3jR != null && mY3jR.getCount() > 1;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.MY3jR mY3jR;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(eLbhX59K());
            if (accessibilityEvent.getEventType() != 4096 || (mY3jR = ViewPager.this.mAdapter) == null) {
                return;
            }
            accessibilityEvent.setItemCount(mY3jR.getCount());
            accessibilityEvent.setFromIndex(ViewPager.this.mCurItem);
            accessibilityEvent.setToIndex(ViewPager.this.mCurItem);
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            lksRT6.cNOKsX(ViewPager.class.getName());
            lksRT6.ixFdeR(eLbhX59K());
            if (ViewPager.this.canScrollHorizontally(1)) {
                lksRT6.eszJ2B0a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                lksRT6.eszJ2B0a(8192);
            }
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            if (i10 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.mCurItem + 1);
                return true;
            }
            if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.mCurItem - 1);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public int aXYSYCVY;
        public boolean eLbhX59K;
        public Object eszJ2B0a;
        public float ivfTYNl;
        public float zDWsfFRp;
    }

    public ViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new XbU7b();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RFQ3AA8();
        this.mScrollState = 0;
        initViewPager();
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void osx7Pl0E(int i10) {
        HicDZW hicDZW = this.mOnPageChangeListener;
        if (hicDZW != null) {
            hicDZW.onPageScrollStateChanged(i10);
        }
        List<HicDZW> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                HicDZW hicDZW2 = this.mOnPageChangeListeners.get(i11);
                if (hicDZW2 != null) {
                    hicDZW2.onPageScrollStateChanged(i10);
                }
            }
        }
        HicDZW hicDZW3 = this.mInternalPageChangeListener;
        if (hicDZW3 != null) {
            hicDZW3.onPageScrollStateChanged(i10);
        }
    }

    public static boolean qLLw0g(View view) {
        return view.getClass().getAnnotation(N1vNRFSd.class) != null;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.mScrollingCacheEnabled != z10) {
            this.mScrollingCacheEnabled = z10;
        }
    }

    private void uTIfLNK0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i10);
            this.mActivePointerId = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final void aXYSYCVY(boolean z10) {
        boolean z11 = this.mScrollState == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        uYRSwDm(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i10 = 0; i10 < this.mItems.size(); i10++) {
            XbU7b xbU7b = this.mItems.get(i10);
            if (xbU7b.eLbhX59K) {
                xbU7b.eLbhX59K = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                B7egvu.oFBLnx7(this, this.mEndScrollRunnable);
            } else {
                this.mEndScrollRunnable.run();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        XbU7b xbU7bInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (xbU7bInfoForChild = infoForChild(childAt)) != null && xbU7bInfoForChild.aXYSYCVY == this.mCurItem) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public XbU7b addNewItem(int i10, int i11) {
        XbU7b xbU7b = new XbU7b();
        xbU7b.aXYSYCVY = i10;
        xbU7b.eszJ2B0a = this.mAdapter.instantiateItem((ViewGroup) this, i10);
        xbU7b.zDWsfFRp = this.mAdapter.getPageWidth(i10);
        if (i11 < 0 || i11 >= this.mItems.size()) {
            this.mItems.add(xbU7b);
            return xbU7b;
        }
        this.mItems.add(i11, xbU7b);
        return xbU7b;
    }

    public void addOnAdapterChangeListener(GU39Hcg gU39Hcg) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(gU39Hcg);
    }

    public void addOnPageChangeListener(HicDZW hicDZW) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(hicDZW);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        XbU7b xbU7bInfoForChild;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (xbU7bInfoForChild = infoForChild(childAt)) != null && xbU7bInfoForChild.aXYSYCVY == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zQLLw0g = layoutParams2.eszJ2B0a | qLLw0g(view);
        layoutParams2.eszJ2B0a = zQLLw0g;
        if (!this.mInLayout) {
            super.addView(view, i10, layoutParams);
        } else {
            if (zQLLw0g) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.zDWsfFRp = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    public boolean arrowScroll(int i10) {
        boolean zPageLeft;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i10 == 17 || i10 == 1) {
                zPageLeft = pageLeft();
            } else if (i10 == 66 || i10 == 2) {
                zPageLeft = pageRight();
            } else {
                zPageLeft = false;
            }
        } else if (i10 == 17) {
            zPageLeft = (viewFindFocus == null || rjljd6i(this.mTempRect, viewFindNextFocus).left < rjljd6i(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageLeft();
        } else if (i10 == 66) {
            zPageLeft = (viewFindFocus == null || rjljd6i(this.mTempRect, viewFindNextFocus).left > rjljd6i(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageRight();
        } else {
            zPageLeft = false;
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zPageLeft;
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.mFakeDragBeginTime = jUptimeMillis;
        return true;
    }

    public boolean canScroll(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && canScroll(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.mFirstOffset));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<HicDZW> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            aXYSYCVY(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!uYRSwDm(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        B7egvu.zlPyDfl(this);
    }

    public final void dUI84(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).setLayerType(z10 ? this.mPageTransformerLayerType : 0, null);
        }
    }

    public void dataSetChanged() {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z10 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < this.mItems.size()) {
            XbU7b xbU7b = this.mItems.get(i10);
            int itemPosition = this.mAdapter.getItemPosition(xbU7b.eszJ2B0a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i10);
                    i10--;
                    if (!z11) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z11 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, xbU7b.aXYSYCVY, xbU7b.eszJ2B0a);
                    int i11 = this.mCurItem;
                    if (i11 == xbU7b.aXYSYCVY) {
                        iMax = Math.max(0, Math.min(i11, count - 1));
                    }
                } else {
                    int i12 = xbU7b.aXYSYCVY;
                    if (i12 != itemPosition) {
                        if (i12 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        xbU7b.aXYSYCVY = itemPosition;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i13).getLayoutParams();
                if (!layoutParams.eszJ2B0a) {
                    layoutParams.eLbhX59K = 0.0f;
                }
            }
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        XbU7b xbU7bInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (xbU7bInfoForChild = infoForChild(childAt)) != null && xbU7bInfoForChild.aXYSYCVY == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.MY3jR mY3jR;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (mY3jR = this.mAdapter) != null && mY3jR.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                zDraw = this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                zDraw |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (zDraw) {
            B7egvu.zlPyDfl(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final int eLbhX59K(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.mFlingDistance || Math.abs(i11) <= this.mMinimumVelocity) {
            i10 += (int) (f10 + (i10 >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.mItems.size() <= 0) {
            return i10;
        }
        XbU7b xbU7b = this.mItems.get(0);
        ArrayList<XbU7b> arrayList = this.mItems;
        return Math.max(xbU7b.aXYSYCVY, Math.min(i10, arrayList.get(arrayList.size() - 1).aXYSYCVY));
    }

    public void endFakeDrag() {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter != null) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            XbU7b xbU7bZPJpxWz = zPJpxWz();
            setCurrentItemInternal(eLbhX59K(xbU7bZPJpxWz.aXYSYCVY, ((scrollX / clientWidth) - xbU7bZPJpxWz.ivfTYNl) / xbU7bZPJpxWz.zDWsfFRp, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        oZ7qYn();
        this.mFakeDragging = false;
    }

    public final void eszJ2B0a(XbU7b xbU7b, int i10, XbU7b xbU7b2) {
        int i11;
        int i12;
        XbU7b xbU7b3;
        XbU7b xbU7b4;
        int count = this.mAdapter.getCount();
        int clientWidth = getClientWidth();
        float f10 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        if (xbU7b2 != null) {
            int i13 = xbU7b2.aXYSYCVY;
            int i14 = xbU7b.aXYSYCVY;
            if (i13 < i14) {
                float pageWidth = xbU7b2.ivfTYNl + xbU7b2.zDWsfFRp + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= xbU7b.aXYSYCVY && i16 < this.mItems.size()) {
                    XbU7b xbU7b5 = this.mItems.get(i16);
                    while (true) {
                        xbU7b4 = xbU7b5;
                        if (i15 <= xbU7b4.aXYSYCVY || i16 >= this.mItems.size() - 1) {
                            break;
                        }
                        i16++;
                        xbU7b5 = this.mItems.get(i16);
                    }
                    while (i15 < xbU7b4.aXYSYCVY) {
                        pageWidth += this.mAdapter.getPageWidth(i15) + f10;
                        i15++;
                    }
                    xbU7b4.ivfTYNl = pageWidth;
                    pageWidth += xbU7b4.zDWsfFRp + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.mItems.size() - 1;
                float pageWidth2 = xbU7b2.ivfTYNl;
                while (true) {
                    i13--;
                    if (i13 < xbU7b.aXYSYCVY || size < 0) {
                        break;
                    }
                    XbU7b xbU7b6 = this.mItems.get(size);
                    while (true) {
                        xbU7b3 = xbU7b6;
                        if (i13 >= xbU7b3.aXYSYCVY || size <= 0) {
                            break;
                        }
                        size--;
                        xbU7b6 = this.mItems.get(size);
                    }
                    while (i13 > xbU7b3.aXYSYCVY) {
                        pageWidth2 -= this.mAdapter.getPageWidth(i13) + f10;
                        i13--;
                    }
                    pageWidth2 -= xbU7b3.zDWsfFRp + f10;
                    xbU7b3.ivfTYNl = pageWidth2;
                }
            }
        }
        int size2 = this.mItems.size();
        float pageWidth3 = xbU7b.ivfTYNl;
        int i17 = xbU7b.aXYSYCVY;
        int i18 = i17 - 1;
        this.mFirstOffset = i17 == 0 ? pageWidth3 : -3.4028235E38f;
        int i19 = count - 1;
        this.mLastOffset = i17 == i19 ? (xbU7b.zDWsfFRp + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            XbU7b xbU7b7 = this.mItems.get(i20);
            while (true) {
                i12 = xbU7b7.aXYSYCVY;
                if (i18 <= i12) {
                    break;
                }
                pageWidth3 -= this.mAdapter.getPageWidth(i18) + f10;
                i18--;
            }
            pageWidth3 -= xbU7b7.zDWsfFRp + f10;
            xbU7b7.ivfTYNl = pageWidth3;
            if (i12 == 0) {
                this.mFirstOffset = pageWidth3;
            }
            i20--;
            i18--;
        }
        float pageWidth4 = xbU7b.ivfTYNl + xbU7b.zDWsfFRp + f10;
        int i21 = xbU7b.aXYSYCVY + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            XbU7b xbU7b8 = this.mItems.get(i22);
            while (true) {
                i11 = xbU7b8.aXYSYCVY;
                if (i21 >= i11) {
                    break;
                }
                pageWidth4 += this.mAdapter.getPageWidth(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.mLastOffset = (xbU7b8.zDWsfFRp + pageWidth4) - 1.0f;
            }
            xbU7b8.ivfTYNl = pageWidth4;
            pageWidth4 += xbU7b8.zDWsfFRp + f10;
            i22++;
            i21++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return arrowScroll(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return arrowScroll(1);
        }
        return false;
    }

    public void fakeDragBy(float f10) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter == null) {
            return;
        }
        this.mLastMotionX += f10;
        float scrollX = getScrollX() - f10;
        float clientWidth = getClientWidth();
        float f11 = this.mFirstOffset * clientWidth;
        float f12 = this.mLastOffset * clientWidth;
        XbU7b xbU7b = this.mItems.get(0);
        ArrayList<XbU7b> arrayList = this.mItems;
        XbU7b xbU7b2 = arrayList.get(arrayList.size() - 1);
        if (xbU7b.aXYSYCVY != 0) {
            f11 = xbU7b.ivfTYNl * clientWidth;
        }
        if (xbU7b2.aXYSYCVY != this.mAdapter.getCount() - 1) {
            f12 = xbU7b2.ivfTYNl * clientWidth;
        }
        if (scrollX < f11) {
            scrollX = f11;
        } else if (scrollX > f12) {
            scrollX = f12;
        }
        int i10 = (int) scrollX;
        this.mLastMotionX += scrollX - i10;
        scrollTo(i10, getScrollY());
        uYRSwDm(i10);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.MY3jR getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        if (this.mDrawingOrder == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((LayoutParams) this.mDrawingOrderedChildren.get(i11).getLayoutParams()).osx7Pl0E;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public XbU7b infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public XbU7b infoForChild(View view) {
        for (int i10 = 0; i10 < this.mItems.size(); i10++) {
            XbU7b xbU7b = this.mItems.get(i10);
            if (this.mAdapter.isViewFromObject(view, xbU7b.eszJ2B0a)) {
                return xbU7b;
            }
        }
        return null;
    }

    public XbU7b infoForPosition(int i10) {
        for (int i11 = 0; i11 < this.mItems.size(); i11++) {
            XbU7b xbU7b = this.mItems.get(i11);
            if (xbU7b.aXYSYCVY == i10) {
                return xbU7b;
            }
        }
        return null;
    }

    public void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f10);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f10);
        this.mCloseEnough = (int) (2.0f * f10);
        this.mDefaultGutterSize = (int) (f10 * 16.0f);
        B7egvu.iQPti(this, new W7Cnq5());
        if (B7egvu.c1pvtY(this) == 0) {
            B7egvu.aB0u11(this, 1);
        }
        B7egvu.oG3PNj(this, new LNd998w());
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    public final void ivfTYNl(int i10) {
        HicDZW hicDZW = this.mOnPageChangeListener;
        if (hicDZW != null) {
            hicDZW.onPageSelected(i10);
        }
        List<HicDZW> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                HicDZW hicDZW2 = this.mOnPageChangeListeners.get(i11);
                if (hicDZW2 != null) {
                    hicDZW2.onPageSelected(i10);
                }
            }
        }
        HicDZW hicDZW3 = this.mInternalPageChangeListener;
        if (hicDZW3 != null) {
            hicDZW3.onPageSelected(i10);
        }
    }

    public final void jAM6dcNA(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public final void mTWLV(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        XbU7b xbU7bInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((xbU7bInfoForPosition != null ? Math.min(xbU7bInfoForPosition.ivfTYNl, this.mLastOffset) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            aXYSYCVY(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public final void n84TFkA9() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.mDrawingOrderedChildren.add(getChildAt(i10));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    public final void oZ7qYn() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.mPageMargin / f11;
        int i11 = 0;
        XbU7b xbU7b = this.mItems.get(0);
        float f13 = xbU7b.ivfTYNl;
        int size = this.mItems.size();
        int i12 = xbU7b.aXYSYCVY;
        int i13 = this.mItems.get(size - 1).aXYSYCVY;
        while (i12 < i13) {
            while (true) {
                i10 = xbU7b.aXYSYCVY;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                xbU7b = this.mItems.get(i11);
            }
            if (i12 == i10) {
                float f14 = xbU7b.ivfTYNl;
                float f15 = xbU7b.zDWsfFRp;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i12);
                f10 = (f13 + pageWidth) * f11;
                f13 += pageWidth + f12;
            }
            if (this.mPageMargin + f10 > scrollX) {
                this.mMarginDrawable.setBounds(Math.round(f10), this.mTopPageBounds, Math.round(this.mPageMargin + f10), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            }
            if (f10 > scrollX + width) {
                return;
            }
            i12++;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            rtsRj();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.mInitialMotionX = x10;
            this.mLastMotionX = x10;
            float y10 = motionEvent.getY();
            this.mInitialMotionY = y10;
            this.mLastMotionY = y10;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                aXYSYCVY(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                jAM6dcNA(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.mActivePointerId;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.mLastMotionX;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.mInitialMotionY);
                if (f10 != 0.0f && !q1ORKN(this.mLastMotionX, f10) && canScroll(this, false, (int) f10, (int) x11, (int) y11)) {
                    this.mLastMotionX = x11;
                    this.mLastMotionY = y11;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i11 = this.mTouchSlop;
                if (fAbs > i11 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    jAM6dcNA(true);
                    setScrollState(1);
                    float f11 = this.mInitialMotionX;
                    float f12 = this.mTouchSlop;
                    this.mLastMotionX = f10 > 0.0f ? f11 + f12 : f11 - f12;
                    this.mLastMotionY = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i11) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && yxejkub(x11)) {
                    B7egvu.zlPyDfl(this);
                }
            }
        } else if (action == 6) {
            uTIfLNK0(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        XbU7b xbU7bInfoForChild;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.eszJ2B0a) {
                    int i18 = layoutParams.aXYSYCVY;
                    int i19 = i18 & 7;
                    int i20 = i18 & 112;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 != 16) {
                            if (i20 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, paddingTop + childAt.getMeasuredHeight());
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i23 = paddingLeft + scrollX;
                        childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i24 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i24;
                    if (i20 != 16) {
                        if (i20 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i20 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i26 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i26;
                    int i27 = paddingLeft + scrollX;
                    childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, paddingTop + childAt.getMeasuredHeight());
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i28 = (i14 - paddingLeft) - paddingRight;
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.eszJ2B0a && (xbU7bInfoForChild = infoForChild(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (xbU7bInfoForChild.ivfTYNl * f10)) + paddingLeft;
                    if (layoutParams2.zDWsfFRp) {
                        layoutParams2.zDWsfFRp = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * layoutParams2.eLbhX59K), 1073741824), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.mTopPageBounds = paddingTop;
        this.mBottomPageBounds = i15 - paddingBottom;
        this.mDecorChildCount = i16;
        if (this.mFirstLayout) {
            z11 = false;
            oyaOvpOs(this.mCurItem, false, 0, false);
        } else {
            z11 = false;
        }
        this.mFirstLayout = z11;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.eszJ2B0a) {
                int i15 = layoutParams2.aXYSYCVY;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                boolean z11 = i17 == 48 || i17 == 80;
                if (i16 != 3 && i16 != 5) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.eszJ2B0a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.eLbhX59K), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public void onPageScrolled(int i10, float f10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.mDecorChildCount > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.eszJ2B0a) {
                    int i13 = layoutParams.aXYSYCVY & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        zDWsfFRp(i10, f10, i11);
        if (this.mPageTransformer != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!((LayoutParams) childAt2.getLayoutParams()).eszJ2B0a) {
                    this.mPageTransformer.transformPage(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        XbU7b xbU7bInfoForChild;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (xbU7bInfoForChild = infoForChild(childAt)) != null && xbU7bInfoForChild.aXYSYCVY == this.mCurItem && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        androidx.viewpager.widget.MY3jR mY3jR = this.mAdapter;
        if (mY3jR != null) {
            mY3jR.restoreState(savedState.vo5p9AUA, savedState.gmzPK);
            setCurrentItemInternal(savedState.njNibPNp, false, true);
        } else {
            this.mRestoredCurItem = savedState.njNibPNp;
            this.mRestoredAdapterState = savedState.vo5p9AUA;
            this.mRestoredClassLoader = savedState.gmzPK;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.mCurItem;
        androidx.viewpager.widget.MY3jR mY3jR = this.mAdapter;
        if (mY3jR != null) {
            savedState.vo5p9AUA = mY3jR.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.mPageMargin;
            mTWLV(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.MY3jR mY3jR;
        if (this.mFakeDragging) {
            return true;
        }
        boolean zRtsRj = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (mY3jR = this.mAdapter) == null || mY3jR.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            float x10 = motionEvent.getX();
            this.mInitialMotionX = x10;
            this.mLastMotionX = x10;
            float y10 = motionEvent.getY();
            this.mInitialMotionY = y10;
            this.mLastMotionY = y10;
            this.mActivePointerId = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.mLastMotionX = motionEvent.getX(actionIndex);
                        this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        uTIfLNK0(motionEvent);
                        this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                    }
                } else if (this.mIsBeingDragged) {
                    oyaOvpOs(this.mCurItem, true, 0, false);
                    zRtsRj = rtsRj();
                }
            } else if (!this.mIsBeingDragged) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    zRtsRj = rtsRj();
                } else {
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x11 - this.mLastMotionX);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y11 - this.mLastMotionY);
                    if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                        this.mIsBeingDragged = true;
                        jAM6dcNA(true);
                        float f10 = this.mInitialMotionX;
                        this.mLastMotionX = x11 - f10 > 0.0f ? f10 + this.mTouchSlop : f10 - this.mTouchSlop;
                        this.mLastMotionY = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.mIsBeingDragged) {
                        zRtsRj = yxejkub(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                    }
                }
            } else if (this.mIsBeingDragged) {
                zRtsRj = yxejkub(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
            }
        } else if (this.mIsBeingDragged) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            XbU7b xbU7bZPJpxWz = zPJpxWz();
            float f11 = clientWidth;
            setCurrentItemInternal(eLbhX59K(xbU7bZPJpxWz.aXYSYCVY, ((scrollX / f11) - xbU7bZPJpxWz.ivfTYNl) / (xbU7bZPJpxWz.zDWsfFRp + (this.mPageMargin / f11)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
            zRtsRj = rtsRj();
        }
        if (zRtsRj) {
            B7egvu.zlPyDfl(this);
        }
        return true;
    }

    public final void oyaOvpOs(int i10, boolean z10, int i11, boolean z11) {
        XbU7b xbU7bInfoForPosition = infoForPosition(i10);
        int clientWidth = xbU7bInfoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(xbU7bInfoForPosition.ivfTYNl, this.mLastOffset))) : 0;
        if (z10) {
            smoothScrollTo(clientWidth, 0, i11);
            if (z11) {
                ivfTYNl(i10);
                return;
            }
            return;
        }
        if (z11) {
            ivfTYNl(i10);
        }
        aXYSYCVY(false);
        scrollTo(clientWidth, 0);
        uYRSwDm(clientWidth);
    }

    public boolean pageLeft() {
        int i10 = this.mCurItem;
        if (i10 <= 0) {
            return false;
        }
        setCurrentItem(i10 - 1, true);
        return true;
    }

    public boolean pageRight() {
        androidx.viewpager.widget.MY3jR mY3jR = this.mAdapter;
        if (mY3jR == null || this.mCurItem >= mY3jR.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    public void populate() {
        populate(this.mCurItem);
    }

    public final boolean q1ORKN(float f10, float f11) {
        if (f10 >= this.mGutterSize || f11 <= 0.0f) {
            return f10 > ((float) (getWidth() - this.mGutterSize)) && f11 < 0.0f;
        }
        return true;
    }

    public final void rJCQt16() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i10).getLayoutParams()).eszJ2B0a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    public void removeOnAdapterChangeListener(GU39Hcg gU39Hcg) {
        List<GU39Hcg> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(gU39Hcg);
        }
    }

    public void removeOnPageChangeListener(HicDZW hicDZW) {
        List<HicDZW> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(hicDZW);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final Rect rjljd6i(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final boolean rtsRj() {
        this.mActivePointerId = -1;
        oZ7qYn();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    public void setAdapter(androidx.viewpager.widget.MY3jR mY3jR) {
        androidx.viewpager.widget.MY3jR mY3jR2 = this.mAdapter;
        if (mY3jR2 != null) {
            mY3jR2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i10 = 0; i10 < this.mItems.size(); i10++) {
                XbU7b xbU7b = this.mItems.get(i10);
                this.mAdapter.destroyItem((ViewGroup) this, xbU7b.aXYSYCVY, xbU7b.eszJ2B0a);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            rJCQt16();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.MY3jR mY3jR3 = this.mAdapter;
        this.mAdapter = mY3jR;
        this.mExpectedAdapterCount = 0;
        if (mY3jR != null) {
            if (this.mObserver == null) {
                this.mObserver = new Lx1jI();
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z10 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z10) {
                requestLayout();
            } else {
                populate();
            }
        }
        List<GU39Hcg> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.mAdapterChangeListeners.get(i11).eszJ2B0a(this, mY3jR3, mY3jR);
        }
    }

    public void setCurrentItem(int i10) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i10, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i10, boolean z10, boolean z11) {
        setCurrentItemInternal(i10, z10, z11, 0);
    }

    public HicDZW setInternalPageChangeListener(HicDZW hicDZW) {
        HicDZW hicDZW2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = hicDZW;
        return hicDZW2;
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i10;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(HicDZW hicDZW) {
        this.mOnPageChangeListener = hicDZW;
    }

    public void setPageMargin(int i10) {
        int i11 = this.mPageMargin;
        this.mPageMargin = i10;
        int width = getWidth();
        mTWLV(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z10, JQAVH jqavh) {
        setPageTransformer(z10, jqavh, 2);
    }

    public void setScrollState(int i10) {
        if (this.mScrollState == i10) {
            return;
        }
        this.mScrollState = i10;
        if (this.mPageTransformer != null) {
            dUI84(i10 != 0);
        }
        osx7Pl0E(i10);
    }

    public void smoothScrollTo(int i10, int i11) {
        smoothScrollTo(i10, i11, 0);
    }

    public final boolean uYRSwDm(int i10) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        XbU7b xbU7bZPJpxWz = zPJpxWz();
        int clientWidth = getClientWidth();
        int i11 = this.mPageMargin;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = xbU7bZPJpxWz.aXYSYCVY;
        float f11 = ((i10 / f10) - xbU7bZPJpxWz.ivfTYNl) / (xbU7bZPJpxWz.zDWsfFRp + (i11 / f10));
        this.mCalledSuper = false;
        onPageScrolled(i13, f11, (int) (i12 * f11));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    public final boolean yxejkub(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.mLastMotionX - f10;
        this.mLastMotionX = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.mFirstOffset * clientWidth;
        float f13 = this.mLastOffset * clientWidth;
        boolean z12 = false;
        XbU7b xbU7b = this.mItems.get(0);
        ArrayList<XbU7b> arrayList = this.mItems;
        XbU7b xbU7b2 = arrayList.get(arrayList.size() - 1);
        if (xbU7b.aXYSYCVY != 0) {
            f12 = xbU7b.ivfTYNl * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (xbU7b2.aXYSYCVY != this.mAdapter.getCount() - 1) {
            f13 = xbU7b2.ivfTYNl * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.mLeftEdge.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.mRightEdge.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.mLastMotionX += scrollX - i10;
        scrollTo(i10, getScrollY());
        uYRSwDm(i10);
        return z12;
    }

    public final void zDWsfFRp(int i10, float f10, int i11) {
        HicDZW hicDZW = this.mOnPageChangeListener;
        if (hicDZW != null) {
            hicDZW.onPageScrolled(i10, f10, i11);
        }
        List<HicDZW> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                HicDZW hicDZW2 = this.mOnPageChangeListeners.get(i12);
                if (hicDZW2 != null) {
                    hicDZW2.onPageScrolled(i10, f10, i11);
                }
            }
        }
        HicDZW hicDZW3 = this.mInternalPageChangeListener;
        if (hicDZW3 != null) {
            hicDZW3.onPageScrolled(i10, f10, i11);
        }
    }

    public final XbU7b zPJpxWz() {
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        XbU7b xbU7b = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (i11 < this.mItems.size()) {
            XbU7b xbU7b2 = this.mItems.get(i11);
            if (!z10 && xbU7b2.aXYSYCVY != (i10 = i12 + 1)) {
                xbU7b2 = this.mTempItem;
                xbU7b2.ivfTYNl = f10 + f12 + f11;
                xbU7b2.aXYSYCVY = i10;
                xbU7b2.zDWsfFRp = this.mAdapter.getPageWidth(i10);
                i11--;
            }
            XbU7b xbU7b3 = xbU7b2;
            f10 = xbU7b3.ivfTYNl;
            float f13 = xbU7b3.zDWsfFRp + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f13 || i11 == this.mItems.size() - 1) {
                return xbU7b3;
            }
            int i13 = xbU7b3.aXYSYCVY;
            float f14 = xbU7b3.zDWsfFRp;
            i11++;
            i12 = i13;
            f12 = f14;
            xbU7b = xbU7b3;
            z10 = false;
        }
        return xbU7b;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        public int aXYSYCVY;
        public float eLbhX59K;
        public boolean eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public boolean zDWsfFRp;

        public LayoutParams() {
            super(-1, -1);
            this.eLbhX59K = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eLbhX59K = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.aXYSYCVY = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    public void populate(int i10) {
        XbU7b xbU7bInfoForPosition;
        String hexString;
        XbU7b xbU7bAddNewItem;
        XbU7b xbU7bInfoForChild;
        XbU7b xbU7b;
        int i11 = this.mCurItem;
        if (i11 != i10) {
            xbU7bInfoForPosition = infoForPosition(i11);
            this.mCurItem = i10;
        } else {
            xbU7bInfoForPosition = null;
        }
        if (this.mAdapter == null) {
            n84TFkA9();
            return;
        }
        if (this.mPopulatePending) {
            n84TFkA9();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.mAdapter.startUpdate((ViewGroup) this);
        int i12 = this.mOffscreenPageLimit;
        int iMax = Math.max(0, this.mCurItem - i12);
        int count = this.mAdapter.getCount();
        int iMin = Math.min(count - 1, this.mCurItem + i12);
        if (count != this.mExpectedAdapterCount) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.mExpectedAdapterCount + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.mAdapter.getClass());
        }
        int i13 = 0;
        while (true) {
            if (i13 < this.mItems.size()) {
                xbU7bAddNewItem = this.mItems.get(i13);
                int i14 = xbU7bAddNewItem.aXYSYCVY;
                int i15 = this.mCurItem;
                if (i14 >= i15) {
                    if (i14 != i15) {
                        break;
                    } else {
                        break;
                    }
                }
                i13++;
            }
            xbU7bAddNewItem = null;
            break;
        }
        if (xbU7bAddNewItem == null && count > 0) {
            xbU7bAddNewItem = addNewItem(this.mCurItem, i13);
        }
        if (xbU7bAddNewItem != null) {
            int i16 = i13 - 1;
            XbU7b xbU7b2 = i16 >= 0 ? this.mItems.get(i16) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - xbU7bAddNewItem.zDWsfFRp) + (getPaddingLeft() / clientWidth);
            float f10 = 0.0f;
            for (int i17 = this.mCurItem - 1; i17 >= 0; i17--) {
                if (f10 < paddingLeft || i17 >= iMax) {
                    if (xbU7b2 == null || i17 != xbU7b2.aXYSYCVY) {
                        f10 += addNewItem(i17, i16 + 1).zDWsfFRp;
                        i13++;
                        if (i16 >= 0) {
                            xbU7b = this.mItems.get(i16);
                        } else {
                            xbU7b = null;
                        }
                    } else {
                        f10 += xbU7b2.zDWsfFRp;
                        i16--;
                        if (i16 >= 0) {
                            xbU7b = this.mItems.get(i16);
                        } else {
                            xbU7b = null;
                        }
                    }
                    xbU7b2 = xbU7b;
                } else {
                    if (xbU7b2 == null) {
                        break;
                    }
                    if (i17 == xbU7b2.aXYSYCVY && !xbU7b2.eLbhX59K) {
                        this.mItems.remove(i16);
                        this.mAdapter.destroyItem((ViewGroup) this, i17, xbU7b2.eszJ2B0a);
                        i16--;
                        i13--;
                        if (i16 >= 0) {
                            xbU7b = this.mItems.get(i16);
                        } else {
                            xbU7b = null;
                        }
                        xbU7b2 = xbU7b;
                    }
                }
            }
            float f11 = xbU7bAddNewItem.zDWsfFRp;
            int i18 = i13 + 1;
            if (f11 < 2.0f) {
                XbU7b xbU7b3 = i18 < this.mItems.size() ? this.mItems.get(i18) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i19 = this.mCurItem;
                while (true) {
                    i19++;
                    if (i19 >= count) {
                        break;
                    }
                    if (f11 >= paddingRight && i19 > iMin) {
                        if (xbU7b3 == null) {
                            break;
                        }
                        if (i19 == xbU7b3.aXYSYCVY && !xbU7b3.eLbhX59K) {
                            this.mItems.remove(i18);
                            this.mAdapter.destroyItem((ViewGroup) this, i19, xbU7b3.eszJ2B0a);
                            if (i18 < this.mItems.size()) {
                                xbU7b3 = this.mItems.get(i18);
                            }
                        }
                    } else if (xbU7b3 == null || i19 != xbU7b3.aXYSYCVY) {
                        XbU7b xbU7bAddNewItem2 = addNewItem(i19, i18);
                        i18++;
                        f11 += xbU7bAddNewItem2.zDWsfFRp;
                        xbU7b3 = i18 < this.mItems.size() ? this.mItems.get(i18) : null;
                    } else {
                        f11 += xbU7b3.zDWsfFRp;
                        i18++;
                        if (i18 < this.mItems.size()) {
                            xbU7b3 = this.mItems.get(i18);
                        }
                    }
                }
            }
            eszJ2B0a(xbU7bAddNewItem, i13, xbU7bInfoForPosition);
            this.mAdapter.setPrimaryItem((ViewGroup) this, this.mCurItem, xbU7bAddNewItem.eszJ2B0a);
        }
        this.mAdapter.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.osx7Pl0E = i20;
            if (!layoutParams.eszJ2B0a && layoutParams.eLbhX59K == 0.0f && (xbU7bInfoForChild = infoForChild(childAt)) != null) {
                layoutParams.eLbhX59K = xbU7bInfoForChild.zDWsfFRp;
                layoutParams.ivfTYNl = xbU7bInfoForChild.aXYSYCVY;
            }
        }
        n84TFkA9();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            XbU7b xbU7bInfoForAnyChild = viewFindFocus != null ? infoForAnyChild(viewFindFocus) : null;
            if (xbU7bInfoForAnyChild == null || xbU7bInfoForAnyChild.aXYSYCVY != this.mCurItem) {
                for (int i21 = 0; i21 < getChildCount(); i21++) {
                    View childAt2 = getChildAt(i21);
                    XbU7b xbU7bInfoForChild2 = infoForChild(childAt2);
                    if (xbU7bInfoForChild2 != null && xbU7bInfoForChild2.aXYSYCVY == this.mCurItem && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void setCurrentItemInternal(int i10, boolean z10, boolean z11, int i11) {
        androidx.viewpager.widget.MY3jR mY3jR = this.mAdapter;
        if (mY3jR == null || mY3jR.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z11 && this.mCurItem == i10 && this.mItems.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.mAdapter.getCount()) {
            i10 = this.mAdapter.getCount() - 1;
        }
        int i12 = this.mOffscreenPageLimit;
        int i13 = this.mCurItem;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < this.mItems.size(); i14++) {
                this.mItems.get(i14).eLbhX59K = true;
            }
        }
        boolean z12 = this.mCurItem != i10;
        if (!this.mFirstLayout) {
            populate(i10);
            oyaOvpOs(i10, z10, i11, z12);
        } else {
            this.mCurItem = i10;
            if (z12) {
                ivfTYNl(i10);
            }
            requestLayout();
        }
    }

    public void setPageTransformer(boolean z10, JQAVH jqavh, int i10) {
        boolean z11 = jqavh != null;
        boolean z12 = z11 != (this.mPageTransformer != null);
        this.mPageTransformer = jqavh;
        setChildrenDrawingOrderEnabled(z11);
        if (z11) {
            this.mDrawingOrder = z10 ? 2 : 1;
            this.mPageTransformerLayerType = i10;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z12) {
            populate();
        }
    }

    public void smoothScrollTo(int i10, int i11, int i12) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            aXYSYCVY(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float fDistanceInfluenceForSnapDuration = f11 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int iAbs2 = Math.abs(i12);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i14) / ((f10 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i13, scrollY, i14, i15, iMin);
        B7egvu.zlPyDfl(this);
    }

    public void setCurrentItem(int i10, boolean z10) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i10, z10, false);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new XbU7b();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RFQ3AA8();
        this.mScrollState = 0;
        initViewPager();
    }
}
