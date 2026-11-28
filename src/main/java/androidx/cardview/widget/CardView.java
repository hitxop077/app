package androidx.cardview.widget;

import agldv11.AAnYcst;
import agldv11.RFQ3AA8;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import mx5zxry.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class CardView extends FrameLayout {
    public static final RFQ3AA8 dNE3s;
    public static final int[] pz7TsV = {R.attr.colorBackground};
    public final Rect fdmP9GD;
    public int gmzPK;
    public boolean njNibPNp;
    public boolean vo5p9AUA;
    public final AAnYcst vskcqLTQ;
    public final Rect xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        public Drawable eszJ2B0a;

        public MY3jR() {
        }

        @Override // agldv11.AAnYcst
        public void aXYSYCVY(int i10, int i11, int i12, int i13) {
            CardView.this.fdmP9GD.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.xINpNt2d;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        @Override // agldv11.AAnYcst
        public View dUI84() {
            return CardView.this;
        }

        @Override // agldv11.AAnYcst
        public boolean eLbhX59K() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // agldv11.AAnYcst
        public Drawable ivfTYNl() {
            return this.eszJ2B0a;
        }

        @Override // agldv11.AAnYcst
        public boolean osx7Pl0E() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // agldv11.AAnYcst
        public void zDWsfFRp(Drawable drawable) {
            this.eszJ2B0a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }
    }

    static {
        agldv11.MY3jR mY3jR = new agldv11.MY3jR();
        dNE3s = mY3jR;
        mY3jR.yxejkub();
    }

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return dNE3s.zPJpxWz(this.vskcqLTQ);
    }

    public float getCardElevation() {
        return dNE3s.eszJ2B0a(this.vskcqLTQ);
    }

    public int getContentPaddingBottom() {
        return this.xINpNt2d.bottom;
    }

    public int getContentPaddingLeft() {
        return this.xINpNt2d.left;
    }

    public int getContentPaddingRight() {
        return this.xINpNt2d.right;
    }

    public int getContentPaddingTop() {
        return this.xINpNt2d.top;
    }

    public float getMaxCardElevation() {
        return dNE3s.ivfTYNl(this.vskcqLTQ);
    }

    public boolean getPreventCornerOverlap() {
        return this.vo5p9AUA;
    }

    public float getRadius() {
        return dNE3s.eLbhX59K(this.vskcqLTQ);
    }

    public boolean getUseCompatPadding() {
        return this.njNibPNp;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        RFQ3AA8 rfq3aa8 = dNE3s;
        if (rfq3aa8 instanceof agldv11.MY3jR) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(rfq3aa8.dUI84(this.vskcqLTQ)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(rfq3aa8.qLLw0g(this.vskcqLTQ)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        dNE3s.uTIfLNK0(this.vskcqLTQ, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        dNE3s.zDWsfFRp(this.vskcqLTQ, f10);
    }

    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.xINpNt2d.set(i10, i11, i12, i13);
        dNE3s.osx7Pl0E(this.vskcqLTQ);
    }

    public void setMaxCardElevation(float f10) {
        dNE3s.rjljd6i(this.vskcqLTQ, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.zYD7SXW6 = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.gmzPK = i10;
        super.setMinimumWidth(i10);
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.vo5p9AUA) {
            this.vo5p9AUA = z10;
            dNE3s.q1ORKN(this.vskcqLTQ);
        }
    }

    public void setRadius(float f10) {
        dNE3s.aXYSYCVY(this.vskcqLTQ, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.njNibPNp != z10) {
            this.njNibPNp = z10;
            dNE3s.uYRSwDm(this.vskcqLTQ);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, mx5zxry.MY3jR.cardViewStyle);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        dNE3s.uTIfLNK0(this.vskcqLTQ, colorStateList);
    }

    public CardView(Context context, AttributeSet attributeSet, int i10) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.xINpNt2d = rect;
        this.fdmP9GD = new Rect();
        MY3jR mY3jR = new MY3jR();
        this.vskcqLTQ = mY3jR;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LNd998w.CardView, i10, mx5zxry.RFQ3AA8.CardView);
        int i11 = LNd998w.CardView_cardBackgroundColor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i11);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(pz7TsV);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(mx5zxry.AAnYcst.cardview_light_background);
            } else {
                color = getResources().getColor(mx5zxry.AAnYcst.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(LNd998w.CardView_cardCornerRadius, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(LNd998w.CardView_cardElevation, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(LNd998w.CardView_cardMaxElevation, 0.0f);
        this.njNibPNp = typedArrayObtainStyledAttributes.getBoolean(LNd998w.CardView_cardUseCompatPadding, false);
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getBoolean(LNd998w.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_contentPaddingBottom, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.gmzPK = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_android_minWidth, 0);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(LNd998w.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        dNE3s.oZ7qYn(mY3jR, context, colorStateList, dimension, dimension2, f10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }
}
