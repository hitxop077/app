package net.one97.paytm.recharge.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import net.one97.paytm.recharge.O5Z56VT6;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRCircleImageViewV8 extends AppCompatImageView {
    public static final ImageView.ScaleType lw3QOa = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config qLTwSRg = Bitmap.Config.ARGB_8888;
    public float bBHqyf;
    public boolean cOkM2;
    public float ca3iT;
    public BitmapShader dNE3s;
    public int fdmP9GD;
    public final Matrix gmzPK;
    public int i2VlO;
    public final RectF njNibPNp;
    public Bitmap pz7TsV;
    public boolean sRtu3PUY;
    public final RectF vo5p9AUA;
    public int vskcqLTQ;
    public final Paint xINpNt2d;
    public ColorFilter xnFvJEz;
    public boolean ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;

    public CJRCircleImageViewV8(Context context) {
        super(context);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint();
        this.xINpNt2d = new Paint();
        this.fdmP9GD = SFMiYa.QR_KEY_BLACK;
        this.vskcqLTQ = 0;
        osx7Pl0E();
    }

    private void oZ7qYn() {
        float fWidth;
        float fHeight;
        this.gmzPK.set(null);
        float fWidth2 = 0.0f;
        if (this.i2VlO * this.njNibPNp.height() > this.njNibPNp.width() * this.zigsCJW) {
            fWidth = this.njNibPNp.height() / this.zigsCJW;
            fHeight = 0.0f;
            fWidth2 = (this.njNibPNp.width() - (this.i2VlO * fWidth)) * 0.5f;
        } else {
            fWidth = this.njNibPNp.width() / this.i2VlO;
            fHeight = (this.njNibPNp.height() - (this.zigsCJW * fWidth)) * 0.5f;
        }
        this.gmzPK.setScale(fWidth, fWidth);
        Matrix matrix = this.gmzPK;
        RectF rectF = this.njNibPNp;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        this.dNE3s.setLocalMatrix(this.gmzPK);
    }

    private void osx7Pl0E() {
        super.setScaleType(lw3QOa);
        this.cOkM2 = true;
        if (this.sRtu3PUY) {
            dUI84();
            this.sRtu3PUY = false;
        }
    }

    private Bitmap zDWsfFRp(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, qLTwSRg) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), qLTwSRg);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void dUI84() {
        if (!this.cOkM2) {
            this.sRtu3PUY = true;
            return;
        }
        if (this.pz7TsV == null) {
            return;
        }
        Bitmap bitmap = this.pz7TsV;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.dNE3s = new BitmapShader(bitmap, tileMode, tileMode);
        this.zYD7SXW6.setAntiAlias(true);
        this.zYD7SXW6.setShader(this.dNE3s);
        this.xINpNt2d.setStyle(Paint.Style.STROKE);
        this.xINpNt2d.setAntiAlias(true);
        this.xINpNt2d.setColor(this.fdmP9GD);
        this.xINpNt2d.setStrokeWidth(this.vskcqLTQ);
        this.zigsCJW = this.pz7TsV.getHeight();
        this.i2VlO = this.pz7TsV.getWidth();
        this.vo5p9AUA.set(0.0f, 0.0f, getWidth(), getHeight());
        this.bBHqyf = Math.min((this.vo5p9AUA.height() - this.vskcqLTQ) / 2.0f, (this.vo5p9AUA.width() - this.vskcqLTQ) / 2.0f);
        this.njNibPNp.set(this.vo5p9AUA);
        if (!this.ytgMq) {
            RectF rectF = this.njNibPNp;
            int i10 = this.vskcqLTQ;
            rectF.inset(i10, i10);
        }
        this.ca3iT = Math.min(this.njNibPNp.height() / 2.0f, this.njNibPNp.width() / 2.0f);
        oZ7qYn();
        invalidate();
    }

    public int getBorderColor() {
        return this.fdmP9GD;
    }

    public int getBorderWidth() {
        return this.vskcqLTQ;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return lw3QOa;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (getDrawable() == null) {
            return;
        }
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.ca3iT, this.zYD7SXW6);
        if (this.vskcqLTQ != 0) {
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.bBHqyf, this.xINpNt2d);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        dUI84();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z10) {
        if (z10) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i10) {
        if (i10 == this.fdmP9GD) {
            return;
        }
        this.fdmP9GD = i10;
        this.xINpNt2d.setColor(i10);
        invalidate();
    }

    public void setBorderColorResource(int i10) {
        setBorderColor(getContext().getResources().getColor(i10));
    }

    public void setBorderOverlay(boolean z10) {
        if (z10 == this.ytgMq) {
            return;
        }
        this.ytgMq = z10;
        dUI84();
    }

    public void setBorderWidth(int i10) {
        if (i10 == this.vskcqLTQ) {
            return;
        }
        this.vskcqLTQ = i10;
        dUI84();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.xnFvJEz) {
            return;
        }
        this.xnFvJEz = colorFilter;
        this.zYD7SXW6.setColorFilter(colorFilter);
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.pz7TsV = bitmap;
        dUI84();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.pz7TsV = zDWsfFRp(drawable);
        dUI84();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        this.pz7TsV = zDWsfFRp(getDrawable());
        dUI84();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.pz7TsV = zDWsfFRp(getDrawable());
        dUI84();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != lw3QOa) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CJRCircleImageViewV8(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CJRCircleImageViewV8(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint();
        this.xINpNt2d = new Paint();
        this.fdmP9GD = SFMiYa.QR_KEY_BLACK;
        this.vskcqLTQ = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O5Z56VT6.CircleImageView, i10, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(O5Z56VT6.CircleImageView_border_width, 0);
        this.fdmP9GD = typedArrayObtainStyledAttributes.getColor(O5Z56VT6.CircleImageView_border_color, SFMiYa.QR_KEY_BLACK);
        this.ytgMq = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.CircleImageView_border_overlay, false);
        typedArrayObtainStyledAttributes.recycle();
        osx7Pl0E();
    }
}
