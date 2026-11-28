package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.Jg4Z0Io9;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ViewPager2 extends ViewGroup {
    public static boolean nhkrxQ = true;
    public androidx.viewpager2.widget.AAnYcst bBHqyf;
    public androidx.viewpager2.widget.N1vNRFSd cOkM2;
    public androidx.viewpager2.widget.XbU7b ca3iT;
    public Parcelable dNE3s;
    public RecyclerView.JQAVH fdmP9GD;
    public androidx.viewpager2.widget.AAnYcst gmzPK;
    public RecyclerView i2VlO;
    public N1vNRFSd kEFka3;
    public boolean lw3QOa;
    public final Rect njNibPNp;
    public int pz7TsV;
    public int qLTwSRg;
    public RecyclerView.VVpVRy sRtu3PUY;
    public final Rect vo5p9AUA;
    public LinearLayoutManager vskcqLTQ;
    public boolean xINpNt2d;
    public androidx.viewpager2.widget.RFQ3AA8 xnFvJEz;
    public boolean ytgMq;
    public int zYD7SXW6;
    public Jg4Z0Io9 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends HicDZW {
        public AAnYcst() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                ViewPager2.this.jAM6dcNA();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.zYD7SXW6 != i10) {
                viewPager2.zYD7SXW6 = i10;
                viewPager2.kEFka3.jAM6dcNA();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS extends Jg4Z0Io9 {
        public Bv3FS() {
        }

        @Override // androidx.recyclerview.widget.Jg4Z0Io9, androidx.recyclerview.widget.RkdvoZ
        public View findSnapView(RecyclerView.VI3TfJlk vI3TfJlk) {
            if (ViewPager2.this.osx7Pl0E()) {
                return null;
            }
            return super.findSnapView(vI3TfJlk);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends LinearLayoutManager {
        public GU39Hcg(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(RecyclerView.IMpOqqn iMpOqqn, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(iMpOqqn, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
        public void onInitializeAccessibilityNodeInfo(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(jg4Z0Io9, iMpOqqn, lksRT6);
            ViewPager2.this.kEFka3.zPJpxWz(lksRT6);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
        public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, View view, LksRT6 lksRT6) {
            ViewPager2.this.kEFka3.qLLw0g(view, lksRT6);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
        public boolean performAccessibilityAction(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10, Bundle bundle) {
            return ViewPager2.this.kEFka3.aXYSYCVY(i10) ? ViewPager2.this.kEFka3.q1ORKN(i10) : super.performAccessibilityAction(jg4Z0Io9, iMpOqqn, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends N1vNRFSd {
        public final PGzD6265 aXYSYCVY;
        public final PGzD6265 eLbhX59K;
        public RecyclerView.JQAVH zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements PGzD6265 {
            public AAnYcst() {
            }

            @Override // n61oxo9k.PGzD6265
            public boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
                JQAVH.this.c1pvtY(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements PGzD6265 {
            public MY3jR() {
            }

            @Override // n61oxo9k.PGzD6265
            public boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
                JQAVH.this.c1pvtY(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 extends W7Cnq5 {
            public RFQ3AA8() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.W7Cnq5, androidx.recyclerview.widget.RecyclerView.JQAVH
            public void onChanged() {
                JQAVH.this.eImdmIyv();
            }
        }

        public JQAVH() {
            super(ViewPager2.this, null);
            this.aXYSYCVY = new MY3jR();
            this.eLbhX59K = new AAnYcst();
        }

        public final void bsO5Vo(View view, LksRT6 lksRT6) {
            lksRT6.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.vskcqLTQ.getPosition(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.vskcqLTQ.getPosition(view) : 0, 1, false, false));
        }

        public void c1pvtY(int i10) {
            if (ViewPager2.this.oZ7qYn()) {
                ViewPager2.this.uTIfLNK0(i10, true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public String dUI84() {
            if (eszJ2B0a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        public void eImdmIyv() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            B7egvu.supclA(viewPager2, R.id.accessibilityActionPageLeft);
            B7egvu.supclA(viewPager2, R.id.accessibilityActionPageRight);
            B7egvu.supclA(viewPager2, R.id.accessibilityActionPageUp);
            B7egvu.supclA(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.oZ7qYn()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.zYD7SXW6 < itemCount - 1) {
                    B7egvu.qCP0O(viewPager2, new LksRT6.MY3jR(R.id.accessibilityActionPageDown, null), null, this.aXYSYCVY);
                }
                if (ViewPager2.this.zYD7SXW6 > 0) {
                    B7egvu.qCP0O(viewPager2, new LksRT6.MY3jR(R.id.accessibilityActionPageUp, null), null, this.eLbhX59K);
                    return;
                }
                return;
            }
            boolean zDUI84 = ViewPager2.this.dUI84();
            int i11 = zDUI84 ? 16908360 : 16908361;
            if (zDUI84) {
                i10 = 16908361;
            }
            if (ViewPager2.this.zYD7SXW6 < itemCount - 1) {
                B7egvu.qCP0O(viewPager2, new LksRT6.MY3jR(i11, null), null, this.aXYSYCVY);
            }
            if (ViewPager2.this.zYD7SXW6 > 0) {
                B7egvu.qCP0O(viewPager2, new LksRT6.MY3jR(i10, null), null, this.eLbhX59K);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean eLbhX59K(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean eszJ2B0a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void ivfTYNl(RecyclerView.GU39Hcg gU39Hcg) {
            eImdmIyv();
            if (gU39Hcg != null) {
                gU39Hcg.registerAdapterDataObserver(this.zDWsfFRp);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void jAM6dcNA() {
            eImdmIyv();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void mTWLV(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(dUI84());
        }

        public final void n84TFkA9(LksRT6 lksRT6) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() != null) {
                itemCount2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    itemCount2 = ViewPager2.this.getAdapter().getItemCount();
                    itemCount = 1;
                } else {
                    itemCount = ViewPager2.this.getAdapter().getItemCount();
                }
            } else {
                itemCount = 0;
                itemCount2 = 0;
            }
            lksRT6.aB0u11(LksRT6.XbU7b.zDWsfFRp(itemCount2, itemCount, false, 0));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void oZ7qYn(androidx.viewpager2.widget.AAnYcst aAnYcst, RecyclerView recyclerView) {
            B7egvu.aB0u11(recyclerView, 2);
            this.zDWsfFRp = new RFQ3AA8();
            if (B7egvu.c1pvtY(ViewPager2.this) == 0) {
                B7egvu.aB0u11(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void osx7Pl0E(RecyclerView.GU39Hcg gU39Hcg) {
            if (gU39Hcg != null) {
                gU39Hcg.unregisterAdapterDataObserver(this.zDWsfFRp);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void oyaOvpOs() {
            eImdmIyv();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void qLLw0g(View view, LksRT6 lksRT6) {
            bsO5Vo(view, lksRT6);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void rJCQt16() {
            eImdmIyv();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void rjljd6i(AccessibilityNodeInfo accessibilityNodeInfo) {
            LksRT6 lksRT6IqeJCB = LksRT6.iqeJCB(accessibilityNodeInfo);
            n84TFkA9(lksRT6IqeJCB);
            sMxPLer(lksRT6IqeJCB);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void rtsRj() {
            eImdmIyv();
        }

        public final void sMxPLer(LksRT6 lksRT6) {
            int itemCount;
            RecyclerView.GU39Hcg adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.oZ7qYn()) {
                return;
            }
            if (ViewPager2.this.zYD7SXW6 > 0) {
                lksRT6.eszJ2B0a(8192);
            }
            if (ViewPager2.this.zYD7SXW6 < itemCount - 1) {
                lksRT6.eszJ2B0a(4096);
            }
            lksRT6.ixFdeR(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean uTIfLNK0(int i10, Bundle bundle) {
            if (!eLbhX59K(i10, bundle)) {
                throw new IllegalStateException();
            }
            c1pvtY(i10 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void uYRSwDm() {
            eImdmIyv();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface Lx1jI {
        void transformPage(View view, float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends W7Cnq5 {
        public MY3jR() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.W7Cnq5, androidx.recyclerview.widget.RecyclerView.JQAVH
        public void onChanged() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.xINpNt2d = true;
            viewPager2.ca3iT.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class N1vNRFSd {
        public N1vNRFSd() {
        }

        public boolean aXYSYCVY(int i10) {
            return false;
        }

        public String dUI84() {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean eLbhX59K(int i10, Bundle bundle) {
            return false;
        }

        public boolean eszJ2B0a() {
            return false;
        }

        public boolean q1ORKN(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean uTIfLNK0(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        public CharSequence yxejkub() {
            throw new IllegalStateException("Not implemented.");
        }

        public boolean zDWsfFRp() {
            return false;
        }

        public /* synthetic */ N1vNRFSd(ViewPager2 viewPager2, MY3jR mY3jR) {
            this();
        }

        public void jAM6dcNA() {
        }

        public void oyaOvpOs() {
        }

        public void rJCQt16() {
        }

        public void rtsRj() {
        }

        public void uYRSwDm() {
        }

        public void ivfTYNl(RecyclerView.GU39Hcg gU39Hcg) {
        }

        public void mTWLV(AccessibilityEvent accessibilityEvent) {
        }

        public void osx7Pl0E(RecyclerView.GU39Hcg gU39Hcg) {
        }

        public void rjljd6i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        public void zPJpxWz(LksRT6 lksRT6) {
        }

        public void oZ7qYn(androidx.viewpager2.widget.AAnYcst aAnYcst, RecyclerView recyclerView) {
        }

        public void qLLw0g(View view, LksRT6 lksRT6) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends HicDZW {
        public RFQ3AA8() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
        public void onPageSelected(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.i2VlO.requestFocus(2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFMiYa implements Runnable {
        public final int njNibPNp;
        public final RecyclerView vo5p9AUA;

        public SFMiYa(int i10, RecyclerView recyclerView) {
            this.njNibPNp = i10;
            this.vo5p9AUA = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.vo5p9AUA.smoothScrollToPosition(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class VVpVRy extends RecyclerView {
        public VVpVRy(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.kEFka3.zDWsfFRp() ? ViewPager2.this.kEFka3.yxejkub() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.zYD7SXW6);
            accessibilityEvent.setToIndex(ViewPager2.this.zYD7SXW6);
            ViewPager2.this.kEFka3.mTWLV(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.oZ7qYn() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.oZ7qYn() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class W7Cnq5 extends RecyclerView.JQAVH {
        public W7Cnq5() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        public /* synthetic */ W7Cnq5(MY3jR mY3jR) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeChanged(int i10, int i11, Object obj) {
            onChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends N1vNRFSd {
        public XbU7b() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean aXYSYCVY(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.oZ7qYn();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean q1ORKN(int i10) {
            if (aXYSYCVY(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public CharSequence yxejkub() {
            if (zDWsfFRp()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public boolean zDWsfFRp() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.N1vNRFSd
        public void zPJpxWz(LksRT6 lksRT6) {
            if (ViewPager2.this.oZ7qYn()) {
                return;
            }
            lksRT6.ajI4U(LksRT6.MY3jR.jAM6dcNA);
            lksRT6.ajI4U(LksRT6.MY3jR.rJCQt16);
            lksRT6.ixFdeR(false);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new Rect();
        this.gmzPK = new androidx.viewpager2.widget.AAnYcst(3);
        this.xINpNt2d = false;
        this.fdmP9GD = new MY3jR();
        this.pz7TsV = -1;
        this.sRtu3PUY = null;
        this.ytgMq = false;
        this.lw3QOa = true;
        this.qLTwSRg = -1;
        ivfTYNl(context, null);
    }

    public boolean aXYSYCVY() {
        return this.xnFvJEz.zDWsfFRp();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.i2VlO.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.i2VlO.canScrollVertically(i10);
    }

    public boolean dUI84() {
        return this.vskcqLTQ.getLayoutDirection() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i10 = ((SavedState) parcelable).njNibPNp;
            sparseArray.put(this.i2VlO.getId(), (Parcelable) sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        q1ORKN();
    }

    public final RecyclerView.Gyx10a eLbhX59K() {
        return new LNd998w();
    }

    public boolean eszJ2B0a() {
        return this.xnFvJEz.aXYSYCVY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.kEFka3.eszJ2B0a() ? this.kEFka3.dUI84() : super.getAccessibilityClassName();
    }

    public RecyclerView.GU39Hcg getAdapter() {
        return this.i2VlO.getAdapter();
    }

    public int getCurrentItem() {
        return this.zYD7SXW6;
    }

    public int getItemDecorationCount() {
        return this.i2VlO.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.qLTwSRg;
    }

    public int getOrientation() {
        return this.vskcqLTQ.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.i2VlO;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.ca3iT.osx7Pl0E();
    }

    public final void ivfTYNl(Context context, AttributeSet attributeSet) {
        this.kEFka3 = nhkrxQ ? new JQAVH() : new XbU7b();
        VVpVRy vVpVRy = new VVpVRy(context);
        this.i2VlO = vVpVRy;
        vVpVRy.setId(B7egvu.qLLw0g());
        this.i2VlO.setDescendantFocusability(131072);
        GU39Hcg gU39Hcg = new GU39Hcg(context);
        this.vskcqLTQ = gU39Hcg;
        this.i2VlO.setLayoutManager(gU39Hcg);
        this.i2VlO.setScrollingTouchSlop(1);
        uYRSwDm(context, attributeSet);
        this.i2VlO.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.i2VlO.addOnChildAttachStateChangeListener(eLbhX59K());
        androidx.viewpager2.widget.XbU7b xbU7b = new androidx.viewpager2.widget.XbU7b(this);
        this.ca3iT = xbU7b;
        this.xnFvJEz = new androidx.viewpager2.widget.RFQ3AA8(this, xbU7b, this.i2VlO);
        Bv3FS bv3FS = new Bv3FS();
        this.zigsCJW = bv3FS;
        bv3FS.attachToRecyclerView(this.i2VlO);
        this.i2VlO.addOnScrollListener(this.ca3iT);
        androidx.viewpager2.widget.AAnYcst aAnYcst = new androidx.viewpager2.widget.AAnYcst(3);
        this.bBHqyf = aAnYcst;
        this.ca3iT.yxejkub(aAnYcst);
        AAnYcst aAnYcst2 = new AAnYcst();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.bBHqyf.eszJ2B0a(aAnYcst2);
        this.bBHqyf.eszJ2B0a(rfq3aa8);
        this.kEFka3.oZ7qYn(this.bBHqyf, this.i2VlO);
        this.bBHqyf.eszJ2B0a(this.gmzPK);
        androidx.viewpager2.widget.N1vNRFSd n1vNRFSd = new androidx.viewpager2.widget.N1vNRFSd(this.vskcqLTQ);
        this.cOkM2 = n1vNRFSd;
        this.bBHqyf.eszJ2B0a(n1vNRFSd);
        RecyclerView recyclerView = this.i2VlO;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    public void jAM6dcNA() {
        Jg4Z0Io9 jg4Z0Io9 = this.zigsCJW;
        if (jg4Z0Io9 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = jg4Z0Io9.findSnapView(this.vskcqLTQ);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.vskcqLTQ.getPosition(viewFindSnapView);
        if (position != this.zYD7SXW6 && getScrollState() == 0) {
            this.bBHqyf.onPageSelected(position);
        }
        this.xINpNt2d = false;
    }

    public final void mTWLV(RecyclerView.GU39Hcg gU39Hcg) {
        if (gU39Hcg != null) {
            gU39Hcg.unregisterAdapterDataObserver(this.fdmP9GD);
        }
    }

    public boolean oZ7qYn() {
        return this.lw3QOa;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.kEFka3.rjljd6i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.i2VlO.getMeasuredWidth();
        int measuredHeight = this.i2VlO.getMeasuredHeight();
        this.njNibPNp.left = getPaddingLeft();
        this.njNibPNp.right = (i12 - i10) - getPaddingRight();
        this.njNibPNp.top = getPaddingTop();
        this.njNibPNp.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.njNibPNp, this.vo5p9AUA);
        RecyclerView recyclerView = this.i2VlO;
        Rect rect = this.vo5p9AUA;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.xINpNt2d) {
            jAM6dcNA();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChild(this.i2VlO, i10, i11);
        int measuredWidth = this.i2VlO.getMeasuredWidth();
        int measuredHeight = this.i2VlO.getMeasuredHeight();
        int measuredState = this.i2VlO.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.pz7TsV = savedState.vo5p9AUA;
        this.dNE3s = savedState.gmzPK;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.i2VlO.getId();
        int i10 = this.pz7TsV;
        if (i10 == -1) {
            i10 = this.zYD7SXW6;
        }
        savedState.vo5p9AUA = i10;
        Parcelable parcelable = this.dNE3s;
        if (parcelable != null) {
            savedState.gmzPK = parcelable;
            return savedState;
        }
        Object adapter = this.i2VlO.getAdapter();
        if (adapter instanceof izbzua8.RFQ3AA8) {
            savedState.gmzPK = ((izbzua8.RFQ3AA8) adapter).eszJ2B0a();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    public boolean osx7Pl0E() {
        return this.xnFvJEz.osx7Pl0E();
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.kEFka3.eLbhX59K(i10, bundle) ? this.kEFka3.uTIfLNK0(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q1ORKN() {
        RecyclerView.GU39Hcg adapter;
        if (this.pz7TsV == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.dNE3s;
        if (parcelable != null) {
            if (adapter instanceof izbzua8.RFQ3AA8) {
                ((izbzua8.RFQ3AA8) adapter).oZ7qYn(parcelable);
            }
            this.dNE3s = null;
        }
        int iMax = Math.max(0, Math.min(this.pz7TsV, adapter.getItemCount() - 1));
        this.zYD7SXW6 = iMax;
        this.pz7TsV = -1;
        this.i2VlO.scrollToPosition(iMax);
        this.kEFka3.uYRSwDm();
    }

    public void qLLw0g() {
        if (this.cOkM2.eszJ2B0a() == null) {
            return;
        }
        double dIvfTYNl = this.ca3iT.ivfTYNl();
        int i10 = (int) dIvfTYNl;
        float f10 = (float) (dIvfTYNl - ((double) i10));
        this.cOkM2.onPageScrolled(i10, f10, Math.round(getPageSize() * f10));
    }

    public void rJCQt16(HicDZW hicDZW) {
        this.gmzPK.aXYSYCVY(hicDZW);
    }

    public final void rjljd6i(RecyclerView.GU39Hcg gU39Hcg) {
        if (gU39Hcg != null) {
            gU39Hcg.registerAdapterDataObserver(this.fdmP9GD);
        }
    }

    public void setAdapter(RecyclerView.GU39Hcg gU39Hcg) {
        RecyclerView.GU39Hcg adapter = this.i2VlO.getAdapter();
        this.kEFka3.osx7Pl0E(adapter);
        mTWLV(adapter);
        this.i2VlO.setAdapter(gU39Hcg);
        this.zYD7SXW6 = 0;
        q1ORKN();
        this.kEFka3.ivfTYNl(gU39Hcg);
        rjljd6i(gU39Hcg);
    }

    public void setCurrentItem(int i10) {
        setCurrentItem(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.kEFka3.rJCQt16();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.qLTwSRg = i10;
        this.i2VlO.requestLayout();
    }

    public void setOrientation(int i10) {
        this.vskcqLTQ.setOrientation(i10);
        this.kEFka3.rtsRj();
    }

    public void setPageTransformer(Lx1jI lx1jI) {
        if (lx1jI != null) {
            if (!this.ytgMq) {
                this.sRtu3PUY = this.i2VlO.getItemAnimator();
                this.ytgMq = true;
            }
            this.i2VlO.setItemAnimator(null);
        } else if (this.ytgMq) {
            this.i2VlO.setItemAnimator(this.sRtu3PUY);
            this.sRtu3PUY = null;
            this.ytgMq = false;
        }
        if (lx1jI == this.cOkM2.eszJ2B0a()) {
            return;
        }
        this.cOkM2.aXYSYCVY(lx1jI);
        qLLw0g();
    }

    public void setUserInputEnabled(boolean z10) {
        this.lw3QOa = z10;
        this.kEFka3.oyaOvpOs();
    }

    public void uTIfLNK0(int i10, boolean z10) {
        RecyclerView.GU39Hcg adapter = getAdapter();
        if (adapter == null) {
            if (this.pz7TsV != -1) {
                this.pz7TsV = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.getItemCount() - 1);
        if (iMin == this.zYD7SXW6 && this.ca3iT.rjljd6i()) {
            return;
        }
        int i11 = this.zYD7SXW6;
        if (iMin == i11 && z10) {
            return;
        }
        double dIvfTYNl = i11;
        this.zYD7SXW6 = iMin;
        this.kEFka3.jAM6dcNA();
        if (!this.ca3iT.rjljd6i()) {
            dIvfTYNl = this.ca3iT.ivfTYNl();
        }
        this.ca3iT.uYRSwDm(iMin, z10);
        if (!z10) {
            this.i2VlO.scrollToPosition(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dIvfTYNl) <= 3.0d) {
            this.i2VlO.smoothScrollToPosition(iMin);
            return;
        }
        this.i2VlO.scrollToPosition(d10 > dIvfTYNl ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.i2VlO;
        recyclerView.post(new SFMiYa(iMin, recyclerView));
    }

    public final void uYRSwDm(Context context, AttributeSet attributeSet) {
        int[] iArr = te5c0u4.MY3jR.ViewPager2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        B7egvu.ajI4U(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(te5c0u4.MY3jR.ViewPager2_android_orientation, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void yxejkub() {
        View viewFindSnapView = this.zigsCJW.findSnapView(this.vskcqLTQ);
        if (viewFindSnapView == null) {
            return;
        }
        int[] iArrCalculateDistanceToFinalSnap = this.zigsCJW.calculateDistanceToFinalSnap(this.vskcqLTQ, viewFindSnapView);
        int i10 = iArrCalculateDistanceToFinalSnap[0];
        if (i10 == 0 && iArrCalculateDistanceToFinalSnap[1] == 0) {
            return;
        }
        this.i2VlO.smoothScrollBy(i10, iArrCalculateDistanceToFinalSnap[1]);
    }

    public boolean zDWsfFRp(float f10) {
        return this.xnFvJEz.ivfTYNl(f10);
    }

    public void zPJpxWz(HicDZW hicDZW) {
        this.gmzPK.eszJ2B0a(hicDZW);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public Parcelable gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            eszJ2B0a(parcel, classLoader);
        }

        public final void eszJ2B0a(Parcel parcel, ClassLoader classLoader) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
            this.gmzPK = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
            parcel.writeParcelable(this.gmzPK, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setCurrentItem(int i10, boolean z10) {
        if (osx7Pl0E()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        uTIfLNK0(i10, z10);
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new Rect();
        this.gmzPK = new androidx.viewpager2.widget.AAnYcst(3);
        this.xINpNt2d = false;
        this.fdmP9GD = new MY3jR();
        this.pz7TsV = -1;
        this.sRtu3PUY = null;
        this.ytgMq = false;
        this.lw3QOa = true;
        this.qLTwSRg = -1;
        ivfTYNl(context, attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class HicDZW {
        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageSelected(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements RecyclerView.Gyx10a {
        public LNd998w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Gyx10a
        public void aXYSYCVY(View view) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Gyx10a
        public void eszJ2B0a(View view) {
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new Rect();
        this.gmzPK = new androidx.viewpager2.widget.AAnYcst(3);
        this.xINpNt2d = false;
        this.fdmP9GD = new MY3jR();
        this.pz7TsV = -1;
        this.sRtu3PUY = null;
        this.ytgMq = false;
        this.lw3QOa = true;
        this.qLTwSRg = -1;
        ivfTYNl(context, attributeSet);
    }
}
