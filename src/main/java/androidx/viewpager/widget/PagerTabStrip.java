package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import fc6oya3h.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public final Paint aunfN;
    public int c7YX1WU9;
    public int egwiL;
    public int gzG2nSGx;
    public boolean hPPIn;
    public boolean jac3rpKK;
    public int kEFka3;
    public int lw3QOa;
    public final Rect lxTJQA;
    public int nhkrxQ;
    public int qLTwSRg;
    public float tEbMphw;
    public int tsE7SX;
    public boolean unpHX;
    public float vzUOf;
    public int ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.njNibPNp;
            viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewPager viewPager = PagerTabStrip.this.njNibPNp;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        }
    }

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void eLbhX59K(int i10, float f10, boolean z10) {
        Rect rect = this.lxTJQA;
        int height = getHeight();
        int left = this.gmzPK.getLeft() - this.gzG2nSGx;
        int right = this.gmzPK.getRight() + this.gzG2nSGx;
        int i11 = height - this.lw3QOa;
        rect.set(left, i11, right, height);
        super.eLbhX59K(i10, f10, z10);
        this.c7YX1WU9 = (int) (Math.abs(f10 - 0.5f) * 2.0f * 255.0f);
        rect.union(this.gmzPK.getLeft() - this.gzG2nSGx, i11, this.gmzPK.getRight() + this.gzG2nSGx, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.unpHX;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.nhkrxQ);
    }

    public int getTabIndicatorColor() {
        return this.ytgMq;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int left = this.gmzPK.getLeft() - this.gzG2nSGx;
        int right = this.gmzPK.getRight() + this.gzG2nSGx;
        int i10 = height - this.lw3QOa;
        this.aunfN.setColor((this.c7YX1WU9 << 24) | (this.ytgMq & 16777215));
        float f10 = height;
        canvas.drawRect(left, i10, right, f10, this.aunfN);
        if (this.unpHX) {
            this.aunfN.setColor((this.ytgMq & 16777215) | SFMiYa.QR_KEY_BLACK);
            canvas.drawRect(getPaddingLeft(), height - this.egwiL, getWidth() - getPaddingRight(), f10, this.aunfN);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.hPPIn) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            this.tEbMphw = x10;
            this.vzUOf = y10;
            this.hPPIn = false;
        } else if (action != 1) {
            if (action == 2 && (Math.abs(x10 - this.tEbMphw) > this.tsE7SX || Math.abs(y10 - this.vzUOf) > this.tsE7SX)) {
                this.hPPIn = true;
            }
        } else if (x10 < this.gmzPK.getLeft() - this.gzG2nSGx) {
            ViewPager viewPager = this.njNibPNp;
            viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        } else if (x10 > this.gmzPK.getRight() + this.gzG2nSGx) {
            ViewPager viewPager2 = this.njNibPNp;
            viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
        if (this.jac3rpKK) {
            return;
        }
        this.unpHX = (i10 & SFMiYa.QR_KEY_BLACK) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.jac3rpKK) {
            return;
        }
        this.unpHX = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        if (this.jac3rpKK) {
            return;
        }
        this.unpHX = i10 == 0;
    }

    public void setDrawFullUnderline(boolean z10) {
        this.unpHX = z10;
        this.jac3rpKK = true;
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        int i14 = this.qLTwSRg;
        if (i13 < i14) {
            i13 = i14;
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public void setTabIndicatorColor(int i10) {
        this.ytgMq = i10;
        this.aunfN.setColor(i10);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i10) {
        setTabIndicatorColor(RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i10) {
        int i11 = this.kEFka3;
        if (i10 < i11) {
            i10 = i11;
        }
        super.setTextSpacing(i10);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.aunfN = paint;
        this.lxTJQA = new Rect();
        this.c7YX1WU9 = 255;
        this.unpHX = false;
        this.jac3rpKK = false;
        int i10 = this.xnFvJEz;
        this.ytgMq = i10;
        paint.setColor(i10);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.lw3QOa = (int) ((3.0f * f10) + 0.5f);
        this.qLTwSRg = (int) ((6.0f * f10) + 0.5f);
        this.kEFka3 = (int) (64.0f * f10);
        this.gzG2nSGx = (int) ((16.0f * f10) + 0.5f);
        this.egwiL = (int) ((1.0f * f10) + 0.5f);
        this.nhkrxQ = (int) ((f10 * 32.0f) + 0.5f);
        this.tsE7SX = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.vo5p9AUA.setFocusable(true);
        this.vo5p9AUA.setOnClickListener(new MY3jR());
        this.zYD7SXW6.setFocusable(true);
        this.zYD7SXW6.setOnClickListener(new AAnYcst());
        if (getBackground() == null) {
            this.unpHX = true;
        }
    }
}
