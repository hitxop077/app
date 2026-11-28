package net.one97.paytm.common.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class JQAVH extends RecyclerView.U080F {
    public int gmzPK;
    public Context njNibPNp;
    public Drawable vo5p9AUA;

    public JQAVH(Context context, Drawable drawable, int i10) {
        this.njNibPNp = context;
        this.vo5p9AUA = drawable;
        this.gmzPK = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            this.vo5p9AUA.setBounds(this.gmzPK + paddingLeft, bottom, width, this.vo5p9AUA.getIntrinsicHeight() + bottom);
            this.vo5p9AUA.draw(canvas);
        }
    }
}
