package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatRatingBar extends RatingBar {
    private final Bv3FS mAppCompatProgressBarHelper;

    public AppCompatRatingBar(Context context) {
        this(context, null);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap bitmapAXYSYCVY = this.mAppCompatProgressBarHelper.aXYSYCVY();
        if (bitmapAXYSYCVY != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapAXYSYCVY.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.ratingBarStyle);
    }

    public AppCompatRatingBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        Bv3FS bv3FS = new Bv3FS(this);
        this.mAppCompatProgressBarHelper = bv3FS;
        bv3FS.eLbhX59K(attributeSet, i10);
    }
}
