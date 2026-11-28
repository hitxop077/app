package p629uj;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends RecyclerView.U080F {
    public final int njNibPNp;

    public MY3jR(int i10) {
        this.njNibPNp = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        outRect.bottom = this.njNibPNp;
    }
}
