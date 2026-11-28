package y5za1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends N1vNRFSd {
        public final /* synthetic */ CarouselLayoutManager aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.aXYSYCVY = carouselLayoutManager;
        }

        @Override // y5za1.N1vNRFSd
        public int dUI84() {
            return this.aXYSYCVY.getHeight() - this.aXYSYCVY.getPaddingBottom();
        }

        @Override // y5za1.N1vNRFSd
        public void eszJ2B0a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.left;
            float f11 = rectF3.left;
            if (f10 < f11 && rectF2.right > f11) {
                float f12 = f11 - f10;
                rectF.left += f12;
                rectF2.left += f12;
            }
            float f13 = rectF2.right;
            float f14 = rectF3.right;
            if (f13 <= f14 || rectF2.left >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.right = Math.max(rectF.right - f15, rectF.left);
            rectF2.right = Math.max(rectF2.right - f15, rectF2.left);
        }

        @Override // y5za1.N1vNRFSd
        public float ivfTYNl(RecyclerView.LayoutParams layoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        }

        public int mTWLV(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.aXYSYCVY.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        @Override // y5za1.N1vNRFSd
        public int oZ7qYn() {
            return this.aXYSYCVY.oFBLnx7() ? rjljd6i() : zPJpxWz();
        }

        @Override // y5za1.N1vNRFSd
        public RectF osx7Pl0E(float f10, float f11, float f12, float f13) {
            return new RectF(f13, 0.0f, f11 - f13, f10);
        }

        @Override // y5za1.N1vNRFSd
        public int q1ORKN() {
            return this.aXYSYCVY.getPaddingTop();
        }

        @Override // y5za1.N1vNRFSd
        public int qLLw0g() {
            return this.aXYSYCVY.oFBLnx7() ? zPJpxWz() : rjljd6i();
        }

        @Override // y5za1.N1vNRFSd
        public int rjljd6i() {
            return 0;
        }

        @Override // y5za1.N1vNRFSd
        public void uTIfLNK0(View view, int i10, int i11) {
            int iQ1ORKN = q1ORKN();
            this.aXYSYCVY.layoutDecoratedWithMargins(view, i10, iQ1ORKN, i11, iQ1ORKN + mTWLV(view));
        }

        @Override // y5za1.N1vNRFSd
        public void uYRSwDm(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // y5za1.N1vNRFSd
        public void yxejkub(View view, Rect rect, float f10, float f11) {
            view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
        }

        @Override // y5za1.N1vNRFSd
        public int zPJpxWz() {
            return this.aXYSYCVY.getWidth();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public final /* synthetic */ CarouselLayoutManager aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, CarouselLayoutManager carouselLayoutManager) {
            super(i10, null);
            this.aXYSYCVY = carouselLayoutManager;
        }

        @Override // y5za1.N1vNRFSd
        public int dUI84() {
            return this.aXYSYCVY.getHeight();
        }

        @Override // y5za1.N1vNRFSd
        public void eszJ2B0a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f10 = rectF2.top;
            float f11 = rectF3.top;
            if (f10 < f11 && rectF2.bottom > f11) {
                float f12 = f11 - f10;
                rectF.top += f12;
                rectF3.top += f12;
            }
            float f13 = rectF2.bottom;
            float f14 = rectF3.bottom;
            if (f13 <= f14 || rectF2.top >= f14) {
                return;
            }
            float f15 = f13 - f14;
            rectF.bottom = Math.max(rectF.bottom - f15, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f15, rectF2.top);
        }

        @Override // y5za1.N1vNRFSd
        public float ivfTYNl(RecyclerView.LayoutParams layoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }

        public int mTWLV(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return this.aXYSYCVY.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        }

        @Override // y5za1.N1vNRFSd
        public int oZ7qYn() {
            return dUI84();
        }

        @Override // y5za1.N1vNRFSd
        public RectF osx7Pl0E(float f10, float f11, float f12, float f13) {
            return new RectF(0.0f, f12, f11, f10 - f12);
        }

        @Override // y5za1.N1vNRFSd
        public int q1ORKN() {
            return 0;
        }

        @Override // y5za1.N1vNRFSd
        public int qLLw0g() {
            return q1ORKN();
        }

        @Override // y5za1.N1vNRFSd
        public int rjljd6i() {
            return this.aXYSYCVY.getPaddingLeft();
        }

        @Override // y5za1.N1vNRFSd
        public void uTIfLNK0(View view, int i10, int i11) {
            int iRjljd6i = rjljd6i();
            this.aXYSYCVY.layoutDecoratedWithMargins(view, iRjljd6i, i10, iRjljd6i + mTWLV(view), i11);
        }

        @Override // y5za1.N1vNRFSd
        public void uYRSwDm(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // y5za1.N1vNRFSd
        public void yxejkub(View view, Rect rect, float f10, float f11) {
            view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
        }

        @Override // y5za1.N1vNRFSd
        public int zPJpxWz() {
            return this.aXYSYCVY.getWidth() - this.aXYSYCVY.getPaddingRight();
        }
    }

    public /* synthetic */ N1vNRFSd(int i10, MY3jR mY3jR) {
        this(i10);
    }

    public static N1vNRFSd aXYSYCVY(CarouselLayoutManager carouselLayoutManager) {
        return new AAnYcst(0, carouselLayoutManager);
    }

    public static N1vNRFSd eLbhX59K(CarouselLayoutManager carouselLayoutManager, int i10) {
        if (i10 == 0) {
            return aXYSYCVY(carouselLayoutManager);
        }
        if (i10 == 1) {
            return zDWsfFRp(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static N1vNRFSd zDWsfFRp(CarouselLayoutManager carouselLayoutManager) {
        return new MY3jR(1, carouselLayoutManager);
    }

    public abstract int dUI84();

    public abstract void eszJ2B0a(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract float ivfTYNl(RecyclerView.LayoutParams layoutParams);

    public abstract int oZ7qYn();

    public abstract RectF osx7Pl0E(float f10, float f11, float f12, float f13);

    public abstract int q1ORKN();

    public abstract int qLLw0g();

    public abstract int rjljd6i();

    public abstract void uTIfLNK0(View view, int i10, int i11);

    public abstract void uYRSwDm(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract void yxejkub(View view, Rect rect, float f10, float f11);

    public abstract int zPJpxWz();

    public N1vNRFSd(int i10) {
        this.eszJ2B0a = i10;
    }
}
