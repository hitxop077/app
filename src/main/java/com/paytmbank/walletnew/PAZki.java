package com.paytmbank.walletnew;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PAZki extends RecyclerView.U080F {
    public MY3jR njNibPNp;
    public int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean a(int i10);

        int uYRSwDm(int i10);

        int yxejkub(int i10);

        void zDWsfFRp(View view, int i10);
    }

    public PAZki(MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    public final View aXYSYCVY(RecyclerView recyclerView, int i10, int i11) {
        int i12 = 0;
        while (i12 < recyclerView.getChildCount()) {
            View childAt = recyclerView.getChildAt(i12);
            if ((childAt.getTop() > 0 ? childAt.getBottom() + ((i11 == i12 || !this.njNibPNp.a(recyclerView.getChildAdapterPosition(childAt))) ? 0 : this.vo5p9AUA - childAt.getHeight()) : childAt.getBottom()) > i10 && childAt.getTop() <= i10) {
                return childAt;
            }
            i12++;
        }
        return null;
    }

    public final void eLbhX59K(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        view.draw(canvas);
        canvas.restore();
    }

    public final View eszJ2B0a(int i10, RecyclerView recyclerView) {
        int iUYRSwDm = this.njNibPNp.uYRSwDm(i10);
        if (iUYRSwDm == -1) {
            return null;
        }
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(iUYRSwDm, (ViewGroup) recyclerView, false);
        this.njNibPNp.zDWsfFRp(viewInflate, i10);
        return viewInflate;
    }

    public final void ivfTYNl(ViewGroup viewGroup, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        this.vo5p9AUA = measuredHeight;
        view.layout(0, 0, measuredWidth, measuredHeight);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int childAdapterPosition;
        int iYxejkub;
        View viewEszJ2B0a;
        super.onDrawOver(canvas, recyclerView, iMpOqqn);
        View childAt = recyclerView.getChildAt(0);
        if (childAt == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(childAt)) == -1 || (viewEszJ2B0a = eszJ2B0a((iYxejkub = this.njNibPNp.yxejkub(childAdapterPosition)), recyclerView)) == null) {
            return;
        }
        ivfTYNl(recyclerView, viewEszJ2B0a);
        View viewAXYSYCVY = aXYSYCVY(recyclerView, viewEszJ2B0a.getBottom(), iYxejkub);
        if (viewAXYSYCVY == null || !this.njNibPNp.a(recyclerView.getChildAdapterPosition(viewAXYSYCVY))) {
            eLbhX59K(canvas, viewEszJ2B0a);
        } else {
            zDWsfFRp(canvas, viewEszJ2B0a, viewAXYSYCVY);
        }
    }

    public final void zDWsfFRp(Canvas canvas, View view, View view2) {
        canvas.save();
        canvas.translate(0.0f, view2.getTop() - view.getHeight());
        view.draw(canvas);
        canvas.restore();
    }
}
