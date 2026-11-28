package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.O5Z56VT6;
import n6gcj6.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class zzh extends ViewGroup {
    public O5Z56VT6 dNE3s;
    public View fdmP9GD;
    public final Rect gmzPK;
    public boolean i2VlO;
    public final int[] njNibPNp;
    public final O5Z56VT6 pz7TsV;
    public final Rect vo5p9AUA;
    public final RFQ3AA8 vskcqLTQ;
    public final InnerZoneDrawable xINpNt2d;
    public final OuterHighlightDrawable zYD7SXW6;
    public HelpTextView zigsCJW;

    public zzh(Context context) {
        super(context);
        this.njNibPNp = new int[2];
        this.vo5p9AUA = new Rect();
        this.gmzPK = new Rect();
        setId(GU39Hcg.cast_featurehighlight_view);
        setWillNotDraw(false);
        InnerZoneDrawable innerZoneDrawable = new InnerZoneDrawable(context);
        this.xINpNt2d = innerZoneDrawable;
        innerZoneDrawable.setCallback(this);
        OuterHighlightDrawable outerHighlightDrawable = new OuterHighlightDrawable(context);
        this.zYD7SXW6 = outerHighlightDrawable;
        outerHighlightDrawable.setCallback(this);
        this.vskcqLTQ = new RFQ3AA8(this);
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(context, new MY3jR(this));
        this.pz7TsV = o5z56vt6;
        o5z56vt6.aXYSYCVY(false);
        setVisibility(8);
    }

    public static /* bridge */ /* synthetic */ AAnYcst aXYSYCVY(zzh zzhVar) {
        zzhVar.getClass();
        return null;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    public final InnerZoneDrawable eLbhX59K() {
        return this.xINpNt2d;
    }

    public final View eszJ2B0a() {
        return this.zigsCJW.asView();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public final OuterHighlightDrawable ivfTYNl() {
        return this.zYD7SXW6;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.zYD7SXW6.draw(canvas);
        this.xINpNt2d.draw(canvas);
        View view = this.fdmP9GD;
        if (view == null) {
            throw new IllegalStateException("Neither target view nor drawable was set");
        }
        if (view.getParent() != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.fdmP9GD.getWidth(), this.fdmP9GD.getHeight(), Bitmap.Config.ARGB_8888);
            this.fdmP9GD.draw(new Canvas(bitmapCreateBitmap));
            int iEszJ2B0a = this.zYD7SXW6.eszJ2B0a();
            int iRed = Color.red(iEszJ2B0a);
            int iGreen = Color.green(iEszJ2B0a);
            int iBlue = Color.blue(iEszJ2B0a);
            for (int i10 = 0; i10 < bitmapCreateBitmap.getHeight(); i10++) {
                for (int i11 = 0; i11 < bitmapCreateBitmap.getWidth(); i11++) {
                    int pixel = bitmapCreateBitmap.getPixel(i11, i10);
                    if (Color.alpha(pixel) != 0) {
                        bitmapCreateBitmap.setPixel(i11, i10, Color.argb(Color.alpha(pixel), iRed, iGreen, iBlue));
                    }
                }
            }
            Rect rect = this.vo5p9AUA;
            canvas.drawBitmap(bitmapCreateBitmap, rect.left, rect.top, (Paint) null);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View view = this.fdmP9GD;
        if (view == null) {
            throw new IllegalStateException("Target view must be set before layout");
        }
        if (view.getParent() != null) {
            int[] iArr = this.njNibPNp;
            View view2 = this.fdmP9GD;
            getLocationInWindow(iArr);
            int i14 = iArr[0];
            int i15 = iArr[1];
            view2.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i14;
            iArr[1] = iArr[1] - i15;
        }
        Rect rect = this.vo5p9AUA;
        int[] iArr2 = this.njNibPNp;
        int i16 = iArr2[0];
        rect.set(i16, iArr2[1], this.fdmP9GD.getWidth() + i16, this.njNibPNp[1] + this.fdmP9GD.getHeight());
        this.gmzPK.set(i10, i11, i12, i13);
        this.zYD7SXW6.setBounds(this.gmzPK);
        this.xINpNt2d.setBounds(this.gmzPK);
        this.vskcqLTQ.eszJ2B0a(this.vo5p9AUA, this.gmzPK);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.resolveSize(View.MeasureSpec.getSize(i10), i10), View.resolveSize(View.MeasureSpec.getSize(i11), i11));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.i2VlO = this.vo5p9AUA.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            actionMasked = 0;
        }
        if (this.i2VlO) {
            O5Z56VT6 o5z56vt6 = this.dNE3s;
            if (o5z56vt6 != null) {
                o5z56vt6.eszJ2B0a(motionEvent);
                if (actionMasked == 1) {
                    motionEvent = MotionEvent.obtain(motionEvent);
                    motionEvent.setAction(3);
                }
            }
            if (this.fdmP9GD.getParent() != null) {
                this.fdmP9GD.onTouchEvent(motionEvent);
            }
        } else {
            this.pz7TsV.eszJ2B0a(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.zYD7SXW6 || drawable == this.xINpNt2d || drawable == null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }
}
