package net.one97.storefront.view.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ItemOffsetDecoration extends RecyclerView.U080F {
    private int mItemOffset;

    public ItemOffsetDecoration(int i10) {
        this.mItemOffset = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        if (recyclerView.getChildAdapterPosition(view) % 2 == 0) {
            rect.right = this.mItemOffset;
        } else {
            rect.left = this.mItemOffset;
        }
    }
}
