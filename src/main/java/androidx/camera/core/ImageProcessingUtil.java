package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.impl.IGmZk;
import java.nio.ByteBuffer;
import java.util.Locale;
import nuw20tz.BcXKTU;
import nuw20tz.HUx1xD;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ImageProcessingUtil {
    public static int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements LNd998w.MY3jR {
        public final int aXYSYCVY;
        public final ByteBuffer eszJ2B0a;

        public AAnYcst(ByteBuffer byteBuffer, int i10) {
            this.eszJ2B0a = byteBuffer;
            this.aXYSYCVY = i10;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int ivfTYNl() {
            return this.aXYSYCVY;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public int osx7Pl0E() {
            return 2;
        }

        @Override // androidx.camera.core.LNd998w.MY3jR
        public ByteBuffer zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.camera.core.AAnYcst {
        public final int fdmP9GD;
        public final int xINpNt2d;
        public final LNd998w.MY3jR[] zYD7SXW6;

        /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0296MY3jR implements LNd998w.MY3jR {
            public final /* synthetic */ ByteBuffer aXYSYCVY;
            public final /* synthetic */ int eszJ2B0a;

            public C0296MY3jR(int i10, ByteBuffer byteBuffer) {
                this.eszJ2B0a = i10;
                this.aXYSYCVY = byteBuffer;
            }

            @Override // androidx.camera.core.LNd998w.MY3jR
            public int ivfTYNl() {
                return this.eszJ2B0a;
            }

            @Override // androidx.camera.core.LNd998w.MY3jR
            public int osx7Pl0E() {
                return 1;
            }

            @Override // androidx.camera.core.LNd998w.MY3jR
            public ByteBuffer zDWsfFRp() {
                return this.aXYSYCVY;
            }
        }

        public MY3jR(LNd998w lNd998w, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12) {
            super(lNd998w);
            this.zYD7SXW6 = osx7Pl0E(byteBuffer, byteBuffer2, byteBuffer3, i10);
            this.xINpNt2d = i10;
            this.fdmP9GD = i11;
        }

        @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
        public int getHeight() {
            return this.fdmP9GD;
        }

        @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
        public int getWidth() {
            return this.xINpNt2d;
        }

        public final LNd998w.MY3jR[] osx7Pl0E(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
            return new LNd998w.MY3jR[]{new C0296MY3jR(i10, byteBuffer), new AAnYcst(byteBuffer2, i10), new AAnYcst(byteBuffer3, i10)};
        }

        @Override // androidx.camera.core.AAnYcst, androidx.camera.core.LNd998w
        public LNd998w.MY3jR[] pv6OM() {
            return this.zYD7SXW6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static /* synthetic */ void aXYSYCVY(LNd998w lNd998w, LNd998w lNd998w2, LNd998w lNd998w3) {
        if (lNd998w == null || lNd998w2 == null) {
            return;
        }
        lNd998w2.close();
    }

    public static LNd998w dUI84(final LNd998w lNd998w, IGmZk iGmZk, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!uTIfLNK0(lNd998w)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!q1ORKN(i10)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (oZ7qYn(lNd998w, iGmZk.getSurface(), byteBuffer, i10, z10) == RFQ3AA8.ERROR_CONVERSION) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            BcXKTU.eszJ2B0a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(eszJ2B0a)));
            eszJ2B0a++;
        }
        final LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
        if (lNd998wZDWsfFRp == null) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        HUx1xD hUx1xD = new HUx1xD(lNd998wZDWsfFRp);
        hUx1xD.eszJ2B0a(new androidx.camera.core.AAnYcst.MY3jR() { // from class: nuw20tz.CuakH3s9
            @Override // androidx.camera.core.AAnYcst.MY3jR
            public final void osx7Pl0E(androidx.camera.core.LNd998w lNd998w2) {
                ImageProcessingUtil.aXYSYCVY(lNd998wZDWsfFRp, lNd998w, lNd998w2);
            }
        });
        return hUx1xD;
    }

    public static boolean eLbhX59K(LNd998w lNd998w) {
        if (!uTIfLNK0(lNd998w)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (zDWsfFRp(lNd998w) != RFQ3AA8.ERROR_CONVERSION) {
            return true;
        }
        BcXKTU.eLbhX59K("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    public static /* synthetic */ void eszJ2B0a(LNd998w lNd998w, LNd998w lNd998w2, LNd998w lNd998w3) {
        if (lNd998w == null || lNd998w2 == null) {
            return;
        }
        lNd998w2.close();
    }

    public static LNd998w ivfTYNl(IGmZk iGmZk, byte[] bArr) {
        HicDZW.eszJ2B0a(iGmZk.eszJ2B0a() == 256);
        HicDZW.dUI84(bArr);
        Surface surface = iGmZk.getSurface();
        HicDZW.dUI84(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
        if (lNd998wZDWsfFRp == null) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return lNd998wZDWsfFRp;
    }

    public static RFQ3AA8 mTWLV(LNd998w lNd998w, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = lNd998w.getWidth();
        int height = lNd998w.getHeight();
        int iIvfTYNl = lNd998w.pv6OM()[0].ivfTYNl();
        int iIvfTYNl2 = lNd998w.pv6OM()[1].ivfTYNl();
        int iIvfTYNl3 = lNd998w.pv6OM()[2].ivfTYNl();
        int iOsx7Pl0E = lNd998w.pv6OM()[1].osx7Pl0E();
        Image imageAXYSYCVY = t1b23036.MY3jR.aXYSYCVY(imageWriter);
        if (imageAXYSYCVY == null) {
            return RFQ3AA8.ERROR_CONVERSION;
        }
        if (nativeRotateYUV(lNd998w.pv6OM()[0].zDWsfFRp(), iIvfTYNl, lNd998w.pv6OM()[1].zDWsfFRp(), iIvfTYNl2, lNd998w.pv6OM()[2].zDWsfFRp(), iIvfTYNl3, iOsx7Pl0E, imageAXYSYCVY.getPlanes()[0].getBuffer(), imageAXYSYCVY.getPlanes()[0].getRowStride(), imageAXYSYCVY.getPlanes()[0].getPixelStride(), imageAXYSYCVY.getPlanes()[1].getBuffer(), imageAXYSYCVY.getPlanes()[1].getRowStride(), imageAXYSYCVY.getPlanes()[1].getPixelStride(), imageAXYSYCVY.getPlanes()[2].getBuffer(), imageAXYSYCVY.getPlanes()[2].getRowStride(), imageAXYSYCVY.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return RFQ3AA8.ERROR_CONVERSION;
        }
        t1b23036.MY3jR.zDWsfFRp(imageWriter, imageAXYSYCVY);
        return RFQ3AA8.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    public static RFQ3AA8 oZ7qYn(LNd998w lNd998w, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = lNd998w.getWidth();
        int height = lNd998w.getHeight();
        int iIvfTYNl = lNd998w.pv6OM()[0].ivfTYNl();
        int iIvfTYNl2 = lNd998w.pv6OM()[1].ivfTYNl();
        int iIvfTYNl3 = lNd998w.pv6OM()[2].ivfTYNl();
        int iOsx7Pl0E = lNd998w.pv6OM()[0].osx7Pl0E();
        int iOsx7Pl0E2 = lNd998w.pv6OM()[1].osx7Pl0E();
        return nativeConvertAndroid420ToABGR(lNd998w.pv6OM()[0].zDWsfFRp(), iIvfTYNl, lNd998w.pv6OM()[1].zDWsfFRp(), iIvfTYNl2, lNd998w.pv6OM()[2].zDWsfFRp(), iIvfTYNl3, iOsx7Pl0E, iOsx7Pl0E2, surface, byteBuffer, width, height, z10 ? iOsx7Pl0E : 0, z10 ? iOsx7Pl0E2 : 0, z10 ? iOsx7Pl0E2 : 0, i10) != 0 ? RFQ3AA8.ERROR_CONVERSION : RFQ3AA8.SUCCESS;
    }

    public static Bitmap osx7Pl0E(LNd998w lNd998w) {
        if (lNd998w.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = lNd998w.getWidth();
        int height = lNd998w.getHeight();
        int iIvfTYNl = lNd998w.pv6OM()[0].ivfTYNl();
        int iIvfTYNl2 = lNd998w.pv6OM()[1].ivfTYNl();
        int iIvfTYNl3 = lNd998w.pv6OM()[2].ivfTYNl();
        int iOsx7Pl0E = lNd998w.pv6OM()[0].osx7Pl0E();
        int iOsx7Pl0E2 = lNd998w.pv6OM()[1].osx7Pl0E();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(lNd998w.getWidth(), lNd998w.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(lNd998w.pv6OM()[0].zDWsfFRp(), iIvfTYNl, lNd998w.pv6OM()[1].zDWsfFRp(), iIvfTYNl2, lNd998w.pv6OM()[2].zDWsfFRp(), iIvfTYNl3, iOsx7Pl0E, iOsx7Pl0E2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static boolean q1ORKN(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    public static boolean qLLw0g(LNd998w lNd998w) {
        return lNd998w.pv6OM().length == 3 && lNd998w.pv6OM()[1].osx7Pl0E() == 2 && nativeGetYUVImageVUOff(lNd998w.pv6OM()[2].zDWsfFRp(), lNd998w.pv6OM()[1].zDWsfFRp()) == -1;
    }

    public static boolean rJCQt16(Surface surface, byte[] bArr) {
        HicDZW.dUI84(bArr);
        HicDZW.dUI84(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        BcXKTU.eLbhX59K("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }

    public static void rjljd6i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static boolean uTIfLNK0(LNd998w lNd998w) {
        return lNd998w.getFormat() == 35 && lNd998w.pv6OM().length == 3;
    }

    public static LNd998w uYRSwDm(LNd998w lNd998w, IGmZk iGmZk, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        final LNd998w lNd998w2;
        RFQ3AA8 rfq3aa8MTWLV;
        if (!uTIfLNK0(lNd998w)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!q1ORKN(i10)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        RFQ3AA8 rfq3aa8 = RFQ3AA8.ERROR_CONVERSION;
        if (i10 > 0) {
            lNd998w2 = lNd998w;
            rfq3aa8MTWLV = mTWLV(lNd998w2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            lNd998w2 = lNd998w;
            rfq3aa8MTWLV = rfq3aa8;
        }
        if (rfq3aa8MTWLV == rfq3aa8) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final LNd998w lNd998wZDWsfFRp = iGmZk.zDWsfFRp();
        if (lNd998wZDWsfFRp == null) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        HUx1xD hUx1xD = new HUx1xD(lNd998wZDWsfFRp);
        hUx1xD.eszJ2B0a(new androidx.camera.core.AAnYcst.MY3jR() { // from class: nuw20tz.IJQvNt
            @Override // androidx.camera.core.AAnYcst.MY3jR
            public final void osx7Pl0E(androidx.camera.core.LNd998w lNd998w3) {
                ImageProcessingUtil.eszJ2B0a(lNd998wZDWsfFRp, lNd998w2, lNd998w3);
            }
        });
        return hUx1xD;
    }

    public static LNd998w yxejkub(LNd998w lNd998w, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i10) {
        if (!uTIfLNK0(lNd998w)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!q1ORKN(i10)) {
            BcXKTU.eLbhX59K("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 == 0 && qLLw0g(lNd998w)) {
            return null;
        }
        int i11 = i10 % 180;
        int width = i11 == 0 ? lNd998w.getWidth() : lNd998w.getHeight();
        int height = i11 == 0 ? lNd998w.getHeight() : lNd998w.getWidth();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        int i12 = height;
        if (nativeRotateYUV(lNd998w.pv6OM()[0].zDWsfFRp(), lNd998w.pv6OM()[0].ivfTYNl(), lNd998w.pv6OM()[1].zDWsfFRp(), lNd998w.pv6OM()[1].ivfTYNl(), lNd998w.pv6OM()[2].zDWsfFRp(), lNd998w.pv6OM()[2].ivfTYNl(), lNd998w.pv6OM()[2].osx7Pl0E(), byteBuffer4, width, 1, byteBufferNativeNewDirectByteBuffer, width, 2, byteBuffer5, width, 2, byteBuffer, byteBuffer2, byteBuffer3, lNd998w.getWidth(), lNd998w.getHeight(), i10) == 0) {
            return new HUx1xD(new MY3jR(lNd998w, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, width, i12, i10));
        }
        BcXKTU.eLbhX59K("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    public static RFQ3AA8 zDWsfFRp(LNd998w lNd998w) {
        int width = lNd998w.getWidth();
        int height = lNd998w.getHeight();
        int iIvfTYNl = lNd998w.pv6OM()[0].ivfTYNl();
        int iIvfTYNl2 = lNd998w.pv6OM()[1].ivfTYNl();
        int iIvfTYNl3 = lNd998w.pv6OM()[2].ivfTYNl();
        int iOsx7Pl0E = lNd998w.pv6OM()[0].osx7Pl0E();
        int iOsx7Pl0E2 = lNd998w.pv6OM()[1].osx7Pl0E();
        return nativeShiftPixel(lNd998w.pv6OM()[0].zDWsfFRp(), iIvfTYNl, lNd998w.pv6OM()[1].zDWsfFRp(), iIvfTYNl2, lNd998w.pv6OM()[2].zDWsfFRp(), iIvfTYNl3, iOsx7Pl0E, iOsx7Pl0E2, width, height, iOsx7Pl0E, iOsx7Pl0E2, iOsx7Pl0E2) != 0 ? RFQ3AA8.ERROR_CONVERSION : RFQ3AA8.SUCCESS;
    }

    public static void zPJpxWz(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }
}
