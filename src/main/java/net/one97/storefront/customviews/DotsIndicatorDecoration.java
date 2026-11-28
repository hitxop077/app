package net.one97.storefront.customviews;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.view.adapter.BannerItemRVAdapter;
import net.one97.storefront.view.adapter.HomeCarousel13Adapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DotsIndicatorDecoration extends RecyclerView.U080F {
    private static final int INTDICATOR_THRESHOLD = 20;
    private final Paint activePaint;
    private int gapInPx;
    private final Paint inactivePaint;
    private final int indicatorHeight;
    private final int indicatorItemPadding;
    private final int radius;

    public DotsIndicatorDecoration(int i10, int i11, int i12, int i13, int i14) {
        Paint paint = new Paint();
        this.inactivePaint = paint;
        Paint paint2 = new Paint();
        this.activePaint = paint2;
        float f10 = Resources.getSystem().getDisplayMetrics().density * 1.0f;
        this.radius = i10;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(f10);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint.setColor(i13);
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(f10);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(i14);
        this.indicatorItemPadding = i11;
        this.indicatorHeight = i12 * 5;
    }

    private void drawActiveDot(Canvas canvas, float f10, float f11, int i10) {
        int i11 = this.radius;
        canvas.drawCircle(f10 + i11 + (((i11 * 2.0f) + this.indicatorItemPadding) * i10), f11, i11, this.activePaint);
    }

    private void drawInactiveDots(Canvas canvas, float f10, float f11, int i10) {
        int i11 = this.radius;
        float f12 = (i11 * 2.0f) + this.indicatorItemPadding;
        float f13 = f10 + i11;
        for (int i12 = 0; i12 < i10; i12++) {
            canvas.drawCircle(f13, f11, this.radius, this.inactivePaint);
            f13 += f12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        super.getItemOffsets(rect, view, recyclerView, iMpOqqn);
        rect.bottom = this.indicatorHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int actualCount;
        int iFindFirstVisibleItemPosition;
        super.onDrawOver(canvas, recyclerView, iMpOqqn);
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return;
        }
        if (adapter instanceof BannerItemRVAdapter) {
            actualCount = ((BannerItemRVAdapter) adapter).getActualCount();
        } else {
            actualCount = adapter instanceof HomeCarousel13Adapter ? ((HomeCarousel13Adapter) adapter).getActualCount() : adapter.getItemCount();
        }
        if (actualCount <= 0) {
            return;
        }
        float f10 = actualCount;
        float width = (recyclerView.getWidth() - (((this.radius * 2.0f) * f10) + (Math.max(0.0f, f10 - 1.0f) * this.indicatorItemPadding))) / 2.0f;
        int measuredHeight = recyclerView.getMeasuredHeight();
        int i10 = this.gapInPx;
        if (i10 <= 0.0f) {
            i10 = this.indicatorHeight - 20;
        }
        float f11 = measuredHeight - i10;
        drawInactiveDots(canvas, width, f11, actualCount);
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            iFindFirstVisibleItemPosition = ((GridLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        } else if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        } else {
            iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition == -1 || recyclerView.getLayoutManager().findViewByPosition(iFindFirstVisibleItemPosition) == null) {
            return;
        }
        if (actualCount > 0 && iFindFirstVisibleItemPosition >= actualCount) {
            iFindFirstVisibleItemPosition %= actualCount;
        }
        drawActiveDot(canvas, width, f11, iFindFirstVisibleItemPosition);
    }

    public DotsIndicatorDecoration(int i10, int i11, int i12, int i13, int i14, int i15) {
        this(i10, i11, i12, i13, i14);
        this.gapInPx = i15;
    }
}
