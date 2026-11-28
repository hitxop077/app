package Md;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.SFUtils;
import p229he.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends RecyclerView.U080F {
    public final int njNibPNp;
    public final Paint vo5p9AUA;

    public MY3jR(int i10, String verticalColor, Context context) {
        Intrinsics.checkNotNullParameter(verticalColor, "verticalColor");
        this.njNibPNp = i10;
        Paint paint = new Paint();
        if (context != null) {
            paint.setColor(ROakya.SURFACE_4.resolveColor(context, LNd998w.separator_default_color_F5F9FE, verticalColor));
        }
        this.vo5p9AUA = paint;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        MetaLayout metaLayout;
        List<Object> currentList;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.GU39Hcg adapter = parent.getAdapter();
        Object showSeparator = null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        Object orNull = (sFRVHybridAdapter == null || (currentList = sFRVHybridAdapter.getCurrentList()) == null) ? null : CollectionsKt.getOrNull(currentList, childAdapterPosition);
        net.one97.storefront.modal.sfcommon.View view2 = orNull instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) orNull : null;
        if (view2 != null && (metaLayout = view2.getmMetaLayout()) != null) {
            showSeparator = metaLayout.getShowSeparator();
        }
        if (SFUtils.INSTANCE.parseObject(showSeparator)) {
            outRect.bottom = this.njNibPNp;
        } else {
            outRect.bottom = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Canvas canvas;
        MetaLayout metaLayout;
        List<Object> currentList;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childCount = parent.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = parent.getChildAt(i10);
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            RecyclerView.GU39Hcg adapter = parent.getAdapter();
            Object showSeparator = null;
            SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
            Object orNull = (sFRVHybridAdapter == null || (currentList = sFRVHybridAdapter.getCurrentList()) == null) ? null : CollectionsKt.getOrNull(currentList, childAdapterPosition);
            net.one97.storefront.modal.sfcommon.View view = orNull instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) orNull : null;
            if (view != null && (metaLayout = view.getmMetaLayout()) != null) {
                showSeparator = metaLayout.getShowSeparator();
            }
            if (SFUtils.INSTANCE.parseObject(showSeparator)) {
                int left = childAt.getLeft();
                int right = childAt.getRight();
                int bottom = childAt.getBottom();
                canvas = c10;
                canvas.drawRect(left, bottom, right, this.njNibPNp + bottom, this.vo5p9AUA);
            } else {
                canvas = c10;
            }
            i10++;
            c10 = canvas;
        }
    }
}
