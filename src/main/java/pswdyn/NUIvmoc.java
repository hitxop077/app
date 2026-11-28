package pswdyn;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class NUIvmoc {
    public static final hw7y7j.LNd998w eszJ2B0a = new MY3jR();

    public static Bitmap aXYSYCVY(hw7y7j.LNd998w lNd998w, Drawable drawable, int i10, int i11) {
        if (i10 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (i11 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                drawable.toString();
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i10 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i11 = drawable.getIntrinsicHeight();
        }
        Lock lockRjljd6i = GMtmhHQ.rjljd6i();
        lockRjljd6i.lock();
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(i10, i11, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapZDWsfFRp);
            drawable.setBounds(0, 0, i10, i11);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapZDWsfFRp;
        } finally {
            lockRjljd6i.unlock();
        }
    }

    public static d14g6x.Jg4Z0Io9 eszJ2B0a(hw7y7j.LNd998w lNd998w, Drawable drawable, int i10, int i11) {
        Bitmap bitmapAXYSYCVY;
        Drawable current = drawable.getCurrent();
        boolean z10 = false;
        if (current instanceof BitmapDrawable) {
            bitmapAXYSYCVY = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapAXYSYCVY = null;
        } else {
            bitmapAXYSYCVY = aXYSYCVY(lNd998w, current, i10, i11);
            z10 = true;
        }
        if (!z10) {
            lNd998w = eszJ2B0a;
        }
        return LNd998w.ivfTYNl(bitmapAXYSYCVY, lNd998w);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends hw7y7j.N1vNRFSd {
        @Override // hw7y7j.N1vNRFSd, hw7y7j.LNd998w
        public void eLbhX59K(Bitmap bitmap) {
        }
    }
}
