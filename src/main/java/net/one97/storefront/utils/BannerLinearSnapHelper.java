package net.one97.storefront.utils;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u000bJ!\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)¨\u0006,"}, d2 = {"Lnet/one97/storefront/utils/BannerLinearSnapHelper;", "Landroidx/recyclerview/widget/RkdvoZ;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "layoutManager", "", "isReverseLayout", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)Z", "Landroidx/recyclerview/widget/JmXmcSi;", "getOrientationHelper", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)Landroidx/recyclerview/widget/JmXmcSi;", "Landroid/view/View;", "targetView", "helper", "", "distanceToCenterFinal", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroid/view/View;Landroidx/recyclerview/widget/JmXmcSi;)I", "distanceToCenter", "(Landroid/view/View;Landroidx/recyclerview/widget/JmXmcSi;)I", "velocityX", "velocityY", "isForwardFling", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;II)Z", "estimateNextPositionDiffForFling", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroidx/recyclerview/widget/JmXmcSi;II)I", "findCenterView", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroidx/recyclerview/widget/JmXmcSi;)Landroid/view/View;", "", "computeDistancePerChild", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroidx/recyclerview/widget/JmXmcSi;)F", "getVerticalHelper", "getHorizontalHelper", "", "calculateDistanceToFinalSnap", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Landroid/view/View;)[I", "findTargetSnapPosition", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;II)I", "findSnapView", "(Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)Landroid/view/View;", "mVerticalHelper", "Landroidx/recyclerview/widget/JmXmcSi;", "mHorizontalHelper", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerLinearSnapHelper extends androidx.recyclerview.widget.RkdvoZ {
    private static final float INVALID_DISTANCE = 1.0f;
    private androidx.recyclerview.widget.JmXmcSi mHorizontalHelper;
    private androidx.recyclerview.widget.JmXmcSi mVerticalHelper;
    public static final int $stable = 8;

    private final float computeDistancePerChild(RecyclerView.VI3TfJlk layoutManager, androidx.recyclerview.widget.JmXmcSi helper) {
        int position;
        int childCount = layoutManager.getChildCount();
        if (childCount == 0) {
            return 1.0f;
        }
        View view = null;
        int i10 = Integer.MIN_VALUE;
        int i11 = Integer.MAX_VALUE;
        View view2 = null;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = layoutManager.getChildAt(i12);
            if (childAt != null && (position = layoutManager.getPosition(childAt)) != -1) {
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
        int iMax = Math.max(helper.zDWsfFRp(view), helper.zDWsfFRp(view2)) - Math.min(helper.dUI84(view), helper.dUI84(view2));
        if (iMax == 0) {
            return 1.0f;
        }
        return (iMax * 1.0f) / ((i10 - i11) + 1);
    }

    private final int distanceToCenter(View targetView, androidx.recyclerview.widget.JmXmcSi helper) {
        return (helper.dUI84(targetView) + (helper.ivfTYNl(targetView) / 2)) - (helper.uYRSwDm() + (helper.yxejkub() / 2));
    }

    private final int distanceToCenterFinal(RecyclerView.VI3TfJlk layoutManager, View targetView, androidx.recyclerview.widget.JmXmcSi helper) {
        return (helper.dUI84(targetView) + (helper.ivfTYNl(targetView) / 2)) - (layoutManager.getClipToPadding() ? helper.uYRSwDm() + (helper.yxejkub() / 2) : helper.oZ7qYn() / 2);
    }

    private final int estimateNextPositionDiffForFling(RecyclerView.VI3TfJlk layoutManager, androidx.recyclerview.widget.JmXmcSi helper, int velocityX, int velocityY) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(velocityX, velocityY);
        float fComputeDistancePerChild = computeDistancePerChild(layoutManager, helper);
        if (fComputeDistancePerChild <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / fComputeDistancePerChild);
    }

    private final View findCenterView(RecyclerView.VI3TfJlk layoutManager, androidx.recyclerview.widget.JmXmcSi helper) {
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
                return layoutManager.getChildAt(0);
            }
            if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
                return layoutManager.getChildAt(linearLayoutManager.getItemCount() - 1);
            }
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iUYRSwDm = layoutManager.getClipToPadding() ? helper.uYRSwDm() + (helper.yxejkub() / 2) : helper.oZ7qYn() / 2;
        int i10 = IntCompanionObject.MAX_VALUE;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = layoutManager.getChildAt(i11);
            int iAbs = Math.abs((helper.dUI84(childAt) + (helper.ivfTYNl(childAt) / 2)) - iUYRSwDm);
            if (iAbs < i10) {
                view = childAt;
                i10 = iAbs;
            }
        }
        return view;
    }

    private final androidx.recyclerview.widget.JmXmcSi getHorizontalHelper(RecyclerView.VI3TfJlk layoutManager) {
        androidx.recyclerview.widget.JmXmcSi jmXmcSi = this.mHorizontalHelper;
        if (jmXmcSi != null && jmXmcSi.qLLw0g() == layoutManager) {
            return jmXmcSi;
        }
        androidx.recyclerview.widget.JmXmcSi jmXmcSiEszJ2B0a = androidx.recyclerview.widget.JmXmcSi.eszJ2B0a(layoutManager);
        this.mHorizontalHelper = jmXmcSiEszJ2B0a;
        Intrinsics.checkNotNull(jmXmcSiEszJ2B0a);
        return jmXmcSiEszJ2B0a;
    }

    private final androidx.recyclerview.widget.JmXmcSi getOrientationHelper(RecyclerView.VI3TfJlk layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return getVerticalHelper(layoutManager);
        }
        if (layoutManager.canScrollHorizontally()) {
            return getHorizontalHelper(layoutManager);
        }
        return null;
    }

    private final androidx.recyclerview.widget.JmXmcSi getVerticalHelper(RecyclerView.VI3TfJlk layoutManager) {
        androidx.recyclerview.widget.JmXmcSi jmXmcSi = this.mVerticalHelper;
        if (jmXmcSi != null && jmXmcSi.qLLw0g() == layoutManager) {
            return jmXmcSi;
        }
        androidx.recyclerview.widget.JmXmcSi jmXmcSiELbhX59K = androidx.recyclerview.widget.JmXmcSi.eLbhX59K(layoutManager);
        this.mVerticalHelper = jmXmcSiELbhX59K;
        Intrinsics.checkNotNull(jmXmcSiELbhX59K);
        return jmXmcSiELbhX59K;
    }

    private final boolean isForwardFling(RecyclerView.VI3TfJlk layoutManager, int velocityX, int velocityY) {
        if (layoutManager.canScrollHorizontally()) {
            return velocityX > 0;
        }
        return velocityY > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isReverseLayout(RecyclerView.VI3TfJlk layoutManager) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.RkdvoZ.AAnYcst) || (pointFComputeScrollVectorForPosition = ((RecyclerView.RkdvoZ.AAnYcst) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int[] calculateDistanceToFinalSnap(RecyclerView.VI3TfJlk layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = distanceToCenterFinal(layoutManager, targetView, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = distanceToCenterFinal(layoutManager, targetView, getVerticalHelper(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public View findSnapView(RecyclerView.VI3TfJlk layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (layoutManager.canScrollVertically()) {
            return findCenterView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RkdvoZ
    public int findTargetSnapPosition(RecyclerView.VI3TfJlk layoutManager, int velocityX, int velocityY) {
        androidx.recyclerview.widget.JmXmcSi orientationHelper;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int itemCount = layoutManager.getItemCount();
        if (itemCount == 0 || (orientationHelper = getOrientationHelper(layoutManager)) == null) {
            return -1;
        }
        int childCount = layoutManager.getChildCount();
        View view = null;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = layoutManager.getChildAt(i12);
            if (childAt != null) {
                int iDistanceToCenter = distanceToCenter(childAt, orientationHelper);
                if (iDistanceToCenter <= 0 && iDistanceToCenter > i11) {
                    view2 = childAt;
                    i11 = iDistanceToCenter;
                }
                if (iDistanceToCenter >= 0 && iDistanceToCenter < i10) {
                    view = childAt;
                    i10 = iDistanceToCenter;
                }
            }
        }
        boolean zIsForwardFling = isForwardFling(layoutManager, velocityX, velocityY);
        if (zIsForwardFling && view != null) {
            return layoutManager.getPosition(view);
        }
        if (!zIsForwardFling && view2 != null) {
            return layoutManager.getPosition(view2);
        }
        if (zIsForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = layoutManager.getPosition(view) + (isReverseLayout(layoutManager) == zIsForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }
}
