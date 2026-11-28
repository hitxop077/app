package net.one97.paytm.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.NkLCk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class StickyScrollView extends ScrollView {
    public Drawable dNE3s;
    public boolean fdmP9GD;
    public float gmzPK;
    public final Runnable i2VlO;
    public ArrayList njNibPNp;
    public int pz7TsV;
    public View vo5p9AUA;
    public boolean vskcqLTQ;
    public boolean xINpNt2d;
    public int zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StickyScrollView.this.vo5p9AUA != null) {
                StickyScrollView stickyScrollView = StickyScrollView.this;
                int iRjljd6i = stickyScrollView.rjljd6i(stickyScrollView.vo5p9AUA);
                StickyScrollView stickyScrollView2 = StickyScrollView.this;
                int iOZ7qYn = stickyScrollView2.oZ7qYn(stickyScrollView2.vo5p9AUA);
                StickyScrollView stickyScrollView3 = StickyScrollView.this;
                StickyScrollView.this.invalidate(iRjljd6i, iOZ7qYn, stickyScrollView3.zPJpxWz(stickyScrollView3.vo5p9AUA), (int) (StickyScrollView.this.getScrollY() + StickyScrollView.this.vo5p9AUA.getHeight() + StickyScrollView.this.gmzPK));
            }
            StickyScrollView.this.postDelayed(this, 16L);
        }
    }

    public StickyScrollView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        dUI84(view);
    }

    public final void dUI84(View view) {
        if (!(view instanceof ViewGroup)) {
            String str = (String) view.getTag();
            if (str == null || !str.contains("sticky")) {
                return;
            }
            this.njNibPNp.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            String strQLLw0g = qLLw0g(viewGroup.getChildAt(i10));
            if (strQLLw0g != null && strQLLw0g.contains("sticky")) {
                this.njNibPNp.add(viewGroup.getChildAt(i10));
            } else if (viewGroup.getChildAt(i10) instanceof ViewGroup) {
                dUI84(viewGroup.getChildAt(i10));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.vo5p9AUA != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.zYD7SXW6, getScrollY() + this.gmzPK + (this.fdmP9GD ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.fdmP9GD ? -this.gmzPK : 0.0f, getWidth() - this.zYD7SXW6, this.vo5p9AUA.getHeight() + this.pz7TsV + 1);
            if (this.dNE3s != null) {
                this.dNE3s.setBounds(0, this.vo5p9AUA.getHeight(), this.vo5p9AUA.getWidth(), this.vo5p9AUA.getHeight() + this.pz7TsV);
                this.dNE3s.draw(canvas);
            }
            canvas.clipRect(0.0f, this.fdmP9GD ? -this.gmzPK : 0.0f, getWidth(), this.vo5p9AUA.getHeight());
            if (qLLw0g(this.vo5p9AUA).contains("-hastransparancy")) {
                yxejkub(this.vo5p9AUA);
                this.vo5p9AUA.draw(canvas);
                uTIfLNK0(this.vo5p9AUA);
            } else {
                this.vo5p9AUA.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.xINpNt2d = true;
        }
        if (this.xINpNt2d) {
            boolean z10 = this.vo5p9AUA != null;
            this.xINpNt2d = z10;
            if (z10) {
                this.xINpNt2d = motionEvent.getY() <= ((float) this.vo5p9AUA.getHeight()) + this.gmzPK && motionEvent.getX() >= ((float) rjljd6i(this.vo5p9AUA)) && motionEvent.getX() <= ((float) zPJpxWz(this.vo5p9AUA));
            }
        } else if (this.vo5p9AUA == null) {
            this.xINpNt2d = false;
        }
        if (this.xINpNt2d) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.gmzPK) - q1ORKN(this.vo5p9AUA)) * (-1.0f));
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final void mTWLV(View view) {
        this.vo5p9AUA = view;
        if (qLLw0g(view).contains("-hastransparancy")) {
            uTIfLNK0(this.vo5p9AUA);
        }
        if (((String) this.vo5p9AUA.getTag()).contains("-nonconstant")) {
            post(this.i2VlO);
        }
    }

    public final int oZ7qYn(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.vskcqLTQ) {
            this.fdmP9GD = true;
        }
        uYRSwDm();
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        osx7Pl0E();
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.xINpNt2d) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.gmzPK) - q1ORKN(this.vo5p9AUA));
        }
        if (motionEvent.getAction() == 0) {
            this.zigsCJW = false;
        }
        if (this.zigsCJW) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.zigsCJW = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.zigsCJW = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void osx7Pl0E() {
        float fMin;
        Iterator it2 = this.njNibPNp.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            View view3 = (View) it2.next();
            int iQ1ORKN = (q1ORKN(view3) - getScrollY()) + (this.fdmP9GD ? 0 : getPaddingTop());
            if (iQ1ORKN <= 0) {
                if (view != null) {
                    if (iQ1ORKN > (q1ORKN(view) - getScrollY()) + (this.fdmP9GD ? 0 : getPaddingTop())) {
                    }
                }
                view = view3;
            } else {
                if (view2 != null) {
                    if (iQ1ORKN < (q1ORKN(view2) - getScrollY()) + (this.fdmP9GD ? 0 : getPaddingTop())) {
                    }
                }
                view2 = view3;
            }
        }
        if (view == null) {
            if (this.vo5p9AUA != null) {
                rJCQt16();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((q1ORKN(view2) - getScrollY()) + (this.fdmP9GD ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.gmzPK = fMin;
        View view4 = this.vo5p9AUA;
        if (view != view4) {
            if (view4 != null) {
                rJCQt16();
            }
            this.zYD7SXW6 = rjljd6i(view);
            mTWLV(view);
        }
    }

    public final int q1ORKN(View view) {
        int top = view.getTop();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    public final String qLLw0g(View view) {
        return String.valueOf(view.getTag());
    }

    public final void rJCQt16() {
        if (qLLw0g(this.vo5p9AUA).contains("-hastransparancy")) {
            yxejkub(this.vo5p9AUA);
        }
        this.vo5p9AUA = null;
        removeCallbacks(this.i2VlO);
    }

    public final int rjljd6i(View view) {
        int left = view.getLeft();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        super.setClipToPadding(z10);
        this.fdmP9GD = z10;
        this.vskcqLTQ = true;
    }

    public void setShadowHeight(int i10) {
        this.pz7TsV = i10;
    }

    public void setup() {
        this.njNibPNp = new ArrayList();
    }

    public final void uTIfLNK0(View view) {
        view.setAlpha(0.0f);
    }

    public final void uYRSwDm() {
        if (this.vo5p9AUA != null) {
            rJCQt16();
        }
        this.njNibPNp.clear();
        dUI84(getChildAt(0));
        osx7Pl0E();
        invalidate();
    }

    public final void yxejkub(View view) {
        view.setAlpha(1.0f);
    }

    public final int zPJpxWz(View view) {
        int right = view.getRight();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    public StickyScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    public StickyScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.i2VlO = new MY3jR();
        this.zigsCJW = true;
        setup();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NkLCk.StickyScrollView, i10, 0);
        this.pz7TsV = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) ((context.getResources().getDisplayMetrics().density * 10.0f) + 0.5f));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            this.dNE3s = context.getResources().getDrawable(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        super.addView(view, i10);
        dUI84(view);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        dUI84(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        super.addView(view, i10, i11);
        dUI84(view);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        dUI84(view);
    }
}
