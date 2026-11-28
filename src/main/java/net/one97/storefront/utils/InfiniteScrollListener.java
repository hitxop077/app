package net.one97.storefront.utils;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class InfiniteScrollListener extends RecyclerView.AXWzg4r {
    private static final int ITEM_THRESOLD = 4;

    public abstract boolean hasMore();

    public abstract boolean isRequesting();

    public abstract void onLoadMore();

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        super.onScrolled(recyclerView, i10, i11);
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (isRequesting() || !hasMore() || itemCount <= 0 || iFindLastVisibleItemPosition + 4 < itemCount) {
                return;
            }
            onLoadMore();
        }
    }
}
