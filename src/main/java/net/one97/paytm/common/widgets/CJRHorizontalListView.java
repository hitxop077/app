package net.one97.paytm.common.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHorizontalListView extends AdapterView<ListAdapter> {
    public androidx.core.widget.XbU7b aunfN;
    public int bBHqyf;
    public boolean c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public View dNE3s;
    public DataSetObserver egwiL;
    public List fdmP9GD;
    public GestureDetector gmzPK;
    public androidx.core.widget.XbU7b gzG2nSGx;
    public Runnable hPPIn;
    public int i2VlO;
    public View.OnClickListener jac3rpKK;
    public boolean kEFka3;
    public int lw3QOa;
    public int lxTJQA;
    public W7Cnq5.MY3jR nhkrxQ;
    public Scroller njNibPNp;
    public Rect pz7TsV;
    public int qLTwSRg;
    public int sRtu3PUY;
    public boolean unpHX;
    public final LNd998w vo5p9AUA;
    public boolean vskcqLTQ;
    public ListAdapter xINpNt2d;
    public Integer xnFvJEz;
    public int ytgMq;
    public int zYD7SXW6;
    public Drawable zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends DataSetObserver {
        public AAnYcst() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CJRHorizontalListView.this.vskcqLTQ = true;
            CJRHorizontalListView.this.kEFka3 = false;
            CJRHorizontalListView.this.sVizei();
            CJRHorizontalListView.this.invalidate();
            CJRHorizontalListView.this.requestLayout();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            CJRHorizontalListView.this.kEFka3 = false;
            CJRHorizontalListView.this.sVizei();
            CJRHorizontalListView.this.aNB31q();
            CJRHorizontalListView.this.invalidate();
            CJRHorizontalListView.this.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return CJRHorizontalListView.this.egsKh(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return CJRHorizontalListView.this.ceTXybVl(motionEvent, motionEvent2, f10, f11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            CJRHorizontalListView.this.sVizei();
            int iEImdmIyv = CJRHorizontalListView.this.eImdmIyv((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iEImdmIyv < 0 || CJRHorizontalListView.this.c7YX1WU9) {
                return;
            }
            View childAt = CJRHorizontalListView.this.getChildAt(iEImdmIyv);
            AdapterView.OnItemLongClickListener onItemLongClickListener = CJRHorizontalListView.this.getOnItemLongClickListener();
            if (onItemLongClickListener != null) {
                int i10 = CJRHorizontalListView.this.sRtu3PUY + iEImdmIyv;
                CJRHorizontalListView cJRHorizontalListView = CJRHorizontalListView.this;
                if (onItemLongClickListener.onItemLongClick(cJRHorizontalListView, childAt, i10, cJRHorizontalListView.xINpNt2d.getItemId(i10))) {
                    CJRHorizontalListView.this.performHapticFeedback(0);
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            CJRHorizontalListView.this.ydGaB1bU(Boolean.TRUE);
            CJRHorizontalListView.this.setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_TOUCH_SCROLL);
            CJRHorizontalListView.this.sVizei();
            CJRHorizontalListView cJRHorizontalListView = CJRHorizontalListView.this;
            cJRHorizontalListView.bBHqyf += (int) f10;
            cJRHorizontalListView.m7KrVcu(Math.round(f10));
            CJRHorizontalListView.this.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            CJRHorizontalListView.this.sVizei();
            AdapterView.OnItemClickListener onItemClickListener = CJRHorizontalListView.this.getOnItemClickListener();
            int iEImdmIyv = CJRHorizontalListView.this.eImdmIyv((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iEImdmIyv >= 0 && !CJRHorizontalListView.this.c7YX1WU9) {
                View childAt = CJRHorizontalListView.this.getChildAt(iEImdmIyv);
                int i10 = CJRHorizontalListView.this.sRtu3PUY + iEImdmIyv;
                if (onItemClickListener != null) {
                    CJRHorizontalListView cJRHorizontalListView = CJRHorizontalListView.this;
                    onItemClickListener.onItemClick(cJRHorizontalListView, childAt, i10, cJRHorizontalListView.xINpNt2d.getItemId(i10));
                    return true;
                }
            }
            if (CJRHorizontalListView.this.jac3rpKK == null || CJRHorizontalListView.this.c7YX1WU9) {
                return false;
            }
            CJRHorizontalListView.this.jac3rpKK.onClick(CJRHorizontalListView.this);
            return false;
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnTouchListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return CJRHorizontalListView.this.gmzPK.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static void eszJ2B0a(Scroller scroller, float f10) {
            if (scroller != null) {
                scroller.setFriction(f10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CJRHorizontalListView.this.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {

        /* JADX INFO: compiled from: Obfuscated */
        public enum MY3jR {
            SCROLL_STATE_IDLE,
            SCROLL_STATE_TOUCH_SCROLL,
            SCROLL_STATE_FLING
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static float eszJ2B0a(Scroller scroller) {
            return scroller.getCurrVelocity();
        }
    }

    public CJRHorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new Scroller(getContext());
        LNd998w lNd998w = new LNd998w();
        this.vo5p9AUA = lNd998w;
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = false;
        this.pz7TsV = new Rect();
        this.dNE3s = null;
        this.i2VlO = 0;
        this.zigsCJW = null;
        this.xnFvJEz = null;
        this.cOkM2 = IntCompanionObject.MAX_VALUE;
        this.qLTwSRg = 0;
        this.kEFka3 = false;
        this.nhkrxQ = W7Cnq5.MY3jR.SCROLL_STATE_IDLE;
        this.c7YX1WU9 = false;
        this.unpHX = false;
        this.egwiL = new AAnYcst();
        this.hPPIn = new RFQ3AA8();
        this.gzG2nSGx = new androidx.core.widget.XbU7b(context);
        this.aunfN = new androidx.core.widget.XbU7b(context);
        this.gmzPK = new GestureDetector(context, lNd998w);
        uYRSwDm();
        nyeBEo();
        fIz14cTt(context, attributeSet);
        setWillNotDraw(false);
        N1vNRFSd.eszJ2B0a(this.njNibPNp, 0.009f);
    }

    private View getLeftmostChild() {
        return getChildAt(0);
    }

    private int getRenderHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getRenderWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private View getRightmostChild() {
        return getChildAt(getChildCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentScrollState(W7Cnq5.MY3jR mY3jR) {
        this.nhkrxQ = mY3jR;
    }

    public final void aNB31q() {
        nyeBEo();
        removeAllViewsInLayout();
        requestLayout();
    }

    public final void bsO5Vo(int i10, int i11) {
        int i12;
        while ((i10 + i11) - this.i2VlO > 0 && (i12 = this.sRtu3PUY) >= 1) {
            int i13 = i12 - 1;
            this.sRtu3PUY = i13;
            try {
                View view = this.xINpNt2d.getView(i13, eTQUrp(i13), this);
                uTIfLNK0(view, 0);
                i10 -= this.sRtu3PUY == 0 ? view.getMeasuredWidth() : this.i2VlO + view.getMeasuredWidth();
                this.zYD7SXW6 -= i10 + i11 == 0 ? view.getMeasuredWidth() : view.getMeasuredWidth() + this.i2VlO;
            } catch (IndexOutOfBoundsException e10) {
                e10.getMessage();
            }
        }
    }

    public final View c1pvtY(int i10) {
        int i11 = this.sRtu3PUY;
        if (i10 < i11 || i10 > this.ytgMq) {
            return null;
        }
        return getChildAt(i10 - i11);
    }

    public boolean ceTXybVl(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        this.njNibPNp.fling(this.bBHqyf, 0, (int) (-f10), 0, 0, this.cOkM2, 0, 0);
        setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_FLING);
        requestLayout();
        return true;
    }

    public final void d3penA(int i10) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = this.zYD7SXW6 + i10;
            this.zYD7SXW6 = measuredWidth;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                int paddingLeft = getPaddingLeft() + measuredWidth;
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                measuredWidth += childAt.getMeasuredWidth() + this.i2VlO;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        oyaOvpOs(canvas);
    }

    public final int eImdmIyv(int i10, int i11) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).getHitRect(this.pz7TsV);
            if (this.pz7TsV.contains(i10, i11)) {
                return i12;
            }
        }
        return -1;
    }

    public final View eTQUrp(int i10) {
        int itemViewType = this.xINpNt2d.getItemViewType(i10);
        if (gA0EO(itemViewType)) {
            return (View) ((Queue) this.fdmP9GD.get(itemViewType)).poll();
        }
        return null;
    }

    public boolean egsKh(MotionEvent motionEvent) {
        int iEImdmIyv;
        this.c7YX1WU9 = !this.njNibPNp.isFinished();
        this.njNibPNp.forceFinished(true);
        setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
        sVizei();
        if (!this.c7YX1WU9 && (iEImdmIyv = eImdmIyv((int) motionEvent.getX(), (int) motionEvent.getY())) >= 0) {
            View childAt = getChildAt(iEImdmIyv);
            this.dNE3s = childAt;
            if (childAt != null) {
                childAt.setPressed(true);
                refreshDrawableState();
            }
        }
        return true;
    }

    public final void f4bPf(int i10, View view) {
        int itemViewType = this.xINpNt2d.getItemViewType(i10);
        if (gA0EO(itemViewType)) {
            ((Queue) this.fdmP9GD.get(itemViewType)).offer(view);
        }
    }

    public final void fIz14cTt(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Jg4Z0Io9.CJRHorizontalListView);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(Jg4Z0Io9.CJRHorizontalListView_android_divider);
            if (drawable != null) {
                setDivider(drawable);
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(Jg4Z0Io9.CJRHorizontalListView_dividerWidth, 0);
            if (dimensionPixelSize != 0) {
                setDividerWidth(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final boolean fk0tr(int i10) {
        return i10 == this.xINpNt2d.getCount() - 1;
    }

    public final boolean gA0EO(int i10) {
        return i10 < this.fdmP9GD.size();
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return this.sRtu3PUY;
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        return this.ytgMq;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i10 = this.ca3iT;
        if (i10 == 0) {
            return 0.0f;
        }
        if (i10 < horizontalFadingEdgeLength) {
            return i10 / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i10 = this.ca3iT;
        int i11 = this.cOkM2;
        if (i10 == i11) {
            return 0.0f;
        }
        if (i11 - i10 < horizontalFadingEdgeLength) {
            return (i11 - i10) / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return c1pvtY(this.lw3QOa);
    }

    public final void jAM6dcNA(Canvas canvas, Rect rect) {
        Drawable drawable = this.zigsCJW;
        if (drawable != null) {
            drawable.setBounds(rect);
            this.zigsCJW.draw(canvas);
        }
    }

    public final boolean jdF33N() {
        ListAdapter listAdapter = this.xINpNt2d;
        return (listAdapter == null || listAdapter.isEmpty() || this.cOkM2 <= 0) ? false : true;
    }

    public final void m7KrVcu(int i10) {
        if (this.gzG2nSGx == null || this.aunfN == null) {
            return;
        }
        int i11 = this.ca3iT + i10;
        Scroller scroller = this.njNibPNp;
        if (scroller == null || scroller.isFinished()) {
            if (i11 < 0) {
                this.gzG2nSGx.dUI84(Math.abs(i10) / getRenderWidth());
                if (this.aunfN.zDWsfFRp()) {
                    return;
                }
                this.aunfN.rjljd6i();
                return;
            }
            if (i11 > this.cOkM2) {
                this.aunfN.dUI84(Math.abs(i10) / getRenderWidth());
                if (this.gzG2nSGx.zDWsfFRp()) {
                    return;
                }
                this.gzG2nSGx.rjljd6i();
            }
        }
    }

    public final ViewGroup.LayoutParams mK94T(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-2, -1) : layoutParams;
    }

    public final void myMyVU() {
        androidx.core.widget.XbU7b xbU7b = this.gzG2nSGx;
        if (xbU7b != null) {
            xbU7b.rjljd6i();
        }
        androidx.core.widget.XbU7b xbU7b2 = this.aunfN;
        if (xbU7b2 != null) {
            xbU7b2.rjljd6i();
        }
    }

    public final void n84TFkA9(int i10) {
        View rightmostChild = getRightmostChild();
        sMxPLer(rightmostChild != null ? rightmostChild.getRight() : 0, i10);
        View leftmostChild = getLeftmostChild();
        bsO5Vo(leftmostChild != null ? leftmostChild.getLeft() : 0, i10);
    }

    public final void nyeBEo() {
        this.sRtu3PUY = -1;
        this.ytgMq = -1;
        this.zYD7SXW6 = 0;
        this.ca3iT = 0;
        this.bBHqyf = 0;
        this.cOkM2 = IntCompanionObject.MAX_VALUE;
        setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        rtsRj(canvas);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.xINpNt2d == null) {
            return;
        }
        invalidate();
        if (this.vskcqLTQ) {
            int i14 = this.ca3iT;
            nyeBEo();
            removeAllViewsInLayout();
            this.bBHqyf = i14;
            this.vskcqLTQ = false;
        }
        Integer num = this.xnFvJEz;
        if (num != null) {
            this.bBHqyf = num.intValue();
            this.xnFvJEz = null;
        }
        if (this.njNibPNp.computeScrollOffset()) {
            this.bBHqyf = this.njNibPNp.getCurrX();
        }
        int i15 = this.bBHqyf;
        if (i15 < 0) {
            this.bBHqyf = 0;
            if (this.gzG2nSGx.zDWsfFRp()) {
                this.gzG2nSGx.ivfTYNl((int) yxejkub());
            }
            this.njNibPNp.forceFinished(true);
            setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
        } else {
            int i16 = this.cOkM2;
            if (i15 > i16) {
                this.bBHqyf = i16;
                if (this.aunfN.zDWsfFRp()) {
                    this.aunfN.ivfTYNl((int) yxejkub());
                }
                this.njNibPNp.forceFinished(true);
                setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
            }
        }
        int i17 = this.ca3iT - this.bBHqyf;
        sgXstV(i17);
        n84TFkA9(i17);
        d3penA(i17);
        this.ca3iT = this.bBHqyf;
        if (rJCQt16()) {
            onLayout(z10, i10, i11, i12, i13);
        } else if (!this.njNibPNp.isFinished()) {
            B7egvu.oFBLnx7(this, this.hPPIn);
        } else if (this.nhkrxQ == W7Cnq5.MY3jR.SCROLL_STATE_FLING) {
            setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.lxTJQA = i11;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.xnFvJEz = Integer.valueOf(bundle.getInt("BUNDLE_ID_CURRENT_X"));
            super.onRestoreInstanceState(bundle.getParcelable("BUNDLE_ID_PARENT_STATE"));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("BUNDLE_ID_PARENT_STATE", super.onSaveInstanceState());
        bundle.putInt("BUNDLE_ID_CURRENT_X", this.ca3iT);
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            Scroller scroller = this.njNibPNp;
            if (scroller == null || scroller.isFinished()) {
                setCurrentScrollState(W7Cnq5.MY3jR.SCROLL_STATE_IDLE);
            }
            ydGaB1bU(Boolean.FALSE);
            myMyVU();
        } else if (motionEvent.getAction() == 3) {
            sVizei();
            myMyVU();
            ydGaB1bU(Boolean.FALSE);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void oyaOvpOs(Canvas canvas) {
        androidx.core.widget.XbU7b xbU7b = this.gzG2nSGx;
        if (xbU7b != null && !xbU7b.zDWsfFRp() && jdF33N()) {
            int iSave = canvas.save();
            int height = getHeight();
            canvas.rotate(-90.0f, 0.0f, 0.0f);
            canvas.translate((-height) + getPaddingBottom(), 0.0f);
            this.gzG2nSGx.zPJpxWz(getRenderHeight(), getRenderWidth());
            if (this.gzG2nSGx.aXYSYCVY(canvas)) {
                invalidate();
            }
            canvas.restoreToCount(iSave);
            return;
        }
        androidx.core.widget.XbU7b xbU7b2 = this.aunfN;
        if (xbU7b2 == null || xbU7b2.zDWsfFRp() || !jdF33N()) {
            return;
        }
        int iSave2 = canvas.save();
        int width = getWidth();
        canvas.rotate(90.0f, 0.0f, 0.0f);
        canvas.translate(getPaddingTop(), -width);
        this.aunfN.zPJpxWz(getRenderHeight(), getRenderWidth());
        if (this.aunfN.aXYSYCVY(canvas)) {
            invalidate();
        }
        canvas.restoreToCount(iSave2);
    }

    public final boolean rJCQt16() {
        View rightmostChild;
        if (fk0tr(this.ytgMq) && (rightmostChild = getRightmostChild()) != null) {
            int i10 = this.cOkM2;
            int right = (this.ca3iT + (rightmostChild.getRight() - getPaddingLeft())) - getRenderWidth();
            this.cOkM2 = right;
            if (right < 0) {
                this.cOkM2 = 0;
            }
            if (this.cOkM2 != i10) {
                return true;
            }
        }
        return false;
    }

    public final void rtsRj(Canvas canvas) {
        int childCount = getChildCount();
        Rect rect = this.pz7TsV;
        rect.top = getPaddingTop();
        Rect rect2 = this.pz7TsV;
        rect2.bottom = rect2.top + getRenderHeight();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (i10 != childCount - 1 || !fk0tr(this.ytgMq)) {
                View childAt = getChildAt(i10);
                rect.left = childAt.getRight();
                rect.right = childAt.getRight() + this.i2VlO;
                if (rect.left < getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                }
                if (rect.right > getWidth() - getPaddingRight()) {
                    rect.right = getWidth() - getPaddingRight();
                }
                jAM6dcNA(canvas, rect);
                if (i10 == 0 && childAt.getLeft() > getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                    rect.right = childAt.getLeft();
                    jAM6dcNA(canvas, rect);
                }
            }
        }
    }

    public final void sMxPLer(int i10, int i11) {
        while (i10 + i11 + this.i2VlO < getWidth() && this.ytgMq + 1 < this.xINpNt2d.getCount()) {
            int i12 = this.ytgMq + 1;
            this.ytgMq = i12;
            if (this.sRtu3PUY < 0) {
                this.sRtu3PUY = i12;
            }
            try {
                View view = this.xINpNt2d.getView(i12, eTQUrp(i12), this);
                uTIfLNK0(view, -1);
                i10 += (this.ytgMq == 0 ? 0 : this.i2VlO) + view.getMeasuredWidth();
            } catch (IndexOutOfBoundsException e10) {
                e10.getMessage();
            }
            mTWLV();
        }
    }

    public final void sVizei() {
        View view = this.dNE3s;
        if (view != null) {
            view.setPressed(false);
            refreshDrawableState();
            this.dNE3s = null;
        }
    }

    public void setDivider(Drawable drawable) {
        this.zigsCJW = drawable;
        if (drawable != null) {
            setDividerWidth(drawable.getIntrinsicWidth());
        } else {
            setDividerWidth(0);
        }
    }

    public void setDividerWidth(int i10) {
        this.i2VlO = i10;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.AdapterView, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.jac3rpKK = onClickListener;
    }

    public void setRunningOutOfDataListener(GU39Hcg gU39Hcg, int i10) {
        this.qLTwSRg = i10;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i10) {
        this.lw3QOa = i10;
    }

    public final void sgXstV(int i10) {
        View leftmostChild = getLeftmostChild();
        while (leftmostChild != null && leftmostChild.getRight() + i10 <= 0) {
            this.zYD7SXW6 += fk0tr(this.sRtu3PUY) ? leftmostChild.getMeasuredWidth() : this.i2VlO + leftmostChild.getMeasuredWidth();
            f4bPf(this.sRtu3PUY, leftmostChild);
            removeViewInLayout(leftmostChild);
            this.sRtu3PUY++;
            leftmostChild = getLeftmostChild();
        }
        View rightmostChild = getRightmostChild();
        while (rightmostChild != null && rightmostChild.getLeft() + i10 >= getWidth()) {
            f4bPf(this.ytgMq, rightmostChild);
            removeViewInLayout(rightmostChild);
            this.ytgMq--;
            rightmostChild = getRightmostChild();
        }
    }

    public final void uTIfLNK0(View view, int i10) {
        addViewInLayout(view, i10, mK94T(view), true);
        z3luKc(view);
    }

    public final void uYRSwDm() {
        setOnTouchListener(new MY3jR());
    }

    public final void wtGiK9b(int i10) {
        this.fdmP9GD.clear();
        for (int i11 = 0; i11 < i10; i11++) {
            this.fdmP9GD.add(new LinkedList());
        }
    }

    public final void ydGaB1bU(Boolean bool) {
        if (this.unpHX != bool.booleanValue()) {
            for (View view = this; view.getParent() instanceof View; view = (View) view.getParent()) {
                if ((view.getParent() instanceof ListView) || (view.getParent() instanceof ScrollView)) {
                    view.getParent().requestDisallowInterceptTouchEvent(bool.booleanValue());
                    this.unpHX = bool.booleanValue();
                    return;
                }
            }
        }
    }

    public final float yxejkub() {
        return XbU7b.eszJ2B0a(this.njNibPNp);
    }

    public final void z3luKc(View view) {
        ViewGroup.LayoutParams layoutParamsMK94T = mK94T(view);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.lxTJQA, getPaddingTop() + getPaddingBottom(), layoutParamsMK94T.height);
        int i10 = layoutParamsMK94T.width;
        view.measure(i10 > 0 ? View.MeasureSpec.makeMeasureSpec(i10, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0), childMeasureSpec);
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.xINpNt2d;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.xINpNt2d;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(this.egwiL);
        }
        if (listAdapter != null) {
            this.kEFka3 = false;
            this.xINpNt2d = listAdapter;
            listAdapter.registerDataSetObserver(this.egwiL);
        }
        wtGiK9b(this.xINpNt2d.getViewTypeCount());
        aNB31q();
    }

    public final void mTWLV() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z10) {
    }

    public void setOnScrollStateChangedListener(W7Cnq5 w7Cnq5) {
    }
}
