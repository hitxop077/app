package net.one97.storefront.view.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/decoration/GridItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "", "horizontalMarginInDp", "verticalMarginInDp", "<init>", "(II)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "I", "getHorizontalMarginInDp", "()I", "getVerticalMarginInDp", "spanCount", "getSpanCount", "setSpanCount", "(I)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridItemDecoration extends RecyclerView.U080F {
    public static final int $stable = 8;
    private final int horizontalMarginInDp;
    private int spanCount = 1;
    private final int verticalMarginInDp;

    public GridItemDecoration(int i10, int i11) {
        this.horizontalMarginInDp = i10;
        this.verticalMarginInDp = i11;
    }

    public final int getHorizontalMarginInDp() {
        return this.horizontalMarginInDp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i10 = this.spanCount;
        int i11 = childAdapterPosition % i10;
        int i12 = this.horizontalMarginInDp * 2;
        outRect.left = (i11 * i12) / i10;
        outRect.right = i12 - (((i11 + 1) * i12) / i10);
        int i13 = this.verticalMarginInDp;
        outRect.top = i13 / 2;
        outRect.bottom = i13 / 2;
    }

    public final int getSpanCount() {
        return this.spanCount;
    }

    public final int getVerticalMarginInDp() {
        return this.verticalMarginInDp;
    }

    public final void setSpanCount(int i10) {
        this.spanCount = i10;
    }
}
