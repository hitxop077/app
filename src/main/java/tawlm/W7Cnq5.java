package tawlm;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import dklu2j7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends dklu2j7.MY3jR implements HicDZW {
    public W7Cnq5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
    }

    @Override // tawlm.HicDZW
    public final Bitmap rxiMtKDl(Uri uri) {
        Parcel parcelM8rcW6 = m8rcW6();
        JmXmcSi.eLbhX59K(parcelM8rcW6, uri);
        Parcel parcelOuycaSm = ouycaSm(1, parcelM8rcW6);
        Bitmap bitmap = (Bitmap) JmXmcSi.eszJ2B0a(parcelOuycaSm, Bitmap.CREATOR);
        parcelOuycaSm.recycle();
        return bitmap;
    }
}
