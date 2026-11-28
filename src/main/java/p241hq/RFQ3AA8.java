package p241hq;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 extends RecyclerView.U080F {
    public boolean gmzPK;
    public Rect njNibPNp;
    public boolean vo5p9AUA;
    public int xINpNt2d;
    public boolean zYD7SXW6;

    public RFQ3AA8(int i10, int i11, int i12, int i13, boolean z10) {
        this.njNibPNp = new Rect(i10, i11, i12, i13);
        this.vo5p9AUA = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.gmzPK) {
            if (parent.getChildAdapterPosition(view) == state.aXYSYCVY() - 1) {
                Rect rect = this.njNibPNp;
                outRect.right = rect != null ? rect.right : 0;
                return;
            }
            return;
        }
        if (this.vo5p9AUA) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition != state.aXYSYCVY() - 1 || childAdapterPosition == 10) {
                Rect rect2 = this.njNibPNp;
                outRect.right = rect2 != null ? rect2.right : 0;
            } else {
                Rect rect3 = this.njNibPNp;
                outRect.right = (rect3 != null ? rect3.right : 0) * 2;
            }
            if (childAdapterPosition == 0) {
                Rect rect4 = this.njNibPNp;
                outRect.left = (rect4 != null ? rect4.left : 0) * 2;
            } else {
                Rect rect5 = this.njNibPNp;
                outRect.left = rect5 != null ? rect5.left : 0;
            }
            Rect rect6 = this.njNibPNp;
            outRect.top = rect6 != null ? rect6.top : 0;
            outRect.bottom = rect6 != null ? rect6.bottom : 0;
            return;
        }
        int childAdapterPosition2 = parent.getChildAdapterPosition(view);
        int iAXYSYCVY = state.aXYSYCVY();
        if (childAdapterPosition2 == 0 || childAdapterPosition2 == 1) {
            Rect rect7 = this.njNibPNp;
            outRect.top = (rect7 != null ? rect7.top : 0) + ((rect7 != null ? rect7.top : 0) / 4);
        } else {
            Rect rect8 = this.njNibPNp;
            outRect.top = rect8 != null ? rect8.top : 0;
        }
        Rect rect9 = this.njNibPNp;
        outRect.right = rect9 != null ? rect9.right : 0;
        outRect.bottom = rect9 != null ? rect9.bottom : 0;
        outRect.left = rect9 != null ? rect9.left : 0;
        if (!this.zYD7SXW6 || iAXYSYCVY <= 2) {
            return;
        }
        if (iAXYSYCVY % 2 != 0) {
            if (iAXYSYCVY <= 2 || childAdapterPosition2 != iAXYSYCVY - 1) {
                return;
            }
            outRect.bottom = this.xINpNt2d;
            return;
        }
        if (iAXYSYCVY > 2 && childAdapterPosition2 == iAXYSYCVY - 1) {
            outRect.bottom = this.xINpNt2d;
        } else {
            if (iAXYSYCVY <= 2 || childAdapterPosition2 != iAXYSYCVY - 2) {
                return;
            }
            outRect.bottom = this.xINpNt2d;
        }
    }

    public RFQ3AA8(int i10, int i11, int i12, int i13, boolean z10, int i14) {
        this.njNibPNp = new Rect(i10, i11, i12, i13);
        this.zYD7SXW6 = z10;
        this.xINpNt2d = i14;
    }

    public RFQ3AA8(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        this.njNibPNp = new Rect(i10, i11, i12, i13);
        this.gmzPK = z11;
    }
}
