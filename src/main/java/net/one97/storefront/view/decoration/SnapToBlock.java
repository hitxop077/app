package net.one97.storefront.view.decoration;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.JmXmcSi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RkdvoZ;
import androidx.recyclerview.widget.U080F;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 <2\u00020\u0001:\u0003=><B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0007\u001a\u00020\nH\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010*R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010*R\u0018\u00100\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010*R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010:\u001a\b\u0018\u000109R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lnet/one97/storefront/view/decoration/SnapToBlock;", "Landroidx/recyclerview/widget/RkdvoZ;", "", "mMaxFlingBlocks", "<init>", "(I)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "calcTargetPosition", "(Landroidx/recyclerview/widget/LinearLayoutManager;)I", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "", "initItemDimensionIfNeeded", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)V", "getSpanCount", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)I", "trialPosition", "roundDownToBlockSize", "(I)I", "roundUpToBlockSize", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "attachToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/View;", "targetView", "", "calculateDistanceToFinalSnap", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroid/view/View;)[I", "velocityX", "velocityY", "findTargetSnapPosition", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;II)I", "findSnapView", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)Landroid/view/View;", "Landroidx/recyclerview/widget/U080F;", "createScroller", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)Landroidx/recyclerview/widget/U080F;", "Lnet/one97/storefront/view/decoration/SnapToBlock$SnapBlockCallback;", "callback", "setSnapBlockCallback", "(Lnet/one97/storefront/view/decoration/SnapToBlock$SnapBlockCallback;)V", "I", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mBlocksize", "mMaxPositionsToMove", "mItemDimension", "mSnapBlockCallback", "Lnet/one97/storefront/view/decoration/SnapToBlock$SnapBlockCallback;", "mPriorFirstPosition", "Landroid/widget/Scroller;", "mScroller", "Landroid/widget/Scroller;", "Landroidx/recyclerview/widget/JmXmcSi;", "mOrientationHelper", "Landroidx/recyclerview/widget/JmXmcSi;", "Lnet/one97/storefront/view/decoration/SnapToBlock$LayoutDirectionHelper;", "mLayoutDirectionHelper", "Lnet/one97/storefront/view/decoration/SnapToBlock$LayoutDirectionHelper;", "Companion", "LayoutDirectionHelper", "SnapBlockCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnapToBlock extends RkdvoZ {
    private static final float MILLISECONDS_PER_INCH = 100.0f;
    private static final String TAG = "SnapToBlock";
    private int mBlocksize;
    private int mItemDimension;
    private LayoutDirectionHelper mLayoutDirectionHelper;
    private final int mMaxFlingBlocks;
    private int mMaxPositionsToMove;
    private JmXmcSi mOrientationHelper;
    private int mPriorFirstPosition = -1;
    private RecyclerView mRecyclerView;
    private Scroller mScroller;
    private SnapBlockCallback mSnapBlockCallback;
    public static final int $stable = 8;
    private static final Interpolator sInterpolator = new Interpolator() { // from class: net.one97.storefront.view.decoration.SnapToBlock$Companion$sInterpolator$1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float t10) {
            float f10 = t10 - 1.0f;
            return (f10 * f10 * f10) + 1.0f;
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003J\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/decoration/SnapToBlock$LayoutDirectionHelper;", "", "direction", "", "<init>", "(Lnet/one97/storefront/view/decoration/SnapToBlock;I)V", "mIsRTL", "", "getScrollToAlignView", "targetView", "Landroid/view/View;", "calculateDistanceToScroll", "", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "targetPos", "getPositionsToMove", "llm", "scroll", "itemSize", "isDirectionToBottom", "velocityNegative", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class LayoutDirectionHelper {
        private final boolean mIsRTL;

        public LayoutDirectionHelper(int i10) {
            this.mIsRTL = i10 == 1;
        }

        public final int[] calculateDistanceToScroll(LinearLayoutManager layoutManager, int targetPos) {
            Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
            int[] iArr = new int[2];
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            if (layoutManager.canScrollHorizontally() && targetPos <= iFindFirstVisibleItemPosition) {
                if (this.mIsRTL) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(layoutManager.findLastVisibleItemPosition());
                    JmXmcSi jmXmcSi = SnapToBlock.this.mOrientationHelper;
                    Intrinsics.checkNotNull(jmXmcSi);
                    iArr[0] = jmXmcSi.zDWsfFRp(viewFindViewByPosition) + ((iFindFirstVisibleItemPosition - targetPos) * SnapToBlock.this.mItemDimension);
                } else {
                    View viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    JmXmcSi jmXmcSi2 = SnapToBlock.this.mOrientationHelper;
                    Intrinsics.checkNotNull(jmXmcSi2);
                    iArr[0] = jmXmcSi2.dUI84(viewFindViewByPosition2) - ((iFindFirstVisibleItemPosition - targetPos) * SnapToBlock.this.mItemDimension);
                }
            }
            if (layoutManager.canScrollVertically() && targetPos <= iFindFirstVisibleItemPosition) {
                View viewFindViewByPosition3 = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                Intrinsics.checkNotNull(viewFindViewByPosition3);
                iArr[1] = viewFindViewByPosition3.getTop() - ((iFindFirstVisibleItemPosition - targetPos) * SnapToBlock.this.mItemDimension);
            }
            return iArr;
        }

        public final int getPositionsToMove(LinearLayoutManager llm, int scroll, int itemSize) {
            Intrinsics.checkNotNullParameter(llm, "llm");
            int iRoundUpToBlockSize = SnapToBlock.this.roundUpToBlockSize(Math.abs(scroll) / itemSize);
            if (iRoundUpToBlockSize < SnapToBlock.this.mBlocksize) {
                iRoundUpToBlockSize = SnapToBlock.this.mBlocksize;
            } else if (iRoundUpToBlockSize > SnapToBlock.this.mMaxPositionsToMove) {
                iRoundUpToBlockSize = SnapToBlock.this.mMaxPositionsToMove;
            }
            if (scroll < 0) {
                iRoundUpToBlockSize *= -1;
            }
            if (this.mIsRTL) {
                iRoundUpToBlockSize *= -1;
            }
            LayoutDirectionHelper layoutDirectionHelper = SnapToBlock.this.mLayoutDirectionHelper;
            Intrinsics.checkNotNull(layoutDirectionHelper);
            return (layoutDirectionHelper.isDirectionToBottom(scroll < 0) ? SnapToBlock.this.roundDownToBlockSize(llm.findFirstVisibleItemPosition()) : SnapToBlock.this.roundDownToBlockSize(llm.findLastVisibleItemPosition())) + iRoundUpToBlockSize;
        }

        public final int getScrollToAlignView(View targetView) {
            if (!this.mIsRTL) {
                JmXmcSi jmXmcSi = SnapToBlock.this.mOrientationHelper;
                Intrinsics.checkNotNull(jmXmcSi);
                return jmXmcSi.dUI84(targetView);
            }
            JmXmcSi jmXmcSi2 = SnapToBlock.this.mOrientationHelper;
            Intrinsics.checkNotNull(jmXmcSi2);
            int iZDWsfFRp = jmXmcSi2.zDWsfFRp(targetView);
            RecyclerView recyclerView = SnapToBlock.this.mRecyclerView;
            Intrinsics.checkNotNull(recyclerView);
            return iZDWsfFRp - recyclerView.getWidth();
        }

        public final boolean isDirectionToBottom(boolean velocityNegative) {
            if (this.mIsRTL) {
                return velocityNegative;
            }
            return !velocityNegative;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/view/decoration/SnapToBlock$SnapBlockCallback;", "", "onBlockSnap", "", "snapPosition", "", "onBlockSnapped", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SnapBlockCallback {
        void onBlockSnap(int snapPosition);

        void onBlockSnapped(int snapPosition);
    }

    public SnapToBlock(int i10) {
        this.mMaxFlingBlocks = i10;
    }

    private final int calcTargetPosition(LinearLayoutManager layoutManager) {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1) {
            return -1;
        }
        initItemDimensionIfNeeded(layoutManager);
        if (iFindFirstVisibleItemPosition >= this.mPriorFirstPosition) {
            iFindFirstCompletelyVisibleItemPosition = layoutManager.findFirstCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition == -1 || iFindFirstCompletelyVisibleItemPosition % this.mBlocksize != 0) {
                iFindFirstCompletelyVisibleItemPosition = roundDownToBlockSize(this.mBlocksize + iFindFirstVisibleItemPosition);
            }
        } else {
            int iRoundDownToBlockSize = roundDownToBlockSize(iFindFirstVisibleItemPosition);
            if (layoutManager.findViewByPosition(iRoundDownToBlockSize) == null) {
                LayoutDirectionHelper layoutDirectionHelper = this.mLayoutDirectionHelper;
                Intrinsics.checkNotNull(layoutDirectionHelper);
                int[] iArrCalculateDistanceToScroll = layoutDirectionHelper.calculateDistanceToScroll(layoutManager, iRoundDownToBlockSize);
                RecyclerView recyclerView = this.mRecyclerView;
                Intrinsics.checkNotNull(recyclerView);
                recyclerView.smoothScrollBy(iArrCalculateDistanceToScroll[0], iArrCalculateDistanceToScroll[1], sInterpolator);
            }
            iFindFirstCompletelyVisibleItemPosition = iRoundDownToBlockSize;
        }
        this.mPriorFirstPosition = iFindFirstVisibleItemPosition;
        return iFindFirstCompletelyVisibleItemPosition;
    }

    private final int getSpanCount(RecyclerView.VI3TfJlk layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        return 1;
    }

    private final void initItemDimensionIfNeeded(RecyclerView.VI3TfJlk layoutManager) {
        View childAt;
        if (this.mItemDimension == 0 && (childAt = layoutManager.getChildAt(0)) != null) {
            if (layoutManager.canScrollHorizontally()) {
                this.mItemDimension = childAt.getWidth();
                int spanCount = getSpanCount(layoutManager);
                RecyclerView recyclerView = this.mRecyclerView;
                Intrinsics.checkNotNull(recyclerView);
                this.mBlocksize = spanCount * (recyclerView.getWidth() / this.mItemDimension);
            } else if (layoutManager.canScrollVertically()) {
                this.mItemDimension = childAt.getHeight();
                int spanCount2 = getSpanCount(layoutManager);
                RecyclerView recyclerView2 = this.mRecyclerView;
                Intrinsics.checkNotNull(recyclerView2);
                this.mBlocksize = spanCount2 * (recyclerView2.getHeight() / this.mItemDimension);
            }
            this.mMaxPositionsToMove = this.mBlocksize * this.mMaxFlingBlocks;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int roundDownToBlockSize(int trialPosition) {
        return trialPosition - (trialPosition % this.mBlocksize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int roundUpToBlockSize(int trialPosition) {
        return roundDownToBlockSize((trialPosition + this.mBlocksize) - 1);
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public void attachToRecyclerView(RecyclerView recyclerView) throws IllegalStateException {
        if (recyclerView != null) {
            this.mRecyclerView = recyclerView;
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.canScrollHorizontally()) {
                this.mOrientationHelper = JmXmcSi.eszJ2B0a(linearLayoutManager);
                RecyclerView recyclerView2 = this.mRecyclerView;
                Intrinsics.checkNotNull(recyclerView2);
                this.mLayoutDirectionHelper = new LayoutDirectionHelper(B7egvu.mK94T(recyclerView2));
            } else {
                if (!linearLayoutManager.canScrollVertically()) {
                    throw new IllegalStateException("RecyclerView must be scrollable");
                }
                this.mOrientationHelper = JmXmcSi.eLbhX59K(linearLayoutManager);
                this.mLayoutDirectionHelper = new LayoutDirectionHelper(0);
            }
            RecyclerView recyclerView3 = this.mRecyclerView;
            Intrinsics.checkNotNull(recyclerView3);
            this.mScroller = new Scroller(recyclerView3.getContext(), sInterpolator);
            initItemDimensionIfNeeded(linearLayoutManager);
        }
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int[] calculateDistanceToFinalSnap(RecyclerView.VI3TfJlk layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            LayoutDirectionHelper layoutDirectionHelper = this.mLayoutDirectionHelper;
            Intrinsics.checkNotNull(layoutDirectionHelper);
            iArr[0] = layoutDirectionHelper.getScrollToAlignView(targetView);
        }
        if (layoutManager.canScrollVertically()) {
            LayoutDirectionHelper layoutDirectionHelper2 = this.mLayoutDirectionHelper;
            Intrinsics.checkNotNull(layoutDirectionHelper2);
            iArr[1] = layoutDirectionHelper2.getScrollToAlignView(targetView);
        }
        SnapBlockCallback snapBlockCallback = this.mSnapBlockCallback;
        if (snapBlockCallback != null) {
            if (iArr[0] == 0 && iArr[1] == 0) {
                Intrinsics.checkNotNull(snapBlockCallback);
                snapBlockCallback.onBlockSnapped(layoutManager.getPosition(targetView));
                return iArr;
            }
            Intrinsics.checkNotNull(snapBlockCallback);
            snapBlockCallback.onBlockSnap(layoutManager.getPosition(targetView));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public View findSnapView(RecyclerView.VI3TfJlk layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iCalcTargetPosition = calcTargetPosition(linearLayoutManager);
        if (iCalcTargetPosition == -1) {
            return null;
        }
        return linearLayoutManager.findViewByPosition(iCalcTargetPosition);
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int findTargetSnapPosition(RecyclerView.VI3TfJlk layoutManager, int velocityX, int velocityY) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        initItemDimensionIfNeeded(layoutManager);
        Scroller scroller = this.mScroller;
        Intrinsics.checkNotNull(scroller);
        scroller.fling(0, 0, velocityX, velocityY, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
        Integer numValueOf = null;
        try {
            if (velocityX != 0) {
                LayoutDirectionHelper layoutDirectionHelper = this.mLayoutDirectionHelper;
                if (layoutDirectionHelper != null) {
                    Scroller scroller2 = this.mScroller;
                    Intrinsics.checkNotNull(scroller2);
                    numValueOf = Integer.valueOf(layoutDirectionHelper.getPositionsToMove(linearLayoutManager, scroller2.getFinalX(), this.mItemDimension));
                }
                Intrinsics.checkNotNull(numValueOf);
                return numValueOf.intValue();
            }
            if (velocityY != 0) {
                LayoutDirectionHelper layoutDirectionHelper2 = this.mLayoutDirectionHelper;
                if (layoutDirectionHelper2 != null) {
                    Scroller scroller3 = this.mScroller;
                    Intrinsics.checkNotNull(scroller3);
                    numValueOf = Integer.valueOf(layoutDirectionHelper2.getPositionsToMove(linearLayoutManager, scroller3.getFinalY(), this.mItemDimension));
                }
                Intrinsics.checkNotNull(numValueOf);
                return numValueOf.intValue();
            }
            return -1;
        } catch (Exception e10) {
            LogUtils.e(TAG, "Error calculating target snap position", e10);
        }
    }

    public final void setSnapBlockCallback(SnapBlockCallback callback) {
        this.mSnapBlockCallback = callback;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public U080F createScroller(RecyclerView.VI3TfJlk layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (!(layoutManager instanceof RecyclerView.RkdvoZ.AAnYcst)) {
            return null;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        Intrinsics.checkNotNull(recyclerView);
        return new U080F(recyclerView.getContext()) { // from class: net.one97.storefront.view.decoration.SnapToBlock.createScroller.1
            @Override // androidx.recyclerview.widget.U080F
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return SnapToBlock.MILLISECONDS_PER_INCH / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.U080F, androidx.recyclerview.widget.RecyclerView.RkdvoZ
            public void onTargetFound(View targetView, RecyclerView.IMpOqqn state, RecyclerView.RkdvoZ.MY3jR action) {
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                SnapToBlock snapToBlock = SnapToBlock.this;
                RecyclerView recyclerView2 = snapToBlock.mRecyclerView;
                Intrinsics.checkNotNull(recyclerView2);
                RecyclerView.VI3TfJlk layoutManager2 = recyclerView2.getLayoutManager();
                Integer numValueOf = null;
                int[] iArrCalculateDistanceToFinalSnap = layoutManager2 != null ? snapToBlock.calculateDistanceToFinalSnap(layoutManager2, targetView) : null;
                Integer numValueOf2 = iArrCalculateDistanceToFinalSnap != null ? Integer.valueOf(iArrCalculateDistanceToFinalSnap[0]) : null;
                Integer numValueOf3 = iArrCalculateDistanceToFinalSnap != null ? Integer.valueOf(iArrCalculateDistanceToFinalSnap[1]) : null;
                if (numValueOf2 != null) {
                    Integer numValueOf4 = numValueOf3 != null ? Integer.valueOf(RangesKt.coerceAtLeast(Math.abs(numValueOf2.intValue()), Math.abs(numValueOf3.intValue()))) : null;
                    if (numValueOf4 != null) {
                        numValueOf = Integer.valueOf(calculateTimeForDeceleration(numValueOf4.intValue()));
                    }
                }
                if (numValueOf == null || numValueOf.intValue() <= 0 || numValueOf3 == null) {
                    return;
                }
                action.zDWsfFRp(numValueOf2.intValue(), numValueOf3.intValue(), numValueOf.intValue(), SnapToBlock.sInterpolator);
            }
        };
    }
}
