package l0cqwz;

import android.graphics.Bitmap;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JQAVH implements nhyo99.LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static AAnYcst eLbhX59K(nhyo99.RkdvoZ rkdvoZ, int i10) {
            return new l0cqwz.MY3jR(rkdvoZ, i10);
        }

        public abstract nhyo99.RkdvoZ aXYSYCVY();

        public abstract int eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    public static int aXYSYCVY(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 34 || !MY3jR.eszJ2B0a(bitmap)) ? 256 : 4101;
    }

    @Override // nhyo99.LksRT6
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public nhyo99.RkdvoZ apply(AAnYcst aAnYcst) {
        nhyo99.RkdvoZ rkdvoZAXYSYCVY = aAnYcst.aXYSYCVY();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) rkdvoZAXYSYCVY.eLbhX59K()).compress(Bitmap.CompressFormat.JPEG, aAnYcst.eszJ2B0a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        irvr1b.XbU7b xbU7bZDWsfFRp = rkdvoZAXYSYCVY.zDWsfFRp();
        Objects.requireNonNull(xbU7bZDWsfFRp);
        return nhyo99.RkdvoZ.uTIfLNK0(byteArray, xbU7bZDWsfFRp, aXYSYCVY((Bitmap) rkdvoZAXYSYCVY.eLbhX59K()), rkdvoZAXYSYCVY.oZ7qYn(), rkdvoZAXYSYCVY.aXYSYCVY(), rkdvoZAXYSYCVY.osx7Pl0E(), rkdvoZAXYSYCVY.dUI84(), rkdvoZAXYSYCVY.eszJ2B0a());
    }
}
