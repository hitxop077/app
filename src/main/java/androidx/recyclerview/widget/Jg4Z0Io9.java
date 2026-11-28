package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Jg4Z0Io9 extends RkdvoZ {
    public JmXmcSi aXYSYCVY;
    public JmXmcSi eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR extends U080F {
        public MY3jR(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.U080F
        public int calculateTimeForScrolling(int i10) {
            return Math.min(100, super.calculateTimeForScrolling(i10));
        }

        @Override // androidx.recyclerview.widget.U080F, androidx.recyclerview.widget.RecyclerView.RkdvoZ
        public void onTargetFound(View view, RecyclerView.IMpOqqn iMpOqqn, RecyclerView.RkdvoZ.MY3jR mY3jR) {
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            int[] iArrCalculateDistanceToFinalSnap = jg4Z0Io9.calculateDistanceToFinalSnap(jg4Z0Io9.mRecyclerView.getLayoutManager(), view);
            int i10 = iArrCalculateDistanceToFinalSnap[0];
            int i11 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                mY3jR.zDWsfFRp(i10, i11, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private int distanceToCenter(View view, JmXmcSi jmXmcSi) {
        return (jmXmcSi.dUI84(view) + (jmXmcSi.ivfTYNl(view) / 2)) - (jmXmcSi.uYRSwDm() + (jmXmcSi.yxejkub() / 2));
    }

    private View findCenterView(RecyclerView.VI3TfJlk vI3TfJlk, JmXmcSi jmXmcSi) {
        int childCount = vI3TfJlk.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iUYRSwDm = jmXmcSi.uYRSwDm() + (jmXmcSi.yxejkub() / 2);
        int i10 = IntCompanionObject.MAX_VALUE;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = vI3TfJlk.getChildAt(i11);
            int iAbs = Math.abs((jmXmcSi.dUI84(childAt) + (jmXmcSi.ivfTYNl(childAt) / 2)) - iUYRSwDm);
            if (iAbs < i10) {
                view = childAt;
                i10 = iAbs;
            }
        }
        return view;
    }

    private JmXmcSi getHorizontalHelper(RecyclerView.VI3TfJlk vI3TfJlk) {
        JmXmcSi jmXmcSi = this.aXYSYCVY;
        if (jmXmcSi == null || jmXmcSi.eszJ2B0a != vI3TfJlk) {
            this.aXYSYCVY = JmXmcSi.eszJ2B0a(vI3TfJlk);
        }
        return this.aXYSYCVY;
    }

    private JmXmcSi getVerticalHelper(RecyclerView.VI3TfJlk vI3TfJlk) {
        JmXmcSi jmXmcSi = this.eszJ2B0a;
        if (jmXmcSi == null || jmXmcSi.eszJ2B0a != vI3TfJlk) {
            this.eszJ2B0a = JmXmcSi.eLbhX59K(vI3TfJlk);
        }
        return this.eszJ2B0a;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int[] calculateDistanceToFinalSnap(RecyclerView.VI3TfJlk vI3TfJlk, View view) {
        int[] iArr = new int[2];
        if (vI3TfJlk.canScrollHorizontally()) {
            iArr[0] = distanceToCenter(view, getHorizontalHelper(vI3TfJlk));
        } else {
            iArr[0] = 0;
        }
        if (vI3TfJlk.canScrollVertically()) {
            iArr[1] = distanceToCenter(view, getVerticalHelper(vI3TfJlk));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public RecyclerView.RkdvoZ createScroller(RecyclerView.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk instanceof RecyclerView.RkdvoZ.AAnYcst) {
            return new MY3jR(this.mRecyclerView.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public View findSnapView(RecyclerView.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.canScrollVertically()) {
            return findCenterView(vI3TfJlk, getVerticalHelper(vI3TfJlk));
        }
        if (vI3TfJlk.canScrollHorizontally()) {
            return findCenterView(vI3TfJlk, getHorizontalHelper(vI3TfJlk));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int findTargetSnapPosition(RecyclerView.VI3TfJlk vI3TfJlk, int i10, int i11) {
        JmXmcSi orientationHelper;
        int itemCount = vI3TfJlk.getItemCount();
        if (itemCount == 0 || (orientationHelper = getOrientationHelper(vI3TfJlk)) == null) {
            return -1;
        }
        int childCount = vI3TfJlk.getChildCount();
        View view = null;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = vI3TfJlk.getChildAt(i14);
            if (childAt != null) {
                int iDistanceToCenter = distanceToCenter(childAt, orientationHelper);
                if (iDistanceToCenter <= 0 && iDistanceToCenter > i13) {
                    view2 = childAt;
                    i13 = iDistanceToCenter;
                }
                if (iDistanceToCenter >= 0 && iDistanceToCenter < i12) {
                    view = childAt;
                    i12 = iDistanceToCenter;
                }
            }
        }
        boolean zIsForwardFling = isForwardFling(vI3TfJlk, i10, i11);
        if (zIsForwardFling && view != null) {
            return vI3TfJlk.getPosition(view);
        }
        if (!zIsForwardFling && view2 != null) {
            return vI3TfJlk.getPosition(view2);
        }
        if (zIsForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = vI3TfJlk.getPosition(view) + (isReverseLayout(vI3TfJlk) == zIsForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    public final JmXmcSi getOrientationHelper(RecyclerView.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.canScrollVertically()) {
            return getVerticalHelper(vI3TfJlk);
        }
        if (vI3TfJlk.canScrollHorizontally()) {
            return getHorizontalHelper(vI3TfJlk);
        }
        return null;
    }

    public final boolean isForwardFling(RecyclerView.VI3TfJlk vI3TfJlk, int i10, int i11) {
        if (vI3TfJlk.canScrollHorizontally()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isReverseLayout(RecyclerView.VI3TfJlk vI3TfJlk) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = vI3TfJlk.getItemCount();
        if (!(vI3TfJlk instanceof RecyclerView.RkdvoZ.AAnYcst) || (pointFComputeScrollVectorForPosition = ((RecyclerView.RkdvoZ.AAnYcst) vI3TfJlk).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }
}
