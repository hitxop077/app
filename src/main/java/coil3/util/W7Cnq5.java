package coil3.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.io.ConstantsKt;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final boolean aXYSYCVY(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == AAnYcst.ivfTYNl(config);
    }

    public final boolean eLbhX59K(boolean z10, Bitmap bitmap, bk1xwvoq.XbU7b xbU7b, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        if (z10) {
            return true;
        }
        long jAXYSYCVY = coil3.decode.GU39Hcg.aXYSYCVY(bitmap.getWidth(), bitmap.getHeight(), xbU7b, n1vNRFSd, bk1xwvoq.XbU7b.zDWsfFRp);
        return coil3.decode.GU39Hcg.zDWsfFRp(bitmap.getWidth(), bitmap.getHeight(), VI3TfJlk.eLbhX59K(jAXYSYCVY), VI3TfJlk.zDWsfFRp(jAXYSYCVY), n1vNRFSd) == 1.0d;
    }

    public final Bitmap eszJ2B0a(Drawable drawable, Bitmap.Config config, bk1xwvoq.XbU7b xbU7b, bk1xwvoq.N1vNRFSd n1vNRFSd, boolean z10) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (aXYSYCVY(bitmap, config) && eLbhX59K(z10, bitmap, xbU7b, n1vNRFSd)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iOsx7Pl0E = ZKBAd.osx7Pl0E(drawableMutate);
        int i10 = ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (iOsx7Pl0E <= 0) {
            iOsx7Pl0E = 512;
        }
        int iAXYSYCVY = ZKBAd.aXYSYCVY(drawableMutate);
        if (iAXYSYCVY > 0) {
            i10 = iAXYSYCVY;
        }
        long jAXYSYCVY = coil3.decode.GU39Hcg.aXYSYCVY(iOsx7Pl0E, i10, xbU7b, n1vNRFSd, bk1xwvoq.XbU7b.zDWsfFRp);
        double dZDWsfFRp = coil3.decode.GU39Hcg.zDWsfFRp(iOsx7Pl0E, i10, VI3TfJlk.eLbhX59K(jAXYSYCVY), VI3TfJlk.zDWsfFRp(jAXYSYCVY), n1vNRFSd);
        int iRoundToInt = MathKt.roundToInt(((double) iOsx7Pl0E) * dZDWsfFRp);
        int iRoundToInt2 = MathKt.roundToInt(dZDWsfFRp * ((double) i10));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRoundToInt, iRoundToInt2, AAnYcst.ivfTYNl(config));
        Rect bounds = drawableMutate.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iRoundToInt, iRoundToInt2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }
}
