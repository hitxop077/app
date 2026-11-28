package androidx.mediarouter.app;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
class MediaRouteVolumeSlider extends AppCompatSeekBar {
    public int fdmP9GD;
    public boolean gmzPK;
    public final float vo5p9AUA;
    public int xINpNt2d;
    public Drawable zYD7SXW6;

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.seekBarStyle);
    }

    public void aXYSYCVY(int i10, int i11) {
        if (this.xINpNt2d != i10) {
            if (Color.alpha(i10) != 255) {
                Integer.toHexString(i10);
            }
            this.xINpNt2d = i10;
        }
        if (this.fdmP9GD != i11) {
            if (Color.alpha(i11) != 255) {
                Integer.toHexString(i11);
            }
            this.fdmP9GD = i11;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int i10 = isEnabled() ? 255 : (int) (this.vo5p9AUA * 255.0f);
        Drawable drawable = this.zYD7SXW6;
        int i11 = this.xINpNt2d;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(i11, mode);
        this.zYD7SXW6.setAlpha(i10);
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) getProgressDrawable();
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            layerDrawable.findDrawableByLayerId(R.id.background).setColorFilter(this.fdmP9GD, mode);
            progressDrawable = drawableFindDrawableByLayerId;
        }
        progressDrawable.setColorFilter(this.xINpNt2d, mode);
        progressDrawable.setAlpha(i10);
    }

    public void eLbhX59K(boolean z10) {
        if (this.gmzPK == z10) {
            return;
        }
        this.gmzPK = z10;
        super.setThumb(z10 ? null : this.zYD7SXW6);
    }

    public void eszJ2B0a(int i10) {
        aXYSYCVY(i10, i10);
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        this.zYD7SXW6 = drawable;
        if (this.gmzPK) {
            drawable = null;
        }
        super.setThumb(drawable);
    }

    public MediaRouteVolumeSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vo5p9AUA = HicDZW.oZ7qYn(context);
    }
}
