package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VI3TfJlk extends RkdvoZ {
    public JmXmcSi aXYSYCVY;
    public JmXmcSi eszJ2B0a;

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

    public final float computeDistancePerChild(RecyclerView.VI3TfJlk vI3TfJlk, JmXmcSi jmXmcSi) {
        int childCount = vI3TfJlk.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = vI3TfJlk.getChildAt(i12);
            int position = vI3TfJlk.getPosition(childAt);
            if (position != -1) {
                if (position < i11) {
                    view = childAt;
                    i11 = position;
                }
                if (position > i10) {
                    view2 = childAt;
                    i10 = position;
                }
            }
        }
        if (view == null || view2 == null) {
            return 1.0f;
        }
        int iMax = Math.max(jmXmcSi.zDWsfFRp(view), jmXmcSi.zDWsfFRp(view2)) - Math.min(jmXmcSi.dUI84(view), jmXmcSi.dUI84(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i10 - i11) + 1);
    }

    public final int distanceToCenter(View view, JmXmcSi jmXmcSi) {
        return (jmXmcSi.dUI84(view) + (jmXmcSi.ivfTYNl(view) / 2)) - (jmXmcSi.uYRSwDm() + (jmXmcSi.yxejkub() / 2));
    }

    public final int estimateNextPositionDiffForFling(RecyclerView.VI3TfJlk vI3TfJlk, JmXmcSi jmXmcSi, int i10, int i11) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i10, i11);
        float fComputeDistancePerChild = computeDistancePerChild(vI3TfJlk, jmXmcSi);
        if (fComputeDistancePerChild <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / fComputeDistancePerChild);
    }

    public final View findCenterView(RecyclerView.VI3TfJlk vI3TfJlk, JmXmcSi jmXmcSi) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RkdvoZ
    public int findTargetSnapPosition(RecyclerView.VI3TfJlk vI3TfJlk, int i10, int i11) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i12;
        PointF pointFComputeScrollVectorForPosition;
        int iEstimateNextPositionDiffForFling;
        int iEstimateNextPositionDiffForFling2;
        if (!(vI3TfJlk instanceof RecyclerView.RkdvoZ.AAnYcst) || (itemCount = vI3TfJlk.getItemCount()) == 0 || (viewFindSnapView = findSnapView(vI3TfJlk)) == null || (position = vI3TfJlk.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.RkdvoZ.AAnYcst) vI3TfJlk).computeScrollVectorForPosition((i12 = itemCount - 1))) == null) {
            return -1;
        }
        if (vI3TfJlk.canScrollHorizontally()) {
            iEstimateNextPositionDiffForFling = estimateNextPositionDiffForFling(vI3TfJlk, getHorizontalHelper(vI3TfJlk), i10, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iEstimateNextPositionDiffForFling = -iEstimateNextPositionDiffForFling;
            }
        } else {
            iEstimateNextPositionDiffForFling = 0;
        }
        if (vI3TfJlk.canScrollVertically()) {
            iEstimateNextPositionDiffForFling2 = estimateNextPositionDiffForFling(vI3TfJlk, getVerticalHelper(vI3TfJlk), 0, i11);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iEstimateNextPositionDiffForFling2 = -iEstimateNextPositionDiffForFling2;
            }
        } else {
            iEstimateNextPositionDiffForFling2 = 0;
        }
        if (vI3TfJlk.canScrollVertically()) {
            iEstimateNextPositionDiffForFling = iEstimateNextPositionDiffForFling2;
        }
        if (iEstimateNextPositionDiffForFling == 0) {
            return -1;
        }
        int i13 = position + iEstimateNextPositionDiffForFling;
        int i14 = i13 >= 0 ? i13 : 0;
        return i14 >= itemCount ? i12 : i14;
    }

    public final JmXmcSi getHorizontalHelper(RecyclerView.VI3TfJlk vI3TfJlk) {
        JmXmcSi jmXmcSi = this.aXYSYCVY;
        if (jmXmcSi == null || jmXmcSi.eszJ2B0a != vI3TfJlk) {
            this.aXYSYCVY = JmXmcSi.eszJ2B0a(vI3TfJlk);
        }
        return this.aXYSYCVY;
    }

    public final JmXmcSi getVerticalHelper(RecyclerView.VI3TfJlk vI3TfJlk) {
        JmXmcSi jmXmcSi = this.eszJ2B0a;
        if (jmXmcSi == null || jmXmcSi.eszJ2B0a != vI3TfJlk) {
            this.eszJ2B0a = JmXmcSi.eLbhX59K(vI3TfJlk);
        }
        return this.eszJ2B0a;
    }
}
