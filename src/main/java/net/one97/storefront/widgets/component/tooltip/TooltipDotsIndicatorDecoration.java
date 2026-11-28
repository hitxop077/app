package net.one97.storefront.widgets.component.tooltip;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006'"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipDotsIndicatorDecoration;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "", "radius", "padding", "indicatorHeight", "colorInactive", "colorActive", "<init>", "(IIIII)V", "Landroid/graphics/Canvas;", "c", "", "indicatorStartX", "indicatorPosY", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "", "drawInactiveDots", "(Landroid/graphics/Canvas;FFI)V", "highlightPosition", "drawActiveDot", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "onDrawOver", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "I", "indicatorItemPadding", "Landroid/graphics/Paint;", "inactivePaint", "Landroid/graphics/Paint;", "activePaint", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TooltipDotsIndicatorDecoration extends RecyclerView.U080F {
    public static final int $stable = 8;
    private final Paint activePaint;
    private final Paint inactivePaint;
    private final int indicatorHeight;
    private final int indicatorItemPadding;
    private final int radius;

    public TooltipDotsIndicatorDecoration(int i10, int i11, int i12, int i13, int i14) {
        Paint paint = new Paint();
        this.inactivePaint = paint;
        Paint paint2 = new Paint();
        this.activePaint = paint2;
        this.radius = i10;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint.setColor(i13);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(i14);
        this.indicatorItemPadding = i11;
        this.indicatorHeight = i12 * 5;
    }

    private final void drawActiveDot(Canvas c10, float indicatorStartX, float indicatorPosY, int highlightPosition) {
        int i10 = this.radius;
        c10.drawCircle(indicatorStartX + i10 + (((i10 * 2.0f) + this.indicatorItemPadding) * highlightPosition), indicatorPosY, i10, this.activePaint);
    }

    private final void drawInactiveDots(Canvas c10, float indicatorStartX, float indicatorPosY, int itemCount) {
        int i10 = this.radius;
        float f10 = (i10 * 2.0f) + this.indicatorItemPadding;
        float f11 = indicatorStartX + i10;
        for (int i11 = 0; i11 < itemCount; i11++) {
            c10.drawCircle(f11, indicatorPosY, this.radius, this.inactivePaint);
            f11 += f10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        outRect.bottom = this.indicatorHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
        int iFindFirstVisibleItemPosition;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDrawOver(c10, parent, state);
        RecyclerView.GU39Hcg adapter = parent.getAdapter();
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        float paddingStart = parent.getPaddingStart();
        float measuredHeight = parent.getMeasuredHeight() - (this.radius * 3);
        drawInactiveDots(c10, paddingStart, measuredHeight, itemCount);
        if (parent.getLayoutManager() instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
            Intrinsics.checkNotNull(gridLayoutManager);
            iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        } else {
            if (!(parent.getLayoutManager() instanceof LinearLayoutManager)) {
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) parent.getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager);
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition == -1) {
            return;
        }
        RecyclerView.VI3TfJlk layoutManager = parent.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager);
        if (layoutManager.findViewByPosition(iFindFirstVisibleItemPosition) == null) {
            return;
        }
        if (iFindFirstVisibleItemPosition >= itemCount) {
            iFindFirstVisibleItemPosition %= itemCount;
        }
        drawActiveDot(c10, paddingStart, measuredHeight, iFindFirstVisibleItemPosition);
    }
}
