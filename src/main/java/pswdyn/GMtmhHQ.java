package pswdyn;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GMtmhHQ {
    public static final Paint eLbhX59K;
    public static final Lock ivfTYNl;
    public static final Set zDWsfFRp;
    public static final Paint eszJ2B0a = new Paint(6);
    public static final Paint aXYSYCVY = new Paint(7);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Lock {
        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long j10, TimeUnit timeUnit) {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"));
        zDWsfFRp = hashSet;
        ivfTYNl = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new MY3jR();
        Paint paint = new Paint(7);
        eLbhX59K = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public static Bitmap aXYSYCVY(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            width = i11 / bitmap.getHeight();
            width2 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(i10, i11, qLLw0g(bitmap));
        mTWLV(bitmap, bitmapZDWsfFRp);
        eszJ2B0a(bitmap, bitmapZDWsfFRp, matrix);
        return bitmapZDWsfFRp;
    }

    public static Bitmap dUI84(hw7y7j.LNd998w lNd998w, Bitmap bitmap) {
        Bitmap.Config configOZ7qYn = oZ7qYn(bitmap);
        if (configOZ7qYn.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(bitmap.getWidth(), bitmap.getHeight(), configOZ7qYn);
        new Canvas(bitmapZDWsfFRp).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapZDWsfFRp;
    }

    public static Bitmap eLbhX59K(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            Log.isLoggable("TransformationUtils", 2);
            return osx7Pl0E(lNd998w, bitmap, i10, i11);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    public static void eszJ2B0a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        ivfTYNl.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, eszJ2B0a);
            ivfTYNl(canvas);
        } finally {
            ivfTYNl.unlock();
        }
    }

    public static void ivfTYNl(Canvas canvas) {
        canvas.setBitmap(null);
    }

    public static void mTWLV(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }

    public static Bitmap.Config oZ7qYn(Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    public static Bitmap osx7Pl0E(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        float fMin = Math.min(i10 / bitmap.getWidth(), i11 / bitmap.getHeight());
        int iRound = Math.round(bitmap.getWidth() * fMin);
        int iRound2 = Math.round(bitmap.getHeight() * fMin);
        if (bitmap.getWidth() == iRound && bitmap.getHeight() == iRound2) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), qLLw0g(bitmap));
        mTWLV(bitmap, bitmapZDWsfFRp);
        if (Log.isLoggable("TransformationUtils", 2)) {
            bitmap.getWidth();
            bitmap.getHeight();
            bitmapZDWsfFRp.getWidth();
            bitmapZDWsfFRp.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMin, fMin);
        eszJ2B0a(bitmap, bitmapZDWsfFRp, matrix);
        return bitmapZDWsfFRp;
    }

    public static void q1ORKN(int i10, Matrix matrix) {
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
    }

    public static Bitmap.Config qLLw0g(Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    public static Lock rjljd6i() {
        return ivfTYNl;
    }

    public static boolean uTIfLNK0(int i10) {
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static Bitmap uYRSwDm(Bitmap bitmap, int i10) {
        Bitmap bitmap2;
        if (i10 == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate(i10);
            bitmap2 = bitmap;
            try {
                return Bitmap.createBitmap(bitmap2, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Exception unused) {
                Log.isLoggable("TransformationUtils", 6);
                return bitmap2;
            }
        } catch (Exception unused2) {
            bitmap2 = bitmap;
        }
    }

    public static Bitmap yxejkub(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10) {
        if (!uTIfLNK0(i10)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        q1ORKN(i10, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(Math.round(rectF.width()), Math.round(rectF.height()), qLLw0g(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        bitmapZDWsfFRp.setHasAlpha(bitmap.hasAlpha());
        eszJ2B0a(bitmap, bitmapZDWsfFRp, matrix);
        return bitmapZDWsfFRp;
    }

    public static Bitmap zDWsfFRp(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        int iMin = Math.min(i10, i11);
        float f10 = iMin;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f10 / width, f10 / height);
        float f12 = width * fMax;
        float f13 = fMax * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap bitmapDUI84 = dUI84(lNd998w, bitmap);
        Bitmap bitmapZDWsfFRp = lNd998w.zDWsfFRp(iMin, iMin, oZ7qYn(bitmap));
        bitmapZDWsfFRp.setHasAlpha(true);
        Lock lock = ivfTYNl;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapZDWsfFRp);
            canvas.drawCircle(f11, f11, f11, aXYSYCVY);
            canvas.drawBitmap(bitmapDUI84, (Rect) null, rectF, eLbhX59K);
            ivfTYNl(canvas);
            lock.unlock();
            if (!bitmapDUI84.equals(bitmap)) {
                lNd998w.eLbhX59K(bitmapDUI84);
            }
            return bitmapZDWsfFRp;
        } catch (Throwable th2) {
            ivfTYNl.unlock();
            throw th2;
        }
    }

    public static int zPJpxWz(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }
}
