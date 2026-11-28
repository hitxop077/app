package ffhdx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import d14g6x.Jg4Z0Io9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import kotlin.time.InstantKt;
import pswdyn.GMtmhHQ;
import pswdyn.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public final DisplayMetrics aXYSYCVY;
    public final hw7y7j.AAnYcst eLbhX59K;
    public final hw7y7j.LNd998w eszJ2B0a;
    public final List zDWsfFRp;
    public static final wtq3v5k.GU39Hcg ivfTYNl = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.DisableDecoder", Boolean.FALSE);
    public static final wtq3v5k.GU39Hcg osx7Pl0E = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.integration.webp.decoder.WebpDownsampler.SystemDecoder", Boolean.TRUE);
    public static final Gyx10a.AAnYcst dUI84 = new MY3jR();
    public static final Queue oZ7qYn = wjvz9nzo.Bv3FS.dUI84(0);

    public JQAVH(List list, DisplayMetrics displayMetrics, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst) {
        this.zDWsfFRp = list;
        this.aXYSYCVY = (DisplayMetrics) wjvz9nzo.Lx1jI.zDWsfFRp(displayMetrics);
        this.eszJ2B0a = (hw7y7j.LNd998w) wjvz9nzo.Lx1jI.zDWsfFRp(lNd998w);
        this.eLbhX59K = (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap dUI84(java.io.InputStream r5, android.graphics.BitmapFactory.Options r6, pswdyn.Gyx10a.AAnYcst r7, hw7y7j.LNd998w r8) throws java.io.IOException {
        /*
            boolean r0 = r6.inJustDecodeBounds
            if (r0 == 0) goto La
            r0 = 10485760(0xa00000, float:1.469368E-38)
            r5.mark(r0)
            goto Ld
        La:
            r7.eszJ2B0a()
        Ld:
            int r0 = r6.outWidth
            int r1 = r6.outHeight
            java.lang.String r2 = r6.outMimeType
            java.util.concurrent.locks.Lock r3 = pswdyn.GMtmhHQ.rjljd6i()
            r3.lock()
            r3 = 0
            android.graphics.Bitmap r7 = com.bumptech.glide.integration.webp.WebpBitmapFactory.decodeStream(r5, r3, r6)     // Catch: java.lang.IllegalArgumentException -> L2e java.lang.Throwable -> L55
            java.util.concurrent.locks.Lock r8 = pswdyn.GMtmhHQ.rjljd6i()
            r8.unlock()
            boolean r6 = r6.inJustDecodeBounds
            if (r6 == 0) goto L2d
            r5.reset()
        L2d:
            return r7
        L2e:
            r4 = move-exception
            java.io.IOException r0 = mTWLV(r4, r0, r1, r2, r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r1 = "WebpDownsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L55
            android.graphics.Bitmap r1 = r6.inBitmap     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L54
            r5.reset()     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L55
            android.graphics.Bitmap r1 = r6.inBitmap     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L55
            r8.eLbhX59K(r1)     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L55
            r6.inBitmap = r3     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L55
            android.graphics.Bitmap r5 = dUI84(r5, r6, r7, r8)     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L55
            java.util.concurrent.locks.Lock r6 = pswdyn.GMtmhHQ.rjljd6i()
            r6.unlock()
            return r5
        L53:
            throw r0     // Catch: java.lang.Throwable -> L55
        L54:
            throw r0     // Catch: java.lang.Throwable -> L55
        L55:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = pswdyn.GMtmhHQ.rjljd6i()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ffhdx.JQAVH.dUI84(java.io.InputStream, android.graphics.BitmapFactory$Options, pswdyn.Gyx10a$AAnYcst, hw7y7j.LNd998w):android.graphics.Bitmap");
    }

    public static void eLbhX59K(ImageHeaderParser.ImageType imageType, InputStream inputStream, Gyx10a.AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w, pswdyn.VVpVRy vVpVRy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            return;
        }
        float fAXYSYCVY = (i10 == 90 || i10 == 270) ? vVpVRy.aXYSYCVY(i12, i11, i13, i14) : vVpVRy.aXYSYCVY(i11, i12, i13, i14);
        if (fAXYSYCVY <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fAXYSYCVY + " from: " + vVpVRy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        pswdyn.VVpVRy.W7Cnq5 w7Cnq5EszJ2B0a = vVpVRy.eszJ2B0a(i11, i12, i13, i14);
        if (w7Cnq5EszJ2B0a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i11;
        float f11 = i12;
        int iRtsRj = i11 / rtsRj(fAXYSYCVY * f10);
        int iRtsRj2 = i12 / rtsRj(fAXYSYCVY * f11);
        pswdyn.VVpVRy.W7Cnq5 w7Cnq5 = pswdyn.VVpVRy.W7Cnq5.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(w7Cnq5EszJ2B0a == w7Cnq5 ? Math.max(iRtsRj, iRtsRj2) : Math.min(iRtsRj, iRtsRj2)));
        if (w7Cnq5EszJ2B0a == w7Cnq5 && iMax < 1.0f / fAXYSYCVY) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i15 = iMax / 8;
            if (i15 > 0) {
                iFloor /= i15;
                iFloor2 /= i15;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f12 = iMax;
            iFloor = (int) Math.floor(f10 / f12);
            iFloor2 = (int) Math.floor(f11 / f12);
        } else if (imageType == ImageHeaderParser.ImageType.WEBP || imageType == ImageHeaderParser.ImageType.WEBP_A) {
            float f13 = iMax;
            iFloor = Math.round(f10 / f13);
            iFloor2 = Math.round(f11 / f13);
        } else if (i11 % iMax == 0 && i12 % iMax == 0) {
            iFloor = i11 / iMax;
            iFloor2 = i12 / iMax;
        } else {
            int[] iArrZPJpxWz = zPJpxWz(inputStream, options, aAnYcst, lNd998w);
            iFloor = iArrZPJpxWz[0];
            iFloor2 = iArrZPJpxWz[1];
        }
        options.inTargetDensity = eszJ2B0a(vVpVRy.aXYSYCVY(iFloor, iFloor2, i13, i14));
        options.inDensity = InstantKt.NANOS_PER_SECOND;
        if (uYRSwDm(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        Log.isLoggable("WebpDownsampler", 2);
    }

    public static int eszJ2B0a(double d10) {
        int iRtsRj = rtsRj(1.0E9d * d10);
        return rtsRj((d10 / ((double) (iRtsRj / 1.0E9f))) * ((double) iRtsRj));
    }

    public static void jAM6dcNA(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static IOException mTWLV(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + qLLw0g(options), illegalArgumentException);
    }

    public static String oZ7qYn(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void oyaOvpOs(BitmapFactory.Options options, hw7y7j.LNd998w lNd998w, int i10, int i11) {
        if (Build.VERSION.SDK_INT < 26 || options.inPreferredConfig != Bitmap.Config.HARDWARE) {
            options.inBitmap = lNd998w.ivfTYNl(i10, i11, options.inPreferredConfig);
        }
    }

    public static String qLLw0g(BitmapFactory.Options options) {
        return oZ7qYn(options.inBitmap);
    }

    public static void rJCQt16(BitmapFactory.Options options) {
        jAM6dcNA(options);
        Queue queue = oZ7qYn;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static synchronized BitmapFactory.Options rjljd6i() {
        BitmapFactory.Options options;
        Queue queue = oZ7qYn;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            jAM6dcNA(options);
        }
        return options;
    }

    public static int rtsRj(double d10) {
        return (int) (d10 + 0.5d);
    }

    public static boolean uYRSwDm(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    public static void yxejkub(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        oZ7qYn(bitmap);
        qLLw0g(options);
        int i14 = options.inSampleSize;
        Thread.currentThread().getName();
        wjvz9nzo.W7Cnq5.eszJ2B0a(j10);
    }

    public static int[] zPJpxWz(InputStream inputStream, BitmapFactory.Options options, Gyx10a.AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w) throws IOException {
        options.inJustDecodeBounds = true;
        dUI84(inputStream, options, aAnYcst, lNd998w);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public final void aXYSYCVY(InputStream inputStream, wtq3v5k.AAnYcst aAnYcst, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (aAnYcst == wtq3v5k.AAnYcst.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = com.bumptech.glide.load.MY3jR.osx7Pl0E(this.zDWsfFRp, inputStream, this.eLbhX59K).hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("WebpDownsampler", 3)) {
                Objects.toString(aAnYcst);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444 || config == Bitmap.Config.ALPHA_8) {
            options.inDither = true;
        }
    }

    public Jg4Z0Io9 ivfTYNl(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW, Gyx10a.AAnYcst aAnYcst) {
        wjvz9nzo.Lx1jI.eszJ2B0a(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.eLbhX59K.eLbhX59K(65536, byte[].class);
        BitmapFactory.Options optionsRjljd6i = rjljd6i();
        optionsRjljd6i.inTempStorage = bArr;
        wtq3v5k.AAnYcst aAnYcst2 = (wtq3v5k.AAnYcst) hicDZW.eLbhX59K(Gyx10a.osx7Pl0E);
        pswdyn.VVpVRy vVpVRy = (pswdyn.VVpVRy) hicDZW.eLbhX59K(Gyx10a.oZ7qYn);
        boolean zBooleanValue = ((Boolean) hicDZW.eLbhX59K(Gyx10a.rjljd6i)).booleanValue();
        wtq3v5k.GU39Hcg gU39Hcg = Gyx10a.zPJpxWz;
        try {
            return pswdyn.LNd998w.ivfTYNl(osx7Pl0E(inputStream, optionsRjljd6i, vVpVRy, aAnYcst2, hicDZW.eLbhX59K(gU39Hcg) != null && ((Boolean) hicDZW.eLbhX59K(gU39Hcg)).booleanValue(), i10, i11, zBooleanValue, aAnYcst), this.eszJ2B0a);
        } finally {
            rJCQt16(optionsRjljd6i);
            this.eLbhX59K.ivfTYNl(bArr, byte[].class);
        }
    }

    public final boolean n84TFkA9(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public final Bitmap osx7Pl0E(InputStream inputStream, BitmapFactory.Options options, pswdyn.VVpVRy vVpVRy, wtq3v5k.AAnYcst aAnYcst, boolean z10, int i10, int i11, boolean z11, Gyx10a.AAnYcst aAnYcst2) throws IOException {
        int i12;
        int i13;
        BitmapFactory.Options options2;
        Bitmap bitmap;
        long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
        int[] iArrZPJpxWz = zPJpxWz(inputStream, options, aAnYcst2, this.eszJ2B0a);
        int i14 = iArrZPJpxWz[0];
        int i15 = iArrZPJpxWz[1];
        String str = options.outMimeType;
        boolean z12 = (i14 == -1 || i15 == -1) ? false : z10;
        int iAXYSYCVY = com.bumptech.glide.load.MY3jR.aXYSYCVY(this.zDWsfFRp, inputStream, this.eLbhX59K);
        int iZPJpxWz = GMtmhHQ.zPJpxWz(iAXYSYCVY);
        boolean zUTIfLNK0 = GMtmhHQ.uTIfLNK0(iAXYSYCVY);
        int i16 = i10 == Integer.MIN_VALUE ? i14 : i10;
        if (i11 == Integer.MIN_VALUE) {
            i13 = i16;
            i12 = i15;
        } else {
            int i17 = i16;
            i12 = i11;
            i13 = i17;
        }
        ImageHeaderParser.ImageType imageTypeOsx7Pl0E = com.bumptech.glide.load.MY3jR.osx7Pl0E(this.zDWsfFRp, inputStream, this.eLbhX59K);
        eLbhX59K(imageTypeOsx7Pl0E, inputStream, aAnYcst2, this.eszJ2B0a, vVpVRy, iZPJpxWz, i14, i15, i13, i12, options);
        int i18 = i13;
        int i19 = i12;
        aXYSYCVY(inputStream, aAnYcst, z12, zUTIfLNK0, options, i18, i19);
        if (n84TFkA9(imageTypeOsx7Pl0E)) {
            if (!z11) {
                float f10 = uYRSwDm(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                float f11 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i14 / f11);
                int iCeil2 = (int) Math.ceil(i15 / f11);
                int iRound = Math.round(iCeil * f10);
                int iRound2 = Math.round(iCeil2 * f10);
                Log.isLoggable("WebpDownsampler", 2);
                i19 = iRound2;
                i18 = iRound;
            }
            if (i18 <= 0 || i19 <= 0) {
                options2 = options;
            } else {
                options2 = options;
                oyaOvpOs(options2, this.eszJ2B0a, i18, i19);
            }
        } else {
            options2 = options;
        }
        Bitmap bitmapDUI84 = dUI84(inputStream, options2, aAnYcst2, this.eszJ2B0a);
        aAnYcst2.aXYSYCVY(this.eszJ2B0a, bitmapDUI84);
        if (Log.isLoggable("WebpDownsampler", 2)) {
            bitmap = bitmapDUI84;
            yxejkub(i14, i15, str, options2, bitmap, i10, i11, jAXYSYCVY);
        } else {
            bitmap = bitmapDUI84;
        }
        if (bitmap == null) {
            return null;
        }
        bitmap.setDensity(this.aXYSYCVY.densityDpi);
        Bitmap bitmapYxejkub = GMtmhHQ.yxejkub(this.eszJ2B0a, bitmap, iAXYSYCVY);
        if (!bitmap.equals(bitmapYxejkub)) {
            this.eszJ2B0a.eLbhX59K(bitmap);
        }
        return bitmapYxejkub;
    }

    public boolean q1ORKN(InputStream inputStream, wtq3v5k.HicDZW hicDZW) throws IOException {
        if (((Boolean) hicDZW.eLbhX59K(ivfTYNl)).booleanValue()) {
            return false;
        }
        if (!((Boolean) hicDZW.eLbhX59K(osx7Pl0E)).booleanValue()) {
            return com.bumptech.glide.integration.webp.RFQ3AA8.dUI84(com.bumptech.glide.integration.webp.RFQ3AA8.aXYSYCVY(inputStream, this.eLbhX59K));
        }
        if (com.bumptech.glide.integration.webp.RFQ3AA8.eszJ2B0a) {
            return false;
        }
        com.bumptech.glide.integration.webp.RFQ3AA8.N1vNRFSd n1vNRFSdAXYSYCVY = com.bumptech.glide.integration.webp.RFQ3AA8.aXYSYCVY(inputStream, this.eLbhX59K);
        return com.bumptech.glide.integration.webp.RFQ3AA8.dUI84(n1vNRFSdAXYSYCVY) && n1vNRFSdAXYSYCVY != com.bumptech.glide.integration.webp.RFQ3AA8.N1vNRFSd.WEBP_SIMPLE;
    }

    public boolean uTIfLNK0(ByteBuffer byteBuffer, wtq3v5k.HicDZW hicDZW) {
        if (((Boolean) hicDZW.eLbhX59K(ivfTYNl)).booleanValue()) {
            return false;
        }
        if (!((Boolean) hicDZW.eLbhX59K(osx7Pl0E)).booleanValue()) {
            return com.bumptech.glide.integration.webp.RFQ3AA8.dUI84(com.bumptech.glide.integration.webp.RFQ3AA8.eLbhX59K(byteBuffer));
        }
        if (com.bumptech.glide.integration.webp.RFQ3AA8.eszJ2B0a) {
            return false;
        }
        com.bumptech.glide.integration.webp.RFQ3AA8.N1vNRFSd n1vNRFSdELbhX59K = com.bumptech.glide.integration.webp.RFQ3AA8.eLbhX59K(byteBuffer);
        return com.bumptech.glide.integration.webp.RFQ3AA8.dUI84(n1vNRFSdELbhX59K) && n1vNRFSdELbhX59K != com.bumptech.glide.integration.webp.RFQ3AA8.N1vNRFSd.WEBP_SIMPLE;
    }

    public Jg4Z0Io9 zDWsfFRp(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return ivfTYNl(inputStream, i10, i11, hicDZW, dUI84);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Gyx10a.AAnYcst {
        @Override // pswdyn.Gyx10a.AAnYcst
        public void eszJ2B0a() {
        }

        @Override // pswdyn.Gyx10a.AAnYcst
        public void aXYSYCVY(hw7y7j.LNd998w lNd998w, Bitmap bitmap) {
        }
    }
}
