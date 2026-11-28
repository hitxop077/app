package net.one97.paytm.widget;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SectionIndexer;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class PinnedSectionListView extends ListView {
    public final AbsListView.OnScrollListener bBHqyf;
    public int ca3iT;
    public AbsListView.OnScrollListener dNE3s;
    public GradientDrawable fdmP9GD;
    public int gmzPK;
    public LNd998w i2VlO;
    public final Rect njNibPNp;
    public int pz7TsV;
    public final PointF vo5p9AUA;
    public int vskcqLTQ;
    public MotionEvent xINpNt2d;
    public final DataSetObserver xnFvJEz;
    public View zYD7SXW6;
    public LNd998w zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends DataSetObserver {
        public AAnYcst() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PinnedSectionListView.this.q1ORKN();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            PinnedSectionListView.this.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public int aXYSYCVY;
        public long eLbhX59K;
        public View eszJ2B0a;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AbsListView.OnScrollListener {
        public MY3jR() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            AbsListView.OnScrollListener onScrollListener = PinnedSectionListView.this.dNE3s;
            if (onScrollListener != null) {
                onScrollListener.onScroll(absListView, i10, i11, i12);
            }
            ListAdapter adapter = PinnedSectionListView.this.getAdapter();
            if (adapter == null || i11 == 0) {
                return;
            }
            if (PinnedSectionListView.rjljd6i(adapter, adapter.getItemViewType(i10))) {
                if (PinnedSectionListView.this.getChildAt(0).getTop() == PinnedSectionListView.this.getPaddingTop()) {
                    PinnedSectionListView.this.eLbhX59K();
                    return;
                } else {
                    PinnedSectionListView.this.zDWsfFRp(i10, i10, i11);
                    return;
                }
            }
            int iIvfTYNl = PinnedSectionListView.this.ivfTYNl(i10);
            if (iIvfTYNl > -1) {
                PinnedSectionListView.this.zDWsfFRp(iIvfTYNl, i10, i11);
            } else {
                PinnedSectionListView.this.eLbhX59K();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            AbsListView.OnScrollListener onScrollListener = PinnedSectionListView.this.dNE3s;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(absListView, i10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PinnedSectionListView.this.q1ORKN();
        }
    }

    public PinnedSectionListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new PointF();
        this.bBHqyf = new MY3jR();
        this.xnFvJEz = new AAnYcst();
        oZ7qYn();
    }

    public static boolean rjljd6i(ListAdapter listAdapter, int i10) {
        if (listAdapter instanceof HeaderViewListAdapter) {
            listAdapter = ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        }
        android.support.v4.media.MY3jR.eszJ2B0a(listAdapter);
        throw null;
    }

    public void aXYSYCVY(int i10) {
        LNd998w lNd998w = this.i2VlO;
        this.i2VlO = null;
        if (lNd998w == null) {
            lNd998w = new LNd998w();
        }
        View view = getAdapter().getView(i10, lNd998w.eszJ2B0a, this);
        AbsListView.LayoutParams layoutParams = (AbsListView.LayoutParams) view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams() instanceof AbsListView.LayoutParams ? (AbsListView.LayoutParams) generateDefaultLayoutParams() : new AbsListView.LayoutParams(-1, -2, 0);
            view.setLayoutParams(layoutParams);
        }
        int mode = View.MeasureSpec.getMode(layoutParams.height);
        int size = View.MeasureSpec.getSize(layoutParams.height);
        if (mode == 0) {
            mode = 1073741824;
        }
        int height = (getHeight() - getListPaddingTop()) - getListPaddingBottom();
        if (size > height) {
            size = height;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getWidth() - getListPaddingLeft()) - getListPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        this.ca3iT = 0;
        lNd998w.eszJ2B0a = view;
        lNd998w.aXYSYCVY = i10;
        lNd998w.eLbhX59K = getAdapter().getItemId(i10);
        this.zigsCJW = lNd998w;
    }

    public void dUI84(boolean z10) {
        if (z10) {
            if (this.fdmP9GD == null) {
                this.fdmP9GD = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#ffa0a0a0"), Color.parseColor("#50a0a0a0"), Color.parseColor("#00a0a0a0")});
                this.pz7TsV = (int) (getResources().getDisplayMetrics().density * 8.0f);
                return;
            }
            return;
        }
        if (this.fdmP9GD != null) {
            this.fdmP9GD = null;
            this.pz7TsV = 0;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.zigsCJW != null) {
            int listPaddingLeft = getListPaddingLeft();
            int listPaddingTop = getListPaddingTop();
            View view = this.zigsCJW.eszJ2B0a;
            canvas.save();
            canvas.clipRect(listPaddingLeft, listPaddingTop, view.getWidth() + listPaddingLeft, view.getHeight() + (this.fdmP9GD == null ? 0 : Math.min(this.pz7TsV, this.vskcqLTQ)) + listPaddingTop);
            canvas.translate(listPaddingLeft, listPaddingTop + this.ca3iT);
            drawChild(canvas, this.zigsCJW.eszJ2B0a, getDrawingTime());
            GradientDrawable gradientDrawable = this.fdmP9GD;
            if (gradientDrawable != null && this.vskcqLTQ > 0) {
                gradientDrawable.setBounds(this.zigsCJW.eszJ2B0a.getLeft(), this.zigsCJW.eszJ2B0a.getBottom(), this.zigsCJW.eszJ2B0a.getRight(), this.zigsCJW.eszJ2B0a.getBottom() + this.pz7TsV);
                this.fdmP9GD.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        LNd998w lNd998w;
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0 && this.zYD7SXW6 == null && (lNd998w = this.zigsCJW) != null && zPJpxWz(lNd998w.eszJ2B0a, x10, y10)) {
            this.zYD7SXW6 = this.zigsCJW.eszJ2B0a;
            PointF pointF = this.vo5p9AUA;
            pointF.x = x10;
            pointF.y = y10;
            this.xINpNt2d = MotionEvent.obtain(motionEvent);
        }
        View view = this.zYD7SXW6;
        if (view == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (zPJpxWz(view, x10, y10)) {
            this.zYD7SXW6.dispatchTouchEvent(motionEvent);
        }
        if (action == 1) {
            super.dispatchTouchEvent(motionEvent);
            qLLw0g();
            eszJ2B0a();
        } else if (action == 3) {
            eszJ2B0a();
        } else if (action == 2 && Math.abs(y10 - this.vo5p9AUA.y) > this.gmzPK) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            this.zYD7SXW6.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            super.dispatchTouchEvent(this.xINpNt2d);
            super.dispatchTouchEvent(motionEvent);
            eszJ2B0a();
        }
        return true;
    }

    public void eLbhX59K() {
        LNd998w lNd998w = this.zigsCJW;
        if (lNd998w != null) {
            this.i2VlO = lNd998w;
            this.zigsCJW = null;
        }
    }

    public final void eszJ2B0a() {
        this.zYD7SXW6 = null;
        MotionEvent motionEvent = this.xINpNt2d;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.xINpNt2d = null;
        }
    }

    public int ivfTYNl(int i10) {
        ListAdapter adapter = getAdapter();
        if (i10 >= adapter.getCount()) {
            return -1;
        }
        if (adapter instanceof SectionIndexer) {
            SectionIndexer sectionIndexer = (SectionIndexer) adapter;
            int positionForSection = sectionIndexer.getPositionForSection(sectionIndexer.getSectionForPosition(i10));
            if (rjljd6i(adapter, adapter.getItemViewType(positionForSection))) {
                return positionForSection;
            }
        }
        while (i10 >= 0) {
            if (rjljd6i(adapter, adapter.getItemViewType(i10))) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    public final void oZ7qYn() {
        setOnScrollListener(this.bBHqyf);
        this.gmzPK = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        dUI84(true);
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.zigsCJW == null || ((i12 - i10) - getPaddingLeft()) - getPaddingRight() == this.zigsCJW.eszJ2B0a.getWidth()) {
            return;
        }
        q1ORKN();
    }

    @Override // android.widget.AbsListView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new RFQ3AA8());
    }

    public int osx7Pl0E(int i10, int i11) {
        ListAdapter adapter = getAdapter();
        int count = adapter.getCount();
        if (getLastVisiblePosition() >= count) {
            return -1;
        }
        if (i10 + i11 >= count) {
            i11 = count - i10;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i10 + i12;
            if (rjljd6i(adapter, adapter.getItemViewType(i13))) {
                return i13;
            }
        }
        return -1;
    }

    public void q1ORKN() {
        int firstVisiblePosition;
        int iIvfTYNl;
        eLbhX59K();
        ListAdapter adapter = getAdapter();
        if (adapter == null || adapter.getCount() <= 0 || (iIvfTYNl = ivfTYNl((firstVisiblePosition = getFirstVisiblePosition()))) == -1) {
            return;
        }
        zDWsfFRp(iIvfTYNl, firstVisiblePosition, getLastVisiblePosition() - firstVisiblePosition);
    }

    public final boolean qLLw0g() {
        AdapterView.OnItemClickListener onItemClickListener;
        if (this.zigsCJW == null || (onItemClickListener = getOnItemClickListener()) == null || !getAdapter().isEnabled(this.zigsCJW.aXYSYCVY)) {
            return false;
        }
        View view = this.zigsCJW.eszJ2B0a;
        playSoundEffect(0);
        if (view != null) {
            view.sendAccessibilityEvent(1);
        }
        LNd998w lNd998w = this.zigsCJW;
        onItemClickListener.onItemClick(this, view, lNd998w.aXYSYCVY, lNd998w.eLbhX59K);
        return true;
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (onScrollListener == this.bBHqyf) {
            super.setOnScrollListener(onScrollListener);
        } else {
            this.dNE3s = onScrollListener;
        }
    }

    public void setShadowVisible(boolean z10) {
        dUI84(z10);
        LNd998w lNd998w = this.zigsCJW;
        if (lNd998w != null) {
            View view = lNd998w.eszJ2B0a;
            invalidate(view.getLeft(), view.getTop(), view.getRight(), view.getBottom() + this.pz7TsV);
        }
    }

    public void zDWsfFRp(int i10, int i11, int i12) {
        if (i12 < 2) {
            eLbhX59K();
            return;
        }
        LNd998w lNd998w = this.zigsCJW;
        if (lNd998w != null && lNd998w.aXYSYCVY != i10) {
            eLbhX59K();
        }
        if (this.zigsCJW == null) {
            try {
                aXYSYCVY(i10);
            } catch (IndexOutOfBoundsException e10) {
                e10.getMessage();
                net.one97.paytm.utils.PGzD6265.eImdmIyv(getClass().getName(), "headerView_ensureShadowForPosition", e10);
            }
        }
        int i13 = i10 + 1;
        if (i13 < getCount()) {
            int iOsx7Pl0E = osx7Pl0E(i13, i12 - (i13 - i11));
            if (iOsx7Pl0E <= -1) {
                this.ca3iT = 0;
                this.vskcqLTQ = IntCompanionObject.MAX_VALUE;
                return;
            }
            View childAt = getChildAt(iOsx7Pl0E - i11);
            int top = childAt.getTop() - (this.zigsCJW.eszJ2B0a.getBottom() + getPaddingTop());
            this.vskcqLTQ = top;
            if (top < 0) {
                this.ca3iT = top;
            } else {
                this.ca3iT = 0;
            }
        }
    }

    public final boolean zPJpxWz(View view, float f10, float f11) {
        view.getHitRect(this.njNibPNp);
        Rect rect = this.njNibPNp;
        int i10 = rect.top;
        int i11 = this.ca3iT;
        rect.top = i10 + i11;
        rect.bottom += i11 + getPaddingTop();
        this.njNibPNp.left += getPaddingLeft();
        this.njNibPNp.right -= getPaddingRight();
        return this.njNibPNp.contains((int) f10, (int) f11);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter adapter = getAdapter();
        if (adapter != null) {
            adapter.unregisterDataSetObserver(this.xnFvJEz);
        }
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.xnFvJEz);
        }
        if (adapter != listAdapter) {
            eLbhX59K();
        }
        super.setAdapter(listAdapter);
    }

    public PinnedSectionListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new Rect();
        this.vo5p9AUA = new PointF();
        this.bBHqyf = new MY3jR();
        this.xnFvJEz = new AAnYcst();
        oZ7qYn();
    }
}
