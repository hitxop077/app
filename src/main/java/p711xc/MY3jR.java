package p711xc;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR extends RecyclerView.U080F {
    public InterfaceC2333MY3jR njNibPNp;
    public int vo5p9AUA;

    /* JADX INFO: renamed from: xc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2333MY3jR {
        int aXYSYCVY(int i10);

        boolean eLbhX59K(int i10);

        void ivfTYNl(View view, int i10);

        int osx7Pl0E(int i10);
    }

    public MY3jR(InterfaceC2333MY3jR interfaceC2333MY3jR) {
        this.njNibPNp = interfaceC2333MY3jR;
    }

    public final void aXYSYCVY(ViewGroup viewGroup, View view) {
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        this.vo5p9AUA = measuredHeight;
        view.layout(0, 0, measuredWidth, measuredHeight);
    }

    public final View eLbhX59K(RecyclerView recyclerView, int i10, int i11) {
        int i12 = 0;
        while (i12 < recyclerView.getChildCount()) {
            View childAt = recyclerView.getChildAt(i12);
            if ((childAt.getTop() > 0 ? childAt.getBottom() + ((i11 == i12 || !this.njNibPNp.eLbhX59K(recyclerView.getChildAdapterPosition(childAt))) ? 0 : this.vo5p9AUA - childAt.getHeight()) : childAt.getBottom()) > i10 && childAt.getTop() <= i10) {
                return childAt;
            }
            i12++;
        }
        return null;
    }

    public final void eszJ2B0a(Canvas canvas, View view) {
        canvas.save();
        canvas.translate(0.0f, 0.0f);
        view.draw(canvas);
        canvas.restore();
    }

    public final void ivfTYNl(Canvas canvas, View view, View view2) {
        canvas.save();
        canvas.translate(0.0f, view2.getTop() - view.getHeight());
        view.draw(canvas);
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int childAdapterPosition;
        super.onDrawOver(canvas, recyclerView, iMpOqqn);
        View childAt = recyclerView.getChildAt(0);
        if (childAt == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(childAt)) == -1) {
            return;
        }
        int iAXYSYCVY = this.njNibPNp.aXYSYCVY(childAdapterPosition);
        View viewZDWsfFRp = zDWsfFRp(iAXYSYCVY, recyclerView);
        aXYSYCVY(recyclerView, viewZDWsfFRp);
        View viewELbhX59K = eLbhX59K(recyclerView, viewZDWsfFRp.getBottom(), iAXYSYCVY);
        if (viewELbhX59K == null || !this.njNibPNp.eLbhX59K(recyclerView.getChildAdapterPosition(viewELbhX59K))) {
            eszJ2B0a(canvas, viewZDWsfFRp);
        } else {
            ivfTYNl(canvas, viewZDWsfFRp, viewELbhX59K);
        }
    }

    public final View zDWsfFRp(int i10, RecyclerView recyclerView) {
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(this.njNibPNp.osx7Pl0E(i10), (ViewGroup) recyclerView, false);
        this.njNibPNp.ivfTYNl(viewInflate, i10);
        return viewInflate;
    }
}
