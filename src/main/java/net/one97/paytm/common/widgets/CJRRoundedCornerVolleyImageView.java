package net.one97.paytm.common.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRRoundedCornerVolleyImageView extends ImageView {
    public int gmzPK;
    public String njNibPNp;
    public int vo5p9AUA;
    public ImageLoader.ImageContainer xINpNt2d;
    public ImageLoader zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ImageLoader.ImageListener {
        public final /* synthetic */ boolean njNibPNp;

        /* JADX INFO: renamed from: net.one97.paytm.common.widgets.CJRRoundedCornerVolleyImageView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1606MY3jR implements Runnable {
            public final /* synthetic */ ImageLoader.ImageContainer njNibPNp;

            public RunnableC1606MY3jR(ImageLoader.ImageContainer imageContainer) {
                this.njNibPNp = imageContainer;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.onResponse(this.njNibPNp, false);
            }
        }

        public MY3jR(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // com.android.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError volleyError) {
            if (CJRRoundedCornerVolleyImageView.this.gmzPK != 0) {
                CJRRoundedCornerVolleyImageView cJRRoundedCornerVolleyImageView = CJRRoundedCornerVolleyImageView.this;
                cJRRoundedCornerVolleyImageView.setImageResource(cJRRoundedCornerVolleyImageView.gmzPK);
            }
            CJRRoundedCornerVolleyImageView.eLbhX59K(CJRRoundedCornerVolleyImageView.this);
        }

        @Override // com.android.volley.toolbox.ImageLoader.ImageListener
        public void onResponse(ImageLoader.ImageContainer imageContainer, boolean z10) {
            if (z10 && this.njNibPNp) {
                CJRRoundedCornerVolleyImageView.this.post(new RunnableC1606MY3jR(imageContainer));
                return;
            }
            if (imageContainer.getBitmap() != null) {
                CJRRoundedCornerVolleyImageView.this.setImageBitmap(CJRRoundedCornerVolleyImageView.ivfTYNl(imageContainer.getBitmap(), 10));
            } else if (CJRRoundedCornerVolleyImageView.this.vo5p9AUA != 0) {
                CJRRoundedCornerVolleyImageView cJRRoundedCornerVolleyImageView = CJRRoundedCornerVolleyImageView.this;
                cJRRoundedCornerVolleyImageView.setImageResource(cJRRoundedCornerVolleyImageView.vo5p9AUA);
            }
            CJRRoundedCornerVolleyImageView.eLbhX59K(CJRRoundedCornerVolleyImageView.this);
        }
    }

    public CJRRoundedCornerVolleyImageView(Context context) {
        this(context, null);
    }

    public static /* bridge */ /* synthetic */ AAnYcst eLbhX59K(CJRRoundedCornerVolleyImageView cJRRoundedCornerVolleyImageView) {
        cJRRoundedCornerVolleyImageView.getClass();
        return null;
    }

    public static Bitmap ivfTYNl(Bitmap bitmap, int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f10 = i10;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f10, f10, paint);
        canvas.drawRect(0.0f, bitmap.getHeight() / 2, bitmap.getWidth() / 2, bitmap.getHeight(), paint);
        canvas.drawRect(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth(), bitmap.getHeight(), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static void setImageUrl(CJRRoundedCornerVolleyImageView cJRRoundedCornerVolleyImageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        cJRRoundedCornerVolleyImageView.setImageUrl(str, (ImageLoader) null);
    }

    public final void dUI84() {
        int i10 = this.vo5p9AUA;
        if (i10 != 0) {
            setImageResource(i10);
        } else {
            setImageBitmap(null);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        ImageLoader.ImageContainer imageContainer = this.xINpNt2d;
        if (imageContainer != null) {
            imageContainer.cancelRequest();
            setImageBitmap(null);
            this.xINpNt2d = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        osx7Pl0E(true);
    }

    public final void osx7Pl0E(boolean z10) {
        int width = getWidth();
        int height = getHeight();
        boolean z11 = getLayoutParams() != null && getLayoutParams().height == -2 && getLayoutParams().width == -2;
        if (width == 0 && height == 0 && !z11) {
            return;
        }
        if (TextUtils.isEmpty(this.njNibPNp)) {
            ImageLoader.ImageContainer imageContainer = this.xINpNt2d;
            if (imageContainer != null) {
                imageContainer.cancelRequest();
                this.xINpNt2d = null;
            }
            dUI84();
            return;
        }
        ImageLoader.ImageContainer imageContainer2 = this.xINpNt2d;
        if (imageContainer2 != null && imageContainer2.getRequestUrl() != null) {
            if (this.xINpNt2d.getRequestUrl().equals(this.njNibPNp)) {
                return;
            }
            this.xINpNt2d.cancelRequest();
            dUI84();
        }
        this.xINpNt2d = this.zYD7SXW6.get(this.njNibPNp, new MY3jR(z10));
    }

    public void setDefaultImageResId(int i10) {
        this.vo5p9AUA = i10;
    }

    public void setErrorImageResId(int i10) {
        this.gmzPK = i10;
    }

    public CJRRoundedCornerVolleyImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CJRRoundedCornerVolleyImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public static void setImageUrl(CJRRoundedCornerVolleyImageView cJRRoundedCornerVolleyImageView, Drawable drawable) {
        if (drawable != null) {
            cJRRoundedCornerVolleyImageView.setImageDrawable(drawable);
        }
    }

    public void setImageUrl(String str, ImageLoader imageLoader) {
        this.njNibPNp = str;
        this.zYD7SXW6 = imageLoader;
        osx7Pl0E(false);
    }

    public void setResponseObserver(AAnYcst aAnYcst) {
    }
}
