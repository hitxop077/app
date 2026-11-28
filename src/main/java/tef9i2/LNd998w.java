package tef9i2;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements XbU7b {
    public final boolean aXYSYCVY;
    public final int eszJ2B0a;

    public LNd998w(int i10, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
    }

    @Override // tef9i2.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(Drawable drawable, XbU7b.MY3jR mY3jR) {
        Drawable drawableEszJ2B0a = mY3jR.eszJ2B0a();
        if (drawableEszJ2B0a == null) {
            drawableEszJ2B0a = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableEszJ2B0a, drawable});
        transitionDrawable.setCrossFadeEnabled(this.aXYSYCVY);
        transitionDrawable.startTransition(this.eszJ2B0a);
        mY3jR.aXYSYCVY(transitionDrawable);
        return true;
    }
}
