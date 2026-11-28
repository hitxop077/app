package hirp4pk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AliKj1I {
    public static Bitmap eszJ2B0a(Context context, int i10) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        if (drawableOsx7Pl0E == null) {
            return null;
        }
        Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableOsx7Pl0E);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableJAM6dcNA.getIntrinsicWidth(), drawableJAM6dcNA.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableJAM6dcNA.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableJAM6dcNA.draw(canvas);
        return bitmapCreateBitmap;
    }
}
