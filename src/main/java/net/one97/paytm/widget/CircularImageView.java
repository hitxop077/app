package net.one97.paytm.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CircularImageView extends AppCompatImageView {
    public float bBHqyf;
    public ColorFilter cOkM2;
    public Canvas ca3iT;
    public int dNE3s;
    public final Paint fdmP9GD;
    public final Matrix gmzPK;
    public int i2VlO;
    public boolean kEFka3;
    public boolean lw3QOa;
    public final RectF njNibPNp;
    public int pz7TsV;
    public boolean qLTwSRg;
    public boolean sRtu3PUY;
    public final RectF vo5p9AUA;
    public int vskcqLTQ;
    public final Paint xINpNt2d;
    public float xnFvJEz;
    public boolean ytgMq;
    public final Paint zYD7SXW6;
    public Bitmap zigsCJW;
    public static final ImageView.ScaleType nhkrxQ = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config gzG2nSGx = Bitmap.Config.ARGB_8888;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircularImageView.this.kEFka3) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircularImageView.this.vo5p9AUA.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }

        public MY3jR() {
        }
    }

    public CircularImageView(Context context) {
        super(context);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint();
        this.xINpNt2d = new Paint();
        this.fdmP9GD = new Paint();
        this.vskcqLTQ = p497q7.SFMiYa.QR_KEY_BLACK;
        this.pz7TsV = 0;
        this.dNE3s = 0;
        this.i2VlO = 255;
        zPJpxWz();
    }

    private RectF dUI84() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMin = Math.min(width, height);
        float paddingLeft = getPaddingLeft() + ((width - iMin) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - iMin) / 2.0f);
        float f10 = iMin;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f10, f10 + paddingTop);
    }

    private Bitmap oZ7qYn(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, gzG2nSGx) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), gzG2nSGx);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    private void q1ORKN() {
        int i10;
        this.vo5p9AUA.set(dUI84());
        this.xnFvJEz = Math.min((this.vo5p9AUA.height() - this.pz7TsV) / 2.0f, (this.vo5p9AUA.width() - this.pz7TsV) / 2.0f);
        this.njNibPNp.set(this.vo5p9AUA);
        if (!this.qLTwSRg && (i10 = this.pz7TsV) > 0) {
            this.njNibPNp.inset(i10 - 1.0f, i10 - 1.0f);
        }
        this.bBHqyf = Math.min(this.njNibPNp.height() / 2.0f, this.njNibPNp.width() / 2.0f);
        uTIfLNK0();
    }

    private void qLLw0g() {
        Bitmap bitmapOZ7qYn = oZ7qYn(getDrawable());
        this.zigsCJW = bitmapOZ7qYn;
        if (bitmapOZ7qYn == null || !bitmapOZ7qYn.isMutable()) {
            this.ca3iT = null;
        } else {
            this.ca3iT = new Canvas(this.zigsCJW);
        }
        if (this.sRtu3PUY) {
            if (this.zigsCJW != null) {
                uTIfLNK0();
            } else {
                this.zYD7SXW6.setShader(null);
            }
        }
    }

    private boolean rjljd6i(float f10, float f11) {
        return this.vo5p9AUA.isEmpty() || Math.pow((double) (f10 - this.vo5p9AUA.centerX()), 2.0d) + Math.pow((double) (f11 - this.vo5p9AUA.centerY()), 2.0d) <= Math.pow((double) this.xnFvJEz, 2.0d);
    }

    private void uTIfLNK0() {
        float fWidth;
        float fHeight;
        if (this.zigsCJW == null) {
            return;
        }
        this.gmzPK.set(null);
        int height = this.zigsCJW.getHeight();
        float width = this.zigsCJW.getWidth();
        float f10 = height;
        float f11 = 0.0f;
        if (this.njNibPNp.height() * width > this.njNibPNp.width() * f10) {
            fWidth = this.njNibPNp.height() / f10;
            float fWidth2 = (this.njNibPNp.width() - (width * fWidth)) * 0.5f;
            fHeight = 0.0f;
            f11 = fWidth2;
        } else {
            fWidth = this.njNibPNp.width() / width;
            fHeight = (this.njNibPNp.height() - (f10 * fWidth)) * 0.5f;
        }
        this.gmzPK.setScale(fWidth, fWidth);
        Matrix matrix = this.gmzPK;
        float f12 = (int) (f11 + 0.5f);
        RectF rectF = this.njNibPNp;
        matrix.postTranslate(f12 + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        this.ytgMq = true;
    }

    private void zPJpxWz() {
        this.sRtu3PUY = true;
        super.setScaleType(nhkrxQ);
        this.zYD7SXW6.setAntiAlias(true);
        this.zYD7SXW6.setDither(true);
        this.zYD7SXW6.setFilterBitmap(true);
        this.zYD7SXW6.setAlpha(this.i2VlO);
        this.zYD7SXW6.setColorFilter(this.cOkM2);
        this.xINpNt2d.setStyle(Paint.Style.STROKE);
        this.xINpNt2d.setAntiAlias(true);
        this.xINpNt2d.setColor(this.vskcqLTQ);
        this.xINpNt2d.setStrokeWidth(this.pz7TsV);
        this.fdmP9GD.setStyle(Paint.Style.FILL);
        this.fdmP9GD.setAntiAlias(true);
        this.fdmP9GD.setColor(this.dNE3s);
        setOutlineProvider(new MY3jR());
    }

    public int getBorderColor() {
        return this.vskcqLTQ;
    }

    public int getBorderWidth() {
        return this.pz7TsV;
    }

    public int getCircleBackgroundColor() {
        return this.dNE3s;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.cOkM2;
    }

    @Override // android.widget.ImageView
    public int getImageAlpha() {
        return this.i2VlO;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        this.lw3QOa = true;
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.kEFka3) {
            super.onDraw(canvas);
            return;
        }
        if (this.dNE3s != 0) {
            canvas.drawCircle(this.njNibPNp.centerX(), this.njNibPNp.centerY(), this.bBHqyf, this.fdmP9GD);
        }
        if (this.zigsCJW != null) {
            if (this.lw3QOa && this.ca3iT != null) {
                this.lw3QOa = false;
                Drawable drawable = getDrawable();
                drawable.setBounds(0, 0, this.ca3iT.getWidth(), this.ca3iT.getHeight());
                drawable.draw(this.ca3iT);
            }
            if (this.ytgMq) {
                this.ytgMq = false;
                Bitmap bitmap = this.zigsCJW;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                bitmapShader.setLocalMatrix(this.gmzPK);
                this.zYD7SXW6.setShader(bitmapShader);
            }
            canvas.drawCircle(this.njNibPNp.centerX(), this.njNibPNp.centerY(), this.bBHqyf, this.zYD7SXW6);
        }
        if (this.pz7TsV > 0) {
            canvas.drawCircle(this.vo5p9AUA.centerX(), this.vo5p9AUA.centerY(), this.xnFvJEz, this.xINpNt2d);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        q1ORKN();
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.kEFka3) {
            return super.onTouchEvent(motionEvent);
        }
        return rjljd6i(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z10) {
        if (z10) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i10) {
        if (i10 == this.vskcqLTQ) {
            return;
        }
        this.vskcqLTQ = i10;
        this.xINpNt2d.setColor(i10);
        invalidate();
    }

    public void setBorderOverlay(boolean z10) {
        if (z10 == this.qLTwSRg) {
            return;
        }
        this.qLTwSRg = z10;
        q1ORKN();
        invalidate();
    }

    public void setBorderWidth(int i10) {
        if (i10 == this.pz7TsV) {
            return;
        }
        this.pz7TsV = i10;
        this.xINpNt2d.setStrokeWidth(i10);
        q1ORKN();
        invalidate();
    }

    public void setCircleBackgroundColor(int i10) {
        if (i10 == this.dNE3s) {
            return;
        }
        this.dNE3s = i10;
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    @Deprecated
    public void setCircleBackgroundColorResource(int i10) {
        setCircleBackgroundColor(getContext().getResources().getColor(i10));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.cOkM2) {
            return;
        }
        this.cOkM2 = colorFilter;
        if (this.sRtu3PUY) {
            this.zYD7SXW6.setColorFilter(colorFilter);
            invalidate();
        }
    }

    public void setDisableCircularTransformation(boolean z10) {
        if (z10 == this.kEFka3) {
            return;
        }
        this.kEFka3 = z10;
        if (z10) {
            this.zigsCJW = null;
            this.ca3iT = null;
            this.zYD7SXW6.setShader(null);
        } else {
            qLLw0g();
        }
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setImageAlpha(int i10) {
        int i11 = i10 & 255;
        if (i11 == this.i2VlO) {
            return;
        }
        this.i2VlO = i11;
        if (this.sRtu3PUY) {
            this.zYD7SXW6.setAlpha(i11);
            invalidate();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        qLLw0g();
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        qLLw0g();
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        qLLw0g();
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        qLLw0g();
        invalidate();
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        q1ORKN();
        invalidate();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        q1ORKN();
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != nhkrxQ) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircularImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircularImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint();
        this.xINpNt2d = new Paint();
        this.fdmP9GD = new Paint();
        this.vskcqLTQ = p497q7.SFMiYa.QR_KEY_BLACK;
        this.pz7TsV = 0;
        this.dNE3s = 0;
        this.i2VlO = 255;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleImageView, i10, 0);
        this.pz7TsV = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleImageView_civ_border_width, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_border_color, p497q7.SFMiYa.QR_KEY_BLACK);
        this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civ_border_overlay, false);
        this.dNE3s = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_circle_background_color, 0);
        typedArrayObtainStyledAttributes.recycle();
        zPJpxWz();
    }
}
