package net.one97.storefront.view.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ItemMarginDecoration extends BaseLayoutMargin {
    public ItemMarginDecoration(int i10) {
        super(1, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int iIvfTYNl;
        int i10;
        boolean z10;
        int orientation;
        boolean reverseLayout;
        super.getItemOffsets(rect, view, recyclerView, iMpOqqn);
        boolean z11 = recyclerView.getContext().getResources().getBoolean(R.bool.is_right_to_left);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int spanCount = childAdapterPosition % getSpanCount();
        if (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager) {
            orientation = ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).getOrientation();
            reverseLayout = ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).getReverseLayout();
            iIvfTYNl = ((StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams()).ivfTYNl();
        } else {
            if (!(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                iIvfTYNl = 0;
                if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                    orientation = ((LinearLayoutManager) recyclerView.getLayoutManager()).getOrientation();
                    reverseLayout = ((LinearLayoutManager) recyclerView.getLayoutManager()).getReverseLayout();
                    childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                } else {
                    i10 = 1;
                    z10 = false;
                }
                if (z11 && i10 == 0) {
                    childAdapterPosition = (iMpOqqn.aXYSYCVY() - childAdapterPosition) - 1;
                }
                setupClickLayoutMarginItem(recyclerView.getContext(), view, childAdapterPosition, spanCount, iMpOqqn);
                calculateMargin(rect, childAdapterPosition, spanCount, i10, z10);
            }
            orientation = ((GridLayoutManager) recyclerView.getLayoutManager()).getOrientation();
            reverseLayout = ((GridLayoutManager) recyclerView.getLayoutManager()).getReverseLayout();
            iIvfTYNl = ((GridLayoutManager.LayoutParams) view.getLayoutParams()).ivfTYNl();
            if (z11 && orientation == 1) {
                iIvfTYNl = (getSpanCount() - iIvfTYNl) - 1;
            }
        }
        i10 = orientation;
        z10 = reverseLayout;
        spanCount = iIvfTYNl;
        if (z11) {
            childAdapterPosition = (iMpOqqn.aXYSYCVY() - childAdapterPosition) - 1;
        }
        setupClickLayoutMarginItem(recyclerView.getContext(), view, childAdapterPosition, spanCount, iMpOqqn);
        calculateMargin(rect, childAdapterPosition, spanCount, i10, z10);
    }

    @Override // net.one97.storefront.view.decoration.BaseLayoutMargin
    public /* bridge */ /* synthetic */ int getSpacing() {
        return super.getSpacing();
    }

    @Override // net.one97.storefront.view.decoration.BaseLayoutMargin
    public /* bridge */ /* synthetic */ int getSpanCount() {
        return super.getSpanCount();
    }

    public ItemMarginDecoration(int i10, int i11) {
        super(i10, i11);
    }
}
