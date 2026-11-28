package N1;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final int eszJ2B0a;

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    public static List ivfTYNl(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
        return arrayList;
    }

    public float aXYSYCVY(Bitmap bitmap, List list) {
        Iterator it2 = list.iterator();
        float fEszJ2B0a = 0.0f;
        while (it2.hasNext()) {
            Rect rect = (Rect) it2.next();
            fEszJ2B0a += eszJ2B0a(zDWsfFRp(bitmap, rect), rect.width(), rect.height());
        }
        return fEszJ2B0a / list.size();
    }

    public int eLbhX59K(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            if (i11 == this.eszJ2B0a) {
                i10++;
            }
        }
        return i10;
    }

    public float eszJ2B0a(int i10, int i11, int i12) {
        return Math.min(1.0f, Math.max(0.0f, i10 / (i11 * i12)));
    }

    public int zDWsfFRp(Bitmap bitmap, Rect rect) {
        int iWidth = rect.width() * rect.height();
        int[] iArr = new int[iWidth];
        bitmap.getPixels(iArr, 0, rect.width(), rect.left, rect.top, rect.width(), rect.height());
        return iWidth - eLbhX59K(iArr);
    }
}
