package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public static final Paint aXYSYCVY = new Paint(3);

    public final Bitmap aXYSYCVY(Bitmap bitmap, JQAVH jqavh) {
        if (!jqavh.aXYSYCVY() && !Gyx10a.eszJ2B0a(jqavh)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (jqavh.aXYSYCVY()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (Gyx10a.eszJ2B0a(jqavh)) {
            matrix.postRotate(jqavh.eszJ2B0a(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f10 = rectF.left;
        if (f10 != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f10, -rectF.top);
        }
        Bitmap bitmapCreateBitmap = Gyx10a.aXYSYCVY(jqavh) ? Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), coil3.util.AAnYcst.eLbhX59K(bitmap)) : Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), coil3.util.AAnYcst.eLbhX59K(bitmap));
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, aXYSYCVY);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public final JQAVH eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5, U080F u080f) {
        if (!u080f.eszJ2B0a(str, w7Cnq5)) {
            return JQAVH.zDWsfFRp;
        }
        znre2z.MY3jR mY3jR = new znre2z.MY3jR(new Lx1jI(w7Cnq5.peek().cSLNcU()));
        return new JQAVH(mY3jR.egsKh(), mY3jR.sMxPLer());
    }
}
