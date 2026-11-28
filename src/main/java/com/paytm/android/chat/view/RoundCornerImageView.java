package com.paytm.android.chat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytm.android.chat.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RoundCornerImageView extends AppCompatImageView {
    public boolean dNE3s;
    public Shader fdmP9GD;
    public RectF gmzPK;
    public Paint njNibPNp;
    public float pz7TsV;
    public final float[] vo5p9AUA;
    public Matrix vskcqLTQ;
    public Bitmap xINpNt2d;
    public Path zYD7SXW6;

    public RoundCornerImageView(Context context) {
        this(context, null);
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, IMpOqqn.RoundCornerImageView);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(IMpOqqn.RoundCornerImageView_radius, 0);
        int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(IMpOqqn.RoundCornerImageView_left_top_radius, 0);
        int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(IMpOqqn.RoundCornerImageView_right_top_radius, 0);
        int dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(IMpOqqn.RoundCornerImageView_right_bottom_radius, 0);
        int dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(IMpOqqn.RoundCornerImageView_left_bottom_radius, 0);
        this.dNE3s = typedArrayObtainStyledAttributes.getBoolean(IMpOqqn.RoundCornerImageView_create_bitmap_always, false);
        if (dimensionPixelOffset2 == 0) {
            dimensionPixelOffset2 = dimensionPixelOffset;
        }
        if (dimensionPixelOffset3 == 0) {
            dimensionPixelOffset3 = dimensionPixelOffset;
        }
        if (dimensionPixelOffset4 == 0) {
            dimensionPixelOffset4 = dimensionPixelOffset;
        }
        if (dimensionPixelOffset5 != 0) {
            dimensionPixelOffset = dimensionPixelOffset5;
        }
        typedArrayObtainStyledAttributes.recycle();
        float[] fArr = this.vo5p9AUA;
        float f10 = dimensionPixelOffset2;
        fArr[1] = f10;
        fArr[0] = f10;
        float f11 = dimensionPixelOffset3;
        fArr[3] = f11;
        fArr[2] = f11;
        float f12 = dimensionPixelOffset4;
        fArr[5] = f12;
        fArr[4] = f12;
        float f13 = dimensionPixelOffset;
        fArr[7] = f13;
        fArr[6] = f13;
        this.njNibPNp = new Paint(1);
        this.zYD7SXW6 = new Path();
        this.vskcqLTQ = new Matrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() == null) {
            return;
        }
        if (this.gmzPK == null || this.dNE3s) {
            this.gmzPK = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        if (this.xINpNt2d == null || this.dNE3s) {
            this.xINpNt2d = zDWsfFRp(getDrawable());
        }
        float fMax = Math.max((getMeasuredWidth() * 1.0f) / this.xINpNt2d.getWidth(), (getMeasuredHeight() * 1.0f) / this.xINpNt2d.getHeight());
        this.pz7TsV = fMax;
        this.vskcqLTQ.setScale(fMax, fMax);
        if (this.fdmP9GD == null || this.dNE3s) {
            Bitmap bitmap = this.xINpNt2d;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.fdmP9GD = new BitmapShader(bitmap, tileMode, tileMode);
        }
        this.fdmP9GD.setLocalMatrix(this.vskcqLTQ);
        this.njNibPNp.setShader(this.fdmP9GD);
        this.zYD7SXW6.addRoundRect(this.gmzPK, this.vo5p9AUA, Path.Direction.CW);
        canvas.drawPath(this.zYD7SXW6, this.njNibPNp);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    public final Bitmap zDWsfFRp(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth <= 0 ? 1 : intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init(context, attributeSet);
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        this.pz7TsV = 1.0f;
        this.dNE3s = false;
        init(context, attributeSet);
    }
}
