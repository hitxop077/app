package p035b1;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.zxing.Lx1jI;
import com.google.zxing.W7Cnq5;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.HashMap;
import javax.crypto.NoSuchPaddingException;
import p095d1.AAnYcst;
import p497q7.SFMiYa;
import p729y1.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static Bitmap eszJ2B0a(String str, Context context, int i10, int i11, boolean z10) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        HashMap map = new HashMap();
        map.put(W7Cnq5.MARGIN, 5);
        map.put(W7Cnq5.ERROR_CORRECTION, XbU7b.M);
        if (!TextUtils.isEmpty(str)) {
            if (z10) {
                str = AAnYcst.eszJ2B0a(str, SFMiYa.QR_KEY);
            }
            try {
                AAnYcst aAnYcstEszJ2B0a = new Lx1jI().eszJ2B0a(str, com.google.zxing.MY3jR.QR_CODE, i10, i11, map);
                int iUYRSwDm = aAnYcstEszJ2B0a.uYRSwDm();
                int iRjljd6i = aAnYcstEszJ2B0a.rjljd6i();
                int[] iArr = new int[iUYRSwDm * iRjljd6i];
                for (int i12 = 0; i12 < iRjljd6i; i12++) {
                    int i13 = i12 * iUYRSwDm;
                    for (int i14 = 0; i14 < iUYRSwDm; i14++) {
                        iArr[i13 + i14] = aAnYcstEszJ2B0a.ivfTYNl(i14, i12) ? SFMiYa.QR_KEY_BLACK : -1;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iUYRSwDm, iRjljd6i, Bitmap.Config.RGB_565);
                bitmapCreateBitmap.setPixels(iArr, 0, iUYRSwDm, 0, 0, iUYRSwDm, iRjljd6i);
                return bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
