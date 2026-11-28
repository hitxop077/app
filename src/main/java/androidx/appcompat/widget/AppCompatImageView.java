package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final LNd998w mBackgroundTintHelper;
    private boolean mHasLevel;
    private final Lx1jI mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.eLbhX59K();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            return lx1jI.zDWsfFRp();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            return lx1jI.ivfTYNl();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.mImageHelper.osx7Pl0E() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.dUI84(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.eLbhX59K();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null && drawable != null && !this.mHasLevel) {
            lx1jI.oZ7qYn(drawable);
        }
        super.setImageDrawable(drawable);
        Lx1jI lx1jI2 = this.mImageHelper;
        if (lx1jI2 != null) {
            lx1jI2.eLbhX59K();
            if (this.mHasLevel) {
                return;
            }
            this.mImageHelper.aXYSYCVY();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.rjljd6i(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.eLbhX59K();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.zPJpxWz(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.zPJpxWz(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        Lx1jI lx1jI = this.mImageHelper;
        if (lx1jI != null) {
            lx1jI.qLLw0g(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        this.mHasLevel = false;
        RNKsLmd.eszJ2B0a(this, getContext());
        LNd998w lNd998w = new LNd998w(this);
        this.mBackgroundTintHelper = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        Lx1jI lx1jI = new Lx1jI(this);
        this.mImageHelper = lx1jI;
        lx1jI.dUI84(attributeSet, i10);
    }
}
