package com.paytmbank.imageupload.croptool;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 {
    public static Pair dUI84;
    public static int osx7Pl0E;
    public static final Rect eszJ2B0a = new Rect();
    public static final RectF aXYSYCVY = new RectF();
    public static final RectF eLbhX59K = new RectF();
    public static final float[] zDWsfFRp = new float[6];
    public static final float[] ivfTYNl = new float[6];

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final Bitmap eszJ2B0a;

        public AAnYcst(Bitmap bitmap, int i10) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Bitmap eszJ2B0a;

        public MY3jR(Bitmap bitmap, int i10) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = i10;
        }
    }

    public static int aXYSYCVY() {
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
            int[] iArr = new int[1];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, null, 0, iArr);
            int i10 = iArr[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            egl10.eglGetConfigs(eGLDisplayEglGetDisplay, eGLConfigArr, i10, iArr);
            int[] iArr2 = new int[1];
            int i11 = 0;
            for (int i12 = 0; i12 < iArr[0]; i12++) {
                egl10.eglGetConfigAttrib(eGLDisplayEglGetDisplay, eGLConfigArr[i12], 12332, iArr2);
                int i13 = iArr2[0];
                if (i11 < i13) {
                    i11 = i13;
                }
            }
            egl10.eglTerminate(eGLDisplayEglGetDisplay);
            return Math.max(i11, EmiUtil.EMI_PLAN_REQUEST_CODE);
        } catch (Exception unused) {
            return EmiUtil.EMI_PLAN_REQUEST_CODE;
        }
    }

    public static void bsO5Vo(Rect rect, int i10, int i11) {
        if (i10 != i11 || rect.width() == rect.height()) {
            return;
        }
        if (rect.height() > rect.width()) {
            rect.bottom -= rect.height() - rect.width();
        } else {
            rect.right -= rect.width() - rect.height();
        }
    }

    public static float c1pvtY(float[] fArr) {
        return (nyeBEo(fArr) + eTQUrp(fArr)) / 2.0f;
    }

    public static Bitmap dUI84(Bitmap bitmap, int i10, boolean z10, boolean z11) {
        if (i10 <= 0 && !z10 && !z11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(i10);
        matrix.postScale(z10 ? -1.0f : 1.0f, z11 ? -1.0f : 1.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        if (bitmapCreateBitmap != bitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static float eImdmIyv(float[] fArr) {
        return (eszJ2B0a(fArr) + wtGiK9b(fArr)) / 2.0f;
    }

    public static int eLbhX59K(int i10, int i11) {
        if (osx7Pl0E == 0) {
            osx7Pl0E = aXYSYCVY();
        }
        int i12 = 1;
        if (osx7Pl0E <= 0) {
            return 1;
        }
        while (true) {
            int i13 = i11 / i12;
            int i14 = osx7Pl0E;
            if (i13 <= i14 && i10 / i12 <= i14) {
                return i12;
            }
            i12 *= 2;
        }
    }

    public static float eTQUrp(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float eszJ2B0a(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static Bitmap ivfTYNl(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) {
        do {
            InputStream inputStreamOpenInputStream = null;
            try {
                try {
                    inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, eszJ2B0a, options);
                    sMxPLer(inputStreamOpenInputStream);
                    return bitmapDecodeStream;
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    sMxPLer(inputStreamOpenInputStream);
                }
            } catch (Throwable th2) {
                sMxPLer(inputStreamOpenInputStream);
                throw th2;
            }
        } while (options.inSampleSize <= 512);
        throw new RuntimeException("Failed to decode image: " + uri);
    }

    public static MY3jR jAM6dcNA(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, boolean z11, boolean z12) {
        int i13 = 1;
        do {
            try {
                return new MY3jR(oZ7qYn(bitmap, fArr, i10, z10, i11, i12, 1.0f / i13, z11, z12), i13);
            } catch (OutOfMemoryError e10) {
                i13 *= 2;
            }
        } while (i13 <= 8);
        throw e10;
    }

    public static float jdF33N(float[] fArr) {
        return nyeBEo(fArr) - eTQUrp(fArr);
    }

    public static float mK94T(float[] fArr) {
        return eszJ2B0a(fArr) - wtGiK9b(fArr);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[Catch: OutOfMemoryError -> 0x0053, TRY_LEAVE, TryCatch #3 {OutOfMemoryError -> 0x0053, blocks: (B:20:0x003d, B:22:0x0045), top: B:41:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    public static MY3jR mTWLV(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12, int i17) throws Throwable {
        int i18;
        Bitmap bitmap;
        int i19;
        Bitmap bitmapDUI84;
        Rect rectQLLw0g = qLLw0g(fArr, i11, i12, z10, i13, i14);
        int iWidth = i15 > 0 ? i15 : rectQLLw0g.width();
        int iHeight = i16 > 0 ? i16 : rectQLLw0g.height();
        try {
            MY3jR mY3jRUYRSwDm = uYRSwDm(context, uri, rectQLLw0g, iWidth, iHeight, i17);
            i18 = iHeight;
            try {
                bitmap = mY3jRUYRSwDm.eszJ2B0a;
                try {
                    i19 = mY3jRUYRSwDm.aXYSYCVY;
                } catch (Exception unused) {
                    i19 = 1;
                }
            } catch (Exception unused2) {
                bitmap = null;
                i19 = 1;
                if (bitmap != null) {
                    return rJCQt16(context, uri, fArr, i10, z10, i13, i14, i17, rectQLLw0g, iWidth, i18, z11, z12);
                }
                try {
                    bitmapDUI84 = dUI84(bitmap, i10, z11, z12);
                    if (i10 % 90 != 0) {
                        bitmapDUI84 = rjljd6i(bitmapDUI84, fArr, rectQLLw0g, i10, z10, i13, i14);
                    }
                    return new MY3jR(bitmapDUI84, i19);
                } catch (OutOfMemoryError e10) {
                    if (bitmap == null) {
                        throw e10;
                    }
                    bitmap.recycle();
                    throw e10;
                }
            }
        } catch (Exception unused3) {
            i18 = iHeight;
        }
        if (bitmap != null) {
            return rJCQt16(context, uri, fArr, i10, z10, i13, i14, i17, rectQLLw0g, iWidth, i18, z11, z12);
        }
        bitmapDUI84 = dUI84(bitmap, i10, z11, z12);
        if (i10 % 90 != 0) {
            bitmapDUI84 = rjljd6i(bitmapDUI84, fArr, rectQLLw0g, i10, z10, i13, i14);
        }
        return new MY3jR(bitmapDUI84, i19);
    }

    public static void n84TFkA9(Context context, Bitmap bitmap, Uri uri, Bitmap.CompressFormat compressFormat, int i10) {
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            bitmap.compress(compressFormat, i10, outputStreamOpenOutputStream);
        } finally {
            sMxPLer(outputStreamOpenOutputStream);
        }
    }

    public static float nyeBEo(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static Bitmap oZ7qYn(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, float f10, boolean z11, boolean z12) {
        Rect rectQLLw0g = qLLw0g(fArr, bitmap.getWidth(), bitmap.getHeight(), z10, i11, i12);
        Matrix matrix = new Matrix();
        matrix.setRotate(i10, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        matrix.postScale(z11 ? -f10 : f10, z12 ? -f10 : f10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rectQLLw0g.left, rectQLLw0g.top, rectQLLw0g.width(), rectQLLw0g.height(), matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            bitmapCreateBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        return i10 % 90 != 0 ? rjljd6i(bitmap2, fArr, rectQLLw0g, i10, z10, i11, i12) : bitmap2;
    }

    public static Bitmap osx7Pl0E(Bitmap bitmap, int i10, int i11, PBCropImageView.HicDZW hicDZW) {
        Bitmap bitmapCreateScaledBitmap;
        if (i10 > 0 && i11 > 0) {
            try {
                PBCropImageView.HicDZW hicDZW2 = PBCropImageView.HicDZW.RESIZE_FIT;
                if (hicDZW == hicDZW2 || hicDZW == PBCropImageView.HicDZW.RESIZE_INSIDE || hicDZW == PBCropImageView.HicDZW.RESIZE_EXACT) {
                    if (hicDZW == PBCropImageView.HicDZW.RESIZE_EXACT) {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, false);
                    } else {
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float fMax = Math.max(width / i10, height / i11);
                        bitmapCreateScaledBitmap = (fMax > 1.0f || hicDZW == hicDZW2) ? Bitmap.createScaledBitmap(bitmap, (int) (width / fMax), (int) (height / fMax), false) : null;
                    }
                    if (bitmapCreateScaledBitmap != null) {
                        if (bitmapCreateScaledBitmap != bitmap) {
                            bitmap.recycle();
                        }
                        return bitmapCreateScaledBitmap;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return bitmap;
    }

    public static AAnYcst oyaOvpOs(Bitmap bitmap, ExifInterface exifInterface) {
        int i10;
        int attributeInt = exifInterface.getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            i10 = 180;
        } else if (attributeInt != 6) {
            i10 = attributeInt != 8 ? 0 : 270;
        } else {
            i10 = 90;
        }
        return new AAnYcst(bitmap, i10);
    }

    public static Uri q1ORKN(Context context, Bitmap bitmap, Uri uri) {
        boolean z10 = true;
        try {
            if (uri == null) {
                uri = Uri.fromFile(File.createTempFile("aic_state_store_temp", ".jpg", context.getCacheDir()));
            } else if (new File(uri.getPath()).exists()) {
                z10 = false;
            }
            if (z10) {
                n84TFkA9(context, bitmap, uri, Bitmap.CompressFormat.JPEG, 95);
            }
            return uri;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Rect qLLw0g(float[] fArr, int i10, int i11, boolean z10, int i12, int i13) {
        Rect rect = new Rect(Math.round(Math.max(0.0f, eTQUrp(fArr))), Math.round(Math.max(0.0f, wtGiK9b(fArr))), Math.round(Math.min(i10, nyeBEo(fArr))), Math.round(Math.min(i11, eszJ2B0a(fArr))));
        if (z10) {
            bsO5Vo(rect, i12, i13);
        }
        return rect;
    }

    public static MY3jR rJCQt16(Context context, Uri uri, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, Rect rect, int i14, int i15, boolean z11, boolean z12) {
        Bitmap bitmapOZ7qYn = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int iZDWsfFRp = zDWsfFRp(rect.width(), rect.height(), i14, i15) * i13;
            options.inSampleSize = iZDWsfFRp;
            Bitmap bitmapIvfTYNl = ivfTYNl(context.getContentResolver(), uri, options);
            if (bitmapIvfTYNl != null) {
                try {
                    int length = fArr.length;
                    float[] fArr2 = new float[length];
                    System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                    for (int i16 = 0; i16 < length; i16++) {
                        fArr2[i16] = fArr2[i16] / options.inSampleSize;
                    }
                    bitmapOZ7qYn = oZ7qYn(bitmapIvfTYNl, fArr2, i10, z10, i11, i12, 1.0f, z11, z12);
                    if (bitmapOZ7qYn != bitmapIvfTYNl) {
                        bitmapIvfTYNl.recycle();
                    }
                } catch (Throwable th2) {
                    bitmapIvfTYNl.recycle();
                    throw th2;
                }
            }
            return new MY3jR(bitmapOZ7qYn, iZDWsfFRp);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e10.getMessage(), e10);
        } catch (OutOfMemoryError e11) {
            if (0 == 0) {
                throw e11;
            }
            bitmapOZ7qYn.recycle();
            throw e11;
        }
    }

    public static Bitmap rjljd6i(Bitmap bitmap, float[] fArr, Rect rect, int i10, boolean z10, int i11, int i12) {
        int i13;
        int iAbs;
        int iAbs2;
        if (i10 % 90 == 0) {
            return bitmap;
        }
        double radians = Math.toRadians(i10);
        int i14 = (i10 < 90 || (i10 > 180 && i10 < 270)) ? rect.left : rect.right;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            if (i16 >= fArr.length) {
                i13 = 0;
                iAbs = 0;
                iAbs2 = 0;
                break;
            }
            float f10 = fArr[i16];
            if (f10 >= i14 - 1 && f10 <= i14 + 1) {
                int i17 = i16 + 1;
                int iAbs3 = (int) Math.abs(Math.sin(radians) * ((double) (rect.bottom - fArr[i17])));
                int iAbs4 = (int) Math.abs(Math.cos(radians) * ((double) (fArr[i17] - rect.top)));
                iAbs2 = (int) Math.abs(((double) (fArr[i17] - rect.top)) / Math.sin(radians));
                iAbs = (int) Math.abs(((double) (rect.bottom - fArr[i17])) / Math.cos(radians));
                i13 = iAbs3;
                i15 = iAbs4;
                break;
            }
            i16 += 2;
        }
        rect.set(i13, i15, iAbs2 + i13, iAbs + i15);
        if (z10) {
            bsO5Vo(rect, i11, i12);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static AAnYcst rtsRj(Bitmap bitmap, Context context, Uri uri) {
        ExifInterface exifInterface;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                exifInterface = new ExifInterface(uri.toString());
                try {
                    inputStreamOpenInputStream.close();
                } catch (Exception unused) {
                }
            } else {
                exifInterface = null;
            }
        } catch (Exception unused2) {
        }
        return exifInterface != null ? oyaOvpOs(bitmap, exifInterface) : new AAnYcst(bitmap, 0);
    }

    public static void sMxPLer(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static MY3jR uTIfLNK0(Context context, Uri uri, int i10, int i11) throws Throwable {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            BitmapFactory.Options optionsZPJpxWz = zPJpxWz(contentResolver, uri);
            optionsZPJpxWz.inSampleSize = Math.max(zDWsfFRp(optionsZPJpxWz.outWidth, optionsZPJpxWz.outHeight, i10, i11), eLbhX59K(optionsZPJpxWz.outWidth, optionsZPJpxWz.outHeight));
            return new MY3jR(ivfTYNl(contentResolver, uri, optionsZPJpxWz), optionsZPJpxWz.inSampleSize);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e10.getMessage(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    public static MY3jR uYRSwDm(Context context, Uri uri, Rect rect, int i10, int i11, int i12) throws Throwable {
        InputStream inputStreamOpenInputStream;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int i13;
        BitmapRegionDecoder bitmapRegionDecoder = null;
        bitmapRegionDecoder = null;
        InputStream inputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i12 * zDWsfFRp(rect.width(), rect.height(), i10, i11);
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                do {
                    try {
                        try {
                            MY3jR mY3jR = new MY3jR(bitmapRegionDecoderNewInstance.decodeRegion(rect, options), options.inSampleSize);
                            sMxPLer(inputStreamOpenInputStream);
                            bitmapRegionDecoderNewInstance.recycle();
                            return mY3jR;
                        } catch (Exception e10) {
                            e = e10;
                            inputStream = inputStreamOpenInputStream;
                            try {
                                throw new RuntimeException("Failed to load sampled bitmap: " + uri + "\r\n" + e.getMessage(), e);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStreamOpenInputStream = inputStream;
                                bitmapRegionDecoder = bitmapRegionDecoderNewInstance;
                                sMxPLer(inputStreamOpenInputStream);
                                if (bitmapRegionDecoder != null) {
                                    bitmapRegionDecoder.recycle();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            bitmapRegionDecoder = bitmapRegionDecoderNewInstance;
                            sMxPLer(inputStreamOpenInputStream);
                            if (bitmapRegionDecoder != null) {
                                bitmapRegionDecoder.recycle();
                            }
                            throw th;
                        }
                    } catch (OutOfMemoryError unused) {
                        i13 = options.inSampleSize * 2;
                        options.inSampleSize = i13;
                    }
                } while (i13 <= 512);
                sMxPLer(inputStreamOpenInputStream);
                if (bitmapRegionDecoderNewInstance != null) {
                    bitmapRegionDecoderNewInstance.recycle();
                }
                return new MY3jR(null, 1);
            } catch (Exception e11) {
                e = e11;
                bitmapRegionDecoderNewInstance = null;
            } catch (Throwable th4) {
                th = th4;
                sMxPLer(inputStreamOpenInputStream);
                if (bitmapRegionDecoder != null) {
                    bitmapRegionDecoder.recycle();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            bitmapRegionDecoderNewInstance = null;
        } catch (Throwable th5) {
            th = th5;
            inputStreamOpenInputStream = null;
        }
    }

    public static float wtGiK9b(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static MY3jR yxejkub(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12) {
        int i17 = 1;
        Context context2 = context;
        while (true) {
            try {
                return mTWLV(context2, uri, fArr, i10, i11, i12, z10, i13, i14, i15, i16, z11, z12, i17);
            } catch (OutOfMemoryError e10) {
                int i18 = i17 * 2;
                if (i18 > 16) {
                    throw new RuntimeException("Failed to handle OOM by sampling (" + i18 + "): " + uri + "\r\n" + e10.getMessage(), e10);
                }
                i17 = i18;
                context2 = context;
            }
        }
    }

    public static int zDWsfFRp(int i10, int i11, int i12, int i13) {
        int i14 = 1;
        if (i11 <= i13 && i10 <= i12) {
            return 1;
        }
        while ((i11 / 2) / i14 > i13 && (i10 / 2) / i14 > i12) {
            i14 *= 2;
        }
        return i14;
    }

    public static BitmapFactory.Options zPJpxWz(ContentResolver contentResolver, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, eszJ2B0a, options);
                options.inJustDecodeBounds = false;
                sMxPLer(inputStreamOpenInputStream);
                return options;
            } catch (Throwable th2) {
                th = th2;
                sMxPLer(inputStreamOpenInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }
}
