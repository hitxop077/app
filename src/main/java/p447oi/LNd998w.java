package p447oi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.common.compose.CuakH3s9;
import net.one97.paytm.passbook.utility.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w extends RecyclerView.U080F {
    public final RectF gmzPK;
    public final p418ni.MY3jR njNibPNp;
    public final Paint vo5p9AUA;
    public final MY3jR xINpNt2d;
    public RecyclerView zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            LNd998w.this.osx7Pl0E();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11) {
            LNd998w.this.osx7Pl0E();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeInserted(int i10, int i11) {
            LNd998w.this.osx7Pl0E();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeMoved(int i10, int i11, int i12) {
            LNd998w.this.osx7Pl0E();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeRemoved(int i10, int i11) {
            LNd998w.this.osx7Pl0E();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            LNd998w.this.osx7Pl0E();
        }
    }

    public LNd998w(p418ni.MY3jR adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.njNibPNp = adapter;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.vo5p9AUA = paint;
        this.gmzPK = new RectF();
        MY3jR mY3jR = new MY3jR();
        this.xINpNt2d = mY3jR;
        adapter.registerAdapterDataObserver(mY3jR);
    }

    public static final void dUI84(final RecyclerView recyclerView, final LNd998w lNd998w) {
        if (recyclerView.isComputingLayout() || recyclerView.getScrollState() != 0) {
            recyclerView.post(new Runnable() { // from class: oi.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.oZ7qYn(this.njNibPNp, recyclerView);
                }
            });
        } else {
            lNd998w.rjljd6i(recyclerView);
        }
    }

    public static final void oZ7qYn(LNd998w lNd998w, RecyclerView recyclerView) {
        lNd998w.rjljd6i(recyclerView);
    }

    public static final void zPJpxWz(LNd998w lNd998w, RecyclerView recyclerView) {
        lNd998w.rjljd6i(recyclerView);
    }

    public final void ivfTYNl(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.zYD7SXW6 = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.IMpOqqn state) {
        int iC1pvtY;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.njNibPNp.jAM6dcNA() || parent.canScrollVertically(1) || (iC1pvtY = this.njNibPNp.c1pvtY()) == -1) {
            return;
        }
        RecyclerView.VI3TfJlk layoutManager = parent.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(iC1pvtY)) == null) {
            return;
        }
        int bottom = viewFindViewByPosition.getBottom();
        int height = parent.getHeight() - parent.getPaddingBottom();
        if (height - bottom <= 0) {
            return;
        }
        float fELbhX59K = CuakH3s9.eLbhX59K() * parent.getResources().getDisplayMetrics().density;
        Paint paint = this.vo5p9AUA;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setColor(UvR31Td.dUI84(context, Bv3FS.surface1));
        this.gmzPK.set(parent.getPaddingLeft() + fELbhX59K, bottom, (parent.getWidth() - parent.getPaddingRight()) - fELbhX59K, height);
        canvas.drawRect(this.gmzPK, this.vo5p9AUA);
    }

    public final void osx7Pl0E() {
        final RecyclerView recyclerView = this.zYD7SXW6;
        if (recyclerView == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: oi.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.dUI84(recyclerView, this);
            }
        });
    }

    public final void rjljd6i(final RecyclerView recyclerView) {
        if (recyclerView.isComputingLayout()) {
            recyclerView.post(new Runnable() { // from class: oi.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.zPJpxWz(this.njNibPNp, recyclerView);
                }
            });
        } else {
            recyclerView.invalidateItemDecorations();
        }
    }
}
