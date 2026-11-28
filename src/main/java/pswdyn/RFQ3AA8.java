package pswdyn;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements wtq3v5k.Lx1jI {
    public final hw7y7j.LNd998w eszJ2B0a = new hw7y7j.N1vNRFSd();

    @Override // wtq3v5k.Lx1jI
    public /* bridge */ /* synthetic */ d14g6x.Jg4Z0Io9 aXYSYCVY(Object obj, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return eLbhX59K(AAnYcst.eszJ2B0a(obj), i10, i11, hicDZW);
    }

    public d14g6x.Jg4Z0Io9 eLbhX59K(ImageDecoder.Source source, int i10, int i11, wtq3v5k.HicDZW hicDZW) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ry1d2.RFQ3AA8(i10, i11, hicDZW));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new LNd998w(bitmapDecodeBitmap, this.eszJ2B0a);
    }

    @Override // wtq3v5k.Lx1jI
    public /* bridge */ /* synthetic */ boolean eszJ2B0a(Object obj, wtq3v5k.HicDZW hicDZW) {
        return zDWsfFRp(AAnYcst.eszJ2B0a(obj), hicDZW);
    }

    public boolean zDWsfFRp(ImageDecoder.Source source, wtq3v5k.HicDZW hicDZW) {
        return true;
    }
}
