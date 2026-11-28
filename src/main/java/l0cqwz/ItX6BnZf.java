package l0cqwz;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf implements nhyo99.LksRT6 {
    public final Bitmap aXYSYCVY(byte[] bArr, Rect rect) throws nuw20tz.TPlO3 {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new nuw20tz.TPlO3(1, "Failed to decode JPEG.", e10);
        }
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nhyo99.RkdvoZ apply(nhyo99.RkdvoZ rkdvoZ) throws nuw20tz.TPlO3 {
        Rect rectAXYSYCVY = rkdvoZ.aXYSYCVY();
        Bitmap bitmapAXYSYCVY = aXYSYCVY((byte[]) rkdvoZ.eLbhX59K(), rectAXYSYCVY);
        irvr1b.XbU7b xbU7bZDWsfFRp = rkdvoZ.zDWsfFRp();
        Objects.requireNonNull(xbU7bZDWsfFRp);
        return nhyo99.RkdvoZ.zPJpxWz(bitmapAXYSYCVY, xbU7bZDWsfFRp, new Rect(0, 0, bitmapAXYSYCVY.getWidth(), bitmapAXYSYCVY.getHeight()), rkdvoZ.osx7Pl0E(), irvr1b.RkdvoZ.n84TFkA9(rkdvoZ.dUI84(), rectAXYSYCVY), rkdvoZ.eszJ2B0a());
    }
}
