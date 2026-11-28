package p241hq;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR extends RecyclerView.U080F {
    public final Drawable njNibPNp;
    public final int vo5p9AUA;

    public MY3jR(Drawable mDivider, int i10) {
        Intrinsics.checkNotNullParameter(mDivider, "mDivider");
        this.njNibPNp = mDivider;
        this.vo5p9AUA = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.IMpOqqn state) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        int childCount = parent.getChildCount();
        int i10 = this.vo5p9AUA;
        int i11 = childCount - 2;
        if (i10 > i11) {
            return;
        }
        while (true) {
            View childAt = parent.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) layoutParams)).bottomMargin;
            this.njNibPNp.setBounds(paddingLeft, bottom, width, this.njNibPNp.getIntrinsicHeight() + bottom);
            this.njNibPNp.draw(canvas);
            if (i10 == i11) {
                return;
            } else {
                i10++;
            }
        }
    }

    public /* synthetic */ MY3jR(Drawable drawable, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, (i11 & 2) != 0 ? 0 : i10);
    }
}
