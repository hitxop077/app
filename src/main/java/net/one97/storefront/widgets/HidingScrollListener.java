package net.one97.storefront.widgets;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/widgets/HidingScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "onHide", "onShow", "HIDE_THRESHOLD", "I", "scrolledDistance", "", "controlsVisible", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HidingScrollListener extends RecyclerView.AXWzg4r {
    public static final int $stable = 8;
    private final int HIDE_THRESHOLD = LNd998w.osx7Pl0E(100);
    private boolean controlsVisible = true;
    private int scrolledDistance;

    public abstract void onHide();

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        this.scrolledDistance = iComputeVerticalScrollOffset;
        int i10 = this.HIDE_THRESHOLD;
        if (iComputeVerticalScrollOffset > i10 && this.controlsVisible) {
            onHide();
            this.controlsVisible = false;
        } else {
            if (iComputeVerticalScrollOffset >= i10 || this.controlsVisible) {
                return;
            }
            onShow();
            this.controlsVisible = true;
        }
    }

    public abstract void onShow();
}
