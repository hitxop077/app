package net.one97.paytm.landingpage.utils.croptool;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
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

    public static int aXYSYCVY(int i10, int i11, int i12, int i13) {
        int i14 = 1;
        if (i11 <= i13 && i10 <= i12) {
            return 1;
        }
        while ((i11 / 2) / i14 > i13 && (i10 / 2) / i14 > i12) {
            i14 *= 2;
        }
        return i14;
    }

    public static float bsO5Vo(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    public static float c1pvtY(float[] fArr) {
        return Math.min(Math.min(Math.min(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static MY3jR dUI84(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, boolean z11, boolean z12) {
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

    public static float eImdmIyv(float[] fArr) {
        return sMxPLer(fArr) - bsO5Vo(fArr);
    }

    public static void eLbhX59K(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
    }

    public static Bitmap eTQUrp(Bitmap bitmap, int i10, boolean z10, boolean z11) {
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

    public static int eszJ2B0a(int i10, int i11) {
        if (osx7Pl0E == 0) {
            osx7Pl0E = yxejkub();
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

    public static Uri gA0EO(Context context, Bitmap bitmap, Uri uri) {
        boolean z10 = true;
        try {
            if (uri == null) {
                uri = Uri.fromFile(File.createTempFile("aic_state_store_temp", ".jpg", context.getCacheDir()));
            } else if (new File(uri.getPath()).exists()) {
                z10 = false;
            }
            if (z10) {
                jdF33N(context, bitmap, uri, Bitmap.CompressFormat.JPEG, 95);
            }
            return uri;
        } catch (Exception unused) {
            return null;
        }
    }

    public static MY3jR ivfTYNl(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12, int i17) throws Throwable {
        int i18;
        Rect rectOyaOvpOs = oyaOvpOs(fArr, i11, i12, z10, i13, i14);
        int iWidth = i15 > 0 ? i15 : rectOyaOvpOs.width();
        int iHeight = i16 > 0 ? i16 : rectOyaOvpOs.height();
        Bitmap bitmap = null;
        try {
            MY3jR mY3jRUTIfLNK0 = uTIfLNK0(context, uri, rectOyaOvpOs, iWidth, iHeight, i17);
            try {
                bitmap = mY3jRUTIfLNK0.eszJ2B0a;
                i18 = mY3jRUTIfLNK0.aXYSYCVY;
            } catch (Exception e10) {
                e = e10;
                if (Lx1jI.jAM6dcNA) {
                    e.getMessage();
                }
                i18 = 1;
            }
        } catch (Exception e11) {
            e = e11;
            rectOyaOvpOs = rectOyaOvpOs;
        }
        if (bitmap == null) {
            return osx7Pl0E(context, uri, fArr, i10, z10, i13, i14, i17, rectOyaOvpOs, iWidth, iHeight, z11, z12);
        }
        try {
            Bitmap bitmapETQUrp = eTQUrp(bitmap, i10, z11, z12);
            if (i10 % 90 != 0) {
                bitmapETQUrp = rjljd6i(bitmapETQUrp, fArr, rectOyaOvpOs, i10, z10, i13, i14);
            }
            return new MY3jR(bitmapETQUrp, i18);
        } catch (OutOfMemoryError e12) {
            if (bitmap == null) {
                throw e12;
            }
            bitmap.recycle();
            throw e12;
        }
    }

    public static float jAM6dcNA(float[] fArr) {
        return (sMxPLer(fArr) + bsO5Vo(fArr)) / 2.0f;
    }

    public static void jdF33N(Context context, Bitmap bitmap, Uri uri, Bitmap.CompressFormat compressFormat, int i10) {
        OutputStream outputStreamOpenOutputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri);
            bitmap.compress(compressFormat, i10, outputStreamOpenOutputStream);
        } finally {
            eLbhX59K(outputStreamOpenOutputStream);
        }
    }

    public static Bitmap mK94T(Bitmap bitmap, int i10, int i11, CropImageView.JQAVH jqavh) {
        Bitmap bitmapCreateScaledBitmap;
        if (i10 > 0 && i11 > 0) {
            try {
                CropImageView.JQAVH jqavh2 = CropImageView.JQAVH.RESIZE_FIT;
                if (jqavh == jqavh2 || jqavh == CropImageView.JQAVH.RESIZE_INSIDE || jqavh == CropImageView.JQAVH.RESIZE_EXACT) {
                    if (jqavh == CropImageView.JQAVH.RESIZE_EXACT) {
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, false);
                    } else {
                        float width = bitmap.getWidth();
                        float height = bitmap.getHeight();
                        float fMax = Math.max(width / i10, height / i11);
                        bitmapCreateScaledBitmap = (fMax > 1.0f || jqavh == jqavh2) ? Bitmap.createScaledBitmap(bitmap, (int) (width / fMax), (int) (height / fMax), false) : null;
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

    public static MY3jR mTWLV(BitmapRegionDecoder bitmapRegionDecoder, Rect rect, BitmapFactory.Options options) {
        int i10;
        do {
            try {
                return new MY3jR(bitmapRegionDecoder.decodeRegion(rect, options), options.inSampleSize);
            } catch (OutOfMemoryError unused) {
                i10 = options.inSampleSize * 2;
                options.inSampleSize = i10;
            }
        } while (i10 <= 512);
        return new MY3jR(null, 1);
    }

    public static float n84TFkA9(float[] fArr) {
        return rJCQt16(fArr) - c1pvtY(fArr);
    }

    public static AAnYcst nyeBEo(Bitmap bitmap, Context context, Uri uri) throws Throwable {
        znre2z.MY3jR mY3jR;
        InputStream inputStream = null;
        znre2z.MY3jR mY3jR2 = null;
        inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                try {
                    mY3jR2 = new znre2z.MY3jR(uri.toString());
                } catch (Exception unused) {
                }
                if (mY3jR2 == null) {
                    try {
                        mY3jR2 = new znre2z.MY3jR(inputStreamOpenInputStream);
                    } catch (Exception e10) {
                        e = e10;
                        znre2z.MY3jR mY3jR3 = mY3jR2;
                        inputStream = inputStreamOpenInputStream;
                        mY3jR = mY3jR3;
                        e.getMessage();
                        try {
                            inputStream.close();
                        } catch (IOException e11) {
                            e11.getMessage();
                        }
                        mY3jR2 = mY3jR;
                    }
                }
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e12) {
                    e12.getMessage();
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                try {
                    inputStream.close();
                } catch (IOException e13) {
                    e13.getMessage();
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            mY3jR = null;
        }
        return mY3jR2 != null ? wtGiK9b(bitmap, mY3jR2) : new AAnYcst(bitmap, 0);
    }

    public static Bitmap oZ7qYn(Bitmap bitmap, float[] fArr, int i10, boolean z10, int i11, int i12, float f10, boolean z11, boolean z12) {
        Rect rectOyaOvpOs = oyaOvpOs(fArr, bitmap.getWidth(), bitmap.getHeight(), z10, i11, i12);
        Matrix matrix = new Matrix();
        matrix.setRotate(i10, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        matrix.postScale(z11 ? -f10 : f10, z12 ? -f10 : f10);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rectOyaOvpOs.left, rectOyaOvpOs.top, rectOyaOvpOs.width(), rectOyaOvpOs.height(), matrix, true);
        if (bitmapCreateBitmap == bitmap) {
            bitmapCreateBitmap = bitmap.copy(bitmap.getConfig(), false);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        return i10 % 90 != 0 ? rjljd6i(bitmap2, fArr, rectOyaOvpOs, i10, z10, i11, i12) : bitmap2;
    }

    public static MY3jR osx7Pl0E(Context context, Uri uri, float[] fArr, int i10, boolean z10, int i11, int i12, int i13, Rect rect, int i14, int i15, boolean z11, boolean z12) throws Throwable {
        Bitmap bitmap = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int iAXYSYCVY = aXYSYCVY(rect.width(), rect.height(), i14, i15) * i13;
                options.inSampleSize = iAXYSYCVY;
                Bitmap bitmapZPJpxWz = zPJpxWz(context.getContentResolver(), uri, options);
                if (bitmapZPJpxWz != null) {
                    try {
                        int length = fArr.length;
                        float[] fArr2 = new float[length];
                        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                        for (int i16 = 0; i16 < length; i16++) {
                            fArr2[i16] = fArr2[i16] / options.inSampleSize;
                        }
                        Bitmap bitmapOZ7qYn = oZ7qYn(bitmapZPJpxWz, fArr2, i10, z10, i11, i12, 1.0f, z11, z12);
                        if (bitmapOZ7qYn != bitmapZPJpxWz) {
                            try {
                                bitmapZPJpxWz.recycle();
                            } catch (OutOfMemoryError e10) {
                                e = e10;
                                bitmap = bitmapOZ7qYn;
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                throw e;
                            }
                        }
                        bitmap = bitmapOZ7qYn;
                    } catch (Throwable th2) {
                        bitmapZPJpxWz.recycle();
                        throw th2;
                    }
                }
                return new MY3jR(bitmap, iAXYSYCVY);
            } catch (OutOfMemoryError e11) {
                e = e11;
            }
        } catch (Exception e12) {
            Objects.toString(uri);
            e12.getMessage();
            return null;
        }
    }

    public static Rect oyaOvpOs(float[] fArr, int i10, int i11, boolean z10, int i12, int i13) {
        Rect rect = new Rect(Math.round(Math.max(0.0f, bsO5Vo(fArr))), Math.round(Math.max(0.0f, c1pvtY(fArr))), Math.round(Math.min(i10, sMxPLer(fArr))), Math.round(Math.min(i11, rJCQt16(fArr))));
        if (z10) {
            uYRSwDm(rect, i12, i13);
        }
        return rect;
    }

    public static MY3jR q1ORKN(Context context, Uri uri, int i10, int i11) throws Throwable {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            BitmapFactory.Options optionsQLLw0g = qLLw0g(contentResolver, uri);
            optionsQLLw0g.inSampleSize = Math.max(aXYSYCVY(optionsQLLw0g.outWidth, optionsQLLw0g.outHeight, i10, i11), eszJ2B0a(optionsQLLw0g.outWidth, optionsQLLw0g.outHeight));
            return new MY3jR(zPJpxWz(contentResolver, uri, optionsQLLw0g), optionsQLLw0g.inSampleSize);
        } catch (Exception e10) {
            Objects.toString(uri);
            e10.getMessage();
            return null;
        }
    }

    public static BitmapFactory.Options qLLw0g(ContentResolver contentResolver, Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        try {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, eszJ2B0a, options);
                options.inJustDecodeBounds = false;
                eLbhX59K(inputStreamOpenInputStream);
                return options;
            } catch (Throwable th2) {
                th = th2;
                eLbhX59K(inputStreamOpenInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    public static float rJCQt16(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[1], fArr[3]), fArr[5]), fArr[7]);
    }

    public static Bitmap rjljd6i(Bitmap bitmap, float[] fArr, Rect rect, int i10, boolean z10, int i11, int i12) {
        int iAbs;
        int iAbs2;
        int iAbs3;
        if (i10 % 90 == 0) {
            return bitmap;
        }
        double radians = Math.toRadians(i10);
        int i13 = (i10 < 90 || (i10 > 180 && i10 < 270)) ? rect.left : rect.right;
        int iAbs4 = 0;
        int i14 = 0;
        while (true) {
            if (i14 >= fArr.length) {
                iAbs = 0;
                iAbs2 = 0;
                iAbs3 = 0;
                break;
            }
            float f10 = fArr[i14];
            if (f10 >= i13 - 1 && f10 <= i13 + 1) {
                int i15 = i14 + 1;
                iAbs4 = (int) Math.abs(Math.sin(radians) * ((double) (rect.bottom - fArr[i15])));
                iAbs2 = (int) Math.abs(Math.cos(radians) * ((double) (fArr[i15] - rect.top)));
                iAbs3 = (int) Math.abs(((double) (fArr[i15] - rect.top)) / Math.sin(radians));
                iAbs = (int) Math.abs(((double) (rect.bottom - fArr[i15])) / Math.cos(radians));
                break;
            }
            i14 += 2;
        }
        rect.set(iAbs4, iAbs2, iAbs3 + iAbs4, iAbs + iAbs2);
        if (z10) {
            uYRSwDm(rect, i11, i12);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), rect.height());
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static float rtsRj(float[] fArr) {
        return (rJCQt16(fArr) + c1pvtY(fArr)) / 2.0f;
    }

    public static float sMxPLer(float[] fArr) {
        return Math.max(Math.max(Math.max(fArr[0], fArr[2]), fArr[4]), fArr[6]);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    public static MY3jR uTIfLNK0(Context context, Uri uri, Rect rect, int i10, int i11, int i12) throws Throwable {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = i12 * aXYSYCVY(rect.width(), rect.height(), i10, i11);
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                try {
                    try {
                        MY3jR mY3jRMTWLV = mTWLV(bitmapRegionDecoderNewInstance, rect, options);
                        eLbhX59K(inputStreamOpenInputStream);
                        if (bitmapRegionDecoderNewInstance != null) {
                            bitmapRegionDecoderNewInstance.recycle();
                        }
                        return mY3jRMTWLV;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamOpenInputStream;
                        eLbhX59K(inputStream);
                        if (bitmapRegionDecoderNewInstance != null) {
                            bitmapRegionDecoderNewInstance.recycle();
                        }
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    Objects.toString(uri);
                    e.getMessage();
                    eLbhX59K(inputStreamOpenInputStream);
                    if (bitmapRegionDecoderNewInstance != null) {
                        bitmapRegionDecoderNewInstance.recycle();
                    }
                    return new MY3jR(null, 1);
                }
            } catch (Exception e11) {
                e = e11;
                bitmapRegionDecoderNewInstance = null;
            } catch (Throwable th3) {
                th = th3;
                bitmapRegionDecoderNewInstance = null;
                inputStream = inputStreamOpenInputStream;
                eLbhX59K(inputStream);
                if (bitmapRegionDecoderNewInstance != null) {
                    bitmapRegionDecoderNewInstance.recycle();
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            inputStreamOpenInputStream = null;
            bitmapRegionDecoderNewInstance = null;
        } catch (Throwable th4) {
            th = th4;
            bitmapRegionDecoderNewInstance = null;
            eLbhX59K(inputStream);
            if (bitmapRegionDecoderNewInstance != null) {
                bitmapRegionDecoderNewInstance.recycle();
            }
            throw th;
        }
    }

    public static void uYRSwDm(Rect rect, int i10, int i11) {
        if (i10 != i11 || rect.width() == rect.height()) {
            return;
        }
        if (rect.height() > rect.width()) {
            rect.bottom -= rect.height() - rect.width();
        } else {
            rect.right -= rect.width() - rect.height();
        }
    }

    public static AAnYcst wtGiK9b(Bitmap bitmap, znre2z.MY3jR mY3jR) {
        int i10;
        int iUTIfLNK0 = mY3jR.uTIfLNK0("Orientation", 1);
        if (iUTIfLNK0 == 3) {
            i10 = 180;
        } else if (iUTIfLNK0 != 6) {
            i10 = iUTIfLNK0 != 8 ? 0 : 270;
        } else {
            i10 = 90;
        }
        return new AAnYcst(bitmap, i10);
    }

    public static int yxejkub() {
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

    public static MY3jR zDWsfFRp(Context context, Uri uri, float[] fArr, int i10, int i11, int i12, boolean z10, int i13, int i14, int i15, int i16, boolean z11, boolean z12) {
        int i17 = 1;
        Context context2 = context;
        while (true) {
            try {
                return ivfTYNl(context2, uri, fArr, i10, i11, i12, z10, i13, i14, i15, i16, z11, z12, i17);
            } catch (OutOfMemoryError e10) {
                int i18 = i17 * 2;
                if (i18 > 16) {
                    Objects.toString(uri);
                    e10.getMessage();
                }
                i17 = i18;
                context2 = context;
            }
        }
    }

    public static Bitmap zPJpxWz(ContentResolver contentResolver, Uri uri, BitmapFactory.Options options) throws Throwable {
        InputStream inputStreamOpenInputStream;
        do {
            InputStream inputStream = null;
            try {
                inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                try {
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, eszJ2B0a, options);
                        eLbhX59K(inputStreamOpenInputStream);
                        return bitmapDecodeStream;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamOpenInputStream;
                        eLbhX59K(inputStream);
                        throw th;
                    }
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize *= 2;
                    eLbhX59K(inputStreamOpenInputStream);
                }
            } catch (OutOfMemoryError unused2) {
                inputStreamOpenInputStream = null;
            } catch (Throwable th3) {
                th = th3;
            }
        } while (options.inSampleSize <= 512);
        Objects.toString(uri);
        return null;
    }
}
