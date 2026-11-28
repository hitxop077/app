package J0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import f5zilcb.VVpVRy;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static final f5zilcb.W7Cnq5 eszJ2B0a = new f5zilcb.W7Cnq5("MLKitImageUtils", "");
    public static final LNd998w aXYSYCVY = new LNd998w();

    public static LNd998w aXYSYCVY() {
        return aXYSYCVY;
    }

    public int eLbhX59K(I0.MY3jR mY3jR) {
        return mY3jR.oZ7qYn();
    }

    public i19vi2zz.AAnYcst eszJ2B0a(I0.MY3jR mY3jR) throws p699x0.MY3jR {
        int iOZ7qYn = mY3jR.oZ7qYn();
        if (iOZ7qYn == -1) {
            return i19vi2zz.RFQ3AA8.ahxwvx7((Bitmap) VVpVRy.uTIfLNK0(mY3jR.ivfTYNl()));
        }
        if (iOZ7qYn != 17) {
            if (iOZ7qYn == 35) {
                return i19vi2zz.RFQ3AA8.ahxwvx7(mY3jR.zPJpxWz());
            }
            if (iOZ7qYn != 842094169) {
                throw new p699x0.MY3jR("Unsupported image format: " + mY3jR.oZ7qYn(), 3);
            }
        }
        return i19vi2zz.RFQ3AA8.ahxwvx7((ByteBuffer) VVpVRy.uTIfLNK0(mY3jR.osx7Pl0E()));
    }

    public Matrix ivfTYNl(int i10, int i11, int i12) {
        if (i12 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i10) / 2.0f, (-i11) / 2.0f);
        matrix.postRotate(i12 * 90);
        int i13 = i12 % 2;
        int i14 = i13 != 0 ? i11 : i10;
        if (i13 == 0) {
            i10 = i11;
        }
        matrix.postTranslate(i14 / 2.0f, i10 / 2.0f);
        return matrix;
    }

    public int zDWsfFRp(I0.MY3jR mY3jR) {
        if (mY3jR.oZ7qYn() == -1) {
            return ((Bitmap) VVpVRy.uTIfLNK0(mY3jR.ivfTYNl())).getAllocationByteCount();
        }
        if (mY3jR.oZ7qYn() == 17 || mY3jR.oZ7qYn() == 842094169) {
            return ((ByteBuffer) VVpVRy.uTIfLNK0(mY3jR.osx7Pl0E())).limit();
        }
        if (mY3jR.oZ7qYn() != 35) {
            return 0;
        }
        return (((Image.Plane[]) VVpVRy.uTIfLNK0(mY3jR.qLLw0g()))[0].getBuffer().limit() * 3) / 2;
    }
}
