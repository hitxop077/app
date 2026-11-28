package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI extends RecyclerView.U080F {
    public static final int[] zYD7SXW6 = {R.attr.listDivider};
    public final Rect gmzPK = new Rect();
    public Drawable njNibPNp;
    public int vo5p9AUA;

    public Lx1jI(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(zYD7SXW6);
        this.njNibPNp = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        zDWsfFRp(i10);
    }

    public final void aXYSYCVY(Canvas canvas, RecyclerView recyclerView) {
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
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.gmzPK);
            int iRound = this.gmzPK.bottom + Math.round(childAt.getTranslationY());
            this.njNibPNp.setBounds(paddingLeft, iRound - this.njNibPNp.getIntrinsicHeight(), width, iRound);
            this.njNibPNp.draw(canvas);
        }
        canvas.restore();
    }

    public void eLbhX59K(Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.njNibPNp = drawable;
    }

    public final void eszJ2B0a(Canvas canvas, RecyclerView recyclerView) {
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
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.gmzPK);
            int iRound = this.gmzPK.right + Math.round(childAt.getTranslationX());
            this.njNibPNp.setBounds(iRound - this.njNibPNp.getIntrinsicWidth(), paddingTop, iRound, height);
            this.njNibPNp.draw(canvas);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        Drawable drawable = this.njNibPNp;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.vo5p9AUA == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        if (recyclerView.getLayoutManager() == null || this.njNibPNp == null) {
            return;
        }
        if (this.vo5p9AUA == 1) {
            aXYSYCVY(canvas, recyclerView);
        } else {
            eszJ2B0a(canvas, recyclerView);
        }
    }

    public void zDWsfFRp(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.vo5p9AUA = i10;
    }
}
