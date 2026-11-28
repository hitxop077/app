package net.one97.paytm.common.widgets;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class GU39Hcg extends RecyclerView.U080F {
    public int gmzPK;
    public final Rect njNibPNp;
    public Drawable vo5p9AUA;
    public boolean zYD7SXW6;

    public GU39Hcg(Drawable drawable) {
        this(1, drawable, false);
    }

    private void aXYSYCVY(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount() - (this.zYD7SXW6 ? 1 : 0);
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.njNibPNp);
            int iRound = this.njNibPNp.bottom + Math.round(B7egvu.f4bPf(childAt));
            this.vo5p9AUA.setBounds(paddingLeft, iRound - this.vo5p9AUA.getIntrinsicHeight(), width, iRound);
            this.vo5p9AUA.draw(canvas);
        }
        canvas.restore();
    }

    private void eszJ2B0a(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount() - (this.zYD7SXW6 ? 1 : 0);
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.njNibPNp);
            int iRound = this.njNibPNp.right + Math.round(B7egvu.d3penA(childAt));
            this.vo5p9AUA.setBounds(iRound - this.vo5p9AUA.getIntrinsicWidth(), paddingTop, iRound, height);
            this.vo5p9AUA.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int i10 = this.gmzPK;
        if (i10 == 1) {
            rect.set(0, 0, 0, this.vo5p9AUA.getIntrinsicHeight());
        } else if (i10 == 0) {
            rect.set(0, 0, this.vo5p9AUA.getIntrinsicWidth(), 0);
        } else {
            rect.set(0, 0, this.vo5p9AUA.getIntrinsicWidth(), this.vo5p9AUA.getIntrinsicHeight());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int i10 = this.gmzPK;
        if (i10 == 1 || i10 == 2) {
            aXYSYCVY(canvas, recyclerView);
        }
        int i11 = this.gmzPK;
        if (i11 == 0 || i11 == 2) {
            eszJ2B0a(canvas, recyclerView);
        }
    }

    public GU39Hcg(int i10, Drawable drawable, boolean z10) {
        this.njNibPNp = new Rect();
        this.vo5p9AUA = drawable;
        this.gmzPK = i10;
        this.zYD7SXW6 = z10;
    }
}
