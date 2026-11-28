package com.paytm.android.chat.utils;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ extends RecyclerView.U080F {
    public final int fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public RkdvoZ(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = i14;
        this.fdmP9GD = i15;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            outRect.left = this.njNibPNp;
            outRect.right = this.vo5p9AUA;
            return;
        }
        RecyclerView.GU39Hcg adapter = parent.getAdapter();
        if (childAdapterPosition == (adapter != null ? adapter.getItemCount() : 0) - 1) {
            outRect.left = this.xINpNt2d;
            outRect.right = this.fdmP9GD;
        } else {
            outRect.left = this.gmzPK;
            outRect.right = this.zYD7SXW6;
        }
    }
}
