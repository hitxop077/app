package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends RecyclerView.AXWzg4r {
    public final ViewPager2 aXYSYCVY;
    public MY3jR dUI84;
    public final RecyclerView eLbhX59K;
    public ViewPager2.HicDZW eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public boolean q1ORKN;
    public boolean qLLw0g;
    public int rjljd6i;
    public boolean uTIfLNK0;
    public final LinearLayoutManager zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public float aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;

        public void eszJ2B0a() {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = 0.0f;
            this.eLbhX59K = 0;
        }
    }

    public XbU7b(ViewPager2 viewPager2) {
        this.aXYSYCVY = viewPager2;
        RecyclerView recyclerView = viewPager2.i2VlO;
        this.eLbhX59K = recyclerView;
        this.zDWsfFRp = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.dUI84 = new MY3jR();
        resetState();
    }

    private void resetState() {
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
        this.dUI84.eszJ2B0a();
        this.oZ7qYn = -1;
        this.rjljd6i = -1;
        this.zPJpxWz = false;
        this.qLLw0g = false;
        this.uTIfLNK0 = false;
        this.q1ORKN = false;
    }

    public final void aXYSYCVY(int i10) {
        ViewPager2.HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW != null) {
            hicDZW.onPageSelected(i10);
        }
    }

    public boolean dUI84() {
        return this.osx7Pl0E == 1;
    }

    public final void eLbhX59K(int i10) {
        if ((this.ivfTYNl == 3 && this.osx7Pl0E == 0) || this.osx7Pl0E == i10) {
            return;
        }
        this.osx7Pl0E = i10;
        ViewPager2.HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW != null) {
            hicDZW.onPageScrollStateChanged(i10);
        }
    }

    public final void eszJ2B0a(int i10, float f10, int i11) {
        ViewPager2.HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW != null) {
            hicDZW.onPageScrolled(i10, f10, i11);
        }
    }

    public double ivfTYNl() {
        rJCQt16();
        MY3jR mY3jR = this.dUI84;
        return ((double) mY3jR.eszJ2B0a) + ((double) mY3jR.aXYSYCVY);
    }

    public final void mTWLV(boolean z10) {
        this.uTIfLNK0 = z10;
        this.ivfTYNl = z10 ? 4 : 1;
        int i10 = this.rjljd6i;
        if (i10 != -1) {
            this.oZ7qYn = i10;
            this.rjljd6i = -1;
        } else if (this.oZ7qYn == -1) {
            this.oZ7qYn = zDWsfFRp();
        }
        eLbhX59K(1);
    }

    public boolean oZ7qYn() {
        return this.uTIfLNK0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        if (!(this.ivfTYNl == 1 && this.osx7Pl0E == 1) && i10 == 1) {
            mTWLV(false);
            return;
        }
        if (zPJpxWz() && i10 == 2) {
            if (this.qLLw0g) {
                eLbhX59K(2);
                this.zPJpxWz = true;
                return;
            }
            return;
        }
        if (zPJpxWz() && i10 == 0) {
            rJCQt16();
            if (this.qLLw0g) {
                MY3jR mY3jR = this.dUI84;
                if (mY3jR.eLbhX59K == 0) {
                    int i11 = this.oZ7qYn;
                    int i12 = mY3jR.eszJ2B0a;
                    if (i11 != i12) {
                        aXYSYCVY(i12);
                    }
                }
            } else {
                int i13 = this.dUI84.eszJ2B0a;
                if (i13 != -1) {
                    eszJ2B0a(i13, 0.0f, 0);
                }
            }
            eLbhX59K(0);
            resetState();
        }
        if (this.ivfTYNl == 2 && i10 == 0 && this.q1ORKN) {
            rJCQt16();
            MY3jR mY3jR2 = this.dUI84;
            if (mY3jR2.eLbhX59K == 0) {
                int i14 = this.rjljd6i;
                int i15 = mY3jR2.eszJ2B0a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    aXYSYCVY(i15);
                }
                eLbhX59K(0);
                resetState();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        MY3jR mY3jR;
        int i12;
        this.qLLw0g = true;
        rJCQt16();
        if (this.zPJpxWz) {
            this.zPJpxWz = false;
            if (i11 > 0) {
                mY3jR = this.dUI84;
                if (mY3jR.eLbhX59K != 0) {
                    i12 = mY3jR.eszJ2B0a + 1;
                } else {
                    i12 = this.dUI84.eszJ2B0a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.aXYSYCVY.dUI84()) {
                        mY3jR = this.dUI84;
                        if (mY3jR.eLbhX59K != 0) {
                            i12 = mY3jR.eszJ2B0a + 1;
                        }
                    }
                }
                i12 = this.dUI84.eszJ2B0a;
            }
            this.rjljd6i = i12;
            if (this.oZ7qYn != i12) {
                aXYSYCVY(i12);
            }
        } else if (this.ivfTYNl == 0) {
            int i13 = this.dUI84.eszJ2B0a;
            if (i13 == -1) {
                i13 = 0;
            }
            aXYSYCVY(i13);
        }
        MY3jR mY3jR2 = this.dUI84;
        int i14 = mY3jR2.eszJ2B0a;
        if (i14 == -1) {
            i14 = 0;
        }
        eszJ2B0a(i14, mY3jR2.aXYSYCVY, mY3jR2.eLbhX59K);
        MY3jR mY3jR3 = this.dUI84;
        int i15 = mY3jR3.eszJ2B0a;
        int i16 = this.rjljd6i;
        if ((i15 == i16 || i16 == -1) && mY3jR3.eLbhX59K == 0 && this.osx7Pl0E != 1) {
            eLbhX59K(0);
            resetState();
        }
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public void q1ORKN() {
        this.q1ORKN = true;
    }

    public void qLLw0g() {
        this.ivfTYNl = 4;
        mTWLV(true);
    }

    public final void rJCQt16() {
        int top;
        MY3jR mY3jR = this.dUI84;
        int iFindFirstVisibleItemPosition = this.zDWsfFRp.findFirstVisibleItemPosition();
        mY3jR.eszJ2B0a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            mY3jR.eszJ2B0a();
            return;
        }
        View viewFindViewByPosition = this.zDWsfFRp.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            mY3jR.eszJ2B0a();
            return;
        }
        int leftDecorationWidth = this.zDWsfFRp.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.zDWsfFRp.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.zDWsfFRp.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.zDWsfFRp.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.zDWsfFRp.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.eLbhX59K.getPaddingLeft();
            if (this.aXYSYCVY.dUI84()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.eLbhX59K.getPaddingTop();
        }
        int i10 = -top;
        mY3jR.eLbhX59K = i10;
        if (i10 >= 0) {
            mY3jR.aXYSYCVY = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.MY3jR(this.zDWsfFRp).zDWsfFRp()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(mY3jR.eLbhX59K)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    public boolean rjljd6i() {
        return this.osx7Pl0E == 0;
    }

    public void uTIfLNK0() {
        if (!dUI84() || this.uTIfLNK0) {
            this.uTIfLNK0 = false;
            rJCQt16();
            MY3jR mY3jR = this.dUI84;
            if (mY3jR.eLbhX59K != 0) {
                eLbhX59K(2);
                return;
            }
            int i10 = mY3jR.eszJ2B0a;
            if (i10 != this.oZ7qYn) {
                aXYSYCVY(i10);
            }
            eLbhX59K(0);
            resetState();
        }
    }

    public void uYRSwDm(int i10, boolean z10) {
        this.ivfTYNl = z10 ? 2 : 3;
        this.uTIfLNK0 = false;
        boolean z11 = this.rjljd6i != i10;
        this.rjljd6i = i10;
        eLbhX59K(2);
        if (z11) {
            aXYSYCVY(i10);
        }
    }

    public void yxejkub(ViewPager2.HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW;
    }

    public final int zDWsfFRp() {
        return this.zDWsfFRp.findFirstVisibleItemPosition();
    }

    public final boolean zPJpxWz() {
        int i10 = this.ivfTYNl;
        return i10 == 1 || i10 == 4;
    }
}
