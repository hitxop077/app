package pswdyn;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a {
    public static final AAnYcst q1ORKN;
    public static final Set qLLw0g;
    public static final wtq3v5k.GU39Hcg rjljd6i;
    public static final Set uTIfLNK0;
    public static final Queue uYRSwDm;
    public static final wtq3v5k.GU39Hcg zPJpxWz;
    public final DisplayMetrics aXYSYCVY;
    public final hw7y7j.AAnYcst eLbhX59K;
    public final hw7y7j.LNd998w eszJ2B0a;
    public final Jg4Z0Io9 ivfTYNl = Jg4Z0Io9.aXYSYCVY();
    public final List zDWsfFRp;
    public static final wtq3v5k.GU39Hcg osx7Pl0E = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", wtq3v5k.AAnYcst.DEFAULT);
    public static final wtq3v5k.GU39Hcg dUI84 = wtq3v5k.GU39Hcg.ivfTYNl("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final wtq3v5k.GU39Hcg oZ7qYn = VVpVRy.oZ7qYn;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void aXYSYCVY(hw7y7j.LNd998w lNd998w, Bitmap bitmap);

        void eszJ2B0a();
    }

    static {
        Boolean bool = Boolean.FALSE;
        rjljd6i = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        zPJpxWz = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        qLLw0g = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        q1ORKN = new MY3jR();
        uTIfLNK0 = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        uYRSwDm = wjvz9nzo.Bv3FS.dUI84(0);
    }

    public Gyx10a(List list, DisplayMetrics displayMetrics, hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst) {
        this.zDWsfFRp = list;
        this.aXYSYCVY = (DisplayMetrics) wjvz9nzo.Lx1jI.zDWsfFRp(displayMetrics);
        this.eszJ2B0a = (hw7y7j.LNd998w) wjvz9nzo.Lx1jI.zDWsfFRp(lNd998w);
        this.eLbhX59K = (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst);
    }

    public static void bsO5Vo(BitmapFactory.Options options) {
        sMxPLer(options);
        Queue queue = uYRSwDm;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public static int c1pvtY(double d10) {
        return (int) (d10 + 0.5d);
    }

    public static void eImdmIyv(BitmapFactory.Options options, hw7y7j.LNd998w lNd998w, int i10, int i11) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = lNd998w.ivfTYNl(i10, i11, config);
    }

    public static void eLbhX59K(ImageHeaderParser.ImageType imageType, XR9Xco xR9Xco, AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w, VVpVRy vVpVRy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) {
        int i15;
        int i16;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageType);
                return;
            }
            return;
        }
        if (jAM6dcNA(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float fAXYSYCVY = vVpVRy.aXYSYCVY(i15, i16, i13, i14);
        if (fAXYSYCVY <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fAXYSYCVY + " from: " + vVpVRy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        VVpVRy.W7Cnq5 w7Cnq5EszJ2B0a = vVpVRy.eszJ2B0a(i15, i16, i13, i14);
        if (w7Cnq5EszJ2B0a == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i15;
        float f11 = i16;
        int iC1pvtY = i15 / c1pvtY(fAXYSYCVY * f10);
        int iC1pvtY2 = i16 / c1pvtY(fAXYSYCVY * f11);
        VVpVRy.W7Cnq5 w7Cnq5 = VVpVRy.W7Cnq5.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(w7Cnq5EszJ2B0a == w7Cnq5 ? Math.max(iC1pvtY, iC1pvtY2) : Math.min(iC1pvtY, iC1pvtY2)));
        if (w7Cnq5EszJ2B0a == w7Cnq5 && iMax < 1.0f / fAXYSYCVY) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i17 = iMax / 8;
            if (i17 > 0) {
                iFloor /= i17;
                iFloor2 /= i17;
            }
        } else if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
            float f12 = iMax;
            iFloor = (int) Math.floor(f10 / f12);
            iFloor2 = (int) Math.floor(f11 / f12);
        } else if (imageType.isWebp()) {
            float f13 = iMax;
            iFloor = Math.round(f10 / f13);
            iFloor2 = Math.round(f11 / f13);
        } else if (i15 % iMax == 0 && i16 % iMax == 0) {
            iFloor = i15 / iMax;
            iFloor2 = i16 / iMax;
        } else {
            int[] iArrUTIfLNK0 = uTIfLNK0(xR9Xco, options, aAnYcst, lNd998w);
            iFloor = iArrUTIfLNK0[0];
            iFloor2 = iArrUTIfLNK0[1];
        }
        double dAXYSYCVY = vVpVRy.aXYSYCVY(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = eszJ2B0a(dAXYSYCVY);
        options.inDensity = q1ORKN(dAXYSYCVY);
        if (rtsRj(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        Log.isLoggable("Downsampler", 2);
    }

    public static int eszJ2B0a(double d10) {
        int iQ1ORKN = q1ORKN(d10);
        int iC1pvtY = c1pvtY(((double) iQ1ORKN) * d10);
        return c1pvtY((d10 / ((double) (iC1pvtY / iQ1ORKN))) * ((double) iC1pvtY));
    }

    public static boolean jAM6dcNA(int i10) {
        return i10 == 90 || i10 == 270;
    }

    public static IOException n84TFkA9(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + uYRSwDm(options), illegalArgumentException);
    }

    public static void oyaOvpOs(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        zPJpxWz(bitmap);
        uYRSwDm(options);
        int i14 = options.inSampleSize;
        Thread.currentThread().getName();
        wjvz9nzo.W7Cnq5.eszJ2B0a(j10);
    }

    public static int q1ORKN(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    public static synchronized BitmapFactory.Options qLLw0g() {
        BitmapFactory.Options options;
        Queue queue = uYRSwDm;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            sMxPLer(options);
        }
        return options;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap rjljd6i(pswdyn.XR9Xco r4, android.graphics.BitmapFactory.Options r5, pswdyn.Gyx10a.AAnYcst r6, hw7y7j.LNd998w r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.eszJ2B0a()
            r4.eszJ2B0a()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = pswdyn.GMtmhHQ.rjljd6i()
            r3.lock()
            android.graphics.Bitmap r4 = r4.eLbhX59K(r5)     // Catch: java.lang.IllegalArgumentException -> L23 java.lang.Throwable -> L3f
        L1b:
            java.util.concurrent.locks.Lock r5 = pswdyn.GMtmhHQ.rjljd6i()
            r5.unlock()
            return r4
        L23:
            r3 = move-exception
            java.io.IOException r0 = n84TFkA9(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "Downsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L3f
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3e
            r7.eLbhX59K(r1)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            r1 = 0
            r5.inBitmap = r1     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            android.graphics.Bitmap r4 = rjljd6i(r4, r5, r6, r7)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            goto L1b
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = pswdyn.GMtmhHQ.rjljd6i()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: pswdyn.Gyx10a.rjljd6i(pswdyn.XR9Xco, android.graphics.BitmapFactory$Options, pswdyn.Gyx10a$AAnYcst, hw7y7j.LNd998w):android.graphics.Bitmap");
    }

    public static boolean rtsRj(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    public static void sMxPLer(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int[] uTIfLNK0(XR9Xco xR9Xco, BitmapFactory.Options options, AAnYcst aAnYcst, hw7y7j.LNd998w lNd998w) {
        options.inJustDecodeBounds = true;
        rjljd6i(xR9Xco, options, aAnYcst, lNd998w);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static String uYRSwDm(BitmapFactory.Options options) {
        return zPJpxWz(options.inBitmap);
    }

    public static String zPJpxWz(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public final void aXYSYCVY(XR9Xco xR9Xco, wtq3v5k.AAnYcst aAnYcst, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.ivfTYNl.dUI84(i10, i11, options, z10, z11)) {
            return;
        }
        if (aAnYcst == wtq3v5k.AAnYcst.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = xR9Xco.zDWsfFRp().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(aAnYcst);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    public final d14g6x.Jg4Z0Io9 dUI84(XR9Xco xR9Xco, int i10, int i11, wtq3v5k.HicDZW hicDZW, AAnYcst aAnYcst) {
        byte[] bArr = (byte[]) this.eLbhX59K.eLbhX59K(65536, byte[].class);
        BitmapFactory.Options optionsQLLw0g = qLLw0g();
        optionsQLLw0g.inTempStorage = bArr;
        wtq3v5k.AAnYcst aAnYcst2 = (wtq3v5k.AAnYcst) hicDZW.eLbhX59K(osx7Pl0E);
        wtq3v5k.JQAVH jqavh = (wtq3v5k.JQAVH) hicDZW.eLbhX59K(dUI84);
        VVpVRy vVpVRy = (VVpVRy) hicDZW.eLbhX59K(VVpVRy.oZ7qYn);
        boolean zBooleanValue = ((Boolean) hicDZW.eLbhX59K(rjljd6i)).booleanValue();
        wtq3v5k.GU39Hcg gU39Hcg = zPJpxWz;
        try {
            return LNd998w.ivfTYNl(oZ7qYn(xR9Xco, optionsQLLw0g, vVpVRy, aAnYcst2, jqavh, hicDZW.eLbhX59K(gU39Hcg) != null && ((Boolean) hicDZW.eLbhX59K(gU39Hcg)).booleanValue(), i10, i11, zBooleanValue, aAnYcst), this.eszJ2B0a);
        } finally {
            bsO5Vo(optionsQLLw0g);
            this.eLbhX59K.put(bArr);
        }
    }

    public d14g6x.Jg4Z0Io9 ivfTYNl(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW, AAnYcst aAnYcst) {
        return dUI84(new XR9Xco.AAnYcst(inputStream, this.zDWsfFRp, this.eLbhX59K), i10, i11, hicDZW, aAnYcst);
    }

    public final boolean mK94T(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public boolean mTWLV(InputStream inputStream) {
        return true;
    }

    public final Bitmap oZ7qYn(XR9Xco xR9Xco, BitmapFactory.Options options, VVpVRy vVpVRy, wtq3v5k.AAnYcst aAnYcst, wtq3v5k.JQAVH jqavh, boolean z10, int i10, int i11, boolean z11, AAnYcst aAnYcst2) {
        String str;
        int iRound;
        long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
        int[] iArrUTIfLNK0 = uTIfLNK0(xR9Xco, options, aAnYcst2, this.eszJ2B0a);
        int i12 = iArrUTIfLNK0[0];
        int i13 = iArrUTIfLNK0[1];
        String str2 = options.outMimeType;
        boolean z12 = (i12 == -1 || i13 == -1) ? false : z10;
        int iAXYSYCVY = xR9Xco.aXYSYCVY();
        int iZPJpxWz = GMtmhHQ.zPJpxWz(iAXYSYCVY);
        boolean zUTIfLNK0 = GMtmhHQ.uTIfLNK0(iAXYSYCVY);
        int i14 = i10;
        if (i14 == Integer.MIN_VALUE) {
            i14 = jAM6dcNA(iZPJpxWz) ? i13 : i12;
        }
        if (i11 == -2147483648) {
            i11 = jAM6dcNA(iZPJpxWz) ? i12 : i13;
        }
        ImageHeaderParser.ImageType imageTypeZDWsfFRp = xR9Xco.zDWsfFRp();
        eLbhX59K(imageTypeZDWsfFRp, xR9Xco, aAnYcst2, this.eszJ2B0a, vVpVRy, iZPJpxWz, i12, i13, i14, i11, options);
        int i15 = i14;
        int i16 = i11;
        aXYSYCVY(xR9Xco, aAnYcst, z12, zUTIfLNK0, options, i15, i16);
        int i17 = Build.VERSION.SDK_INT;
        if (mK94T(imageTypeZDWsfFRp)) {
            if (i12 < 0 || i13 < 0 || !z11) {
                float f10 = rtsRj(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                float f11 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i12 / f11);
                int iCeil2 = (int) Math.ceil(i13 / f11);
                iRound = Math.round(iCeil * f10);
                int iRound2 = Math.round(iCeil2 * f10);
                str = "Downsampler";
                Log.isLoggable(str, 2);
                i16 = iRound2;
            } else {
                iRound = i15;
                str = "Downsampler";
            }
            if (iRound > 0 && i16 > 0) {
                eImdmIyv(options, this.eszJ2B0a, iRound, i16);
            }
        } else {
            str = "Downsampler";
        }
        if (jqavh != null) {
            if (i17 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((jqavh == wtq3v5k.JQAVH.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i17 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapRjljd6i = rjljd6i(xR9Xco, options, aAnYcst2, this.eszJ2B0a);
        aAnYcst2.aXYSYCVY(this.eszJ2B0a, bitmapRjljd6i);
        if (Log.isLoggable(str, 2)) {
            oyaOvpOs(i12, i13, str2, options, bitmapRjljd6i, i10, i11, jAXYSYCVY);
        }
        if (bitmapRjljd6i == null) {
            return null;
        }
        bitmapRjljd6i.setDensity(this.aXYSYCVY.densityDpi);
        Bitmap bitmapYxejkub = GMtmhHQ.yxejkub(this.eszJ2B0a, bitmapRjljd6i, iAXYSYCVY);
        if (!bitmapRjljd6i.equals(bitmapYxejkub)) {
            this.eszJ2B0a.eLbhX59K(bitmapRjljd6i);
        }
        return bitmapYxejkub;
    }

    public d14g6x.Jg4Z0Io9 osx7Pl0E(ByteBuffer byteBuffer, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return dUI84(new XR9Xco.MY3jR(byteBuffer, this.zDWsfFRp, this.eLbhX59K), i10, i11, hicDZW, q1ORKN);
    }

    public boolean rJCQt16(ByteBuffer byteBuffer) {
        return true;
    }

    public boolean yxejkub(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.aXYSYCVY();
    }

    public d14g6x.Jg4Z0Io9 zDWsfFRp(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        return dUI84(new XR9Xco.RFQ3AA8(parcelFileDescriptor, this.zDWsfFRp, this.eLbhX59K), i10, i11, hicDZW, q1ORKN);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        @Override // pswdyn.Gyx10a.AAnYcst
        public void eszJ2B0a() {
        }

        @Override // pswdyn.Gyx10a.AAnYcst
        public void aXYSYCVY(hw7y7j.LNd998w lNd998w, Bitmap bitmap) {
        }
    }
}
