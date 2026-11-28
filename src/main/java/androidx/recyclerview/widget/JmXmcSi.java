package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JmXmcSi {
    public int aXYSYCVY;
    public final Rect eLbhX59K;
    public final RecyclerView.VI3TfJlk eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends JmXmcSi {
        public AAnYcst(RecyclerView.VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk, null);
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int dUI84(View view) {
            return this.eszJ2B0a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int ivfTYNl(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.eszJ2B0a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int jAM6dcNA(View view) {
            this.eszJ2B0a.getTransformedBoundingBox(view, true, this.eLbhX59K);
            return this.eLbhX59K.top;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int oZ7qYn() {
            return this.eszJ2B0a.getHeight();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int osx7Pl0E(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.eszJ2B0a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int q1ORKN() {
            return this.eszJ2B0a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int rJCQt16(View view) {
            this.eszJ2B0a.getTransformedBoundingBox(view, true, this.eLbhX59K);
            return this.eLbhX59K.bottom;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int rjljd6i() {
            return this.eszJ2B0a.getHeight() - this.eszJ2B0a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public void rtsRj(int i10) {
            this.eszJ2B0a.offsetChildrenVertical(i10);
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int uTIfLNK0() {
            return this.eszJ2B0a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int uYRSwDm() {
            return this.eszJ2B0a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int yxejkub() {
            return (this.eszJ2B0a.getHeight() - this.eszJ2B0a.getPaddingTop()) - this.eszJ2B0a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int zDWsfFRp(View view) {
            return this.eszJ2B0a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int zPJpxWz() {
            return this.eszJ2B0a.getPaddingBottom();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JmXmcSi {
        public MY3jR(RecyclerView.VI3TfJlk vI3TfJlk) {
            super(vI3TfJlk, null);
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int dUI84(View view) {
            return this.eszJ2B0a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int ivfTYNl(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.eszJ2B0a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int jAM6dcNA(View view) {
            this.eszJ2B0a.getTransformedBoundingBox(view, true, this.eLbhX59K);
            return this.eLbhX59K.left;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int oZ7qYn() {
            return this.eszJ2B0a.getWidth();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int osx7Pl0E(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.eszJ2B0a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int q1ORKN() {
            return this.eszJ2B0a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int rJCQt16(View view) {
            this.eszJ2B0a.getTransformedBoundingBox(view, true, this.eLbhX59K);
            return this.eLbhX59K.right;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int rjljd6i() {
            return this.eszJ2B0a.getWidth() - this.eszJ2B0a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public void rtsRj(int i10) {
            this.eszJ2B0a.offsetChildrenHorizontal(i10);
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int uTIfLNK0() {
            return this.eszJ2B0a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int uYRSwDm() {
            return this.eszJ2B0a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int yxejkub() {
            return (this.eszJ2B0a.getWidth() - this.eszJ2B0a.getPaddingLeft()) - this.eszJ2B0a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int zDWsfFRp(View view) {
            return this.eszJ2B0a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.JmXmcSi
        public int zPJpxWz() {
            return this.eszJ2B0a.getPaddingRight();
        }
    }

    public /* synthetic */ JmXmcSi(RecyclerView.VI3TfJlk vI3TfJlk, MY3jR mY3jR) {
        this(vI3TfJlk);
    }

    public static JmXmcSi aXYSYCVY(RecyclerView.VI3TfJlk vI3TfJlk, int i10) {
        if (i10 == 0) {
            return eszJ2B0a(vI3TfJlk);
        }
        if (i10 == 1) {
            return eLbhX59K(vI3TfJlk);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static JmXmcSi eLbhX59K(RecyclerView.VI3TfJlk vI3TfJlk) {
        return new AAnYcst(vI3TfJlk);
    }

    public static JmXmcSi eszJ2B0a(RecyclerView.VI3TfJlk vI3TfJlk) {
        return new MY3jR(vI3TfJlk);
    }

    public abstract int dUI84(View view);

    public abstract int ivfTYNl(View view);

    public abstract int jAM6dcNA(View view);

    public int mTWLV() {
        if (Integer.MIN_VALUE == this.aXYSYCVY) {
            return 0;
        }
        return yxejkub() - this.aXYSYCVY;
    }

    public abstract int oZ7qYn();

    public abstract int osx7Pl0E(View view);

    public void oyaOvpOs() {
        this.aXYSYCVY = yxejkub();
    }

    public abstract int q1ORKN();

    public RecyclerView.VI3TfJlk qLLw0g() {
        return this.eszJ2B0a;
    }

    public abstract int rJCQt16(View view);

    public abstract int rjljd6i();

    public abstract void rtsRj(int i10);

    public abstract int uTIfLNK0();

    public abstract int uYRSwDm();

    public abstract int yxejkub();

    public abstract int zDWsfFRp(View view);

    public abstract int zPJpxWz();

    public JmXmcSi(RecyclerView.VI3TfJlk vI3TfJlk) {
        this.aXYSYCVY = Integer.MIN_VALUE;
        this.eLbhX59K = new Rect();
        this.eszJ2B0a = vI3TfJlk;
    }
}
