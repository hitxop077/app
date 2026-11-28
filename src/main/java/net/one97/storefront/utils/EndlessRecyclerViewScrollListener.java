package net.one97.storefront.utils;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class EndlessRecyclerViewScrollListener extends RecyclerView.AXWzg4r {
    private int currentPage;
    private boolean loading;
    RecyclerView.VI3TfJlk mLayoutManager;
    private int previousTotalItemCount;
    private int startingPageIndex;
    private int visibleThreshold;

    public EndlessRecyclerViewScrollListener(LinearLayoutManager linearLayoutManager) {
        this.visibleThreshold = 5;
        this.currentPage = 0;
        this.previousTotalItemCount = 0;
        this.loading = true;
        this.startingPageIndex = 0;
        this.mLayoutManager = linearLayoutManager;
    }

    private int getLastVisibleItem(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (i11 == 0 || iArr[i11] > i10) {
                i10 = iArr[i11];
            }
        }
        return i10;
    }

    public abstract void onLoadMore(int i10, int i11, RecyclerView recyclerView);

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        int iFindLastVisibleItemPosition;
        int itemCount = this.mLayoutManager.getItemCount();
        RecyclerView.VI3TfJlk vI3TfJlk = this.mLayoutManager;
        if (vI3TfJlk instanceof StaggeredGridLayoutManager) {
            iFindLastVisibleItemPosition = getLastVisibleItem(((StaggeredGridLayoutManager) vI3TfJlk).aNB31q(null));
        } else if (vI3TfJlk instanceof GridLayoutManager) {
            iFindLastVisibleItemPosition = ((GridLayoutManager) vI3TfJlk).findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = vI3TfJlk instanceof LinearLayoutManager ? ((LinearLayoutManager) vI3TfJlk).findLastVisibleItemPosition() : 0;
        }
        if (itemCount < this.previousTotalItemCount) {
            this.currentPage = this.startingPageIndex;
            this.previousTotalItemCount = itemCount;
            if (itemCount == 0) {
                this.loading = true;
            }
        }
        if (this.loading && itemCount > this.previousTotalItemCount) {
            this.loading = false;
            this.previousTotalItemCount = itemCount;
        }
        if (iFindLastVisibleItemPosition + this.visibleThreshold > itemCount) {
            int i12 = this.currentPage + 1;
            this.currentPage = i12;
            onLoadMore(i12, itemCount, recyclerView);
            this.loading = true;
        }
    }

    public void resetState() {
        this.currentPage = this.startingPageIndex;
        this.previousTotalItemCount = 0;
        this.loading = true;
    }

    public EndlessRecyclerViewScrollListener(GridLayoutManager gridLayoutManager) {
        this.visibleThreshold = 5;
        this.currentPage = 0;
        this.previousTotalItemCount = 0;
        this.loading = true;
        this.startingPageIndex = 0;
        this.mLayoutManager = gridLayoutManager;
        this.visibleThreshold = 5 * gridLayoutManager.getSpanCount();
    }

    public EndlessRecyclerViewScrollListener(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.visibleThreshold = 5;
        this.currentPage = 0;
        this.previousTotalItemCount = 0;
        this.loading = true;
        this.startingPageIndex = 0;
        this.mLayoutManager = staggeredGridLayoutManager;
        this.visibleThreshold = 5 * staggeredGridLayoutManager.getSpanCount();
    }
}
