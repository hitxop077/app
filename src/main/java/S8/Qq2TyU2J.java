package S8;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Qq2TyU2J {
    public static int eszJ2B0a;

    public static void eszJ2B0a(String str) {
        eszJ2B0a = 0;
        while (new File(str).length() > 512000) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inSampleSize = 4;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
                bitmapDecodeFile.recycle();
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception unused) {
                int i10 = eszJ2B0a;
                if (i10 == 3) {
                    return;
                } else {
                    eszJ2B0a = i10 + 1;
                }
            }
        }
    }
}
