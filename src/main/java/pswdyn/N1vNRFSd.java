package pswdyn;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd implements wtq3v5k.VVpVRy {
    public abstract Bitmap eLbhX59K(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11);

    @Override // wtq3v5k.VVpVRy
    public final d14g6x.Jg4Z0Io9 eszJ2B0a(Context context, d14g6x.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        if (!wjvz9nzo.Bv3FS.bsO5Vo(i10, i11)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i10 + " or height: " + i11 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        hw7y7j.LNd998w lNd998wOsx7Pl0E = com.bumptech.glide.RFQ3AA8.eLbhX59K(context).osx7Pl0E();
        Bitmap bitmap = (Bitmap) jg4Z0Io9.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapELbhX59K = eLbhX59K(lNd998wOsx7Pl0E, bitmap, i10, i11);
        return bitmap.equals(bitmapELbhX59K) ? jg4Z0Io9 : LNd998w.ivfTYNl(bitmapELbhX59K, lNd998wOsx7Pl0E);
    }
}
