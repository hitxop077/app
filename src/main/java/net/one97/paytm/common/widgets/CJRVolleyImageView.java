package net.one97.paytm.common.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRVolleyImageView extends ImageView {
    public Animation fdmP9GD;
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

        /* JADX INFO: renamed from: net.one97.paytm.common.widgets.CJRVolleyImageView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1607MY3jR implements Runnable {
            public final /* synthetic */ ImageLoader.ImageContainer njNibPNp;

            public RunnableC1607MY3jR(ImageLoader.ImageContainer imageContainer) {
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
            if (CJRVolleyImageView.this.gmzPK != 0) {
                CJRVolleyImageView cJRVolleyImageView = CJRVolleyImageView.this;
                cJRVolleyImageView.setImageResource(cJRVolleyImageView.gmzPK);
            }
            CJRVolleyImageView.zDWsfFRp(CJRVolleyImageView.this);
        }

        @Override // com.android.volley.toolbox.ImageLoader.ImageListener
        public void onResponse(ImageLoader.ImageContainer imageContainer, boolean z10) {
            if (z10 && this.njNibPNp) {
                CJRVolleyImageView.this.post(new RunnableC1607MY3jR(imageContainer));
                return;
            }
            if (imageContainer.getBitmap() != null) {
                CJRVolleyImageView.this.setImageBitmap(imageContainer.getBitmap());
                if (CJRVolleyImageView.this.fdmP9GD != null) {
                    CJRVolleyImageView cJRVolleyImageView = CJRVolleyImageView.this;
                    cJRVolleyImageView.startAnimation(cJRVolleyImageView.fdmP9GD);
                }
            } else if (CJRVolleyImageView.this.vo5p9AUA != 0) {
                CJRVolleyImageView cJRVolleyImageView2 = CJRVolleyImageView.this;
                cJRVolleyImageView2.setImageResource(cJRVolleyImageView2.vo5p9AUA);
            }
            CJRVolleyImageView.zDWsfFRp(CJRVolleyImageView.this);
        }
    }

    public CJRVolleyImageView(Context context) {
        this(context, null);
    }

    public static void setImageUrl(CJRVolleyImageView cJRVolleyImageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        cJRVolleyImageView.setImageUrl(str, (ImageLoader) null);
    }

    public static /* bridge */ /* synthetic */ AAnYcst zDWsfFRp(CJRVolleyImageView cJRVolleyImageView) {
        cJRVolleyImageView.getClass();
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public final void ivfTYNl(boolean z10) {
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
            osx7Pl0E();
            return;
        }
        ImageLoader.ImageContainer imageContainer2 = this.xINpNt2d;
        if (imageContainer2 != null && imageContainer2.getRequestUrl() != null) {
            if (this.xINpNt2d.getRequestUrl().equals(this.njNibPNp)) {
                return;
            }
            this.xINpNt2d.cancelRequest();
            osx7Pl0E();
        }
        this.xINpNt2d = this.zYD7SXW6.get(this.njNibPNp, new MY3jR(z10));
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
        ivfTYNl(true);
    }

    public final void osx7Pl0E() {
        int i10 = this.vo5p9AUA;
        if (i10 != 0) {
            setImageResource(i10);
        } else {
            setImageBitmap(null);
        }
    }

    public void setDefaultImageResId(int i10) {
        this.vo5p9AUA = i10;
    }

    public void setErrorImageResId(int i10) {
        this.gmzPK = i10;
    }

    public CJRVolleyImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CJRVolleyImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, Bv3FS.fade_in);
        this.fdmP9GD = animationLoadAnimation;
        animationLoadAnimation.setDuration(context.getResources().getInteger(O5Z56VT6.grid_page_image_fade_duration));
    }

    public static void setImageUrl(CJRVolleyImageView cJRVolleyImageView, Drawable drawable) {
        if (drawable != null) {
            cJRVolleyImageView.setImageDrawable(drawable);
        }
    }

    public void setImageUrl(String str, ImageLoader imageLoader) {
        this.njNibPNp = str;
        this.zYD7SXW6 = imageLoader;
        ivfTYNl(false);
    }

    public void setResponseObserver(AAnYcst aAnYcst) {
    }
}
