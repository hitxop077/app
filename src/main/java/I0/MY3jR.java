package I0;

import B0.GU39Hcg;
import J0.RFQ3AA8;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import com.google.android.gms.internal.mlkit_vision_common.Si68Zh;
import com.google.android.gms.internal.mlkit_vision_common.TBnnG9V;
import f5zilcb.VVpVRy;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements GU39Hcg {
    public volatile ByteBuffer aXYSYCVY;
    public final int dUI84;
    public volatile AAnYcst eLbhX59K;
    public volatile Bitmap eszJ2B0a;
    public final int ivfTYNl;
    public final Matrix oZ7qYn;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public MY3jR(Bitmap bitmap, int i10) {
        this.eszJ2B0a = (Bitmap) VVpVRy.uTIfLNK0(bitmap);
        this.zDWsfFRp = bitmap.getWidth();
        this.ivfTYNl = bitmap.getHeight();
        uYRSwDm(i10);
        this.osx7Pl0E = i10;
        this.dUI84 = -1;
        this.oZ7qYn = null;
    }

    public static MY3jR aXYSYCVY(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MY3jR mY3jR = new MY3jR(byteBuffer, i10, i11, i12, i13);
        mTWLV(i13, 3, jElapsedRealtime, i11, i10, byteBuffer.limit(), i12);
        return mY3jR;
    }

    public static MY3jR eLbhX59K(Image image, int i10) {
        return yxejkub(image, i10, null);
    }

    public static MY3jR eszJ2B0a(Bitmap bitmap, int i10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MY3jR mY3jR = new MY3jR(bitmap, i10);
        mTWLV(-1, 1, jElapsedRealtime, bitmap.getHeight(), bitmap.getWidth(), bitmap.getAllocationByteCount(), i10);
        return mY3jR;
    }

    public static void mTWLV(int i10, int i11, long j10, int i12, int i13, int i14, int i15) {
        Si68Zh.eszJ2B0a(TBnnG9V.aXYSYCVY("vision-common"), i10, i11, j10, i12, i13, i14, i15);
    }

    public static int uYRSwDm(int i10) {
        boolean z10 = true;
        if (i10 != 0 && i10 != 90 && i10 != 180) {
            if (i10 == 270) {
                i10 = 270;
            } else {
                z10 = false;
            }
        }
        VVpVRy.aXYSYCVY(z10, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        return i10;
    }

    public static MY3jR yxejkub(Image image, int i10, Matrix matrix) {
        Image image2;
        int i11;
        int iLimit;
        MY3jR mY3jR;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        VVpVRy.uYRSwDm(image, "Please provide a valid image");
        uYRSwDm(i10);
        boolean z10 = true;
        if (image.getFormat() != 256 && image.getFormat() != 35) {
            z10 = false;
        }
        VVpVRy.aXYSYCVY(z10, "Only JPEG and YUV_420_888 are supported now");
        Image.Plane[] planes = image.getPlanes();
        if (image.getFormat() == 256) {
            iLimit = image.getPlanes()[0].getBuffer().limit();
            image2 = image;
            i11 = i10;
            mY3jR = new MY3jR(RFQ3AA8.osx7Pl0E().eLbhX59K(image, i10), 0);
        } else {
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            image2 = image;
            i11 = i10;
            MY3jR mY3jR2 = new MY3jR(image2, image.getWidth(), image.getHeight(), i11, matrix);
            iLimit = (image2.getPlanes()[0].getBuffer().limit() * 3) / 2;
            mY3jR = mY3jR2;
        }
        mTWLV(image2.getFormat(), 5, jElapsedRealtime, image2.getHeight(), image2.getWidth(), iLimit, i11);
        return mY3jR;
    }

    public static MY3jR zDWsfFRp(Image image, int i10, Matrix matrix) {
        VVpVRy.aXYSYCVY(image.getFormat() == 35, "Only YUV_420_888 is supported now");
        return yxejkub(image, i10, matrix);
    }

    public Matrix dUI84() {
        return this.oZ7qYn;
    }

    public Bitmap ivfTYNl() {
        return this.eszJ2B0a;
    }

    public int oZ7qYn() {
        return this.dUI84;
    }

    public ByteBuffer osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public int q1ORKN() {
        return this.osx7Pl0E;
    }

    public Image.Plane[] qLLw0g() {
        if (this.eLbhX59K == null) {
            return null;
        }
        return this.eLbhX59K.aXYSYCVY();
    }

    public int rjljd6i() {
        return this.ivfTYNl;
    }

    public int uTIfLNK0() {
        return this.zDWsfFRp;
    }

    public Image zPJpxWz() {
        if (this.eLbhX59K == null) {
            return null;
        }
        return this.eLbhX59K.eszJ2B0a();
    }

    public MY3jR(Image image, int i10, int i11, int i12, Matrix matrix) {
        VVpVRy.uTIfLNK0(image);
        this.eLbhX59K = new AAnYcst(image);
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        uYRSwDm(i12);
        this.osx7Pl0E = i12;
        this.dUI84 = 35;
        this.oZ7qYn = matrix;
    }

    public MY3jR(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13) {
        boolean z10;
        if (i13 == 842094169) {
            z10 = true;
        } else if (i13 == 17) {
            i13 = 17;
            z10 = true;
        } else {
            z10 = false;
        }
        VVpVRy.eszJ2B0a(z10);
        this.aXYSYCVY = (ByteBuffer) VVpVRy.uTIfLNK0(byteBuffer);
        VVpVRy.aXYSYCVY(byteBuffer.limit() > i10 * i11, "Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format.");
        byteBuffer.rewind();
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        uYRSwDm(i12);
        this.osx7Pl0E = i12;
        this.dUI84 = i13;
        this.oZ7qYn = null;
    }
}
