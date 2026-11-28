package net.one97.paytm.pps;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends RecyclerView.U080F {
    public final float gmzPK;
    public final Paint njNibPNp;
    public final float vo5p9AUA;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.ap_list_item_divider));
        this.njNibPNp = paint;
        this.vo5p9AUA = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density * 1.0f, 1.0f);
        this.gmzPK = context.getResources().getDisplayMetrics().density * 16.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.GU39Hcg adapter = parent.getAdapter();
        if (adapter == null || (childAdapterPosition = parent.getChildAdapterPosition(view)) == -1 || childAdapterPosition >= adapter.getItemCount() - 1) {
            return;
        }
        outRect.bottom = (int) this.vo5p9AUA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.GU39Hcg adapter = parent.getAdapter();
        if (adapter == null) {
            return;
        }
        float paddingLeft = parent.getPaddingLeft() + this.gmzPK;
        float width = (parent.getWidth() - parent.getPaddingRight()) - this.gmzPK;
        int childCount = parent.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = parent.getChildAt(i10);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition == -1 || childAdapterPosition >= adapter.getItemCount() - 1) {
                canvas2 = canvas;
            } else {
                float bottom = childAt.getBottom() + childAt.getTranslationY();
                canvas2 = canvas;
                canvas2.drawRect(paddingLeft, bottom, width, bottom + this.vo5p9AUA, this.njNibPNp);
            }
            i10++;
            canvas = canvas2;
        }
    }
}
