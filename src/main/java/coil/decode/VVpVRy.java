package coil.decode;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final Paint aXYSYCVY = new Paint(3);

    public final Bitmap aXYSYCVY(Bitmap bitmap, JQAVH jqavh) {
        Bitmap bitmapCreateBitmap;
        if (!jqavh.aXYSYCVY() && !SFMiYa.eszJ2B0a(jqavh)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width = bitmap.getWidth() / 2.0f;
        float height = bitmap.getHeight() / 2.0f;
        if (jqavh.aXYSYCVY()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (SFMiYa.eszJ2B0a(jqavh)) {
            matrix.postRotate(jqavh.eszJ2B0a(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        float f10 = rectF.left;
        if (f10 != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f10, -rectF.top);
        }
        if (SFMiYa.aXYSYCVY(jqavh)) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), coil.util.MY3jR.eLbhX59K(bitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), coil.util.MY3jR.eLbhX59K(bitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, matrix, aXYSYCVY);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    public final JQAVH eszJ2B0a(String str, p090cr.W7Cnq5 w7Cnq5, Bv3FS bv3FS) {
        if (!SFMiYa.eLbhX59K(bv3FS, str)) {
            return JQAVH.zDWsfFRp;
        }
        znre2z.MY3jR mY3jR = new znre2z.MY3jR(new Lx1jI(w7Cnq5.peek().cSLNcU()));
        return new JQAVH(mY3jR.egsKh(), mY3jR.sMxPLer());
    }
}
